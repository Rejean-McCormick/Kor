package org.koali.kor

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.work.WorkManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.time.Duration
import java.time.Instant
import java.util.UUID

data class PendingOwnerActionView(
    val row: PendingOwnerAction,
    val surfaceId: String,
    val ownerActionRef: String,
)

class MainActivity : FragmentActivity() {
    private lateinit var vault: Vault
    private lateinit var artifactStore: ArtifactStore
    private var database: KorDatabase? = null
    private var account by mutableStateOf<String?>(null)
    private var notice by mutableStateOf("")
    private var requestedSurfaceId by mutableStateOf<String?>(null)
    private var oidcCallback by mutableStateOf<Uri?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        vault = Vault(this)
        artifactStore = ArtifactStore(this, vault)
        account = runCatching { vault.get("account") }.getOrNull()
        account?.let { database = KorDatabase.open(this, it) }
        requestedSurfaceId = surfaceFromIntent(intent)
        oidcCallback = oidcCallbackFromIntent(intent)
        setContent { KorFacetTheme { Surface(Modifier.fillMaxSize()) { Content() } } }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        surfaceFromIntent(intent)?.let { requestedSurfaceId = it }
        oidcCallbackFromIntent(intent)?.let { oidcCallback = it }
    }

    private fun surfaceFromIntent(intent: Intent?): String? {
        val uri = intent?.data ?: return null
        if (uri.scheme != "kor" || uri.host != "surface") return null
        return uri.pathSegments.firstOrNull()?.takeIf { it.length in 8..200 }
    }

    private fun oidcCallbackFromIntent(intent: Intent?): Uri? {
        val uri = intent?.data ?: return null
        return uri.takeIf { it.scheme == "kor" && it.host == "oauth2redirect" }
    }

    @Composable
    private fun Content() {
        val scope = rememberCoroutineScope()
        if (account == null) {
            val callback = oidcCallback
            LaunchedEffect(callback) {
                if (callback != null) {
                    oidcCallback = null
                    runCatching { OidcClient(vault).complete(callback) }
                        .onSuccess { token -> connect(BuildConfig.KOR_SERVICE_BASE_URL, token.accessToken, token.refreshToken, token.expiresIn) }
                        .onFailure { notice = getString(R.string.kor_oidc_cancelled) }
                }
            }
            SignIn(scope)
            return
        }
        val db = database
        if (db == null) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
            return
        }
        val surfaceRows by db.dao().observeMobileSurfaces().collectAsState(initial = emptyList())
        val projectionRows by db.dao().observeProjections().collectAsState(initial = emptyList())
        val uxRowsLoaded by produceState<List<CachedUxState>?>(null, db) {
            db.dao().observeUxState().collect { value = it }
        }
        val uxRows = uxRowsLoaded ?: emptyList()
        val pendingOwnerRows by db.dao().observePendingOwnerActions().collectAsState(initial = emptyList())
        val draftRows by db.dao().observeAdaptiveDrafts().collectAsState(initial = emptyList())
        val artifactRows by db.dao().observeAdaptiveArtifacts().collectAsState(initial = emptyList())
        val surfaces = remember(surfaceRows) {
            surfaceRows.mapNotNull { row ->
                runCatching { parseMobileSurface(JSONObject(String(vault.decrypt(row.encrypted)))) }.getOrNull()
            }.filterNotNull()
        }
        val uxState = remember(uxRows) {
            uxRows.mapNotNull { row ->
                runCatching { localStateFromJson(JSONObject(String(vault.decrypt(row.encrypted)))) }.getOrNull()
            }.filterNotNull().associateBy { it.key }
        }
        val drafts = remember(draftRows) {
            draftRows.mapNotNull { row ->
                runCatching {
                    val value = JSONObject(String(vault.decrypt(row.encrypted)))
                    val logicalKey = value.getString("_key")
                    value.remove("_key")
                    logicalKey to value
                }.getOrNull()
            }.toMap()
        }
        val artifactViews = remember(artifactRows) {
            artifactRows.mapNotNull { row -> artifactStore.metadata(row)?.let { AdaptiveArtifactView(row, it) } }
        }
        val pendingOwner = remember(pendingOwnerRows) {
            pendingOwnerRows.mapNotNull { row ->
                runCatching {
                    val request = JSONObject(String(vault.decrypt(row.encryptedRequest)))
                    PendingOwnerActionView(row, request.getString("surface_id"), request.getString("owner_action_ref"))
                }.getOrNull()
            }
        }
        val korios = remember(projectionRows) {
            projectionRows.mapNotNull { row ->
                runCatching { JSONObject(String(vault.decrypt(row.encrypted))) }.getOrNull()
            }
        }
        val sync = {
            vault.get("generation")?.let { SyncWorker.schedule(this@MainActivity, it) }
            notice = getString(R.string.kor_sync_requested)
        }
        val logoutAction: () -> Unit = {
            scope.launch { logout() }
            Unit
        }
        if (surfaces.isNotEmpty() && uxRowsLoaded != null) {
            MobileShell(
                db = db,
                surfaces = surfaces,
                uxState = uxState,
                pendingOwner = pendingOwner,
                drafts = drafts,
                artifacts = artifactViews,
                requestedSurface = requestedSurfaceId,
                onRequestedSurfaceHandled = { requestedSurfaceId = null },
                noticeText = notice,
                onSync = sync,
                onLogout = logoutAction,
                onNotice = { notice = it },
            )
        } else if (surfaces.isNotEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { CircularProgressIndicator() }
        } else {
            ProjectionFallback(korios, notice, sync, logoutAction)
        }
    }

    @Composable
    private fun WormholeLogo() {
        val context = LocalContext.current
        val french = LocalConfiguration.current.locales[0].language == "fr"
        IconButton(onClick = {
            val open = Intent(Intent.ACTION_VIEW, Uri.parse("http://127.0.0.1:47653/"))
            runCatching { context.startActivity(open) }.onFailure {
                android.widget.Toast.makeText(context, R.string.kor_external_open_failed, android.widget.Toast.LENGTH_SHORT).show()
            }
        }) {
            androidx.compose.foundation.Image(
                painter = painterResource(R.drawable.kor_icon),
                contentDescription = if (french) "Ouvrir Wormhole" else "Open Wormhole",
                modifier = Modifier.size(36.dp),
            )
        }
    }

    @Composable
    private fun SignIn(scope: kotlinx.coroutines.CoroutineScope) {
        Column(
            Modifier.fillMaxSize().safeDrawingPadding().padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                WormholeLogo()
                Text(stringResource(R.string.kor_kor), style = MaterialTheme.typography.displaySmall, fontWeight = FontWeight.SemiBold)
            }
            Text(stringResource(R.string.kor_votre_acces_mobile_a_konnaxion_et_orgo), style = MaterialTheme.typography.titleMedium)
            Text(stringResource(R.string.kor_une_vue_filtree_de_vos_worlds_de_votre_travail_e))
            if (BuildConfig.DEBUG) {
                var base by remember { mutableStateOf("http://10.0.2.2:8080") }
                var token by remember { mutableStateOf("") }
                Spacer(Modifier.height(12.dp))
                Text(stringResource(R.string.kor_connexion_de_developpement), style = MaterialTheme.typography.titleSmall)
                OutlinedTextField(
                    base,
                    { base = it },
                    label = { Text(stringResource(R.string.kor_adresse_du_service)) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                OutlinedTextField(
                    token,
                    { token = it },
                    label = { Text(stringResource(R.string.kor_jeton)) },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                )
                Button(
                    onClick = { scope.launch { connect(base, token); token = "" } },
                    enabled = token.isNotBlank(),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                ) { Text(stringResource(R.string.kor_se_connecter)) }
            } else {
                val oidc = remember { OidcClient(vault) }
                Button(
                    onClick = {
                        scope.launch {
                            runCatching { oidc.begin(this@MainActivity) }
                                .onFailure { notice = getString(R.string.kor_signin_failed) }
                        }
                    },
                    enabled = oidc.configured(),
                    modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                ) { Text(stringResource(R.string.kor_se_connecter_avec_votre_organisation)) }
                if (!oidc.configured()) Text(stringResource(R.string.kor_configuration_oidc_de_deploiement_incomplete), style = MaterialTheme.typography.bodySmall)
            }
            if (notice.isNotBlank()) Text(notice, style = MaterialTheme.typography.bodySmall)
        }
    }

    @Composable
    private fun MobileShell(
        db: KorDatabase,
        surfaces: List<MobileSurface>,
        uxState: Map<String, LocalUxState>,
        pendingOwner: List<PendingOwnerActionView>,
        drafts: Map<String, JSONObject>,
        artifacts: List<AdaptiveArtifactView>,
        requestedSurface: String?,
        onRequestedSurfaceHandled: () -> Unit,
        noticeText: String,
        onSync: () -> Unit,
        onLogout: () -> Unit,
        onNotice: (String) -> Unit,
    ) {
        val context = LocalContext.current
        val scope = rememberCoroutineScope()
        val snackbar = remember { SnackbarHostState() }
        val connectivity by observeConnectivity(context).collectAsState(
            initial = ConnectivityState(ConnectivityMode.DEGRADED, false, emptySet()),
        )
        val worlds = remember(surfaces) { surfaces.map { it.world }.distinctBy { it.ref } }
        var selectedWorldRef by rememberSaveable { mutableStateOf<String?>(null) }
        val worldRefs = remember(worlds) { worlds.map { it.ref } }
        LaunchedEffect(worldRefs) {
            if (selectedWorldRef !in worldRefs) {
                selectedWorldRef = worlds.maxByOrNull { world ->
                    surfaces.filter { it.world.ref == world.ref }.mapNotNull { uxState[it.id]?.lastOpenedAt }.maxOrNull() ?: Instant.EPOCH
                }?.ref ?: worlds.firstOrNull()?.ref
            }
        }
        val worldRef = selectedWorldRef ?: worlds.firstOrNull()?.ref ?: return
        val world = worlds.first { it.ref == worldRef }
        val worldSurfaces = remember(surfaces, worldRef) {
            surfaces.filter { it.world.ref == worldRef && !it.expired }
                .sortedWith(compareBy({ it.navigation.order }, { it.navigation.label }, { it.id }))
        }
        val roots = remember(worldSurfaces) { worldSurfaces.filter { it.navigation.parentSurfaceRef == null } }
        val primaryRoots = remember(roots) {
            val declared = roots.filter { it.navigation.primary || it.navigation.primaryCandidate }
            (if (declared.isNotEmpty()) declared else roots).take(4)
        }
        val primaryIds = remember(primaryRoots) { primaryRoots.map { it.id }.toSet() }
        val moreRoots = remember(roots, primaryIds) { roots.filter { it.id !in primaryIds } }
        val landing = primaryRoots.firstOrNull() ?: roots.firstOrNull() ?: worldSurfaces.firstOrNull()
        val navStack = remember(worldRef) { mutableStateListOf<String>() }
        var showMore by rememberSaveable(worldRef) { mutableStateOf(false) }

        fun pathTo(id: String): List<String> {
            val byId = worldSurfaces.associateBy { it.id }
            val reversed = mutableListOf<String>()
            val seen = mutableSetOf<String>()
            var current: String? = id
            while (current != null && current in byId && seen.add(current)) {
                reversed.add(current)
                current = byId[current]?.navigation?.parentSurfaceRef
            }
            return reversed.asReversed().ifEmpty { listOf(id) }
        }

        fun selectSurface(id: String) {
            if (worldSurfaces.none { it.id == id }) {
                onNotice(getString(R.string.kor_destination_unavailable))
                return
            }
            val path = pathTo(id)
            navStack.clear()
            navStack.addAll(path)
            showMore = false
        }

        LaunchedEffect(worldRef, worldSurfaces.map { it.id }, uxState) {
            if (navStack.isEmpty() || navStack.last() !in worldSurfaces.map { it.id }) {
                navStack.clear()
                val last = worldSurfaces.maxByOrNull { uxState[it.id]?.lastOpenedAt ?: Instant.EPOCH }
                navStack.addAll(pathTo((last ?: landing ?: worldSurfaces.first()).id))
            }
        }
        LaunchedEffect(requestedSurface, surfaces.map { it.id }) {
            if (requestedSurface != null) {
                val target = surfaces.firstOrNull { it.id == requestedSurface }
                if (target != null) {
                    selectedWorldRef = target.world.ref
                } else {
                    onNotice(getString(R.string.kor_link_unavailable))
                    onRequestedSurfaceHandled()
                }
            }
        }
        LaunchedEffect(requestedSurface, worldRef, worldSurfaces.map { it.id }) {
            val target = requestedSurface?.let { id -> worldSurfaces.firstOrNull { it.id == id } }
            if (target != null) {
                navStack.clear()
                navStack.addAll(pathTo(target.id))
                showMore = false
                onRequestedSurfaceHandled()
            }
        }

        val selected = worldSurfaces.firstOrNull { it.id == navStack.lastOrNull() } ?: landing
        LaunchedEffect(selected?.id) {
            selected?.let { surface ->
                val current = uxState[surface.id] ?: LocalUxState(surface.id)
                persistUx(
                    db,
                    current.copy(
                        lastOpenedAt = Instant.now(),
                        lastSeenAt = Instant.now(),
                        seenRevision = surface.revision,
                        visitCount = current.visitCount + 1,
                        unfinished = current.unfinished || surface.continuation?.resumable == true,
                    ),
                )
            }
        }

        val attentionSlots = remember(worldSurfaces, uxState) {
            orchestrateHomeAttention(worldSurfaces, uxState)
        }
        val promotedPrimary = attentionSlots.primaryNow
        val attention = attentionSlots.highlights()
        val crossWorld = remember(surfaces, worldRef, uxState) {
            crossWorldInterruptions(surfaces, worldRef, uxState)
        }

        fun navigate(target: String) = selectSurface(target)
        fun openHttps(url: String?) {
            val safe = safeHttpsUrl(url)
            if (safe == null) onNotice(getString(R.string.kor_external_link_refused))
            else runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(safe))) }
                .onFailure { onNotice(getString(R.string.kor_external_open_failed)) }
        }
        fun queueOwnerAction(source: MobileSurface, action: MobileAction, input: JSONObject?) {
            val ref = action.ownerActionRef ?: return onNotice(getString(R.string.kor_owner_action_incomplete))
            scope.launch {
                val request = JSONObject()
                    .put("surface_id", source.id)
                    .put("surface_revision", source.revision)
                    .put("owner_action_ref", ref)
                input?.let { request.put("input", it) }
                val pending = PendingOwnerAction(
                    id = UUID.randomUUID().toString(),
                    encryptedRequest = vault.encrypt(request.toString().toByteArray()),
                )
                runCatching { withContext(Dispatchers.IO) { db.dao().enqueueOwnerAction(pending) } }
                    .onSuccess {
                        vault.get("generation")?.let { SyncWorker.schedule(this@MainActivity, it) }
                        onNotice(getString(R.string.kor_owner_action_queued))
                    }
                    .onFailure { onNotice(getString(R.string.kor_owner_action_save_failed)) }
            }
        }
        fun execute(source: MobileSurface, action: MobileAction, input: JSONObject? = null) {
            action.disabledReason?.let { return onNotice(it) }
            when (action.kind) {
                "navigate" -> action.targetSurfaceRef?.let(::navigate)
                "owner_deep_link" -> openHttps(action.deepLink)
                "owner_action" -> {
                    when (freshnessState(source)) {
                        FreshnessState.EXPIRED -> onNotice(getString(R.string.kor_action_expired_notice))
                        FreshnessState.STALE -> if (source.freshness?.policy == "safety_sensitive")
                            onNotice(getString(R.string.kor_safety_stale))
                        else queueOwnerAction(source, action, input)
                        else -> queueOwnerAction(source, action, input)
                    }
                }
                else -> onNotice(getString(R.string.kor_unknown_action))
            }
        }

        fun pin(surface: MobileSurface) {
            scope.launch {
                val current = uxState[surface.id] ?: LocalUxState(surface.id)
                persistUx(db, current.copy(pinned = !current.pinned))
            }
        }
        fun dismiss(surface: MobileSurface) {
            if (!canDismiss(surface, uxState[surface.id])) {
                onNotice(getString(R.string.kor_cannot_dismiss))
                return
            }
            scope.launch {
                val current = uxState[surface.id] ?: LocalUxState(surface.id)
                persistUx(db, current.copy(dismissedRevision = surface.revision, dismissedUntil = null))
                onNotice(getString(R.string.kor_dismissed_revision))
            }
        }
        fun snooze(surface: MobileSurface, minutes: Int) {
            if (!canSnooze(surface, uxState[surface.id])) {
                onNotice(getString(R.string.kor_cannot_snooze))
                return
            }
            val maxMinutes = surface.attention.maxSnoozeMinutes ?: minutes
            val bounded = minutes.coerceAtMost(maxMinutes)
            scope.launch {
                val current = uxState[surface.id] ?: LocalUxState(surface.id)
                persistUx(db, current.copy(snoozedRevision = surface.revision, snoozedUntil = Instant.now().plus(Duration.ofMinutes(bounded.toLong()))))
                onNotice(getString(R.string.kor_snoozed_minutes, bounded))
            }
        }

        fun saveDraft(key: String, value: JSONObject) {
            scope.launch {
                val stored = JSONObject(value.toString()).put("_key", key)
                withContext(Dispatchers.IO) {
                    db.dao().putAdaptiveDraft(CachedAdaptiveDraft(localUxStorageKey("draft:$key"), vault.encrypt(stored.toString().toByteArray())))
                }
            }
        }
        fun deleteDraft(key: String) {
            scope.launch { withContext(Dispatchers.IO) { db.dao().deleteAdaptiveDraft(localUxStorageKey("draft:$key")) } }
        }

        BackHandler(enabled = showMore || navStack.size > 1) {
            when {
                showMore -> showMore = false
                navStack.size > 1 -> navStack.removeAt(navStack.lastIndex)
            }
        }

        LaunchedEffect(noticeText) {
            if (noticeText.isNotBlank()) {
                snackbar.showSnackbar(noticeText)
                onNotice("")
            }
        }

        Scaffold(
            snackbarHost = { SnackbarHost(snackbar) },
            topBar = {
                KorHeader(
                    worlds = worlds,
                    selectedWorld = world,
                    canGoBack = !showMore && navStack.size > 1,
                    onBack = { if (navStack.size > 1) navStack.removeAt(navStack.lastIndex) },
                    onWorld = {
                        selectedWorldRef = it.ref
                        showMore = false
                    },
                    onSync = onSync,
                    onLogout = onLogout,
                )
            },
            bottomBar = {
                if (roots.isNotEmpty()) {
                    NavigationBar {
                        primaryRoots.forEach { root ->
                            NavigationBarItem(
                                selected = !showMore && navStack.firstOrNull() == root.id,
                                onClick = { navigate(root.id) },
                                icon = { NavigationIcon(root) },
                                label = { Text(root.navigation.label, maxLines = 1) },
                            )
                        }
                        if (moreRoots.isNotEmpty()) {
                            NavigationBarItem(
                                selected = showMore || (!showMore && navStack.firstOrNull() !in primaryIds),
                                onClick = { showMore = true },
                                icon = { Icon(Icons.Default.MoreHoriz, contentDescription = null) },
                                label = { Text(stringResource(R.string.kor_plus)) },
                            )
                        }
                    }
                }
            },
        ) { padding ->
            Column(Modifier.fillMaxSize().padding(padding)) {
                if (!showMore) ConnectivityBanner(connectivity)
                if (!showMore) NotificationPermissionBanner()
                if (!showMore && crossWorld.isNotEmpty()) {
                    CrossWorldAttentionRail(crossWorld) { promoted ->
                        selectedWorldRef = promoted.surface.world.ref
                        requestedSurfaceId = promoted.surface.id
                        showMore = false
                    }
                }
                Box(Modifier.fillMaxWidth().weight(1f)) {
                    if (showMore) {
                        MoreDestinations(
                            world = world,
                            roots = roots,
                            allSurfaces = worldSurfaces,
                            local = uxState,
                            onSelect = { navigate(it.id) },
                            onPin = ::pin,
                        )
                    } else if (selected != null) {
                        val isLanding = selected.id == landing?.id && navStack.size == 1
                        SurfacePage(
                            surface = selected,
                            promotedPrimary = if (isLanding) promotedPrimary else null,
                            highlights = if (isLanding) attention.filter { it.surface.id != promotedPrimary?.surface?.id }.take(5) else emptyList(),
                            pendingOwner = pendingOwner.filter { it.surfaceId == selected.id },
                            drafts = drafts,
                            artifacts = artifacts,
                            db = db,
                            artifactStore = artifactStore,
                            onNavigate = ::navigate,
                            onOpenHttps = ::openHttps,
                            onExecute = ::execute,
                            onSaveDraft = ::saveDraft,
                            onDeleteDraft = ::deleteDraft,
                            onDismissPromotion = ::dismiss,
                            onSnoozePromotion = ::snooze,
                            onNotice = onNotice,
                        )
                    } else {
                        EmptyWorld(world)
                    }
                }
            }
        }
    }

    @Composable
    private fun NavigationIcon(surface: MobileSurface) {
        val image = when ((surface.navigation.icon ?: surface.navigation.stableKey ?: "").lowercase()) {
            "home", "accueil" -> Icons.Default.Home
            "work", "travail", "tasks", "taches", "tâches" -> Icons.Default.Work
            "projects", "projets", "folder" -> Icons.Default.Folder
            "documents", "document" -> Icons.Default.Description
            "people", "team", "equipe", "équipe" -> Icons.Default.People
            "notifications", "activity", "activite", "activité" -> Icons.Default.Notifications
            else -> Icons.Default.ChevronRight
        }
        val badge = surface.attention.badge?.takeIf { it.isNotBlank() }
        if (badge != null) {
            BadgedBox(badge = { Badge { Text(badge.take(4)) } }) { Icon(image, contentDescription = null) }
        } else {
            Icon(image, contentDescription = null)
        }
    }

    @Composable
    private fun KorHeader(
        worlds: List<MobileWorld>,
        selectedWorld: MobileWorld,
        canGoBack: Boolean,
        onBack: () -> Unit,
        onWorld: (MobileWorld) -> Unit,
        onSync: () -> Unit,
        onLogout: () -> Unit,
    ) {
        var worldMenu by remember { mutableStateOf(false) }
        var accountMenu by remember { mutableStateOf(false) }
        Row(
            Modifier.fillMaxWidth().safeDrawingPadding().padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            WormholeLogo()
            if (canGoBack) {
                IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, contentDescription = stringResource(R.string.kor_retour)) }
            }
            Spacer(Modifier.width(4.dp))
            Box(Modifier.weight(1f)) {
                TextButton(onClick = { if (worlds.size > 1) worldMenu = true }) {
                    Text(if (worlds.size > 1) "${selectedWorld.title} ▾" else selectedWorld.title, maxLines = 1)
                }
                DropdownMenu(expanded = worldMenu, onDismissRequest = { worldMenu = false }) {
                    worlds.forEach { world ->
                        DropdownMenuItem(
                            text = { Text(world.title) },
                            onClick = {
                                worldMenu = false
                                onWorld(world)
                            },
                        )
                    }
                }
            }
            IconButton(onClick = onSync) { Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.kor_synchroniser)) }
            Box {
                IconButton(onClick = { accountMenu = true }) { Icon(Icons.Default.AccountCircle, contentDescription = stringResource(R.string.kor_compte)) }
                DropdownMenu(expanded = accountMenu, onDismissRequest = { accountMenu = false }) {
                    DropdownMenuItem(text = { Text(stringResource(R.string.kor_synchroniser)) }, onClick = { accountMenu = false; onSync() })
                    educationPortalUrl(BuildConfig.EDUCATION_URL)?.let { url ->
                        val context = LocalContext.current
                        DropdownMenuItem(text = { Text(stringResource(R.string.kor_education_portal)) }, onClick = {
                            accountMenu = false
                            runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
                                .onFailure { android.widget.Toast.makeText(context, R.string.kor_external_open_failed, android.widget.Toast.LENGTH_SHORT).show() }
                        })
                    }
                    DropdownMenuItem(text = { Text(stringResource(R.string.kor_deconnexion)) }, onClick = { accountMenu = false; onLogout() })
                }
            }
        }
    }

    @Composable
    private fun SurfacePage(
        surface: MobileSurface,
        promotedPrimary: PromotedSurface?,
        highlights: List<PromotedSurface>,
        pendingOwner: List<PendingOwnerActionView>,
        drafts: Map<String, JSONObject>,
        artifacts: List<AdaptiveArtifactView>,
        db: KorDatabase,
        artifactStore: ArtifactStore,
        onNavigate: (String) -> Unit,
        onOpenHttps: (String?) -> Unit,
        onExecute: (MobileSurface, MobileAction, JSONObject?) -> Unit,
        onSaveDraft: (String, JSONObject) -> Unit,
        onDeleteDraft: (String) -> Unit,
        onDismissPromotion: (MobileSurface) -> Unit,
        onSnoozePromotion: (MobileSurface, Int) -> Unit,
        onNotice: (String) -> Unit,
    ) {
        var confirmAction by remember(surface.id) { mutableStateOf<Triple<MobileSurface, MobileAction, JSONObject?>?>(null) }
        fun execute(source: MobileSurface, action: MobileAction, input: JSONObject? = null) {
            if (action.requiresConfirmation) confirmAction = Triple(source, action, input) else onExecute(source, action, input)
        }
        val promotedItems = remember(surface) { rankPromotedItems(surface, "section_attention") }
        val promotedItemRefs = remember(promotedItems) { promotedItems.map { it.item.ref }.toSet() }
        val orderedItems = remember(surface.items, promotedItems) {
            promotedItems.map { it.item } + surface.items.filter { it.ref !in promotedItemRefs }
        }
        val dominantSource = promotedPrimary?.surface
        val dominantAction = dominantSource?.primaryAction
        val usePromotedHero = dominantSource != null && dominantSource.id != surface.id
        val pagePending = pendingOwner.firstOrNull {
            it.row.outcome == "unknown" && it.row.transport != "failed"
        } ?: pendingOwner.lastOrNull()

        LazyColumn(
            Modifier.fillMaxSize().padding(horizontal = 20.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(surface.navigation.label, style = MaterialTheme.typography.labelLarge)
                    Text(surface.presentation.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                    surface.presentation.announcement?.let { Text(it, style = MaterialTheme.typography.titleMedium) }
                    FreshnessBanner(surface)
                }
            }

            surface.interruption?.takeIf { it.level != "none" }?.let { interruption ->
                item {
                    val ackRef = interruption.acknowledgementActionRef
                    val ackPending = ackRef?.let { ref -> pendingOwner.firstOrNull { it.ownerActionRef == ref } }
                    val acknowledgeLabel = stringResource(R.string.kor_accuser_reception)
                    InterruptionCard(
                        surface = surface,
                        pending = ackPending?.row,
                        onAcknowledge = if (interruption.requiresAcknowledgement && ackRef != null && ackPending?.row?.outcome != "succeeded") {
                            { execute(surface, MobileAction(acknowledgeLabel, "owner_action", null, null, ackRef, false)) }
                        } else null,
                    )
                }
            }

            if (usePromotedHero && promotedPrimary != null) {
                item {
                    AttentionHero(
                        promoted = promotedPrimary,
                        local = null,
                        onOpen = {
                            when {
                                dominantAction != null -> execute(dominantSource, dominantAction)
                                dominantSource.continuation?.resumeSurfaceRef != null -> onNavigate(dominantSource.continuation.resumeSurfaceRef)
                                else -> onNavigate(dominantSource.id)
                            }
                        },
                        onDismiss = { onDismissPromotion(dominantSource) },
                        onSnooze = { onSnoozePromotion(dominantSource, 60) },
                    )
                }
            } else {
                surface.primaryAction?.let { action ->
                    item {
                        Button(
                            onClick = { execute(surface, action) },
                            enabled = action.disabledReason == null && freshnessState(surface) != FreshnessState.EXPIRED,
                            modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp),
                        ) { Text(action.label, style = MaterialTheme.typography.titleMedium) }
                        action.disabledReason?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                    }
                }
            }

            pagePending?.let { pending -> item { OwnerActionStatus(pending.row) } }

            if (surface.stats.isNotEmpty()) item { StatsRow(surface.stats) }

            if (highlights.isNotEmpty()) {
                item { Text(stringResource(R.string.kor_a_faire_maintenant), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
                items(highlights, key = { "attention:${it.surface.id}" }) { promoted ->
                    AttentionCard(
                        promoted = promoted,
                        onOpen = { onNavigate(promoted.surface.id) },
                        onDismiss = { onDismissPromotion(promoted.surface) },
                        onSnooze = { onSnoozePromotion(promoted.surface, 60) },
                    )
                }
            }

            if (surface.secondaryActions.isNotEmpty()) {
                item {
                    Row(Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        surface.secondaryActions.forEach { action ->
                            OutlinedButton(onClick = { execute(surface, action) }, enabled = action.disabledReason == null) { Text(action.label, maxLines = 2) }
                        }
                    }
                }
            }

            if (surface.blocks.isNotEmpty()) {
                items(surface.blocks, key = { "block:${it.id}:${it.revision ?: surface.revision}" }) { block ->
                    val draftKey = adaptiveDraftKey(surface, block)
                    AdaptiveBlockRenderer(
                        surface = surface,
                        block = block,
                        draft = drafts[draftKey],
                        artifacts = artifacts,
                        db = db,
                        artifactStore = artifactStore,
                        onSaveDraft = onSaveDraft,
                        onDeleteDraft = onDeleteDraft,
                        onNavigate = onNavigate,
                        onOpenHttps = onOpenHttps,
                        onExecute = ::execute,
                        onNotice = onNotice,
                    )
                }
            } else {
                if (orderedItems.isNotEmpty()) {
                    item { Text(stringResource(R.string.kor_a_voir), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold) }
                    items(orderedItems, key = { it.ref }) { item ->
                        val promoted = promotedItems.firstOrNull { it.item.ref == item.ref }
                        val actionable = item.targetSurfaceRef != null || item.deepLink != null
                        Card(
                            Modifier.fillMaxWidth().then(
                                if (actionable) Modifier.clickable {
                                    item.targetSurfaceRef?.let(onNavigate) ?: onOpenHttps(item.deepLink)
                                } else Modifier
                            )
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                                if (promoted != null) Text(localizedAttentionReason(promoted.reason), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                                Text(item.title, style = MaterialTheme.typography.titleMedium)
                                item.summary?.let { Text(it) }
                                item.meta?.let { Text(it, style = MaterialTheme.typography.labelMedium) }
                            }
                        }
                    }
                }
                surface.presentation.body?.let { body ->
                    item {
                        Text(stringResource(R.string.kor_details), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(6.dp))
                        Text(body)
                    }
                }
            }
            item {
                Text(
                    stringResource(R.string.kor_projection_meta, surface.specVersion, surface.revision, surface.owner.system),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
        confirmAction?.let { triple ->
            val source = triple.first; val action = triple.second; val input = triple.third
            AlertDialog(
                onDismissRequest = { confirmAction = null },
                title = { Text(stringResource(R.string.kor_confirmer)) },
                text = { Text(stringResource(R.string.kor_confirm_action, action.label)) },
                confirmButton = {
                    Button(onClick = {
                        confirmAction = null
                        onExecute(source, action, input)
                    }) { Text(stringResource(R.string.kor_continuer)) }
                },
                dismissButton = { TextButton(onClick = { confirmAction = null }) { Text(stringResource(R.string.kor_annuler)) } },
            )
        }
    }

    @Composable
    private fun AttentionHero(
        promoted: PromotedSurface,
        local: LocalUxState? = null,
        onOpen: () -> Unit,
        onDismiss: () -> Unit,
        onSnooze: () -> Unit,
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(localizedAttentionReason(promoted.reason), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                Text(promoted.surface.presentation.title, style = MaterialTheme.typography.titleLarge)
                promoted.surface.presentation.announcement?.let { Text(it) }
                promoted.surface.continuation?.progress?.let { progress ->
                    LinearProgressIndicator(progress = { progress.toFloat().coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth())
                }
                Button(onClick = onOpen, modifier = Modifier.fillMaxWidth().heightIn(min = 60.dp)) {
                    Text(promoted.surface.primaryAction?.label ?: promoted.surface.continuation?.label ?: stringResource(R.string.kor_continuer))
                }
                Row(Modifier.align(Alignment.End)) {
                    if (canSnooze(promoted.surface, local)) TextButton(onClick = onSnooze) { Text(stringResource(R.string.kor_reporter)) }
                    if (canDismiss(promoted.surface, local)) TextButton(onClick = onDismiss) { Text(stringResource(R.string.kor_masquer)) }
                }
            }
        }
    }

    @Composable
    private fun AttentionCard(
        promoted: PromotedSurface,
        onOpen: () -> Unit,
        onDismiss: () -> Unit,
        onSnooze: () -> Unit,
    ) {
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(localizedAttentionReason(promoted.reason), style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                Text(promoted.surface.presentation.title, style = MaterialTheme.typography.titleMedium)
                promoted.surface.presentation.announcement?.let { Text(it, maxLines = 2) }
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    if (canSnooze(promoted.surface)) TextButton(onClick = onSnooze) { Text(stringResource(R.string.kor_reporter)) }
                    if (canDismiss(promoted.surface)) TextButton(onClick = onDismiss) { Text(stringResource(R.string.kor_masquer)) }
                    TextButton(onClick = onOpen) { Text(stringResource(R.string.kor_ouvrir)) }
                }
            }
        }
    }

    @Composable
    private fun CrossWorldAttentionRail(items: List<PromotedSurface>, onOpen: (PromotedSurface) -> Unit) {
        val first = items.firstOrNull() ?: return
        Surface(tonalElevation = 4.dp) {
            Row(
                Modifier.fillMaxWidth().clickable { onOpen(first) }.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(Icons.Default.Warning, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(if (items.size == 1) stringResource(R.string.kor_other_world_one) else stringResource(R.string.kor_other_world_many, items.size), fontWeight = FontWeight.SemiBold)
                    Text(first.surface.interruption?.disclosureTitle ?: first.surface.world.title, maxLines = 1)
                    Text(first.surface.interruption?.disclosureBody ?: localizedAttentionReason(first.reason), style = MaterialTheme.typography.labelSmall, maxLines = 1)
                }
                Icon(Icons.Default.ChevronRight, contentDescription = stringResource(R.string.kor_ouvrir))
            }
        }
    }

    @Composable
    private fun ConnectivityBanner(state: ConnectivityState) {
        if (state.mode == ConnectivityMode.ONLINE && !state.metered) return
        val icon = when (state.mode) {
            ConnectivityMode.ONLINE -> Icons.Default.Wifi
            ConnectivityMode.DEGRADED -> Icons.Default.Warning
            ConnectivityMode.OFFLINE -> Icons.Default.CloudOff
        }
        val title = when (state.mode) {
            ConnectivityMode.ONLINE -> stringResource(R.string.kor_connectivity_metered)
            ConnectivityMode.DEGRADED -> stringResource(R.string.kor_connectivity_degraded)
            ConnectivityMode.OFFLINE -> stringResource(R.string.kor_connectivity_offline)
        }
        val detail = when (state.mode) {
            ConnectivityMode.ONLINE -> stringResource(R.string.kor_connectivity_metered_detail)
            ConnectivityMode.DEGRADED -> stringResource(R.string.kor_connectivity_degraded_detail)
            ConnectivityMode.OFFLINE -> stringResource(R.string.kor_connectivity_offline_detail)
        }
        Surface(tonalElevation = 2.dp) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(title, fontWeight = FontWeight.SemiBold)
                    Text(detail, style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }

    @Composable
    private fun NotificationPermissionBanner() {
        if (Build.VERSION.SDK_INT < 33 || BuildConfig.FIREBASE_APP_ID.isBlank()) return
        val context = LocalContext.current
        var dismissed by remember { mutableStateOf(vault.get("notification_permission_hint_dismissed") == "1") }
        var granted by remember { mutableStateOf(ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED) }
        val launcher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { result ->
            granted = result
            if (!result) { vault.put("notification_permission_hint_dismissed", "1"); dismissed = true }
        }
        if (granted || dismissed) return
        Surface(tonalElevation = 2.dp) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.NotificationsActive, contentDescription = null)
                Spacer(Modifier.width(10.dp))
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.kor_recevoir_les_attentions_importantes), fontWeight = FontWeight.SemiBold)
                    Text(stringResource(R.string.kor_kor_peut_ouvrir_directement_la_bonne_surface_la_), style = MaterialTheme.typography.labelSmall)
                }
                TextButton(onClick = { launcher.launch(Manifest.permission.POST_NOTIFICATIONS) }) { Text(stringResource(R.string.kor_activer)) }
                IconButton(onClick = { vault.put("notification_permission_hint_dismissed", "1"); dismissed = true }) { Icon(Icons.Default.Close, contentDescription = stringResource(R.string.kor_plus_tard)) }
            }
        }
    }

    @Composable
    private fun InterruptionCard(surface: MobileSurface, pending: PendingOwnerAction?, onAcknowledge: (() -> Unit)?) {
        val interruption = surface.interruption ?: return
        val important = interruption.level in setOf("priority_notify", "interruptive")
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(if (important) Icons.Default.Warning else Icons.Default.Notifications, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text(interruption.disclosureTitle ?: interruption.reason ?: stringResource(R.string.kor_attention), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                }
                interruption.disclosureBody?.let { Text(it) }
                if (interruption.requiresAcknowledgement) {
                    when {
                        pending?.outcome == "succeeded" -> Text(stringResource(R.string.kor_reception_confirmee_par_le_proprietaire), style = MaterialTheme.typography.labelMedium)
                        pending != null -> OwnerActionStatus(pending)
                        onAcknowledge != null -> Button(onClick = onAcknowledge, modifier = Modifier.fillMaxWidth()) { Text(stringResource(R.string.kor_accuser_reception)) }
                        else -> Text(stringResource(R.string.kor_cette_attention_exige_une_confirmation_proprieta), style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }

    @Composable
    private fun OwnerActionStatus(pending: PendingOwnerAction) {
        val text = when {
            pending.transport == "failed" -> stringResource(R.string.kor_owner_send_failed)
            pending.outcome == "succeeded" -> stringResource(R.string.kor_owner_succeeded)
            pending.outcome == "failed" -> stringResource(R.string.kor_owner_failed)
            pending.admission == "rejected" -> stringResource(R.string.kor_owner_rejected)
            pending.admission == "blocked" -> stringResource(R.string.kor_owner_blocked)
            pending.admission == "accepted" -> stringResource(R.string.kor_owner_accepted)
            pending.transport == "transported" -> stringResource(R.string.kor_owner_transported)
            else -> stringResource(R.string.kor_owner_queued)
        }
        AssistChip(onClick = {}, label = { Text(text) }, leadingIcon = { Icon(Icons.Default.Info, contentDescription = null) })
    }

    @Composable
    private fun StatsRow(stats: List<MobileStat>) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            stats.forEach { stat ->
                Card(Modifier.weight(1f)) {
                    Column(Modifier.padding(vertical = 14.dp, horizontal = 10.dp)) {
                        Text(stat.value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                        Text(stat.label, style = MaterialTheme.typography.labelMedium)
                    }
                }
            }
        }
    }

    @Composable
    private fun MoreDestinations(
        world: MobileWorld,
        roots: List<MobileSurface>,
        allSurfaces: List<MobileSurface>,
        local: Map<String, LocalUxState>,
        onSelect: (MobileSurface) -> Unit,
        onPin: (MobileSurface) -> Unit,
    ) {
        var query by rememberSaveable(world.ref) { mutableStateOf("") }
        val filtered = remember(roots, allSurfaces, local, query) {
            val candidates = if (query.isBlank()) roots else allSurfaces
            candidates.filter { surface ->
                if (query.isBlank()) true else {
                    val projectedText = buildList {
                        add(surface.navigation.label); add(surface.presentation.title)
                        surface.presentation.announcement?.let(::add); surface.presentation.body?.let(::add)
                        surface.navigation.group?.let(::add)
                        surface.blocks.forEach { block ->
                            block.title?.let(::add); block.summary?.let(::add)
                            runCatching { block.data().toString() }.getOrNull()?.let(::add)
                        }
                    }
                    projectedText.any { it.contains(query, ignoreCase = true) }
                }
            }.sortedWith(
                compareByDescending<MobileSurface> { local[it.id]?.pinned == true }
                    .thenBy { it.navigation.order }
                    .thenBy { it.navigation.label }
            )
        }
        LazyColumn(
            Modifier.fillMaxSize().padding(horizontal = 20.dp),
            contentPadding = PaddingValues(vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(world.title, style = MaterialTheme.typography.labelLarge)
                Text(if (query.isBlank()) stringResource(R.string.kor_sections_all) else stringResource(R.string.kor_sections_results), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    label = { Text(stringResource(R.string.kor_rechercher)) },
                )
            }
            if (filtered.isEmpty()) {
                item { Text(stringResource(R.string.kor_aucune_section_ne_correspond_a_votre_recherche)) }
            }
            items(filtered, key = { it.id }) { surface ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.fillMaxWidth().clickable { onSelect(surface) }.padding(start = 16.dp, top = 12.dp, bottom = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        NavigationIcon(surface)
                        Spacer(Modifier.width(12.dp))
                        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            surface.navigation.group?.let { Text(it, style = MaterialTheme.typography.labelSmall) }
                            Text(surface.navigation.label, style = MaterialTheme.typography.titleMedium)
                            surface.presentation.announcement?.let { Text(it, style = MaterialTheme.typography.bodyMedium, maxLines = 2) }
                        }
                        IconButton(onClick = { onPin(surface) }) {
                            Icon(
                                if (local[surface.id]?.pinned == true) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = if (local[surface.id]?.pinned == true) stringResource(R.string.kor_unpin) else stringResource(R.string.kor_pin),
                            )
                        }
                    }
                }
            }
        }
    }

    @Composable
    private fun EmptyWorld(world: MobileWorld) {
        Column(
            Modifier.fillMaxSize().padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(world.title, style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.kor_aucune_page_mobile_nest_disponible_dans_ce_world))
        }
    }

    @Composable
    private fun ProjectionFallback(
        korios: List<JSONObject>,
        noticeText: String,
        onSync: () -> Unit,
        onLogout: () -> Unit,
    ) {
        Column(
            Modifier.fillMaxSize().safeDrawingPadding().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                WormholeLogo()
                Column(Modifier.weight(1f)) {
                    Text(stringResource(R.string.kor_kor), style = MaterialTheme.typography.headlineLarge)
                    Text(stringResource(R.string.kor_vue_mobile_konnaxion_orgo))
                }
                IconButton(onClick = onSync) { Icon(Icons.Default.Refresh, contentDescription = stringResource(R.string.kor_synchroniser)) }
                TextButton(onClick = onLogout) { Text(stringResource(R.string.kor_quitter)) }
            }
            Text(stringResource(R.string.kor_aucune_surface_de_world_na_encore_ete_publiee_le))
            if (korios.isEmpty()) {
                Card(Modifier.fillMaxWidth()) { Text(stringResource(R.string.kor_synchronisez_pour_recevoir_votre_contexte_mobile), modifier = Modifier.padding(16.dp)) }
            } else {
                Text(stringResource(R.string.kor_activite), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
                    items(korios, key = { it.optString("projection_id") }) { ProjectionCard(it) }
                }
            }
            if (noticeText.isNotBlank()) Text(noticeText, style = MaterialTheme.typography.bodySmall)
        }
    }

    @Composable
    private fun ProjectionCard(p: JSONObject) {
        val presentation = p.getJSONObject("presentation")
        val expired = p.optString("expires_at").takeIf { it.isNotBlank() && it != "null" }?.let {
            runCatching { Instant.parse(it).isBefore(Instant.now()) }.getOrDefault(true)
        } ?: false
        Card(Modifier.fillMaxWidth()) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(presentation.getString("title"), style = MaterialTheme.typography.titleLarge)
                Text(presentation.getString("summary"))
                val timing = p.optJSONObject("timing")
                timing?.optString("respond_by")?.takeIf { it.isNotBlank() && it != "null" }?.let { Text(stringResource(R.string.kor_respond_before, it)) }
                timing?.optString("execute_by")?.takeIf { it.isNotBlank() && it != "null" }?.let { Text(stringResource(R.string.kor_execute_before, it)) }
                Text(
                    if (expired) stringResource(R.string.kor_communication_expired)
                    else stringResource(R.string.kor_communication_local),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }

    private suspend fun persistUx(db: KorDatabase, state: LocalUxState) {
        withContext(Dispatchers.IO) {
            db.dao().putUxState(CachedUxState(localUxStorageKey(state.key), vault.encrypt(state.toJson().toString().toByteArray())))
        }
    }

    private suspend fun connect(base: String, token: String, refreshToken: String? = null, expiresIn: Long? = null) {
        AccountLock.mutex.lock()
        try {
            val api = Api(base, token)
            val me = api.request("/v1/me")
            val tenant = me.getString("tenant")
            val subject = me.getString("subject")
            val id = accountKey(tenant, subject)
            val generation = UUID.randomUUID().toString()
            val scopes = me.getJSONArray("scopes").let { array -> (0 until array.length()).map { array.optString(it) }.toSet() }
            val deviceId = if ("devices:write" in scopes) runCatching { DeviceIdentity(vault).register(api, tenant, subject) }.getOrNull() else null
            withContext(Dispatchers.IO) {
                vault.put("base", base)
                vault.put("token", token)
                refreshToken?.let { vault.put("refresh_token", it) }
                expiresIn?.let { vault.put("token_expires_at_epoch", (System.currentTimeMillis() / 1000 + it).toString()) }
                vault.put("account", id)
                vault.put("generation", generation)
                database = KorDatabase.open(this@MainActivity, id)
            }
            account = id
            if (deviceId != null) {
                runCatching { firebaseTokenOrNull(this@MainActivity) }.getOrNull()?.let { push ->
                    runCatching { api.registerPushToken(deviceId, push) }
                }
            }
            SyncWorker.schedule(this, generation)
            notice = getString(R.string.kor_connected_sync)
        } catch (e: Exception) {
            if (e is kotlinx.coroutines.CancellationException) throw e
            notice = getString(R.string.kor_connection_failed)
        } finally {
            AccountLock.mutex.unlock()
        }
    }

    private suspend fun logout() {
        val base = vault.get("base")
        val token = vault.get("token")
        val deviceId = vault.get("device_id")
        if (base != null && token != null && deviceId != null) {
            runCatching { Api(base, token).delete("/v1/devices/${java.net.URLEncoder.encode(deviceId, "UTF-8")}") }
        }
        WorkManager.getInstance(this).cancelUniqueWork("kor-sync")
        WorkManager.getInstance(this).cancelUniqueWork("kor-periodic-sync")
        AccountLock.mutex.lock()
        try {
            val id = account
            withContext(Dispatchers.IO) {
                database?.close()
                database = null
                if (id != null) deleteDatabase("kor-$id.db")
                vault.clear()
            }
            account = null
            notice = getString(R.string.kor_local_data_deleted)
        } finally {
            AccountLock.mutex.unlock()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        database?.close()
    }
}

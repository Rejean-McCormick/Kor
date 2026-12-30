package org.koali.kor

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import android.net.NetworkRequest
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.distinctUntilChanged

enum class ConnectivityMode { ONLINE, DEGRADED, OFFLINE }

data class ConnectivityState(
    val mode: ConnectivityMode,
    val metered: Boolean,
    val transports: Set<String>,
)

private fun ConnectivityManager.snapshot(): ConnectivityState {
    val network = activeNetwork ?: return ConnectivityState(ConnectivityMode.OFFLINE, isActiveNetworkMetered, emptySet())
    val caps = getNetworkCapabilities(network) ?: return ConnectivityState(ConnectivityMode.OFFLINE, isActiveNetworkMetered, emptySet())
    val transports = buildSet {
        if (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) add("wifi")
        if (caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) add("cellular")
        if (caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) add("ethernet")
        if (caps.hasTransport(NetworkCapabilities.TRANSPORT_VPN)) add("vpn")
        if (caps.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH)) add("bluetooth")
    }
    val hasInternet = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    val validated = caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    val mode = when {
        validated -> ConnectivityMode.ONLINE
        hasInternet -> ConnectivityMode.DEGRADED
        else -> ConnectivityMode.OFFLINE
    }
    return ConnectivityState(mode, isActiveNetworkMetered, transports)
}

fun observeConnectivity(context: Context): Flow<ConnectivityState> = callbackFlow {
    val manager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    fun emitSnapshot() { trySend(manager.snapshot()) }
    val callback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) = emitSnapshot()
        override fun onLost(network: Network) = emitSnapshot()
        override fun onCapabilitiesChanged(network: Network, networkCapabilities: NetworkCapabilities) = emitSnapshot()
    }
    emitSnapshot()
    runCatching {
        manager.registerNetworkCallback(
            NetworkRequest.Builder().addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET).build(),
            callback,
        )
    }.onFailure {
        close(it)
        return@callbackFlow
    }
    awaitClose { runCatching { manager.unregisterNetworkCallback(callback) } }
}.distinctUntilChanged()

package org.koali.kor

import android.content.Context
import androidx.room.*
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "projections")
data class CachedProjection(@PrimaryKey val id: String, val encrypted: ByteArray)

@Entity(tableName = "mobile_surfaces")
data class CachedMobileSurface(@PrimaryKey val id: String, val encrypted: ByteArray)

/** Local-only UX state. The payload is encrypted because navigation history can itself be sensitive. */
@Entity(tableName = "ux_state")
data class CachedUxState(@PrimaryKey val key: String, val encrypted: ByteArray)

@Entity(tableName = "pending_owner_actions")
data class PendingOwnerAction(
    @PrimaryKey val id: String,
    val encryptedRequest: ByteArray,
    val transport: String = "queued",
    val admission: String = "unknown",
    val outcome: String = "unknown",
    val remoteInteractionId: String? = null,
    val attempts: Int = 0,
)

@Entity(tableName = "adaptive_drafts")
data class CachedAdaptiveDraft(@PrimaryKey val key: String, val encrypted: ByteArray)

@Entity(tableName = "adaptive_artifacts")
data class AdaptiveArtifact(
    @PrimaryKey val id: String,
    val encryptedMetadata: ByteArray,
    val state: String = "queued",
    val digest: String,
    val mediaType: String,
    val remoteRef: String? = null,
    val attempts: Int = 0,
)

@Entity(tableName = "pending")
data class PendingInteraction(
    @PrimaryKey val id: String,
    val encryptedEnvelope: ByteArray,
    val transport: String = "queued",
    val admission: String = "unknown",
    val outcome: String = "unknown",
    val attempts: Int = 0,
)

@Entity(tableName = "metadata")
data class Metadata(@PrimaryKey val name: String, val value: String)

@Dao
interface KorDao {
    @Query("SELECT * FROM projections ORDER BY id")
    fun observeProjections(): Flow<List<CachedProjection>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun putProjection(value: CachedProjection)

    @Query("DELETE FROM projections WHERE id=:id")
    suspend fun deleteProjection(id: String)

    @Query("SELECT * FROM mobile_surfaces ORDER BY id")
    fun observeMobileSurfaces(): Flow<List<CachedMobileSurface>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun putMobileSurface(value: CachedMobileSurface)

    @Query("DELETE FROM mobile_surfaces WHERE id=:id")
    suspend fun deleteMobileSurface(id: String)

    @Query("SELECT * FROM ux_state ORDER BY `key`")
    fun observeUxState(): Flow<List<CachedUxState>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun putUxState(value: CachedUxState)

    @Query("DELETE FROM ux_state WHERE `key`=:key")
    suspend fun deleteUxState(key: String)

    @Query("SELECT * FROM pending_owner_actions ORDER BY id")
    fun observePendingOwnerActions(): Flow<List<PendingOwnerAction>>

    @Query("SELECT * FROM pending_owner_actions WHERE transport IN ('queued','retry_wait') LIMIT 100")
    suspend fun dueOwnerActions(): List<PendingOwnerAction>

    @Query("SELECT * FROM pending_owner_actions WHERE transport='transported' AND outcome='unknown' AND remoteInteractionId IS NOT NULL LIMIT 100")
    suspend fun awaitingOwnerActions(): List<PendingOwnerAction>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun enqueueOwnerAction(value: PendingOwnerAction)

    @Update
    suspend fun updateOwnerAction(value: PendingOwnerAction)

    @Query("SELECT * FROM adaptive_drafts ORDER BY `key`")
    fun observeAdaptiveDrafts(): Flow<List<CachedAdaptiveDraft>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun putAdaptiveDraft(value: CachedAdaptiveDraft)

    @Query("DELETE FROM adaptive_drafts WHERE `key`=:key")
    suspend fun deleteAdaptiveDraft(key: String)

    @Query("SELECT * FROM adaptive_artifacts ORDER BY id")
    fun observeAdaptiveArtifacts(): Flow<List<AdaptiveArtifact>>

    @Query("SELECT * FROM adaptive_artifacts WHERE state IN ('queued','retry_wait') LIMIT 50")
    suspend fun dueAdaptiveArtifacts(): List<AdaptiveArtifact>

    @Query("SELECT * FROM adaptive_artifacts WHERE state='delete_pending' LIMIT 50")
    suspend fun pendingAdaptiveArtifactDeletes(): List<AdaptiveArtifact>

    @Query("SELECT * FROM adaptive_artifacts WHERE id=:id LIMIT 1")
    suspend fun adaptiveArtifact(id: String): AdaptiveArtifact?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun putAdaptiveArtifact(value: AdaptiveArtifact)

    @Update
    suspend fun updateAdaptiveArtifact(value: AdaptiveArtifact)

    @Query("DELETE FROM adaptive_artifacts WHERE id=:id")
    suspend fun deleteAdaptiveArtifact(id: String)

    @Query("SELECT * FROM pending ORDER BY id")
    fun observePending(): Flow<List<PendingInteraction>>

    @Query("SELECT * FROM pending WHERE transport IN ('queued','retry_wait') LIMIT 100")
    suspend fun due(): List<PendingInteraction>

    @Query("SELECT * FROM pending WHERE transport='transported' AND outcome='unknown' LIMIT 100")
    suspend fun awaiting(): List<PendingInteraction>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun enqueue(value: PendingInteraction)

    @Update
    suspend fun update(value: PendingInteraction)

    @Query("SELECT value FROM metadata WHERE name=:name")
    suspend fun metadata(name: String): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun metadata(value: Metadata)
}

@Database(
    entities = [CachedProjection::class, CachedMobileSurface::class, CachedUxState::class, CachedAdaptiveDraft::class, AdaptiveArtifact::class, PendingOwnerAction::class, PendingInteraction::class, Metadata::class],
    version = 5,
    exportSchema = false,
)
abstract class KorDatabase : RoomDatabase() {
    abstract fun dao(): KorDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `mobile_surfaces` (`id` TEXT NOT NULL, `encrypted` BLOB NOT NULL, PRIMARY KEY(`id`))")
            }
        }
        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `ux_state` (`key` TEXT NOT NULL, `encrypted` BLOB NOT NULL, PRIMARY KEY(`key`))")
            }
        }

        private val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `pending_owner_actions` (`id` TEXT NOT NULL, `encryptedRequest` BLOB NOT NULL, `transport` TEXT NOT NULL, `admission` TEXT NOT NULL, `outcome` TEXT NOT NULL, `remoteInteractionId` TEXT, `attempts` INTEGER NOT NULL, PRIMARY KEY(`id`))")
            }
        }

        private val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("CREATE TABLE IF NOT EXISTS `adaptive_drafts` (`key` TEXT NOT NULL, `encrypted` BLOB NOT NULL, PRIMARY KEY(`key`))")
                db.execSQL("CREATE TABLE IF NOT EXISTS `adaptive_artifacts` (`id` TEXT NOT NULL, `encryptedMetadata` BLOB NOT NULL, `state` TEXT NOT NULL, `digest` TEXT NOT NULL, `mediaType` TEXT NOT NULL, `remoteRef` TEXT, `attempts` INTEGER NOT NULL, PRIMARY KEY(`id`))")
            }
        }

        fun open(context: Context, account: String): KorDatabase =
            Room.databaseBuilder(context, KorDatabase::class.java, "kor-$account.db")
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                .enableMultiInstanceInvalidation()
                .build()
    }
}

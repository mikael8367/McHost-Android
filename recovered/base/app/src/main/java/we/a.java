package we;

import androidx.room.r0;
import androidx.room.s0;
import cf.sj;
import cf.th;
import com.mcdroid.data.db.AppDatabase_Impl;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.MediationMetaData;
import ea.z;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends s0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppDatabase_Impl f34970d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppDatabase_Impl appDatabase_Impl) {
        super("1e452971d2f683d750aad1d5cd68a466", 21, "80307c18db0a0d51598fc69aba887a64");
        this.f34970d = appDatabase_Impl;
    }

    @Override // androidx.room.s0
    public final void a(g5.a aVar) {
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `diagnostic_incidents` (`id` TEXT NOT NULL, `owner` TEXT NOT NULL, `server` TEXT NOT NULL, `created` INTEGER NOT NULL, `fingerprint` TEXT NOT NULL, `category` TEXT NOT NULL, `payload` TEXT NOT NULL, `excerpt` TEXT NOT NULL, `state` TEXT NOT NULL, `attempts` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `servers` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `slotOrder` INTEGER NOT NULL DEFAULT 0, `displayOrder` INTEGER NOT NULL DEFAULT 0, `type` TEXT NOT NULL, `port` INTEGER NOT NULL, `memoryMb` INTEGER NOT NULL, `viewDistance` INTEGER NOT NULL, `simulationDistance` INTEGER NOT NULL, `maxPlayers` INTEGER NOT NULL, `gamemode` TEXT NOT NULL, `difficulty` TEXT NOT NULL, `motd` TEXT NOT NULL, `onlineMode` INTEGER NOT NULL, `whitelistEnabled` INTEGER NOT NULL, `whitelistJson` TEXT NOT NULL, `hardcore` INTEGER NOT NULL, `autoBackupIntervalHours` INTEGER NOT NULL, `lastBackupTime` INTEGER NOT NULL, `jarFileName` TEXT, `mcVersion` TEXT, `useTunnel` INTEGER NOT NULL, `tunnelSubdomain` TEXT, `tunnelPublicAddress` TEXT, `allowExternalServerDownloadOnLaunch` INTEGER NOT NULL, `paperInstallState` TEXT, `paperBuild` INTEGER, `paperSha256` TEXT, `paperJavaVersion` INTEGER, `paperInstallError` TEXT, `packSource` TEXT, `packInstallPhase` TEXT, `packInstallError` TEXT, `packProvenance` TEXT, `packLaunchProfile` TEXT, `worldPreset` TEXT NOT NULL DEFAULT 'NORMAL', `worldPresetManifest` TEXT, `paperFork` TEXT, PRIMARY KEY(`id`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `managed_plugins` (`serverId` TEXT NOT NULL, `projectId` TEXT NOT NULL, `versionId` TEXT NOT NULL, `name` TEXT NOT NULL, `fileName` TEXT NOT NULL, `sha512` TEXT NOT NULL, `metadata` TEXT NOT NULL, `source` TEXT NOT NULL DEFAULT 'MODRINTH', `projectSlug` TEXT NOT NULL DEFAULT '', `versionNumber` TEXT NOT NULL DEFAULT '', `installedFilePath` TEXT NOT NULL DEFAULT '', `minecraftVersion` TEXT NOT NULL DEFAULT '', `platform` TEXT NOT NULL DEFAULT '', `installedAt` INTEGER NOT NULL DEFAULT 0, PRIMARY KEY(`serverId`, `projectId`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `plugin_state` (`serverId` TEXT NOT NULL, `revision` INTEGER NOT NULL, `appliedRevision` INTEGER NOT NULL, PRIMARY KEY(`serverId`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `plugin_transactions` (`serverId` TEXT NOT NULL, `payload` TEXT NOT NULL, `committed` INTEGER NOT NULL, PRIMARY KEY(`serverId`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `map_sources` (`id` TEXT NOT NULL, `name` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `dimension` TEXT NOT NULL, `bridgeVersion` TEXT NOT NULL, `bridgeState` TEXT NOT NULL, `centerX` REAL NOT NULL, `centerZ` REAL NOT NULL, PRIMARY KEY(`id`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `map_tiles` (`source` TEXT NOT NULL, `dimension` TEXT NOT NULL, `x` INTEGER NOT NULL, `z` INTEGER NOT NULL, `revision` TEXT NOT NULL, `updated` INTEGER NOT NULL, PRIMARY KEY(`source`, `dimension`, `x`, `z`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `map_markers` (`id` TEXT NOT NULL, `source` TEXT NOT NULL, `dimension` TEXT NOT NULL, `name` TEXT NOT NULL, `icon` TEXT NOT NULL, `x` REAL NOT NULL, `z` REAL NOT NULL, PRIMARY KEY(`id`))");
        sj.f(aVar, "CREATE INDEX IF NOT EXISTS `index_map_markers_source_dimension` ON `map_markers` (`source`, `dimension`)");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `remote_bindings` (`localId` TEXT NOT NULL, `remoteId` TEXT NOT NULL, `owner` TEXT NOT NULL, `enabled` INTEGER NOT NULL, `generation` INTEGER NOT NULL, `deleted` INTEGER NOT NULL, PRIMARY KEY(`localId`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS `remote_executions` (`id` TEXT NOT NULL, `serverId` TEXT NOT NULL, `actor` TEXT NOT NULL, `action` TEXT NOT NULL, `created` INTEGER NOT NULL, `status` TEXT NOT NULL, `result` TEXT NOT NULL, `console` TEXT, PRIMARY KEY(`id`))");
        sj.f(aVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sj.f(aVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1e452971d2f683d750aad1d5cd68a466')");
    }

    @Override // androidx.room.s0
    public final void b(g5.a aVar) {
        sj.f(aVar, "DROP TABLE IF EXISTS `diagnostic_incidents`");
        sj.f(aVar, "DROP TABLE IF EXISTS `servers`");
        sj.f(aVar, "DROP TABLE IF EXISTS `managed_plugins`");
        sj.f(aVar, "DROP TABLE IF EXISTS `plugin_state`");
        sj.f(aVar, "DROP TABLE IF EXISTS `plugin_transactions`");
        sj.f(aVar, "DROP TABLE IF EXISTS `map_sources`");
        sj.f(aVar, "DROP TABLE IF EXISTS `map_tiles`");
        sj.f(aVar, "DROP TABLE IF EXISTS `map_markers`");
        sj.f(aVar, "DROP TABLE IF EXISTS `remote_bindings`");
        sj.f(aVar, "DROP TABLE IF EXISTS `remote_executions`");
    }

    @Override // androidx.room.s0
    public final void d(g5.a aVar) {
        this.f34970d.internalInitInvalidationTracker(aVar);
    }

    @Override // androidx.room.s0
    public final void f(g5.a aVar) {
        th.t(aVar);
    }

    @Override // androidx.room.s0
    public final r0 g(g5.a aVar) {
        HashMap map = new HashMap(10);
        map.put("id", new e5.i(1, 1, "id", "TEXT", null, true));
        map.put("owner", new e5.i(0, 1, "owner", "TEXT", null, true));
        map.put("server", new e5.i(0, 1, "server", "TEXT", null, true));
        map.put("created", new e5.i(0, 1, "created", "INTEGER", null, true));
        map.put("fingerprint", new e5.i(0, 1, "fingerprint", "TEXT", null, true));
        map.put("category", new e5.i(0, 1, "category", "TEXT", null, true));
        map.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, new e5.i(0, 1, HandleInvocationsFromAdViewer.KEY_PAYLOAD, "TEXT", null, true));
        map.put("excerpt", new e5.i(0, 1, "excerpt", "TEXT", null, true));
        map.put("state", new e5.i(0, 1, "state", "TEXT", null, true));
        map.put("attempts", new e5.i(0, 1, "attempts", "INTEGER", null, true));
        e5.l lVar = new e5.l("diagnostic_incidents", map, new HashSet(0), new HashSet(0));
        e5.l lVarO = z.o(aVar, "diagnostic_incidents");
        if (!lVar.equals(lVarO)) {
            return new r0(false, "diagnostic_incidents(com.mcdroid.diagnostics.DiagnosticIncident).\n Expected:\n" + lVar + "\n Found:\n" + lVarO);
        }
        HashMap map2 = new HashMap(38);
        map2.put("id", new e5.i(1, 1, "id", "TEXT", null, true));
        map2.put(MediationMetaData.KEY_NAME, new e5.i(0, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        map2.put("slotOrder", new e5.i(0, 1, "slotOrder", "INTEGER", "0", true));
        map2.put("displayOrder", new e5.i(0, 1, "displayOrder", "INTEGER", "0", true));
        map2.put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, new e5.i(0, 1, HandleInvocationsFromAdViewer.KEY_AD_TYPE, "TEXT", null, true));
        map2.put("port", new e5.i(0, 1, "port", "INTEGER", null, true));
        map2.put("memoryMb", new e5.i(0, 1, "memoryMb", "INTEGER", null, true));
        map2.put("viewDistance", new e5.i(0, 1, "viewDistance", "INTEGER", null, true));
        map2.put("simulationDistance", new e5.i(0, 1, "simulationDistance", "INTEGER", null, true));
        map2.put("maxPlayers", new e5.i(0, 1, "maxPlayers", "INTEGER", null, true));
        map2.put("gamemode", new e5.i(0, 1, "gamemode", "TEXT", null, true));
        map2.put("difficulty", new e5.i(0, 1, "difficulty", "TEXT", null, true));
        map2.put("motd", new e5.i(0, 1, "motd", "TEXT", null, true));
        map2.put("onlineMode", new e5.i(0, 1, "onlineMode", "INTEGER", null, true));
        map2.put("whitelistEnabled", new e5.i(0, 1, "whitelistEnabled", "INTEGER", null, true));
        map2.put("whitelistJson", new e5.i(0, 1, "whitelistJson", "TEXT", null, true));
        map2.put("hardcore", new e5.i(0, 1, "hardcore", "INTEGER", null, true));
        map2.put("autoBackupIntervalHours", new e5.i(0, 1, "autoBackupIntervalHours", "INTEGER", null, true));
        map2.put("lastBackupTime", new e5.i(0, 1, "lastBackupTime", "INTEGER", null, true));
        map2.put("jarFileName", new e5.i(0, 1, "jarFileName", "TEXT", null, false));
        map2.put("mcVersion", new e5.i(0, 1, "mcVersion", "TEXT", null, false));
        map2.put("useTunnel", new e5.i(0, 1, "useTunnel", "INTEGER", null, true));
        map2.put("tunnelSubdomain", new e5.i(0, 1, "tunnelSubdomain", "TEXT", null, false));
        map2.put("tunnelPublicAddress", new e5.i(0, 1, "tunnelPublicAddress", "TEXT", null, false));
        map2.put("allowExternalServerDownloadOnLaunch", new e5.i(0, 1, "allowExternalServerDownloadOnLaunch", "INTEGER", null, true));
        map2.put("paperInstallState", new e5.i(0, 1, "paperInstallState", "TEXT", null, false));
        map2.put("paperBuild", new e5.i(0, 1, "paperBuild", "INTEGER", null, false));
        map2.put("paperSha256", new e5.i(0, 1, "paperSha256", "TEXT", null, false));
        map2.put("paperJavaVersion", new e5.i(0, 1, "paperJavaVersion", "INTEGER", null, false));
        map2.put("paperInstallError", new e5.i(0, 1, "paperInstallError", "TEXT", null, false));
        map2.put("packSource", new e5.i(0, 1, "packSource", "TEXT", null, false));
        map2.put("packInstallPhase", new e5.i(0, 1, "packInstallPhase", "TEXT", null, false));
        map2.put("packInstallError", new e5.i(0, 1, "packInstallError", "TEXT", null, false));
        map2.put("packProvenance", new e5.i(0, 1, "packProvenance", "TEXT", null, false));
        map2.put("packLaunchProfile", new e5.i(0, 1, "packLaunchProfile", "TEXT", null, false));
        map2.put("worldPreset", new e5.i(0, 1, "worldPreset", "TEXT", "'NORMAL'", true));
        map2.put("worldPresetManifest", new e5.i(0, 1, "worldPresetManifest", "TEXT", null, false));
        map2.put("paperFork", new e5.i(0, 1, "paperFork", "TEXT", null, false));
        e5.l lVar2 = new e5.l("servers", map2, new HashSet(0), new HashSet(0));
        e5.l lVarO2 = z.o(aVar, "servers");
        if (!lVar2.equals(lVarO2)) {
            return new r0(false, "servers(com.mcdroid.data.model.ServerConfig).\n Expected:\n" + lVar2 + "\n Found:\n" + lVarO2);
        }
        HashMap map3 = new HashMap(14);
        map3.put("serverId", new e5.i(1, 1, "serverId", "TEXT", null, true));
        map3.put("projectId", new e5.i(2, 1, "projectId", "TEXT", null, true));
        map3.put("versionId", new e5.i(0, 1, "versionId", "TEXT", null, true));
        map3.put(MediationMetaData.KEY_NAME, new e5.i(0, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        map3.put("fileName", new e5.i(0, 1, "fileName", "TEXT", null, true));
        map3.put("sha512", new e5.i(0, 1, "sha512", "TEXT", null, true));
        map3.put("metadata", new e5.i(0, 1, "metadata", "TEXT", null, true));
        map3.put("source", new e5.i(0, 1, "source", "TEXT", "'MODRINTH'", true));
        map3.put("projectSlug", new e5.i(0, 1, "projectSlug", "TEXT", "''", true));
        map3.put("versionNumber", new e5.i(0, 1, "versionNumber", "TEXT", "''", true));
        map3.put("installedFilePath", new e5.i(0, 1, "installedFilePath", "TEXT", "''", true));
        map3.put("minecraftVersion", new e5.i(0, 1, "minecraftVersion", "TEXT", "''", true));
        map3.put("platform", new e5.i(0, 1, "platform", "TEXT", "''", true));
        map3.put("installedAt", new e5.i(0, 1, "installedAt", "INTEGER", "0", true));
        e5.l lVar3 = new e5.l("managed_plugins", map3, new HashSet(0), new HashSet(0));
        e5.l lVarO3 = z.o(aVar, "managed_plugins");
        if (!lVar3.equals(lVarO3)) {
            return new r0(false, "managed_plugins(com.mcdroid.data.db.ManagedPlugin).\n Expected:\n" + lVar3 + "\n Found:\n" + lVarO3);
        }
        HashMap map4 = new HashMap(3);
        map4.put("serverId", new e5.i(1, 1, "serverId", "TEXT", null, true));
        map4.put("revision", new e5.i(0, 1, "revision", "INTEGER", null, true));
        map4.put("appliedRevision", new e5.i(0, 1, "appliedRevision", "INTEGER", null, true));
        e5.l lVar4 = new e5.l("plugin_state", map4, new HashSet(0), new HashSet(0));
        e5.l lVarO4 = z.o(aVar, "plugin_state");
        if (!lVar4.equals(lVarO4)) {
            return new r0(false, "plugin_state(com.mcdroid.data.db.PluginState).\n Expected:\n" + lVar4 + "\n Found:\n" + lVarO4);
        }
        HashMap map5 = new HashMap(3);
        map5.put("serverId", new e5.i(1, 1, "serverId", "TEXT", null, true));
        map5.put(HandleInvocationsFromAdViewer.KEY_PAYLOAD, new e5.i(0, 1, HandleInvocationsFromAdViewer.KEY_PAYLOAD, "TEXT", null, true));
        map5.put("committed", new e5.i(0, 1, "committed", "INTEGER", null, true));
        e5.l lVar5 = new e5.l("plugin_transactions", map5, new HashSet(0), new HashSet(0));
        e5.l lVarO5 = z.o(aVar, "plugin_transactions");
        if (!lVar5.equals(lVarO5)) {
            return new r0(false, "plugin_transactions(com.mcdroid.data.db.PluginTransaction).\n Expected:\n" + lVar5 + "\n Found:\n" + lVarO5);
        }
        HashMap map6 = new HashMap(8);
        map6.put("id", new e5.i(1, 1, "id", "TEXT", null, true));
        map6.put(MediationMetaData.KEY_NAME, new e5.i(0, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        map6.put("enabled", new e5.i(0, 1, "enabled", "INTEGER", null, true));
        map6.put("dimension", new e5.i(0, 1, "dimension", "TEXT", null, true));
        map6.put("bridgeVersion", new e5.i(0, 1, "bridgeVersion", "TEXT", null, true));
        map6.put("bridgeState", new e5.i(0, 1, "bridgeState", "TEXT", null, true));
        map6.put("centerX", new e5.i(0, 1, "centerX", "REAL", null, true));
        map6.put("centerZ", new e5.i(0, 1, "centerZ", "REAL", null, true));
        e5.l lVar6 = new e5.l("map_sources", map6, new HashSet(0), new HashSet(0));
        e5.l lVarO6 = z.o(aVar, "map_sources");
        if (!lVar6.equals(lVarO6)) {
            return new r0(false, "map_sources(com.mcdroid.livemap.MapSource).\n Expected:\n" + lVar6 + "\n Found:\n" + lVarO6);
        }
        HashMap map7 = new HashMap(6);
        map7.put("source", new e5.i(1, 1, "source", "TEXT", null, true));
        map7.put("dimension", new e5.i(2, 1, "dimension", "TEXT", null, true));
        map7.put("x", new e5.i(3, 1, "x", "INTEGER", null, true));
        map7.put("z", new e5.i(4, 1, "z", "INTEGER", null, true));
        map7.put("revision", new e5.i(0, 1, "revision", "TEXT", null, true));
        map7.put("updated", new e5.i(0, 1, "updated", "INTEGER", null, true));
        e5.l lVar7 = new e5.l("map_tiles", map7, new HashSet(0), new HashSet(0));
        e5.l lVarO7 = z.o(aVar, "map_tiles");
        if (!lVar7.equals(lVarO7)) {
            return new r0(false, "map_tiles(com.mcdroid.livemap.MapTile).\n Expected:\n" + lVar7 + "\n Found:\n" + lVarO7);
        }
        HashMap map8 = new HashMap(7);
        map8.put("id", new e5.i(1, 1, "id", "TEXT", null, true));
        map8.put("source", new e5.i(0, 1, "source", "TEXT", null, true));
        map8.put("dimension", new e5.i(0, 1, "dimension", "TEXT", null, true));
        map8.put(MediationMetaData.KEY_NAME, new e5.i(0, 1, MediationMetaData.KEY_NAME, "TEXT", null, true));
        map8.put("icon", new e5.i(0, 1, "icon", "TEXT", null, true));
        map8.put("x", new e5.i(0, 1, "x", "REAL", null, true));
        map8.put("z", new e5.i(0, 1, "z", "REAL", null, true));
        HashSet hashSet = new HashSet(0);
        HashSet hashSet2 = new HashSet(1);
        hashSet2.add(new e5.k("index_map_markers_source_dimension", false, Arrays.asList("source", "dimension"), Arrays.asList("ASC", "ASC")));
        e5.l lVar8 = new e5.l("map_markers", map8, hashSet, hashSet2);
        e5.l lVarO8 = z.o(aVar, "map_markers");
        if (!lVar8.equals(lVarO8)) {
            return new r0(false, "map_markers(com.mcdroid.livemap.MapMarker).\n Expected:\n" + lVar8 + "\n Found:\n" + lVarO8);
        }
        HashMap map9 = new HashMap(6);
        map9.put("localId", new e5.i(1, 1, "localId", "TEXT", null, true));
        map9.put("remoteId", new e5.i(0, 1, "remoteId", "TEXT", null, true));
        map9.put("owner", new e5.i(0, 1, "owner", "TEXT", null, true));
        map9.put("enabled", new e5.i(0, 1, "enabled", "INTEGER", null, true));
        map9.put("generation", new e5.i(0, 1, "generation", "INTEGER", null, true));
        map9.put("deleted", new e5.i(0, 1, "deleted", "INTEGER", null, true));
        e5.l lVar9 = new e5.l("remote_bindings", map9, new HashSet(0), new HashSet(0));
        e5.l lVarO9 = z.o(aVar, "remote_bindings");
        if (!lVar9.equals(lVarO9)) {
            return new r0(false, "remote_bindings(com.mcdroid.remote.RemoteBinding).\n Expected:\n" + lVar9 + "\n Found:\n" + lVarO9);
        }
        HashMap map10 = new HashMap(8);
        map10.put("id", new e5.i(1, 1, "id", "TEXT", null, true));
        map10.put("serverId", new e5.i(0, 1, "serverId", "TEXT", null, true));
        map10.put("actor", new e5.i(0, 1, "actor", "TEXT", null, true));
        map10.put(HandleInvocationsFromAdViewer.KEY_ACTION, new e5.i(0, 1, HandleInvocationsFromAdViewer.KEY_ACTION, "TEXT", null, true));
        map10.put("created", new e5.i(0, 1, "created", "INTEGER", null, true));
        map10.put("status", new e5.i(0, 1, "status", "TEXT", null, true));
        map10.put("result", new e5.i(0, 1, "result", "TEXT", null, true));
        map10.put("console", new e5.i(0, 1, "console", "TEXT", null, false));
        e5.l lVar10 = new e5.l("remote_executions", map10, new HashSet(0), new HashSet(0));
        e5.l lVarO10 = z.o(aVar, "remote_executions");
        if (lVar10.equals(lVarO10)) {
            return new r0(true, (String) null);
        }
        return new r0(false, "remote_executions(com.mcdroid.remote.RemoteExecution).\n Expected:\n" + lVar10 + "\n Found:\n" + lVarO10);
    }

    @Override // androidx.room.s0
    public final void c(g5.a aVar) {
    }

    @Override // androidx.room.s0
    public final void e(g5.a aVar) {
    }
}

package ye;

import cf.th;
import java.util.Iterator;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36594c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i10, int i11) {
        super(i4, i10);
        this.f36594c = i11;
    }

    @Override // c5.a
    public final void a(h5.a db2) {
        switch (this.f36594c) {
            case 0:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS managed_plugins (serverId TEXT NOT NULL, projectId TEXT NOT NULL, versionId TEXT NOT NULL, name TEXT NOT NULL, fileName TEXT NOT NULL, sha512 TEXT NOT NULL, metadata TEXT NOT NULL, PRIMARY KEY(serverId, projectId))");
                break;
            case 1:
                m.f(db2, "db");
                db2.n("ALTER TABLE managed_plugins ADD COLUMN source TEXT NOT NULL DEFAULT 'MODRINTH'");
                Iterator it = th.F("projectSlug", "versionNumber", "installedFilePath", "minecraftVersion", "platform").iterator();
                while (it.hasNext()) {
                    db2.n("ALTER TABLE managed_plugins ADD COLUMN " + ((String) it.next()) + " TEXT NOT NULL DEFAULT ''");
                }
                db2.n("ALTER TABLE managed_plugins ADD COLUMN installedAt INTEGER NOT NULL DEFAULT 0");
                db2.n("UPDATE managed_plugins SET versionNumber = name, installedFilePath = 'plugins/' || fileName, minecraftVersion = COALESCE((SELECT mcVersion FROM servers WHERE id = serverId), '')");
                db2.n("CREATE TABLE IF NOT EXISTS plugin_state (serverId TEXT NOT NULL PRIMARY KEY, revision INTEGER NOT NULL, appliedRevision INTEGER NOT NULL)");
                db2.n("INSERT INTO plugin_state SELECT serverId, 1, 0 FROM managed_plugins GROUP BY serverId");
                db2.n("CREATE TABLE IF NOT EXISTS plugin_transactions (serverId TEXT NOT NULL PRIMARY KEY, payload TEXT NOT NULL, committed INTEGER NOT NULL)");
                break;
            case 2:
                m.f(db2, "db");
                Iterator it2 = th.F("packSource", "packInstallPhase", "packInstallError", "packProvenance", "packLaunchProfile").iterator();
                while (it2.hasNext()) {
                    db2.n("ALTER TABLE servers ADD COLUMN " + ((String) it2.next()) + " TEXT");
                }
                break;
            case 3:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS map_sources (id TEXT NOT NULL PRIMARY KEY, name TEXT NOT NULL, enabled INTEGER NOT NULL, dimension TEXT NOT NULL, bridgeVersion TEXT NOT NULL, bridgeState TEXT NOT NULL, centerX REAL NOT NULL, centerZ REAL NOT NULL)");
                db2.n("CREATE TABLE IF NOT EXISTS map_tiles (source TEXT NOT NULL, dimension TEXT NOT NULL, x INTEGER NOT NULL, z INTEGER NOT NULL, revision TEXT NOT NULL, updated INTEGER NOT NULL, PRIMARY KEY(source, dimension, x, z))");
                break;
            case 4:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS remote_bindings (localId TEXT NOT NULL PRIMARY KEY, remoteId TEXT NOT NULL, owner TEXT NOT NULL, enabled INTEGER NOT NULL, generation INTEGER NOT NULL, deleted INTEGER NOT NULL)");
                db2.n("CREATE TABLE IF NOT EXISTS remote_executions (id TEXT NOT NULL PRIMARY KEY, serverId TEXT NOT NULL, actor TEXT NOT NULL, action TEXT NOT NULL, created INTEGER NOT NULL, status TEXT NOT NULL, result TEXT NOT NULL, console TEXT)");
                break;
            case 5:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS map_markers (id TEXT NOT NULL PRIMARY KEY, source TEXT NOT NULL, dimension TEXT NOT NULL, name TEXT NOT NULL, icon TEXT NOT NULL, x REAL NOT NULL, z REAL NOT NULL)");
                db2.n("CREATE INDEX IF NOT EXISTS index_map_markers_source_dimension ON map_markers(source, dimension)");
                break;
            case 6:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN worldPreset TEXT NOT NULL DEFAULT 'NORMAL'");
                db2.n("ALTER TABLE servers ADD COLUMN worldPresetManifest TEXT");
                break;
            case 7:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS diagnostic_incidents (id TEXT NOT NULL PRIMARY KEY, owner TEXT NOT NULL, server TEXT NOT NULL, created INTEGER NOT NULL, fingerprint TEXT NOT NULL, category TEXT NOT NULL, payload TEXT NOT NULL, excerpt TEXT NOT NULL, state TEXT NOT NULL, attempts INTEGER NOT NULL)");
                break;
            case 8:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN slotOrder INTEGER NOT NULL DEFAULT 0");
                db2.n("UPDATE servers SET slotOrder = rowid");
                break;
            case 9:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN displayOrder INTEGER NOT NULL DEFAULT 0");
                db2.n("UPDATE servers SET displayOrder = slotOrder");
                break;
            case 10:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN paperFork TEXT");
                break;
            case 11:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN paperPluginPresets TEXT");
                break;
            case 12:
                m.f(db2, "db");
                db2.n("CREATE TABLE IF NOT EXISTS servers_new (\n    id TEXT NOT NULL,\n    name TEXT NOT NULL,\n    type TEXT NOT NULL,\n    port INTEGER NOT NULL,\n    memoryMb INTEGER NOT NULL,\n    viewDistance INTEGER NOT NULL,\n    simulationDistance INTEGER NOT NULL,\n    maxPlayers INTEGER NOT NULL,\n    gamemode TEXT NOT NULL,\n    difficulty TEXT NOT NULL,\n    motd TEXT NOT NULL,\n    onlineMode INTEGER NOT NULL,\n    hardcore INTEGER NOT NULL,\n    autoBackupIntervalHours INTEGER NOT NULL,\n    lastBackupTime INTEGER NOT NULL,\n    jarFileName TEXT,\n    mcVersion TEXT,\n    useTunnel INTEGER NOT NULL,\n    tunnelSubdomain TEXT,\n    tunnelPublicAddress TEXT,\n    PRIMARY KEY(id)\n)");
                db2.n("INSERT INTO servers_new (\n    id, name, type, port, memoryMb, viewDistance, simulationDistance,\n    maxPlayers, gamemode, difficulty, motd, onlineMode, hardcore,\n    autoBackupIntervalHours, lastBackupTime, jarFileName, mcVersion,\n    useTunnel, tunnelSubdomain, tunnelPublicAddress\n)\nSELECT\n    id,\n    name,\n    CASE WHEN type = 'CUSTOM_JAR' THEN 'CUSTOM_JAR' ELSE 'PAPER' END,\n    port,\n    memoryMb,\n    viewDistance,\n    simulationDistance,\n    maxPlayers,\n    gamemode,\n    difficulty,\n    motd,\n    onlineMode,\n    hardcore,\n    autoBackupIntervalHours,\n    lastBackupTime,\n    COALESCE(jarFileName, 'server.jar'),\n    mcVersion,\n    useTunnel,\n    tunnelSubdomain,\n    tunnelPublicAddress\nFROM servers");
                db2.n("DROP TABLE servers");
                db2.n("ALTER TABLE servers_new RENAME TO servers");
                break;
            case 13:
                m.f(db2, "db");
                db2.n("DELETE FROM servers\nWHERE id = 'builtin-cuberite'\n   OR (type = 'CUBERITE' AND name = 'Cuberite Quick Start')");
                db2.n("UPDATE servers\nSET type = 'CUSTOM_JAR',\n    name = 'Server needs JAR',\n    jarFileName = COALESCE(jarFileName, 'server.jar'),\n    mcVersion = NULL\nWHERE type = 'CUBERITE'");
                break;
            case 14:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN allowExternalServerDownloadOnLaunch INTEGER NOT NULL DEFAULT 0");
                break;
            case 15:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN whitelistEnabled INTEGER NOT NULL DEFAULT 0");
                db2.n("ALTER TABLE servers ADD COLUMN whitelistJson TEXT NOT NULL DEFAULT ''");
                break;
            default:
                m.f(db2, "db");
                db2.n("ALTER TABLE servers ADD COLUMN paperInstallState TEXT");
                db2.n("ALTER TABLE servers ADD COLUMN paperBuild INTEGER");
                db2.n("ALTER TABLE servers ADD COLUMN paperSha256 TEXT");
                db2.n("ALTER TABLE servers ADD COLUMN paperJavaVersion INTEGER");
                db2.n("ALTER TABLE servers ADD COLUMN paperInstallError TEXT");
                break;
        }
    }
}

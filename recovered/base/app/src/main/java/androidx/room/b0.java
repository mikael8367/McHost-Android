package androidx.room;

import android.content.Context;
import android.content.Intent;
import cf.ii;
import cf.n5;
import cf.sj;
import cf.t5;
import cf.th;
import com.google.android.gms.internal.ads.ru0;
import com.google.android.gms.internal.ads.zu;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1565a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f1567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f1568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f1569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b5.b f1570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h5.c f1571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public h5.a f1572h;

    public b0(a aVar, af.i iVar, i0 i0Var) {
        f0 f0Var = aVar.f1543g;
        this.f1567c = aVar;
        this.f1568d = new y("", -1, "");
        List list = aVar.f1541e;
        wf.t tVar = wf.t.f35060a;
        this.f1569e = list == null ? tVar : list;
        ArrayList arrayListB0 = wf.m.B0(list == null ? tVar : list, new a0(new af.i(this, 2)));
        Context context = aVar.f1537a;
        String str = aVar.f1538b;
        h5.b bVar = aVar.f1539c;
        g0 migrationContainer = aVar.f1540d;
        boolean z2 = aVar.f1542f;
        Executor queryExecutor = aVar.f1544h;
        Executor transactionExecutor = aVar.f1545i;
        Intent intent = aVar.j;
        boolean z8 = aVar.f1546k;
        boolean z10 = aVar.f1547l;
        Set set = aVar.f1548m;
        String str2 = aVar.f1549n;
        File file = aVar.f1550o;
        Callable callable = aVar.f1551p;
        List typeConverters = aVar.f1552q;
        List autoMigrationSpecs = aVar.f1553r;
        boolean z11 = aVar.f1554s;
        g5.b bVar2 = aVar.f1555t;
        ag.h hVar = aVar.f1556u;
        kotlin.jvm.internal.m.f(context, "context");
        kotlin.jvm.internal.m.f(migrationContainer, "migrationContainer");
        kotlin.jvm.internal.m.f(queryExecutor, "queryExecutor");
        kotlin.jvm.internal.m.f(transactionExecutor, "transactionExecutor");
        kotlin.jvm.internal.m.f(typeConverters, "typeConverters");
        kotlin.jvm.internal.m.f(autoMigrationSpecs, "autoMigrationSpecs");
        a aVar2 = new a(context, str, bVar, migrationContainer, arrayListB0, z2, f0Var, queryExecutor, transactionExecutor, intent, z8, z10, set, str2, file, callable, typeConverters, autoMigrationSpecs, z11, bVar2, hVar);
        aVar2.f1557v = aVar.f1557v;
        h5.c cVar = (h5.c) iVar.invoke(aVar2);
        this.f1571g = cVar;
        xc.c cVar2 = new xc.c(cVar);
        String str3 = aVar.f1538b;
        this.f1570f = new b5.t(cVar2, str3 == null ? ":memory:" : str3, i0Var);
        boolean z12 = f0Var == f0.f1609c;
        if (cVar != null) {
            cVar.setWriteAheadLoggingEnabled(z12);
        }
    }

    public static final void a(b0 b0Var, g5.a aVar) throws Throwable {
        Object objI;
        s0 s0Var = b0Var.f1568d;
        b(aVar);
        a aVar2 = b0Var.f1567c;
        f0 f0Var = aVar2.f1543g;
        f0 f0Var2 = f0.f1609c;
        if (f0Var == f0Var2) {
            sj.f(aVar, "PRAGMA journal_mode = WAL");
        } else {
            sj.f(aVar, "PRAGMA journal_mode = TRUNCATE");
        }
        if (aVar2.f1543g == f0Var2) {
            sj.f(aVar, "PRAGMA synchronous = NORMAL");
        } else {
            sj.f(aVar, "PRAGMA synchronous = FULL");
        }
        g5.c cVarJ0 = aVar.j0("PRAGMA user_version");
        try {
            cVarJ0.c0();
            int i4 = (int) cVarJ0.getLong(0);
            t5.e(cVarJ0, null);
            int i10 = s0Var.f1736a;
            if (i4 != i10) {
                sj.f(aVar, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    if (i4 == 0) {
                        b0Var.c(aVar);
                    } else {
                        b0Var.d(aVar, i4, i10);
                    }
                    sj.f(aVar, "PRAGMA user_version = " + i10);
                    objI = vf.r.f34459a;
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (!(objI instanceof vf.h)) {
                    sj.f(aVar, "END TRANSACTION");
                }
                Throwable thB = vf.i.b(objI);
                if (thB != null) {
                    sj.f(aVar, "ROLLBACK TRANSACTION");
                    throw thB;
                }
            }
            b0Var.e(aVar);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                t5.e(cVarJ0, th3);
                throw th4;
            }
        }
    }

    public static void b(g5.a aVar) {
        g5.c cVarJ0 = aVar.j0("PRAGMA busy_timeout");
        try {
            cVarJ0.c0();
            long j = cVarJ0.getLong(0);
            t5.e(cVarJ0, null);
            if (j < 3000) {
                sj.f(aVar, "PRAGMA busy_timeout = 3000");
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final void c(g5.a connection) {
        kotlin.jvm.internal.m.f(connection, "connection");
        g5.c cVarJ0 = connection.j0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z2 = false;
            if (cVarJ0.c0() && cVarJ0.getLong(0) == 0) {
                z2 = true;
            }
            t5.e(cVarJ0, null);
            s0 s0Var = this.f1568d;
            s0Var.a(connection);
            if (!z2) {
                r0 r0VarG = s0Var.g(connection);
                if (!r0VarG.f1730a) {
                    throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + r0VarG.f1731b).toString());
                }
            }
            sj.f(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sj.f(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + s0Var.f1737b + "')");
            s0Var.c(connection);
            Iterator it = this.f1569e.iterator();
            while (it.hasNext()) {
                ((a0) it.next()).getClass();
                if (connection instanceof j5.a) {
                    h5.a db2 = ((j5.a) connection).f24822a;
                    kotlin.jvm.internal.m.f(db2, "db");
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                t5.e(cVarJ0, th2);
                throw th3;
            }
        }
    }

    public final void d(g5.a connection, int i4, int i10) {
        kotlin.jvm.internal.m.f(connection, "connection");
        a aVar = this.f1567c;
        List<c5.a> listK = ii.k(aVar.f1540d, i4, i10);
        s0 s0Var = this.f1568d;
        if (listK != null) {
            s0Var.f(connection);
            for (c5.a aVar2 : listK) {
                aVar2.getClass();
                if (!(connection instanceof j5.a)) {
                    throw new vf.f("Migration functionality with a provided SQLiteDriver requires overriding the migrate(SQLiteConnection) function.");
                }
                aVar2.a(((j5.a) connection).f24822a);
            }
            r0 r0VarG = s0Var.g(connection);
            if (!r0VarG.f1730a) {
                throw new IllegalStateException(("Migration didn't properly handle: " + r0VarG.f1731b).toString());
            }
            s0Var.e(connection);
            sj.f(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sj.f(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + s0Var.f1737b + "')");
            return;
        }
        if (ii.r(aVar, i4, i10)) {
            throw new IllegalStateException(("A migration from " + i4 + " to " + i10 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* functions.").toString());
        }
        if (aVar.f1554s) {
            g5.c cVarJ0 = connection.j0("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'");
            try {
                xf.b bVarR = th.r();
                while (cVarJ0.c0()) {
                    String strS = cVarJ0.S(0);
                    if (!sg.r.Y(strS, "sqlite_", false) && !strS.equals("android_metadata")) {
                        bVarR.add(new vf.g(strS, Boolean.valueOf(kotlin.jvm.internal.m.a(cVarJ0.S(1), "view"))));
                    }
                }
                xf.b bVarG = th.g(bVarR);
                t5.e(cVarJ0, null);
                ListIterator listIterator = bVarG.listIterator(0);
                while (true) {
                    s1.q qVar = (s1.q) listIterator;
                    if (!qVar.hasNext()) {
                        break;
                    }
                    vf.g gVar = (vf.g) qVar.next();
                    String str = (String) gVar.f34445a;
                    if (((Boolean) gVar.f34446b).booleanValue()) {
                        sj.f(connection, "DROP VIEW IF EXISTS `" + str + '`');
                    } else {
                        sj.f(connection, "DROP TABLE IF EXISTS `" + str + '`');
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    t5.e(cVarJ0, th2);
                    throw th3;
                }
            }
        } else {
            s0Var.b(connection);
        }
        Iterator it = this.f1569e.iterator();
        while (it.hasNext()) {
            ((a0) it.next()).getClass();
            if (connection instanceof j5.a) {
                h5.a db2 = ((j5.a) connection).f24822a;
                kotlin.jvm.internal.m.f(db2, "db");
            }
        }
        s0Var.a(connection);
    }

    public final void e(g5.a connection) {
        Object objI;
        kotlin.jvm.internal.m.f(connection, "connection");
        g5.c cVarJ0 = connection.j0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name = 'room_master_table'");
        try {
            boolean z2 = cVarJ0.c0() && cVarJ0.getLong(0) != 0;
            t5.e(cVarJ0, null);
            s0 s0Var = this.f1568d;
            if (z2) {
                g5.c cVarJ1 = connection.j0("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1");
                try {
                    String strS = cVarJ1.c0() ? cVarJ1.S(0) : null;
                    t5.e(cVarJ1, null);
                    if (!s0Var.f1737b.equals(strS) && !s0Var.f1738c.equals(strS)) {
                        throw new IllegalStateException(("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + s0Var.f1737b + ", found: " + strS).toString());
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        t5.e(cVarJ1, th2);
                        throw th3;
                    }
                }
            } else {
                sj.f(connection, "BEGIN EXCLUSIVE TRANSACTION");
                try {
                    r0 r0VarG = s0Var.g(connection);
                    if (!r0VarG.f1730a) {
                        throw new IllegalStateException(("Pre-packaged database has an invalid schema: " + r0VarG.f1731b).toString());
                    }
                    s0Var.e(connection);
                    sj.f(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                    sj.f(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + s0Var.f1737b + "')");
                    objI = vf.r.f34459a;
                    if (!(objI instanceof vf.h)) {
                        sj.f(connection, "END TRANSACTION");
                    }
                    Throwable thB = vf.i.b(objI);
                    if (thB != null) {
                        sj.f(connection, "ROLLBACK TRANSACTION");
                        throw thB;
                    }
                } catch (Throwable th4) {
                    objI = n5.i(th4);
                }
            }
            s0Var.d(connection);
            for (a0 a0Var : this.f1569e) {
                a0Var.getClass();
                if (connection instanceof j5.a) {
                    a0Var.a(((j5.a) connection).f24822a);
                }
            }
            this.f1565a = true;
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                t5.e(cVarJ0, th5);
                throw th6;
            }
        }
    }

    public b0(a aVar, s0 s0Var, i0 i0Var) {
        int i4;
        b5.b fVar;
        f0 f0Var = aVar.f1543g;
        h5.b bVar = aVar.f1539c;
        g5.b bVar2 = aVar.f1555t;
        String str = aVar.f1538b;
        this.f1567c = aVar;
        this.f1568d = s0Var;
        List list = aVar.f1541e;
        this.f1569e = list == null ? wf.t.f35060a : list;
        if (bVar2 != null) {
            this.f1571g = null;
            if (bVar2.i()) {
                fVar = new b5.t(new zu(this, bVar2), str == null ? ":memory:" : str, i0Var);
            } else if (str == null) {
                fVar = new b5.f(new zu(this, bVar2));
            } else {
                zu zuVar = new zu(this, bVar2);
                int iOrdinal = f0Var.ordinal();
                if (iOrdinal == 1) {
                    i4 = 1;
                } else {
                    if (iOrdinal != 2) {
                        throw new IllegalStateException(("Can't get max number of reader for journal mode '" + f0Var + '\'').toString());
                    }
                    i4 = 4;
                }
                int iOrdinal2 = f0Var.ordinal();
                if (iOrdinal2 != 1 && iOrdinal2 != 2) {
                    throw new IllegalStateException(("Can't get max number of writers for journal mode '" + f0Var + '\'').toString());
                }
                fVar = new b5.f(zuVar, str, i4);
            }
            this.f1570f = fVar;
        } else if (bVar != null) {
            Context context = aVar.f1537a;
            kotlin.jvm.internal.m.f(context, "context");
            h5.c cVarE = bVar.e(new ru0(context, str, new z(this, s0Var.f1736a), false, false));
            this.f1571g = cVarE;
            this.f1570f = new b5.t(new xc.c(cVarE), str == null ? ":memory:" : str, i0Var);
        } else {
            throw new IllegalArgumentException("SQLiteManager was constructed with both null driver and open helper factory!");
        }
        boolean z2 = f0Var == f0.f1609c;
        h5.c cVar = this.f1571g;
        if (cVar != null) {
            cVar.setWriteAheadLoggingEnabled(z2);
        }
    }
}

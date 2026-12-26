package androidx.room;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import cf.ii;
import cf.th;
import com.google.android.gms.internal.ads.sy0;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends sy0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f1748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f1749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n6.a f1750e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(a configuration, n6.a aVar) {
        super(23, 2);
        kotlin.jvm.internal.m.f(configuration, "configuration");
        this.f1749d = configuration.f1541e;
        this.f1748c = configuration;
        this.f1750e = aVar;
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void c(i5.c cVar) throws IOException {
        Cursor cursorK = cVar.K(new com.google.android.gms.internal.p000firebaseauthapi.f("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"));
        try {
            boolean z2 = false;
            if (cursorK.moveToFirst() && cursorK.getInt(0) == 0) {
                z2 = true;
            }
            cursorK.close();
            n6.a.n(cVar);
            if (!z2) {
                r0 r0VarS = n6.a.s(cVar);
                if (!r0VarS.f1730a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r0VarS.f1731b);
                }
            }
            cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
            List list = ((WorkDatabase_Impl) this.f1750e.f28395b).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).getClass();
                }
            }
            List list2 = this.f1749d;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((a0) it2.next()).getClass();
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                v6.a.e(cursorK, th2);
                throw th3;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void d(i5.c cVar, int i4, int i10) throws IOException {
        f(cVar, i4, i10);
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void e(i5.c cVar) throws IOException {
        Cursor cursorK = cVar.K(new com.google.android.gms.internal.p000firebaseauthapi.f("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"));
        try {
            boolean z2 = cursorK.moveToFirst() && cursorK.getInt(0) != 0;
            cursorK.close();
            if (z2) {
                Cursor cursorK2 = cVar.K(new com.google.android.gms.internal.p000firebaseauthapi.f("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
                try {
                    String string = cursorK2.moveToFirst() ? cursorK2.getString(0) : null;
                    cursorK2.close();
                    if (!"86254750241babac4b8d52996a675549".equals(string) && !"1cbd3130fa23b59692c061c594c16cc0".equals(string)) {
                        throw new IllegalStateException(l.c.h("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: 86254750241babac4b8d52996a675549, found: ", string));
                    }
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        v6.a.e(cursorK2, th2);
                        throw th3;
                    }
                }
            } else {
                r0 r0VarS = n6.a.s(cVar);
                if (!r0VarS.f1730a) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r0VarS.f1731b);
                }
                cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
            }
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.f1750e.f28395b;
            workDatabase_Impl.mDatabase = cVar;
            cVar.n("PRAGMA foreign_keys = ON");
            workDatabase_Impl.internalInitInvalidationTracker(cVar);
            List list = workDatabase_Impl.mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).a(cVar);
                }
            }
            List list2 = this.f1749d;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    ((a0) it2.next()).a(cVar);
                }
            }
            this.f1748c = null;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(cursorK, th4);
                throw th5;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void f(i5.c cVar, int i4, int i10) throws IOException {
        a aVar = this.f1748c;
        if (aVar != null) {
            g0 g0Var = aVar.f1540d;
            g0Var.getClass();
            List<c5.a> listK = ii.k(g0Var, i4, i10);
            if (listK != null) {
                th.t(new j5.a(cVar));
                for (c5.a aVar2 : listK) {
                    aVar2.getClass();
                    aVar2.a(cVar);
                }
                r0 r0VarS = n6.a.s(cVar);
                if (!r0VarS.f1730a) {
                    throw new IllegalStateException("Migration didn't properly handle: " + r0VarS.f1731b);
                }
                cVar.n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                cVar.n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '86254750241babac4b8d52996a675549')");
                return;
            }
        }
        a aVar3 = this.f1748c;
        if (aVar3 == null || ii.r(aVar3, i4, i10)) {
            throw new IllegalStateException(com.google.android.recaptcha.internal.a.i(i4, i10, "A migration from ", " to ", " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."));
        }
        if (aVar3.f1554s) {
            Cursor cursorK = cVar.K(new com.google.android.gms.internal.p000firebaseauthapi.f("SELECT name, type FROM sqlite_master WHERE type = 'table' OR type = 'view'"));
            try {
                xf.b bVarR = th.r();
                while (cursorK.moveToNext()) {
                    String string = cursorK.getString(0);
                    kotlin.jvm.internal.m.c(string);
                    if (!sg.r.Y(string, "sqlite_", false) && !string.equals("android_metadata")) {
                        bVarR.add(new vf.g(string, Boolean.valueOf(kotlin.jvm.internal.m.a(cursorK.getString(1), "view"))));
                    }
                }
                xf.b bVarG = th.g(bVarR);
                cursorK.close();
                ListIterator listIterator = bVarG.listIterator(0);
                while (true) {
                    s1.q qVar = (s1.q) listIterator;
                    if (!qVar.hasNext()) {
                        break;
                    }
                    vf.g gVar = (vf.g) qVar.next();
                    String str = (String) gVar.f34445a;
                    if (((Boolean) gVar.f34446b).booleanValue()) {
                        cVar.n("DROP VIEW IF EXISTS " + str);
                    } else {
                        cVar.n("DROP TABLE IF EXISTS " + str);
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(cursorK, th2);
                    throw th3;
                }
            }
        } else {
            cVar.n("DROP TABLE IF EXISTS `Dependency`");
            cVar.n("DROP TABLE IF EXISTS `WorkSpec`");
            cVar.n("DROP TABLE IF EXISTS `WorkTag`");
            cVar.n("DROP TABLE IF EXISTS `SystemIdInfo`");
            cVar.n("DROP TABLE IF EXISTS `WorkName`");
            cVar.n("DROP TABLE IF EXISTS `WorkProgress`");
            cVar.n("DROP TABLE IF EXISTS `Preference`");
            List list = ((WorkDatabase_Impl) this.f1750e.f28395b).mCallbacks;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((a0) it.next()).getClass();
                }
            }
        }
        List list2 = this.f1749d;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                ((a0) it2.next()).getClass();
            }
        }
        n6.a.n(cVar);
    }

    @Override // com.google.android.gms.internal.ads.sy0
    public final void b(i5.c cVar) {
    }
}

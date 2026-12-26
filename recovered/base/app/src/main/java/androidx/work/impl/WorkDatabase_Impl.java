package androidx.work.impl;

import a6.b;
import a6.e;
import a6.f;
import a6.h;
import a6.i;
import a6.l;
import a6.n;
import a6.s;
import a6.x;
import af.y2;
import android.content.Context;
import androidx.room.j;
import androidx.room.u0;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.internal.ads.ru0;
import com.google.android.gms.internal.ads.zu;
import h5.a;
import h5.c;
import ic.v;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.m;
import zb.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile b _dependencyDao;
    private volatile e _preferenceDao;
    private volatile f _rawWorkInfoDao;
    private volatile h _systemIdInfoDao;
    private volatile l _workNameDao;
    private volatile n _workProgressDao;
    private volatile s _workSpecDao;
    private volatile x _workTagDao;

    public void clearAllTables() {
        super.assertNotMainThread();
        a aVarM = super.getOpenHelper().M();
        try {
            super.beginTransaction();
            aVarM.n("PRAGMA defer_foreign_keys = TRUE");
            aVarM.n("DELETE FROM `Dependency`");
            aVarM.n("DELETE FROM `WorkSpec`");
            aVarM.n("DELETE FROM `WorkTag`");
            aVarM.n("DELETE FROM `SystemIdInfo`");
            aVarM.n("DELETE FROM `WorkName`");
            aVarM.n("DELETE FROM `WorkProgress`");
            aVarM.n("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarM.N("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarM.g()) {
                aVarM.n("VACUUM");
            }
        }
    }

    @Override // androidx.room.m0
    public j createInvalidationTracker() {
        return new j(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.m0
    public c createOpenHelper(androidx.room.a aVar) {
        u0 u0Var = new u0(aVar, new n6.a(this, 8));
        Context context = aVar.f1537a;
        m.f(context, "context");
        return aVar.f1539c.e(new ru0(context, aVar.f1538b, u0Var, false, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public b dependencyDao() {
        b bVar;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new oa0(this, 1);
                }
                bVar = this._dependencyDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return bVar;
    }

    @Override // androidx.room.m0
    public List<c5.a> getAutoMigrations(Map<Class<Object>, Object> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new s5.b(13, 14, 10));
        arrayList.add(new s5.b(11));
        arrayList.add(new s5.b(16, 17, 12));
        arrayList.add(new s5.b(17, 18, 13));
        arrayList.add(new s5.b(18, 19, 14));
        arrayList.add(new s5.b(15));
        arrayList.add(new s5.b(20, 21, 16));
        arrayList.add(new s5.b(22, 23, 17));
        return arrayList;
    }

    @Override // androidx.room.m0
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.m0
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(s.class, list);
        map.put(b.class, list);
        map.put(x.class, list);
        map.put(h.class, list);
        map.put(l.class, list);
        map.put(n.class, list);
        map.put(e.class, list);
        map.put(f.class, list);
        return map;
    }

    @Override // androidx.work.impl.WorkDatabase
    public e preferenceDao() {
        e eVar;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    this._preferenceDao = new zu(this, 2);
                }
                eVar = this._preferenceDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return eVar;
    }

    public f rawWorkInfoDao() {
        f fVar;
        if (this._rawWorkInfoDao != null) {
            return this._rawWorkInfoDao;
        }
        synchronized (this) {
            try {
                if (this._rawWorkInfoDao == null) {
                    this._rawWorkInfoDao = new d(1);
                }
                fVar = this._rawWorkInfoDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public h systemIdInfoDao() {
        h hVar;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    y2 y2Var = new y2();
                    y2Var.f943a = this;
                    y2Var.f944b = new a6.c(this, 2);
                    y2Var.f945c = new i(this, 0);
                    y2Var.f946d = new i(this, 1);
                    this._systemIdInfoDao = y2Var;
                }
                hVar = this._systemIdInfoDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public l workNameDao() {
        l lVar;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    this._workNameDao = new oa0(this, 2);
                }
                lVar = this._workNameDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public n workProgressDao() {
        n nVar;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new v(this);
                }
                nVar = this._workProgressDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return nVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public s workSpecDao() {
        s sVar;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new a6.v(this);
                }
                sVar = this._workSpecDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public x workTagDao() {
        x xVar;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new zu(this, 3);
                }
                xVar = this._workTagDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return xVar;
    }
}

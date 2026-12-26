package com.mcdroid.data.db;

import af.x2;
import af.y2;
import androidx.room.j;
import androidx.room.t0;
import bf.x0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import we.a;
import we.c;
import we.d;
import we.m;
import ze.f;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AppDatabase_Impl extends AppDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile f f18721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile x0 f18722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile y2 f18723c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile d f18724d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile m f18725e;

    @Override // com.mcdroid.data.db.AppDatabase
    public final f b() {
        f fVar;
        if (this.f18721a != null) {
            return this.f18721a;
        }
        synchronized (this) {
            try {
                if (this.f18721a == null) {
                    this.f18721a = new f(this);
                }
                fVar = this.f18721a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    @Override // com.mcdroid.data.db.AppDatabase
    public final d c() {
        d dVar;
        if (this.f18724d != null) {
            return this.f18724d;
        }
        synchronized (this) {
            try {
                if (this.f18724d == null) {
                    this.f18724d = new d(this);
                }
                dVar = this.f18724d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVar;
    }

    @Override // androidx.room.m0
    public final j createInvalidationTracker() {
        return new j(this, new HashMap(0), new HashMap(0), "diagnostic_incidents", "servers", "managed_plugins", "plugin_state", "plugin_transactions", "map_sources", "map_tiles", "map_markers", "remote_bindings", "remote_executions");
    }

    @Override // androidx.room.m0
    public final t0 createOpenDelegate() {
        return new a(this);
    }

    @Override // com.mcdroid.data.db.AppDatabase
    public final y2 d() {
        y2 y2Var;
        if (this.f18723c != null) {
            return this.f18723c;
        }
        synchronized (this) {
            try {
                if (this.f18723c == null) {
                    y2 y2Var2 = new y2();
                    y2Var2.f943a = this;
                    y2Var2.f944b = new x2(0);
                    y2Var2.f945c = new x2(1);
                    y2Var2.f946d = new x2(2);
                    this.f18723c = y2Var2;
                }
                y2Var = this.f18723c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return y2Var;
    }

    @Override // com.mcdroid.data.db.AppDatabase
    public final x0 e() {
        x0 x0Var;
        if (this.f18722b != null) {
            return this.f18722b;
        }
        synchronized (this) {
            try {
                if (this.f18722b == null) {
                    this.f18722b = new x0(this);
                }
                x0Var = this.f18722b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return x0Var;
    }

    @Override // com.mcdroid.data.db.AppDatabase
    public final m f() {
        m mVar;
        if (this.f18725e != null) {
            return this.f18725e;
        }
        synchronized (this) {
            try {
                if (this.f18725e == null) {
                    m mVar2 = new m();
                    mVar2.f35031a = this;
                    mVar2.f35032b = new x2(mVar2);
                    mVar2.f35033c = new c(3);
                    mVar2.f35034d = new c(mVar2);
                    this.f18725e = mVar2;
                }
                mVar = this.f18725e;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mVar;
    }

    @Override // androidx.room.m0
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.m0
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.m0
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(f.class, list);
        map.put(x0.class, list);
        map.put(y2.class, list);
        map.put(d.class, list);
        map.put(m.class, list);
        return map;
    }
}

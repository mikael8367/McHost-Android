package yc;

import af.y2;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.internal.ads.oa0;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import s1.v;
import zc.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j implements bd.a {
    public static final Random j = new Random();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final HashMap f36570k = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f36572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledExecutorService f36573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ra.e f36574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final cc.d f36575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final sa.c f36576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bc.b f36577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f36578h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f36571a = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f36579i = new HashMap();

    public j(Context context, ScheduledExecutorService scheduledExecutorService, ra.e eVar, cc.d dVar, sa.c cVar, bc.b bVar) {
        this.f36572b = context;
        this.f36573c = scheduledExecutorService;
        this.f36574d = eVar;
        this.f36575e = dVar;
        this.f36576f = cVar;
        this.f36577g = bVar;
        eVar.a();
        this.f36578h = eVar.f31528c.f31541b;
        AtomicReference atomicReference = i.f36569a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference atomicReference2 = i.f36569a;
        if (atomicReference2.get() == null) {
            i iVar = new i();
            while (!atomicReference2.compareAndSet(null, iVar)) {
                if (atomicReference2.get() != null) {
                }
            }
            com.google.android.gms.common.api.internal.c.b(application);
            com.google.android.gms.common.api.internal.c.f5979e.a(iVar);
        }
        Tasks.call(scheduledExecutorService, new b6.d(this, 4));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0062  */
    public final synchronized b a(String str) throws Throwable {
        Throwable th2;
        v vVar;
        try {
            try {
                zc.b bVarC = c(str, "fetch");
                zc.b bVarC2 = c(str, "activate");
                zc.b bVarC3 = c(str, "defaults");
                zc.j jVar = new zc.j(this.f36572b.getSharedPreferences("frc_" + this.f36578h + "_" + str + "_settings", 0));
                zc.f fVar = new zc.f(this.f36573c, bVarC2, bVarC3);
                ra.e eVar = this.f36574d;
                bc.b bVar = this.f36577g;
                eVar.a();
                if (eVar.f31527b.equals("[DEFAULT]")) {
                    try {
                        if (str.equals("firebase")) {
                            vVar = new v(bVar);
                        } else {
                            vVar = null;
                        }
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                } else {
                    vVar = null;
                }
                if (vVar != null) {
                    h hVar = new h(vVar);
                    synchronized (fVar.f37183a) {
                        fVar.f37183a.add(hVar);
                    }
                }
                oa0 oa0Var = new oa0(6, false);
                oa0Var.f11258b = bVarC2;
                oa0Var.f11259c = bVarC3;
                ScheduledExecutorService scheduledExecutorService = this.f36573c;
                y2 y2Var = new y2();
                y2Var.f946d = Collections.newSetFromMap(new ConcurrentHashMap());
                y2Var.f943a = bVarC2;
                y2Var.f944b = oa0Var;
                y2Var.f945c = scheduledExecutorService;
                return b(this.f36574d, str, this.f36575e, this.f36576f, this.f36573c, bVarC, bVarC2, bVarC3, d(str, bVarC, jVar), fVar, jVar, y2Var);
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public final synchronized b b(ra.e eVar, String str, cc.d dVar, sa.c cVar, Executor executor, zc.b bVar, zc.b bVar2, zc.b bVar3, zc.e eVar2, zc.f fVar, zc.j jVar, y2 y2Var) {
        sa.c cVar2;
        if (!this.f36571a.containsKey(str)) {
            if (str.equals("firebase")) {
                eVar.a();
                if (eVar.f31527b.equals("[DEFAULT]")) {
                    cVar2 = cVar;
                } else {
                    cVar2 = null;
                }
            } else {
                cVar2 = null;
            }
            Context context = this.f36572b;
            synchronized (this) {
                b bVar4 = new b(cVar2, executor, bVar, bVar2, bVar3, eVar2, fVar, jVar, new k9.e(eVar, dVar, eVar2, bVar2, context, str, jVar, this.f36573c), y2Var);
                bVar2.b();
                bVar3.b();
                bVar.b();
                this.f36571a.put(str, bVar4);
                f36570k.put(str, bVar4);
            }
        }
        return (b) this.f36571a.get(str);
    }

    public final zc.b c(String str, String str2) {
        k kVar;
        zc.b bVar;
        String strN = l.c.n(a4.a.l("frc_", this.f36578h, "_", str, "_"), str2, ".json");
        ScheduledExecutorService scheduledExecutorService = this.f36573c;
        Context context = this.f36572b;
        HashMap map = k.f37215c;
        synchronized (k.class) {
            try {
                HashMap map2 = k.f37215c;
                if (!map2.containsKey(strN)) {
                    map2.put(strN, new k(context, strN));
                }
                kVar = (k) map2.get(strN);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        HashMap map3 = zc.b.f37156d;
        synchronized (zc.b.class) {
            try {
                String str3 = kVar.f37217b;
                HashMap map4 = zc.b.f37156d;
                if (!map4.containsKey(str3)) {
                    map4.put(str3, new zc.b(scheduledExecutorService, kVar));
                }
                bVar = (zc.b) map4.get(str3);
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return bVar;
    }

    public final synchronized zc.e d(String str, zc.b bVar, zc.j jVar) {
        cc.d dVar;
        bc.b fVar;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str2;
        ra.e eVar;
        try {
            dVar = this.f36575e;
            ra.e eVar2 = this.f36574d;
            eVar2.a();
            fVar = eVar2.f31527b.equals("[DEFAULT]") ? this.f36577g : new bb.f(10);
            scheduledExecutorService = this.f36573c;
            random = j;
            ra.e eVar3 = this.f36574d;
            eVar3.a();
            str2 = eVar3.f31528c.f31540a;
            eVar = this.f36574d;
            eVar.a();
        } catch (Throwable th2) {
            throw th2;
        }
        return new zc.e(dVar, fVar, scheduledExecutorService, random, bVar, new ConfigFetchHttpClient(this.f36572b, eVar.f31528c.f31541b, str2, str, jVar.f37211a.getLong("fetch_timeout_in_seconds", 60L), jVar.f37211a.getLong("fetch_timeout_in_seconds", 60L)), jVar, this.f36579i);
    }
}

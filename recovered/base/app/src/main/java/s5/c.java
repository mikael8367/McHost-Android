package s5;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import bf.x0;
import cf.nj;
import com.google.android.gms.internal.ads.c10;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import ug.e0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f31985l = r5.v.g("Processor");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f31987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r5.b f31988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c6.c f31989d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WorkDatabase f31990e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f31992g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f31991f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashSet f31994i = new HashSet();
    public final ArrayList j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PowerManager.WakeLock f31986a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f31995k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f31993h = new HashMap();

    public c(Context context, r5.b bVar, c6.c cVar, WorkDatabase workDatabase) {
        this.f31987b = context;
        this.f31988c = bVar;
        this.f31989d = cVar;
        this.f31990e = workDatabase;
    }

    public static boolean d(String str, a0 a0Var, int i4) {
        String str2 = f31985l;
        if (a0Var == null) {
            r5.v.e().a(str2, "WorkerWrapper could not be found for " + str);
            return false;
        }
        a0Var.f31973n.o(new s(i4));
        r5.v.e().a(str2, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(a aVar) {
        synchronized (this.f31995k) {
            this.j.add(aVar);
        }
    }

    public final a0 b(String str) {
        a0 a0Var = (a0) this.f31991f.remove(str);
        boolean z2 = a0Var != null;
        if (!z2) {
            a0Var = (a0) this.f31992g.remove(str);
        }
        this.f31993h.remove(str);
        if (z2) {
            synchronized (this.f31995k) {
                try {
                    if (this.f31991f.isEmpty()) {
                        Context context = this.f31987b;
                        String str2 = z5.a.F;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.f31987b.startService(intent);
                        } catch (Throwable th2) {
                            r5.v.e().d(f31985l, "Unable to stop foreground service", th2);
                        }
                        PowerManager.WakeLock wakeLock = this.f31986a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.f31986a = null;
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        return a0Var;
    }

    public final a0 c(String str) {
        a0 a0Var = (a0) this.f31991f.get(str);
        return a0Var == null ? (a0) this.f31992g.get(str) : a0Var;
    }

    public final boolean e(String str) {
        boolean z2;
        synchronized (this.f31995k) {
            z2 = c(str) != null;
        }
        return z2;
    }

    public final void f(a aVar) {
        synchronized (this.f31995k) {
            this.j.remove(aVar);
        }
    }

    public final void g(a6.j jVar) {
        this.f31989d.f2974d.execute(new pc.b(4, this, jVar));
    }

    public final boolean h(h hVar, x0 x0Var) {
        Throwable th2;
        a6.j jVar = hVar.f32003a;
        String str = jVar.f195a;
        ArrayList arrayList = new ArrayList();
        a6.r rVar = (a6.r) this.f31990e.runInTransaction(new cb.f(1, this, arrayList, str));
        if (rVar == null) {
            r5.v.e().h(f31985l, "Didn't find WorkSpec for id " + jVar);
            g(jVar);
            return false;
        }
        synchronized (this.f31995k) {
            try {
                try {
                    try {
                        if (e(str)) {
                            Set set = (Set) this.f31993h.get(str);
                            if (((h) set.iterator().next()).f32003a.f196b == jVar.f196b) {
                                set.add(hVar);
                                r5.v.e().a(f31985l, "Work " + jVar + " is already enqueued for processing");
                            } else {
                                g(jVar);
                            }
                            return false;
                        }
                        if (rVar.f240t != jVar.f196b) {
                            g(jVar);
                            return false;
                        }
                        c10 c10Var = new c10(this.f31987b, this.f31988c, this.f31989d, this, this.f31990e, rVar, arrayList);
                        if (x0Var != null) {
                            c10Var.E = x0Var;
                        }
                        a0 a0Var = new a0(c10Var);
                        r2.k kVarO = nj.o(a0Var.f31965e.f2972b.plus(e0.c()), new y(a0Var, null, 1));
                        kVarO.f31264b.a(new b4.l(8, this, kVarO, a0Var), this.f31989d.f2974d);
                        this.f31992g.put(str, a0Var);
                        HashSet hashSet = new HashSet();
                        hashSet.add(hVar);
                        this.f31993h.put(str, hashSet);
                        r5.v.e().a(f31985l, c.class.getSimpleName() + ": processing " + jVar);
                        return true;
                    } catch (Throwable th3) {
                        th2 = th3;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
            }
            throw th2;
        }
    }
}

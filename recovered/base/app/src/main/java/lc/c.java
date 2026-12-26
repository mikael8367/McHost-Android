package lc;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseIntArray;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.google.firebase.perf.metrics.Trace;
import com.google.firebase.perf.session.SessionManager;
import g4.c0;
import g4.p;
import g4.s;
import g4.y;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import u8.m;
import vc.g;
import vc.h;
import wc.l;
import wc.o0;
import wc.r0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public static final oc.a N = oc.a.d();
    public static volatile c O;
    public final HashSet C;
    public final AtomicInteger D;
    public final uc.f E;
    public final mc.a F;
    public final kj.d G;
    public final boolean H;
    public h I;
    public h J;
    public l K;
    public boolean L;
    public boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakHashMap f26605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f26606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakHashMap f26607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakHashMap f26608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f26609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashSet f26610f;

    public c(uc.f fVar, kj.d dVar) {
        mc.a aVarE = mc.a.e();
        oc.a aVar = f.f26617e;
        this.f26605a = new WeakHashMap();
        this.f26606b = new WeakHashMap();
        this.f26607c = new WeakHashMap();
        this.f26608d = new WeakHashMap();
        this.f26609e = new HashMap();
        this.f26610f = new HashSet();
        this.C = new HashSet();
        this.D = new AtomicInteger(0);
        this.K = l.BACKGROUND;
        this.L = false;
        this.M = true;
        this.E = fVar;
        this.G = dVar;
        this.F = aVarE;
        this.H = true;
    }

    public static c a() {
        if (O == null) {
            synchronized (c.class) {
                try {
                    if (O == null) {
                        O = new c(uc.f.O, new kj.d(19));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return O;
    }

    public final void b(String str) {
        synchronized (this.f26609e) {
            try {
                Long l10 = (Long) this.f26609e.get(str);
                if (l10 == null) {
                    this.f26609e.put(str, 1L);
                } else {
                    this.f26609e.put(str, Long.valueOf(l10.longValue() + 1));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        synchronized (this.C) {
            try {
                Iterator it = this.C.iterator();
                while (it.hasNext()) {
                    if (((a) it.next()) != null) {
                        try {
                            oc.a aVar = kc.b.f25902d;
                        } catch (IllegalStateException e10) {
                            kc.c.f25906a.g("FirebaseApp is not initialized. Firebase Performance will not be collecting any performance metrics until initialized. %s", e10);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d(Activity activity) {
        vc.d dVar;
        WeakHashMap weakHashMap = this.f26608d;
        Trace trace = (Trace) weakHashMap.get(activity);
        if (trace == null) {
            return;
        }
        weakHashMap.remove(activity);
        f fVar = (f) this.f26606b.get(activity);
        oj.a aVar = fVar.f26619b;
        HashMap map = fVar.f26620c;
        oc.a aVar2 = f.f26617e;
        if (fVar.f26621d) {
            if (!map.isEmpty()) {
                aVar2.a("Sub-recordings are still ongoing! Sub-recordings should be stopped first before stopping Activity screen trace.");
                map.clear();
            }
            vc.d dVarA = fVar.a();
            try {
                aVar.l(fVar.f26618a);
            } catch (IllegalArgumentException | NullPointerException e10) {
                if ((e10 instanceof NullPointerException) && Build.VERSION.SDK_INT > 28) {
                    throw e10;
                }
                aVar2.g("View not hardware accelerated. Unable to collect FrameMetrics. %s", e10.toString());
                dVarA = new vc.d();
            }
            m mVar = (m) aVar.f28842b;
            Object obj = mVar.f33375c;
            mVar.f33375c = new SparseIntArray[9];
            fVar.f26621d = false;
            dVar = dVarA;
        } else {
            aVar2.a("Cannot stop because no recording was started");
            dVar = new vc.d();
        }
        if (dVar.b()) {
            g.a(trace, (pc.e) dVar.a());
            trace.stop();
        } else {
            N.g("Failed to record frame data for %s.", activity.getClass().getSimpleName());
        }
    }

    public final void e(String str, h hVar, h hVar2) {
        if (this.F.o()) {
            o0 o0VarZ = r0.z();
            o0VarZ.s(str);
            o0VarZ.q(hVar.f34281a);
            o0VarZ.r(hVar.c(hVar2));
            o0VarZ.j(SessionManager.getInstance().perfSession().a());
            int andSet = this.D.getAndSet(0);
            synchronized (this.f26609e) {
                try {
                    o0VarZ.m(this.f26609e);
                    if (andSet != 0) {
                        o0VarZ.o(andSet, "_tsns");
                    }
                    this.f26609e.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            this.E.c((r0) o0VarZ.build(), l.FOREGROUND_BACKGROUND);
        }
    }

    public final void f(Activity activity) {
        if (this.H && this.F.o()) {
            f fVar = new f(activity);
            this.f26606b.put(activity, fVar);
            if (activity instanceof p) {
                e eVar = new e(this.G, this.E, this, fVar);
                this.f26607c.put(activity, eVar);
                ((CopyOnWriteArrayList) ((p) activity).h().f21935l.f16542b).add(new s(eVar));
            }
        }
    }

    public final void g(l lVar) {
        this.K = lVar;
        synchronized (this.f26610f) {
            try {
                Iterator it = this.f26610f.iterator();
                while (it.hasNext()) {
                    b bVar = (b) ((WeakReference) it.next()).get();
                    if (bVar != null) {
                        bVar.onUpdateAppState(this.K);
                    } else {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        f(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f26606b.remove(activity);
        if (this.f26607c.containsKey(activity)) {
            c0 c0VarH = ((p) activity).h();
            y yVar = (y) this.f26607c.remove(activity);
            j7 j7Var = c0VarH.f21935l;
            synchronized (((CopyOnWriteArrayList) j7Var.f16542b)) {
                try {
                    int size = ((CopyOnWriteArrayList) j7Var.f16542b).size();
                    for (int i4 = 0; i4 < size; i4++) {
                        if (((s) ((CopyOnWriteArrayList) j7Var.f16542b).get(i4)).f22048a == yVar) {
                            ((CopyOnWriteArrayList) j7Var.f16542b).remove(i4);
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityResumed(Activity activity) {
        try {
            if (this.f26605a.isEmpty()) {
                this.G.getClass();
                this.I = new h();
                this.f26605a.put(activity, Boolean.TRUE);
                if (this.M) {
                    g(l.FOREGROUND);
                    c();
                    this.M = false;
                } else {
                    e("_bs", this.J, this.I);
                    g(l.FOREGROUND);
                }
            } else {
                this.f26605a.put(activity, Boolean.TRUE);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStarted(Activity activity) {
        try {
            if (this.H && this.F.o()) {
                if (!this.f26606b.containsKey(activity)) {
                    f(activity);
                }
                ((f) this.f26606b.get(activity)).b();
                Trace trace = new Trace("_st_".concat(activity.getClass().getSimpleName()), this.E, this.G, this);
                trace.start();
                this.f26608d.put(activity, trace);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final synchronized void onActivityStopped(Activity activity) {
        try {
            if (this.H) {
                d(activity);
            }
            if (this.f26605a.containsKey(activity)) {
                this.f26605a.remove(activity);
                if (this.f26605a.isEmpty()) {
                    this.G.getClass();
                    h hVar = new h();
                    this.J = hVar;
                    e("_fs", this.I, hVar);
                    g(l.BACKGROUND);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}

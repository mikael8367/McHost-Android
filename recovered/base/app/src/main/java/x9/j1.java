package x9;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import cf.hj;
import com.google.android.gms.internal.measurement.cb;
import com.google.android.gms.internal.measurement.d6;
import com.google.android.gms.internal.measurement.d7;
import com.google.android.gms.internal.measurement.db;
import com.google.android.gms.internal.measurement.ib;
import com.google.android.gms.internal.measurement.jb;
import com.google.android.gms.internal.measurement.mb;
import com.google.android.gms.internal.measurement.ob;
import com.google.android.gms.internal.measurement.va;
import com.google.android.gms.internal.measurement.za;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements r1 {

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static volatile j1 f35592b0;
    public final h1 C;
    public final k3 D;
    public final e4 E;
    public final p0 F;
    public final b9.a G;
    public final u2 H;
    public final k2 I;
    public final z J;
    public final n2 K;
    public final String L;
    public o0 M;
    public c3 N;
    public p O;
    public m0 P;
    public o2 Q;
    public Boolean S;
    public long T;
    public volatile Boolean U;
    public volatile boolean V;
    public int W;
    public int X;
    public final long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f35593a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final long f35594a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kj.d f35596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f35597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1 f35598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t0 f35599f;
    public boolean R = false;
    public final AtomicInteger Y = new AtomicInteger(0);

    public j1(s1.r0 r0Var) {
        Context applicationContext;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        Context context = (Context) r0Var.f31895c;
        kj.d dVar = new kj.d(22);
        this.f35596c = dVar;
        w1.f35802n = dVar;
        this.f35593a = context;
        this.f35595b = r0Var.f31894b;
        this.U = (Boolean) r0Var.f31896d;
        this.L = (String) r0Var.f31900h;
        this.V = true;
        if (mb.f17463b == null && context != null) {
            Object obj = mb.f17462a;
            synchronized (obj) {
                try {
                    if (mb.f17463b == null) {
                        synchronized (obj) {
                            try {
                                cb cbVar = mb.f17463b;
                                Context applicationContext2 = context.getApplicationContext();
                                if (applicationContext2 == null) {
                                    applicationContext2 = context;
                                }
                                if (cbVar == null || cbVar.f17095a != applicationContext2) {
                                    if (cbVar != null) {
                                        Iterator it = db.f17120a.values().iterator();
                                        if (it.hasNext()) {
                                            if (it.next() != null) {
                                                throw new ClassCastException();
                                            }
                                            throw null;
                                        }
                                        ob.a();
                                    }
                                    mb.f17463b = new cb(applicationContext2, hj.m(new jb(applicationContext2, 2)));
                                    mb.f17464c.incrementAndGet();
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
        this.G = b9.a.f2197a;
        va vaVar = new va(context, com.google.android.gms.internal.measurement.b1.f17061a, com.google.android.gms.common.api.b.f5942l, com.google.android.gms.common.api.h.f5951c);
        String strConcat = "com.google.android.gms.measurement#".concat(String.valueOf(context.getPackageName()));
        com.google.android.gms.common.api.internal.m mVarD = com.google.android.gms.common.api.internal.m.d();
        mVarD.f6021d = new d6(2, strConcat, new String[0]);
        vaVar.c(0, mVarD.c());
        AtomicReference atomicReference = ib.f17321k;
        if (atomicReference.get() == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (NullPointerException unused) {
                ib.b();
                za.g(Level.WARNING, (Executor) ib.f17323m.get(), null, "context.getApplicationContext() yielded NullPointerException", new Object[0]);
                applicationContext = null;
            }
            if (applicationContext != null) {
                while (!atomicReference.compareAndSet(null, applicationContext) && atomicReference.get() == null) {
                }
            }
        }
        Long l10 = (Long) r0Var.f31898f;
        if (l10 != null) {
            jCurrentTimeMillis = l10.longValue();
        } else {
            this.G.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.Z = jCurrentTimeMillis;
        Long l11 = (Long) r0Var.f31899g;
        if (l11 != null) {
            jElapsedRealtime = l11.longValue();
        } else {
            this.G.getClass();
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f35594a0 = jElapsedRealtime;
        g gVar = new g(this);
        gVar.f35531d = kj.e.f26117e;
        this.f35597d = gVar;
        a1 a1Var = new a1(this);
        a1Var.A();
        this.f35598e = a1Var;
        t0 t0Var = new t0(this);
        t0Var.A();
        this.f35599f = t0Var;
        e4 e4Var = new e4(this);
        e4Var.A();
        this.E = e4Var;
        this.F = new p0(new oj.a(18, r0Var, this));
        this.J = new z(this);
        u2 u2Var = new u2(this);
        u2Var.z();
        this.H = u2Var;
        k2 k2Var = new k2(this);
        k2Var.z();
        this.I = k2Var;
        k3 k3Var = new k3(this);
        k3Var.z();
        this.D = k3Var;
        n2 n2Var = new n2(this);
        n2Var.A();
        this.K = n2Var;
        h1 h1Var = new h1(this);
        h1Var.A();
        this.C = h1Var;
        d7 d7Var = (d7) r0Var.f31897e;
        boolean z2 = d7Var == null || d7Var.f17116b == 0;
        if (this.f35593a.getApplicationContext() instanceof Application) {
            k(k2Var);
            if (((j1) k2Var.f20791a).f35593a.getApplicationContext() instanceof Application) {
                Application application = (Application) ((j1) k2Var.f20791a).f35593a.getApplicationContext();
                if (k2Var.f35610c == null) {
                    k2Var.f35610c = new ic.i(k2Var);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(k2Var.f35610c);
                    application.registerActivityLifecycleCallbacks(k2Var.f35610c);
                    t0 t0Var2 = ((j1) k2Var.f20791a).f35599f;
                    l(t0Var2);
                    t0Var2.J.e("Registered activity lifecycle callback");
                }
            }
        } else {
            l(t0Var);
            t0Var.E.e("Application context is not an Application");
        }
        h1Var.H(new u8.j(3, this, r0Var, false));
    }

    public static final void g(c0 c0Var) {
        if (c0Var == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void j(ea.l lVar) {
        if (lVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    public static final void k(g0 g0Var) {
        if (g0Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!g0Var.f35533b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(g0Var.getClass())));
        }
    }

    public static final void l(q1 q1Var) {
        if (q1Var == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!q1Var.f35695b) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(q1Var.getClass())));
        }
    }

    public static j1 r(Context context, d7 d7Var, Long l10, Long l11) {
        Bundle bundle;
        if (d7Var != null) {
            Bundle bundle2 = d7Var.f17118d;
            d7Var = new d7(d7Var.f17115a, d7Var.f17116b, d7Var.f17117c, bundle2, null);
        }
        w8.z.h(context);
        w8.z.h(context.getApplicationContext());
        if (f35592b0 == null) {
            synchronized (j1.class) {
                try {
                    if (f35592b0 == null) {
                        f35592b0 = new j1(new s1.r0(context, d7Var, l10, l11));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else if (d7Var != null && (bundle = d7Var.f17118d) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            w8.z.h(f35592b0);
            f35592b0.U = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled"));
        }
        w8.z.h(f35592b0);
        return f35592b0;
    }

    public final boolean a() {
        return d() == 0;
    }

    @Override // x9.r1
    public final kj.d b() {
        return this.f35596c;
    }

    @Override // x9.r1
    public final t0 c() {
        t0 t0Var = this.f35599f;
        l(t0Var);
        return t0Var;
    }

    public final int d() {
        h1 h1Var = this.C;
        l(h1Var);
        h1Var.x();
        g gVar = this.f35597d;
        if (gVar.N()) {
            return 1;
        }
        l(h1Var);
        h1Var.x();
        if (!this.V) {
            return 8;
        }
        a1 a1Var = this.f35598e;
        j(a1Var);
        a1Var.x();
        Boolean boolValueOf = a1Var.B().contains("measurement_enabled") ? Boolean.valueOf(a1Var.B().getBoolean("measurement_enabled", true)) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue() ? 0 : 3;
        }
        kj.d dVar = ((j1) gVar.f20791a).f35596c;
        Boolean boolM = gVar.M("firebase_analytics_collection_enabled");
        if (boolM != null) {
            return boolM.booleanValue() ? 0 : 4;
        }
        return (this.U == null || this.U.booleanValue()) ? 0 : 7;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0034  */
    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:27:0x007d  */
    public final boolean e() {
        e4 e4Var;
        boolean z2;
        Context context;
        if (!this.R) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        h1 h1Var = this.C;
        l(h1Var);
        h1Var.x();
        Boolean bool = this.S;
        b9.a aVar = this.G;
        if (bool == null || this.T == 0) {
            aVar.getClass();
            this.T = SystemClock.elapsedRealtime();
            e4Var = this.E;
            j(e4Var);
            z2 = false;
            if (e4Var.b0("android.permission.INTERNET") && e4Var.b0("android.permission.ACCESS_NETWORK_STATE")) {
                context = this.f35593a;
                if (d9.b.a(context).d() || this.f35597d.A() || (e4.t0(context) && e4.U(context))) {
                    z2 = true;
                }
            }
            this.S = Boolean.valueOf(z2);
            if (z2) {
                this.S = Boolean.valueOf(e4Var.E(q().F()));
            }
        } else if (!bool.booleanValue()) {
            aVar.getClass();
            if (Math.abs(SystemClock.elapsedRealtime() - this.T) > 1000) {
                aVar.getClass();
                this.T = SystemClock.elapsedRealtime();
                e4Var = this.E;
                j(e4Var);
                z2 = false;
                if (e4Var.b0("android.permission.INTERNET")) {
                    context = this.f35593a;
                    if (d9.b.a(context).d()) {
                        z2 = true;
                    } else {
                        z2 = true;
                    }
                }
                this.S = Boolean.valueOf(z2);
                if (z2) {
                    this.S = Boolean.valueOf(e4Var.E(q().F()));
                }
            }
        }
        return this.S.booleanValue();
    }

    @Override // x9.r1
    public final b9.a f() {
        return this.G;
    }

    @Override // x9.r1
    public final h1 h() {
        h1 h1Var = this.C;
        l(h1Var);
        return h1Var;
    }

    @Override // x9.r1
    public final Context i() {
        return this.f35593a;
    }

    public final p0 m() {
        return this.F;
    }

    public final o0 n() {
        k(this.M);
        return this.M;
    }

    public final c3 o() {
        k(this.N);
        return this.N;
    }

    public final p p() {
        l(this.O);
        return this.O;
    }

    public final m0 q() {
        k(this.P);
        return this.P;
    }
}

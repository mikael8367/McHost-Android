package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.tasks.Tasks;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mf implements of {
    public static mf N;
    public final Executor C;
    public final lh D;
    public final bc1 E;
    public final pg G;
    public final e2 H;
    public final e9 I;
    public volatile boolean L;
    public volatile boolean M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hx f10588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hx0 f10589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final jx0 f10590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dg f10591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kw0 f10592f;
    public volatile long J = 0;
    public final Object K = new Object();
    public final CountDownLatch F = new CountDownLatch(1);

    public mf(Context context, kw0 kw0Var, hx hxVar, hx0 hx0Var, jx0 jx0Var, dg dgVar, Executor executor, iw0 iw0Var, lh lhVar, pg pgVar, e2 e2Var, e9 e9Var) {
        this.M = false;
        this.f10587a = context;
        this.f10592f = kw0Var;
        this.f10588b = hxVar;
        this.f10589c = hx0Var;
        this.f10590d = jx0Var;
        this.f10591e = dgVar;
        this.C = executor;
        this.D = lhVar;
        this.G = pgVar;
        this.H = e2Var;
        this.I = e9Var;
        this.M = false;
        this.E = new bc1(this, iw0Var);
    }

    public static synchronized mf m(Context context, ExecutorService executorService, nw0 nw0Var, boolean z2) {
        try {
            if (N == null) {
                kw0 kw0VarA = kw0.a(context, executorService, z2);
                vf vfVarR = vf.r(context);
                pg pgVarA = pg.a(context, executorService);
                e2 e2Var = new e2();
                e9 e9Var = new e9();
                hx hxVar = new hx(context, executorService, kw0VarA, new qw0());
                hxVar.f8824e = Tasks.call(executorService, new to0(hxVar, 3)).addOnFailureListener(executorService, new ps0(hxVar, 2));
                cg cgVar = new cg(context);
                dg dgVar = new dg(nw0Var, hxVar, new mg(context, cgVar), cgVar, vfVarR, pgVarA, e2Var, e9Var);
                lh lhVarB = vw0.b(context, kw0VarA);
                iw0 iw0Var = new iw0();
                mf mfVar = new mf(context, kw0VarA, new hx(context, lhVarB), new hx0(context, lhVarB, new vf(kw0VarA, 7), ((Boolean) v7.r.f34166e.f34169c.a(yl.f15213t3)).booleanValue()), new jx0(context, dgVar, kw0VarA, iw0Var, false), dgVar, executorService, iw0Var, lhVarB, pgVarA, e2Var, e9Var);
                N = mfVar;
                mfVar.j();
                N.k();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return N;
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void a(int i4, int i10, int i11) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.Pd)).booleanValue() || (displayMetrics = this.f10587a.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f10 = i4;
        float f11 = displayMetrics.density;
        float f12 = i10;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f10 * f11, f12 * f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        b(motionEventObtain);
        motionEventObtain.recycle();
        float f13 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f10 * f13, f12 * f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        b(motionEventObtain2);
        motionEventObtain2.recycle();
        float f14 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i11, 1, f10 * f14, f12 * f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, 0);
        b(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void b(MotionEvent motionEvent) {
        hx0 hx0VarB = this.f10590d.b();
        if (hx0VarB != null) {
            try {
                hx0VarB.g(motionEvent);
            } catch (ix0 e10) {
                this.f10592f.c(e10.f9199a, -1L, e10);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String c(Context context, String str, View view, Activity activity) {
        pg pgVar = this.G;
        if (pgVar.f11651d) {
            pgVar.f11649b = System.currentTimeMillis();
        }
        e2 e2Var = this.H;
        e2Var.f7521h = e2Var.f7520g;
        e2Var.f7520g = SystemClock.uptimeMillis();
        k();
        hx0 hx0VarB = this.f10590d.b();
        if (hx0VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strF = hx0VarB.f(context, str, view, activity);
        this.f10592f.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION, System.currentTimeMillis() - jCurrentTimeMillis, null, strF, null);
        return strF;
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String d(Context context) {
        return "19";
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void e(StackTraceElement[] stackTraceElementArr) {
        this.I.f7592a = new ArrayList(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String f(Context context) {
        pg pgVar = this.G;
        if (pgVar.f11651d) {
            pgVar.f11649b = System.currentTimeMillis();
        }
        e2 e2Var = this.H;
        e2Var.f7515b = e2Var.f7514a;
        e2Var.f7514a = SystemClock.uptimeMillis();
        k();
        hx0 hx0VarB = this.f10590d.b();
        if (hx0VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = hx0VarB.b(context);
        this.f10592f.e(5001, System.currentTimeMillis() - jCurrentTimeMillis, null, strB, null);
        return strB;
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void g(View view) {
        this.f10591e.f7268c.a(view);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String h(Context context, String str, View view) {
        return c(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String i(Context context, View view, Activity activity) {
        pg pgVar = this.G;
        if (pgVar.f11651d) {
            pgVar.f11649b = System.currentTimeMillis();
        }
        this.H.b(context, view);
        k();
        hx0 hx0VarB = this.f10590d.b();
        if (hx0VarB == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strD = hx0VarB.d(context, view, activity);
        this.f10592f.e(5002, System.currentTimeMillis() - jCurrentTimeMillis, null, strD, null);
        return strD;
    }

    public final synchronized void j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ex0 ex0VarN = n();
        if (ex0VarN == null) {
            this.f10592f.b(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.f10590d.a(ex0VarN)) {
            this.M = true;
            this.F.countDown();
        }
    }

    public final void k() {
        ex0 ex0Var;
        if (this.L) {
            return;
        }
        synchronized (this.K) {
            try {
                if (!this.L) {
                    if ((System.currentTimeMillis() / 1000) - this.J < 3600) {
                        return;
                    }
                    jx0 jx0Var = this.f10590d;
                    synchronized (jx0Var.f9535g) {
                        try {
                            hx0 hx0Var = jx0Var.f9534f;
                            ex0Var = hx0Var != null ? (ex0) hx0Var.f8828c : null;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if ((ex0Var == null || ex0Var.f7757a.B() - (System.currentTimeMillis() / 1000) < 3600) && vw0.a(this.D)) {
                        this.C.execute(new g(this, 5));
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00cc A[Catch: all -> 0x0094, qp1 -> 0x0097, TryCatch #2 {qp1 -> 0x0097, blocks: (B:6:0x0019, B:8:0x0027, B:12:0x002d, B:13:0x003b, B:15:0x0049, B:17:0x0057, B:20:0x0064, B:34:0x009a, B:38:0x00b3, B:44:0x00cc, B:45:0x00d9, B:47:0x00df, B:49:0x00e7, B:50:0x00ea, B:41:0x00bd, B:42:0x00c4, B:23:0x006b, B:25:0x006f, B:27:0x0081, B:51:0x00f4, B:52:0x0101, B:53:0x010e), top: B:60:0x0019, outer: #0 }] */
    public final void l() {
        String strZ;
        String strA;
        int length;
        ex0 ex0VarN;
        rh rhVar;
        boolean zH;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ex0 ex0VarN2 = n();
        if (ex0VarN2 != null) {
            strZ = ex0VarN2.f7757a.z();
            strA = ex0VarN2.f7757a.A();
        } else {
            strZ = null;
            strA = null;
        }
        try {
            try {
                Context context = this.f10587a;
                lh lhVar = this.D;
                kw0 kw0Var = this.f10592f;
                gx0 gx0VarA = hf1.a(context, lhVar, strZ, strA, kw0Var);
                byte[] bArr = gx0VarA.f8439b;
                if (bArr == null || (length = bArr.length) == 0) {
                    kw0Var.b(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        oo1 oo1VarT = qo1.t(bArr, 0, length);
                        yo1 yo1Var = yo1.f15347a;
                        int i4 = jo1.f9456a;
                        mh mhVarC = mh.C(oo1VarT, yo1.f15348b);
                        if (mhVarC.z().z().isEmpty() || mhVarC.z().A().isEmpty() || mhVarC.B().a().length == 0 || ((ex0VarN = n()) != null && (rhVar = ex0VarN.f7757a) != null && mhVarC.z().z().equals(rhVar.z()) && mhVarC.z().A().equals(rhVar.A()))) {
                            this.f10592f.b(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            bc1 bc1Var = this.E;
                            int i10 = gx0VarA.f8440c;
                            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f15180r3)).booleanValue()) {
                                zH = this.f10588b.h(mhVarC, bc1Var);
                            } else if (i10 == 3) {
                                zH = this.f10589c.e(mhVarC);
                            } else if (i10 == 4) {
                                zH = this.f10589c.c(mhVarC, bc1Var);
                            } else {
                                this.f10592f.b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zH) {
                                ex0 ex0VarN3 = n();
                                if (ex0VarN3 != null) {
                                    if (this.f10590d.a(ex0VarN3)) {
                                        this.M = true;
                                    }
                                    this.J = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                this.f10592f.b(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        this.f10592f.b(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } finally {
                this.F.countDown();
            }
        } catch (qp1 e10) {
            this.f10592f.c(4002, System.currentTimeMillis() - jCurrentTimeMillis, e10);
        }
    }

    public final ex0 n() {
        if (vw0.a(this.D)) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15180r3)).booleanValue()) {
                hx0 hx0Var = this.f10589c;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (hx0.f8825f) {
                    try {
                        rh rhVarQ = hx0Var.q(1);
                        if (rhVarQ == null) {
                            hx0Var.o(4022, jCurrentTimeMillis);
                            return null;
                        }
                        File fileH = hx0Var.h(rhVarQ.z());
                        File file = new File(fileH, "pcam.jar");
                        if (!file.exists()) {
                            file = new File(fileH, "pcam");
                        }
                        File file2 = new File(fileH, "pcbc");
                        File file3 = new File(fileH, "pcopt");
                        hx0Var.o(5016, jCurrentTimeMillis);
                        return new ex0(rhVarQ, file, file2, file3);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            hx hxVar = this.f10588b;
            rh rhVarO = hxVar.o(1);
            if (rhVarO != null) {
                String strZ = rhVarO.z();
                File fileK = bp1.k(hxVar.q(), strZ, "pcam.jar");
                if (!fileK.exists()) {
                    fileK = bp1.k(hxVar.q(), strZ, "pcam");
                }
                return new ex0(rhVarO, fileK, bp1.k(hxVar.q(), strZ, "pcbc"), bp1.k(hxVar.q(), strZ, "pcopt"));
            }
        }
        return null;
    }
}

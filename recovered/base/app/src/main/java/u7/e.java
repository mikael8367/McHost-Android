package u7;

import a6.u;
import a8.m;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Looper;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.internal.ads.af;
import com.google.android.gms.internal.ads.bu;
import com.google.android.gms.internal.ads.dl0;
import com.google.android.gms.internal.ads.e2;
import com.google.android.gms.internal.ads.ef;
import com.google.android.gms.internal.ads.hx0;
import com.google.android.gms.internal.ads.kw0;
import com.google.android.gms.internal.ads.ky;
import com.google.android.gms.internal.ads.md;
import com.google.android.gms.internal.ads.mf;
import com.google.android.gms.internal.ads.mw0;
import com.google.android.gms.internal.ads.nd;
import com.google.android.gms.internal.ads.of;
import com.google.android.gms.internal.ads.pf;
import com.google.android.gms.internal.ads.pg;
import com.google.android.gms.internal.ads.r41;
import com.google.android.gms.internal.ads.rh;
import com.google.android.gms.internal.ads.te;
import com.google.android.gms.internal.ads.ue;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.vd;
import com.google.android.gms.internal.ads.vf;
import com.google.android.gms.internal.ads.vw0;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.yl;
import com.google.android.gms.internal.ads.ze;
import com.google.android.gms.internal.ads.zq0;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;
import v7.p;
import v7.r;
import z7.d0;
import z7.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable, of {
    public static final long L = System.currentTimeMillis();
    public final ExecutorService C;
    public final kw0 D;
    public Context E;
    public final Context F;
    public a8.a G;
    public final a8.a H;
    public final boolean I;
    public int K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f33292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33293f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Vector f33288a = new Vector();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicReference f33289b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f33290c = new AtomicReference();
    public final CountDownLatch J = new CountDownLatch(1);

    public e(Context context, a8.a aVar) {
        this.E = context;
        this.F = context;
        this.G = aVar;
        this.H = aVar;
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool();
        this.C = executorServiceNewCachedThreadPool;
        ul ulVar = yl.v3;
        r rVar = r.f34166e;
        boolean zBooleanValue = ((Boolean) rVar.f34169c.a(ulVar)).booleanValue();
        this.I = zBooleanValue;
        this.D = kw0.a(context, executorServiceNewCachedThreadPool, zBooleanValue);
        ul ulVar2 = yl.s3;
        wl wlVar = rVar.f34169c;
        this.f33292e = ((Boolean) wlVar.a(ulVar2)).booleanValue();
        this.f33293f = ((Boolean) wlVar.a(yl.f15261w3)).booleanValue();
        if (((Boolean) wlVar.a(yl.f15228u3)).booleanValue()) {
            this.K = 2;
        } else {
            this.K = 1;
        }
        if (!((Boolean) wlVar.a(yl.D4)).booleanValue()) {
            this.f33291d = l();
        }
        if (((Boolean) wlVar.a(yl.f15294y4)).booleanValue()) {
            ky.f9963a.execute(this);
            return;
        }
        a8.f fVar = p.f34156g.f34157a;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            ky.f9963a.execute(this);
        } else {
            run();
        }
    }

    public static final mf p(Context context, a8.a aVar, boolean z2, boolean z8) {
        mf mfVarM;
        md mdVarD = nd.D();
        mdVarD.c();
        ((nd) mdVarD.f6964b).F(z2);
        String str = aVar.f274a;
        mdVarD.c();
        ((nd) mdVarD.f6964b).E(str);
        nd ndVar = (nd) mdVarD.e();
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        synchronized (mf.class) {
            mw0 mw0Var = new mw0();
            mw0Var.f10698b = false;
            byte b10 = (byte) (mw0Var.f10702f | 1);
            mw0Var.f10699c = true;
            mw0Var.f10700d = 100L;
            mw0Var.f10701e = 300L;
            mw0Var.f10702f = (byte) (((byte) (((byte) (((byte) (((byte) (b10 | 2)) | 4)) | 8)) | 16)) | 32);
            String strZ = ndVar.z();
            if (strZ == null) {
                throw new NullPointerException("Null clientVersion");
            }
            mw0Var.f10697a = strZ;
            mw0Var.f10698b = ndVar.A();
            mw0Var.f10702f = (byte) (mw0Var.f10702f | 1);
            mfVarM = mf.m(context, Executors.newCachedThreadPool(), mw0Var.a(), z8);
        }
        return mfVarM;
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void a(int i4, int i10, int i11) {
        of ofVarO = o();
        if (ofVarO == null) {
            this.f33288a.add(new Object[]{Integer.valueOf(i4), Integer.valueOf(i10), Integer.valueOf(i11)});
        } else {
            m();
            try {
                ofVarO.a(i4, i10, i11);
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void b(MotionEvent motionEvent) {
        of ofVarO = o();
        if (ofVarO == null) {
            this.f33288a.add(new Object[]{motionEvent});
            return;
        }
        m();
        try {
            ofVarO.b(motionEvent);
        } catch (NullPointerException unused) {
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String c(Context context, String str, View view, Activity activity) {
        if (!j()) {
            return "";
        }
        of ofVarO = o();
        if (((Boolean) r.f34166e.f34169c.a(yl.f15221tc)).booleanValue()) {
            d0 d0Var = k.C.f33309c;
            d0.j(view, 4);
        }
        if (ofVarO == null) {
            return "";
        }
        m();
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return ofVarO.c(context, str, view, activity);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String d(Context context) {
        try {
            return (String) r41.F(this.C, new u(16, this, context, false)).get(((Integer) r.f34166e.f34169c.a(yl.J3)).intValue(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException unused) {
            return Integer.toString(17);
        } catch (TimeoutException unused2) {
            String str = this.H.f274a;
            long j = L;
            String strEncodeToString = "E";
            try {
                te teVarZ = ue.z();
                teVarZ.c();
                ((ue) teVarZ.f6964b).B(str);
                teVarZ.c();
                ((ue) teVarZ.f6964b).A("0.933379543");
                String packageName = context.getPackageName();
                teVarZ.c();
                ((ue) teVarZ.f6964b).D(packageName);
                long jCurrentTimeMillis = (System.currentTimeMillis() - j) / 1000;
                teVarZ.c();
                ((ue) teVarZ.f6964b).F(jCurrentTimeMillis);
                long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
                teVarZ.c();
                ((ue) teVarZ.f6964b).C(jCurrentTimeMillis2);
                if (((Boolean) r.f34166e.f34169c.a(yl.C4)).booleanValue()) {
                    try {
                        Signature[] signatureArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
                        if (signatureArr != null && signatureArr.length > 0) {
                            byte[] bArrDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1).digest(signatureArr[0].toByteArray());
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b10 : bArrDigest) {
                                String hexString = Integer.toHexString(b10 & 255);
                                if (hexString.length() == 1) {
                                    sb2.append('0');
                                }
                                sb2.append(hexString);
                            }
                            strEncodeToString = Base64.encodeToString(sb2.toString().getBytes(StandardCharsets.UTF_8), 11);
                        }
                    } catch (Exception unused3) {
                    }
                    teVarZ.c();
                    ((ue) teVarZ.f6964b).G(strEncodeToString);
                }
                try {
                    long j10 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                    teVarZ.c();
                    ((ue) teVarZ.f6964b).E(j10);
                } catch (PackageManager.NameNotFoundException unused4) {
                    teVarZ.c();
                    ((ue) teVarZ.f6964b).E(-1L);
                }
                ze zeVarB = ef.b(null, ((ue) teVarZ.e()).b());
                zeVarB.c();
                ((af) zeVarB.f6964b).C(5);
                zeVarB.c();
                ((af) zeVarB.f6964b).D(2);
                return Base64.encodeToString(((af) zeVarB.e()).b(), 11);
            } catch (UnsupportedEncodingException | GeneralSecurityException unused5) {
                return Integer.toString(7);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void e(StackTraceElement[] stackTraceElementArr) {
        of ofVarO;
        of ofVarO2;
        if (((Boolean) r.f34166e.f34169c.a(yl.Q3)).booleanValue()) {
            if (this.J.getCount() != 0 || (ofVarO2 = o()) == null) {
                return;
            }
            try {
                ofVarO2.e(stackTraceElementArr);
                return;
            } catch (NullPointerException unused) {
                return;
            }
        }
        if (!j() || (ofVarO = o()) == null) {
            return;
        }
        try {
            ofVarO.e(stackTraceElementArr);
        } catch (NullPointerException unused2) {
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String f(Context context) {
        return k(context);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final void g(View view) {
        of ofVarO = o();
        if (ofVarO != null) {
            try {
                ofVarO.g(view);
            } catch (NullPointerException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String h(Context context, String str, View view) {
        return c(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.of
    public final String i(Context context, View view, Activity activity) {
        ul ulVar = yl.f15204sc;
        r rVar = r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        try {
            if (!((Boolean) wlVar.a(ulVar)).booleanValue()) {
                of ofVarO = o();
                if (((Boolean) wlVar2.a(yl.f15221tc)).booleanValue()) {
                    d0 d0Var = k.C.f33309c;
                    d0.j(view, 2);
                }
                return ofVarO != null ? ofVarO.i(context, view, activity) : "";
            }
            if (!j()) {
                return "";
            }
            of ofVarO2 = o();
            if (((Boolean) wlVar2.a(yl.f15221tc)).booleanValue()) {
                d0 d0Var2 = k.C.f33309c;
                d0.j(view, 2);
            }
            return ofVarO2 != null ? ofVarO2.i(context, view, activity) : "";
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public final boolean j() {
        try {
            this.J.await();
            return true;
        } catch (InterruptedException e10) {
            int i4 = z.f37050b;
            m.g("Interrupted during GADSignals creation.", e10);
            return false;
        }
    }

    public final String k(Context context) {
        of ofVarO;
        if (!j() || (ofVarO = o()) == null) {
            return "";
        }
        m();
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            return ofVarO.f(context);
        } catch (NullPointerException unused) {
            return "";
        }
    }

    public final boolean l() {
        Context context = this.E;
        n6.d dVar = new n6.d(this);
        hx0 hx0Var = new hx0(context, vw0.b(context, this.D), dVar, ((Boolean) r.f34166e.f34169c.a(yl.f15213t3)).booleanValue());
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (hx0.f8825f) {
            try {
                rh rhVarQ = hx0Var.q(1);
                if (rhVarQ == null) {
                    hx0Var.o(4025, jCurrentTimeMillis);
                    return false;
                }
                File fileH = hx0Var.h(rhVarQ.z());
                if (!new File(fileH, "pcam.jar").exists()) {
                    hx0Var.o(4026, jCurrentTimeMillis);
                    return false;
                }
                if (new File(fileH, "pcbc").exists()) {
                    hx0Var.o(5019, jCurrentTimeMillis);
                    return true;
                }
                hx0Var.o(4027, jCurrentTimeMillis);
                return false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m() {
        of ofVarO = o();
        Vector<Object[]> vector = this.f33288a;
        if (vector.isEmpty() || ofVarO == null) {
            return;
        }
        for (Object[] objArr : vector) {
            try {
                int length = objArr.length;
                if (length == 1) {
                    ofVarO.b((MotionEvent) objArr[0]);
                } else if (length == 3) {
                    ofVarO.a(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
                }
            } catch (NullPointerException unused) {
            }
        }
        vector.clear();
    }

    public final void n(boolean z2) {
        String str = this.G.f274a;
        Context context = this.E;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        md mdVarD = nd.D();
        mdVarD.c();
        ((nd) mdVarD.f6964b).F(z2);
        mdVarD.c();
        ((nd) mdVarD.f6964b).E(str);
        nd ndVar = (nd) mdVarD.e();
        b1.p pVar = new b1.p();
        pVar.f1847b = ndVar.z();
        pVar.f1846a = ndVar.A();
        pVar.f1848c = ndVar.B();
        ndVar.C();
        synchronized (pf.class) {
            if (!pf.U) {
                pf.V = System.currentTimeMillis() / 1000;
                pf.S = pf.n(context, pVar.f1846a);
                pf.W = vf.r(context);
                ExecutorService executorService = pf.S.f8637b;
                pf.X = pg.a(context, executorService);
                pf.Y = new e2();
                dl0 dl0Var = new dl0(context, executorService);
                pf.f11636a0 = dl0Var;
                pf.Z = new zq0(context, executorService, (vd) pVar.f1848c, dl0Var);
                pf.U = true;
            }
        }
        this.f33289b.set(new pf(context, pVar));
    }

    public final of o() {
        return ((!this.f33292e || this.f33291d) ? this.K : 1) == 2 ? (of) this.f33290c.get() : (of) this.f33289b.get();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z2;
        try {
            ul ulVar = yl.D4;
            r rVar = r.f34166e;
            if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                this.f33291d = l();
            }
            boolean z8 = this.G.f277d;
            boolean z10 = false;
            if (!((Boolean) rVar.f34169c.a(yl.Q1)).booleanValue() && z8) {
                z10 = true;
            }
            if (((!this.f33292e || this.f33291d) ? this.K : 1) == 1) {
                n(z10);
                if (this.K == 2) {
                    this.C.execute(new bu(4, this, z10));
                }
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    mf mfVarP = p(this.E, this.G, z10, this.I);
                    this.f33290c.set(mfVarP);
                    if (this.f33293f) {
                        synchronized (mfVarP) {
                            z2 = mfVarP.M;
                        }
                        if (!z2) {
                            this.K = 1;
                            n(z10);
                        }
                    }
                } catch (NullPointerException e10) {
                    this.K = 1;
                    n(z10);
                    this.D.c(2031, System.currentTimeMillis() - jCurrentTimeMillis, e10);
                }
            }
            this.J.countDown();
            this.E = null;
            this.G = null;
        } catch (Throwable th2) {
            this.J.countDown();
            this.E = null;
            this.G = null;
            throw th2;
        }
    }
}

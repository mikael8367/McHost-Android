package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import cf.hj;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fe {
    public static final Object j = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object f17181k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f17182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ka.j f17183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ka.j f17184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ka.j f17185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ka.j f17186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ka.j f17187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f17188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile lc f17189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f17190i;

    public fe(Context context, ka.j jVar, ka.j jVar2, ka.j jVar3) {
        this.f17182a = context;
        this.f17184c = jVar;
        this.f17183b = jVar3;
        this.f17185d = jVar2;
        Pattern pattern = re.f17609a;
        v7.n nVar = new v7.n(context);
        nVar.z("phenotype_storage_info");
        nVar.C("storage-info.pb");
        this.f17188g = nVar.D();
        v7.n nVar2 = new v7.n(context);
        nVar2.z("phenotype_storage_info");
        nVar2.C("device-encrypted-storage-info.pb");
        Set set = re.f17612d;
        h.e(set.contains("directboot-files"), "The only supported locations are %s: %s", set, "directboot-files");
        nVar2.f34144b = "directboot-files";
        this.f17190i = nVar2.D();
        this.f17186e = hj.m(new m6(this, 16));
        this.f17187f = hj.m(new lb(jVar, 1));
    }

    public final void a() {
        if (za.i(this.f17182a)) {
            if (TimeUnit.HOURS.toMillis(24L) + c().x() < System.currentTimeMillis()) {
                pa.s0 s0Var = (pa.s0) this.f17184c.get();
                s0Var.getClass();
                ListenableFuture listenableFutureE = pa.m0.e((ListenableFuture) this.f17187f.get());
                int i4 = pa.i0.D;
                pa.m0.g(listenableFutureE instanceof pa.i0 ? (pa.i0) listenableFutureE : new pa.j0(listenableFutureE), new gd(this, 2), s0Var);
                return;
            }
        }
        pa.p0 p0Var = pa.p0.f29868b;
    }

    public final zd b() {
        lc lcVarC = c();
        return new zd(lcVarC.v(), la.g.k(lcVarC.A()), lcVarC.u(), lcVarC.w(), (lcVarC.B() && lcVarC.C().u() == ((long) Build.VERSION.SDK_INT)) ? lcVarC.C().t() : "", la.g.k(lcVarC.y()), la.g.k(lcVarC.z()), lcVarC.t(), lcVarC.E(), lcVarC.D(), lcVarC.F());
    }

    public final lc c() {
        lc lcVarH;
        lc lcVar = this.f17189h;
        if (lcVar != null) {
            return lcVar;
        }
        synchronized (j) {
            lcVarH = this.f17189h;
            if (lcVarH == null) {
                lcVarH = lc.H();
                if (za.i(this.f17182a)) {
                    f2 f2Var = (f2) lcVarH.s(7);
                    x0 x0Var = x0.f17779a;
                    int i4 = n0.f17470a;
                    x0 x0Var2 = x0.f17780b;
                    StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitDiskReads().build());
                    try {
                        InputStream inputStreamD = b1.d(((ne) this.f17185d.get()).b(this.f17188g));
                        try {
                            f1 f1VarA = ((e1) f2Var).a(inputStreamD, x0Var2);
                            if (inputStreamD != null) {
                                inputStreamD.close();
                            }
                            lc lcVar2 = (lc) f1VarA;
                            StrictMode.setThreadPolicy(threadPolicy);
                            lcVarH = lcVar2;
                        } catch (Throwable th2) {
                            if (inputStreamD != null) {
                                try {
                                    inputStreamD.close();
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                }
                            }
                            throw th2;
                        }
                    } catch (IOException unused) {
                        StrictMode.setThreadPolicy(threadPolicy);
                    } catch (Throwable th4) {
                        StrictMode.setThreadPolicy(threadPolicy);
                        throw th4;
                    }
                    this.f17189h = lcVarH;
                }
            }
        }
        return lcVarH;
    }
}

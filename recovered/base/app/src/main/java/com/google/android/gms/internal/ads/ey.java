package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7764a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z7.b0 f7765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final gy f7766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f7768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a8.a f7769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7770g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.google.android.gms.internal.consent_sdk.d f7771h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public se0 f7772i;
    public Boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final AtomicInteger f7773k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AtomicInteger f7774l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dy f7775m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f7776n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ListenableFuture f7777o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final AtomicBoolean f7778p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AtomicBoolean f7779q;

    public ey() {
        z7.b0 b0Var = new z7.b0();
        this.f7765b = b0Var;
        this.f7766c = new gy(v7.p.f34156g.f34162f, b0Var);
        this.f7767d = false;
        this.f7771h = null;
        this.f7772i = null;
        this.j = null;
        this.f7773k = new AtomicInteger(0);
        this.f7774l = new AtomicInteger(0);
        this.f7775m = new dy();
        this.f7776n = new Object();
        this.f7778p = new AtomicBoolean();
        this.f7779q = new AtomicBoolean(false);
    }

    public final com.google.android.gms.internal.consent_sdk.d a() {
        com.google.android.gms.internal.consent_sdk.d dVar;
        synchronized (this.f7764a) {
            dVar = this.f7771h;
        }
        return dVar;
    }

    public final void b(Context context, a8.a aVar, se0 se0Var) {
        com.google.android.gms.internal.consent_sdk.d dVar;
        synchronized (this.f7764a) {
            try {
                if (!this.f7767d) {
                    this.f7768e = context.getApplicationContext();
                    this.f7769f = aVar;
                    u7.k.C.f33313g.i(this.f7766c);
                    this.f7765b.k(this.f7768e);
                    dv.d(this.f7768e, this.f7769f);
                    this.f7772i = se0Var;
                    ul ulVar = yl.Q2;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        dVar = new com.google.android.gms.internal.consent_sdk.d();
                    } else {
                        z7.z.k("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        dVar = null;
                    }
                    this.f7771h = dVar;
                    if (dVar != null) {
                        s80.p(new cy(this).w(), "AppState.registerCsiReporter", ky.f9970h);
                    }
                    Context context2 = this.f7768e;
                    if (((Boolean) rVar.f34169c.a(yl.U9)).booleanValue()) {
                        try {
                            ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new uf(this));
                        } catch (RuntimeException e10) {
                            int i4 = z7.z.f37050b;
                            a8.m.g("Failed to register network callback", e10);
                            this.f7778p.set(true);
                        }
                    }
                    this.f7767d = true;
                    h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.Vf)).booleanValue()) {
            return;
        }
        u7.k.C.f33309c.E(context, aVar.f274a);
    }

    public final Resources c() {
        if (this.f7769f.f277d) {
            return this.f7768e.getResources();
        }
        try {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Fc)).booleanValue()) {
                return cf.th.S(this.f7768e).f21684a.getResources();
            }
            cf.th.S(this.f7768e).f21684a.getResources();
            return null;
        } catch (a8.n e10) {
            int i4 = z7.z.f37050b;
            a8.m.g("Cannot load resource from dynamite apk or local jar", e10);
            return null;
        }
    }

    public final void d(String str, Throwable th2) {
        dv.d(this.f7768e, this.f7769f).b(str, th2);
    }

    public final void e(String str, Throwable th2) {
        dv.d(this.f7768e, this.f7769f).c(th2, str, ((Double) mn.f10655f.o()).floatValue());
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0007, B:6:0x000b, B:8:0x001d, B:10:0x002d, B:13:0x0037, B:14:0x0040), top: B:19:0x0007 }] */
    public final void f(String str, Throwable th2) {
        Context context = this.f7768e;
        a8.a aVar = this.f7769f;
        synchronized (dv.H) {
            try {
                if (dv.J == null) {
                    ul ulVar = yl.Q8;
                    v7.r rVar = v7.r.f34166e;
                    if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                        if (((Boolean) rVar.f34169c.a(yl.P8)).booleanValue()) {
                            dv.J = new mr(10);
                        } else {
                            dv.J = new dv(context, aVar);
                        }
                    } else {
                        dv.J = new mr(10);
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        dv.J.b(str, th2);
    }

    public final z7.b0 g() {
        z7.b0 b0Var;
        synchronized (this.f7764a) {
            b0Var = this.f7765b;
        }
        return b0Var;
    }

    public final ListenableFuture h() {
        if (this.f7768e != null) {
            if (!((Boolean) v7.r.f34166e.f34169c.a(yl.f14893a4)).booleanValue()) {
                synchronized (this.f7776n) {
                    try {
                        ListenableFuture listenableFuture = this.f7777o;
                        if (listenableFuture != null) {
                            return listenableFuture;
                        }
                        ListenableFuture listenableFutureI = ky.f9963a.I(new sf(this, 1));
                        this.f7777o = listenableFutureI;
                        return listenableFutureI;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return r41.f(new ArrayList());
    }

    public final boolean i(Context context) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.U9)).booleanValue()) {
            return this.f7778p.get();
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }
}

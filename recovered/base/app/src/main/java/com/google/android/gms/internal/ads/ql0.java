package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.widget.FrameLayout;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ql0 extends v7.j0 implements n80 {
    public final a8.a C;
    public final se0 D;
    public w40 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f12087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hp0 f12088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f12089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rl0 f12090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v7.e3 f12091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final qq0 f12092f;

    public ql0(Context context, v7.e3 e3Var, String str, hp0 hp0Var, rl0 rl0Var, a8.a aVar, se0 se0Var) {
        this.f12087a = context;
        this.f12088b = hp0Var;
        this.f12091e = e3Var;
        this.f12089c = str;
        this.f12090d = rl0Var;
        this.f12092f = hp0Var.f8724k;
        this.C = aVar;
        this.D = se0Var;
        hp0Var.f8722h.r1(this, hp0Var.f8716b);
    }

    @Override // v7.k0
    public final synchronized v7.a2 B() {
        w8.z.d("getVideoController must be called from the main thread.");
        w40 w40Var = this.E;
        v7.a2 a2VarMo44zza = null;
        if (w40Var == null) {
            return null;
        }
        try {
            a2VarMo44zza = w40Var.f14075p.mo44zza();
        } catch (uq0 unused) {
        }
        return a2VarMo44zza;
    }

    @Override // v7.k0
    public final synchronized void D1(v7.y2 y2Var) {
        try {
            if (j4()) {
                w8.z.d("setVideoOptions must be called on the main UI thread.");
            }
            this.f12092f.f12128d = y2Var;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final synchronized void G0(v7.e3 e3Var) {
        u00 u00Var;
        w8.z.d("setAdSize must be called on the main UI thread.");
        this.f12092f.f12126b = e3Var;
        this.f12091e = e3Var;
        w40 w40Var = this.E;
        if (w40Var != null) {
            FrameLayout frameLayout = this.f12088b.f8720f;
            if (frameLayout != null && (u00Var = w40Var.f14073n) != null) {
                u00Var.f0(y0.a(e3Var));
                frameLayout.setMinimumHeight(e3Var.f34067c);
                frameLayout.setMinimumWidth(e3Var.f34070f);
                w40Var.f14080u = e3Var;
            }
        }
    }

    @Override // v7.k0
    public final void L1(v7.r1 r1Var) {
        if (j4()) {
            w8.z.d("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!r1Var.zzf()) {
                this.D.b();
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f12090d.f12436c.set(r1Var);
    }

    @Override // v7.k0
    public final synchronized long N() {
        u60 u60Var;
        w40 w40Var = this.E;
        return (w40Var == null || (u60Var = w40Var.j) == null) ? this.f12092f.f12144u.get() : u60Var.f13495a.get();
    }

    @Override // v7.k0
    public final synchronized boolean P1(v7.b3 b3Var) {
        v7.e3 e3Var = this.f12091e;
        synchronized (this) {
            qq0 qq0Var = this.f12092f;
            qq0Var.f12126b = e3Var;
            qq0Var.f12140q = this.f12091e.J;
        }
        return i4(b3Var);
        return i4(b3Var);
    }

    @Override // v7.k0
    public final synchronized void W2(fm fmVar) {
        w8.z.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f12088b.f8721g = fmVar;
    }

    @Override // v7.k0
    public final synchronized String a() {
        h70 h70Var;
        w40 w40Var = this.E;
        if (w40Var == null || (h70Var = w40Var.f11931f) == null) {
            return null;
        }
        return h70Var.f8581a;
    }

    @Override // v7.k0
    public final void b4(v7.x xVar) {
        if (j4()) {
            w8.z.d("setAdListener must be called on the main UI thread.");
        }
        this.f12090d.f12434a.set(xVar);
    }

    @Override // v7.k0
    public final synchronized void c0(long j) {
        u60 u60Var;
        this.f12092f.f12144u.set(j);
        w40 w40Var = this.E;
        if (w40Var == null || (u60Var = w40Var.j) == null) {
            return;
        }
        u60Var.a(j);
    }

    @Override // v7.k0
    public final synchronized boolean d() {
        w40 w40Var = this.E;
        return w40Var != null && w40Var.f11927b.f8759q0;
    }

    @Override // v7.k0
    public final void e3(v7.v0 v0Var) {
        if (j4()) {
            w8.z.d("setAppEventListener must be called on the main UI thread.");
        }
        this.f12090d.k(v0Var);
    }

    @Override // v7.k0
    public final v7.v0 g() {
        v7.v0 v0Var;
        rl0 rl0Var = this.f12090d;
        synchronized (rl0Var) {
            v0Var = (v7.v0) rl0Var.f12435b.get();
        }
        return v0Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // v7.k0
    public final synchronized void h() {
        try {
            if (((Boolean) an.f6282e.o()).booleanValue()) {
                ul ulVar = yl.Uc;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    if (this.C.f276c < ((Integer) rVar.f34169c.a(yl.Zc)).intValue()) {
                        w8.z.d("destroy must be called on the main UI thread.");
                    }
                } else {
                    w8.z.d("destroy must be called on the main UI thread.");
                }
            } else {
                w8.z.d("destroy must be called on the main UI thread.");
            }
            w40 w40Var = this.E;
            if (w40Var != null) {
                w70 w70Var = w40Var.f11928c;
                w70Var.getClass();
                w70Var.v1(new cv(null));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final synchronized void h2(boolean z2) {
        try {
            if (j4()) {
                w8.z.d("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.f12092f.f12129e = z2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final synchronized String i() {
        return this.f12089c;
    }

    public final synchronized boolean i4(v7.b3 b3Var) {
        try {
            if (j4()) {
                w8.z.d("loadAd must be called on the main UI thread.");
            }
            z7.d0 d0Var = u7.k.C.f33309c;
            Context context = this.f12087a;
            if (!z7.d0.h(context) || b3Var.O != null) {
                iz.s(context, b3Var.f34029f);
                return this.f12088b.a(b3Var, this.f12089c, null, new ry0(this, 26));
            }
            int i4 = z7.z.f37050b;
            a8.m.c("Failed to load the ad because app ID is missing.");
            rl0 rl0Var = this.f12090d;
            if (rl0Var != null) {
                rl0Var.m(s80.M(4, null, null));
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    public final boolean j4() {
        boolean z2;
        if (((Boolean) an.f6283f.o()).booleanValue()) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        return this.C.f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.Yc)).intValue() || !z2;
    }

    @Override // v7.k0
    public final void k0(v7.u uVar) {
        if (j4()) {
            w8.z.d("setAdListener must be called on the main UI thread.");
        }
        tl0 tl0Var = this.f12088b.f8719e;
        synchronized (tl0Var) {
            tl0Var.f13274a = uVar;
        }
    }

    @Override // v7.k0
    public final void k2() {
        w8.z.d("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final synchronized void o3(v7.y0 y0Var) {
        w8.z.d("setCorrelationIdProvider must be called on the main UI thread");
        this.f12092f.f12147x = y0Var;
    }

    @Override // v7.k0
    public final v7.x p() {
        return this.f12090d.f();
    }

    @Override // v7.k0
    public final synchronized boolean s() {
        return this.f12088b.b();
    }

    @Override // v7.k0
    public final e9.a zza() {
        if (j4()) {
            w8.z.d("getAdFrame must be called on the main UI thread.");
        }
        return new e9.b(this.f12088b.f8720f);
    }

    @Override // v7.k0
    public final boolean zzc() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // v7.k0
    public final synchronized void zze() {
        try {
            if (((Boolean) an.f6284g.o()).booleanValue()) {
                ul ulVar = yl.Vc;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    if (this.C.f276c < ((Integer) rVar.f34169c.a(yl.Zc)).intValue()) {
                        w8.z.d("pause must be called on the main UI thread.");
                    }
                } else {
                    w8.z.d("pause must be called on the main UI thread.");
                }
            } else {
                w8.z.d("pause must be called on the main UI thread.");
            }
            w40 w40Var = this.E;
            if (w40Var != null) {
                w70 w70Var = w40Var.f11928c;
                w70Var.getClass();
                w70Var.v1(new rl(null, 1));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003d, B:15:0x0041, B:12:0x0038), top: B:22:0x0001 }] */
    @Override // v7.k0
    public final synchronized void zzf() {
        try {
            if (((Boolean) an.f6285h.o()).booleanValue()) {
                ul ulVar = yl.Tc;
                v7.r rVar = v7.r.f34166e;
                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                    if (this.C.f276c < ((Integer) rVar.f34169c.a(yl.Zc)).intValue()) {
                        w8.z.d("resume must be called on the main UI thread.");
                    }
                } else {
                    w8.z.d("resume must be called on the main UI thread.");
                }
            } else {
                w8.z.d("resume must be called on the main UI thread.");
            }
            w40 w40Var = this.E;
            if (w40Var != null) {
                w70 w70Var = w40Var.f11928c;
                w70Var.getClass();
                w70Var.v1(new pv0(null));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final Bundle zzj() {
        w8.z.d("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // v7.k0
    public final synchronized void zzl() {
        w8.z.d("recordManualImpression must be called on the main UI thread.");
        w40 w40Var = this.E;
        if (w40Var != null) {
            w90 w90Var = w40Var.f14077r;
            synchronized (w90Var) {
                w90Var.v1(o90.C);
            }
        }
    }

    @Override // v7.k0
    public final synchronized v7.e3 zzm() {
        w8.z.d("getAdSize must be called on the main UI thread.");
        w40 w40Var = this.E;
        if (w40Var != null) {
            return bp1.n(this.f12087a, Collections.singletonList(w40Var.c()));
        }
        return this.f12092f.f12126b;
    }

    @Override // v7.k0
    public final synchronized String zzr() {
        h70 h70Var;
        w40 w40Var = this.E;
        if (w40Var == null || (h70Var = w40Var.f11931f) == null) {
            return null;
        }
        return h70Var.f8581a;
    }

    @Override // v7.k0
    public final synchronized v7.w1 zzs() {
        w40 w40Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue() && (w40Var = this.E) != null) {
            return w40Var.f11931f;
        }
        return null;
    }

    @Override // v7.k0
    public final void I0() {
    }

    @Override // v7.k0
    public final void q() {
    }

    @Override // v7.k0
    public final void zzk() {
    }

    @Override // v7.k0
    public final void zzo() {
    }

    @Override // v7.k0
    public final void zzp() {
    }

    @Override // v7.k0
    public final void M2(yv yvVar) {
    }

    @Override // v7.k0
    public final void R1(v7.h3 h3Var) {
    }

    @Override // v7.k0
    public final void U2(String str) {
    }

    @Override // v7.k0
    public final void V(boolean z2) {
    }

    @Override // v7.k0
    public final void Z1(v7.a1 a1Var) {
    }

    @Override // v7.k0
    public final void g2(bj bjVar) {
    }

    @Override // v7.k0
    public final void h0(e9.a aVar) {
    }

    @Override // v7.k0
    public final void R3(v7.b3 b3Var, v7.a0 a0Var) {
    }
}

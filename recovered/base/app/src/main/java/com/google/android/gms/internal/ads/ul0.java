package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ul0 extends v7.j0 {
    public final yp0 C;
    public final qf D;
    public final se0 E;
    public ea0 F;
    public boolean G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7.e3 f13613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wp0 f13615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f13616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.a f13617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rl0 f13618f;

    public ul0(Context context, v7.e3 e3Var, String str, wp0 wp0Var, rl0 rl0Var, yp0 yp0Var, a8.a aVar, qf qfVar, se0 se0Var) {
        this.f13613a = e3Var;
        this.f13616d = str;
        this.f13614b = context;
        this.f13615c = wp0Var;
        this.f13618f = rl0Var;
        this.C = yp0Var;
        this.f13617e = aVar;
        ul ulVar = yl.f15292y1;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.G = ((Boolean) rVar.f34169c.a(yl.f15276x1)).booleanValue();
        } else {
            this.G = true;
        }
        this.D = qfVar;
        this.E = se0Var;
    }

    @Override // v7.k0
    public final v7.a2 B() {
        return null;
    }

    @Override // v7.k0
    public final void L1(v7.r1 r1Var) {
        w8.z.d("setPaidEventListener must be called on the main UI thread.");
        try {
            if (!r1Var.zzf()) {
                this.E.b();
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f13618f.f12436c.set(r1Var);
    }

    @Override // v7.k0
    public final void M2(yv yvVar) {
        this.C.f15354e.set(yvVar);
    }

    @Override // v7.k0
    public final synchronized long N() {
        u60 u60Var;
        ea0 ea0Var = this.F;
        if (ea0Var == null || (u60Var = ea0Var.j) == null) {
            return 0L;
        }
        return u60Var.f13495a.get();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    @Override // v7.k0
    public final synchronized boolean P1(v7.b3 b3Var) {
        boolean z2;
        try {
            int i4 = 1;
            if (!b3Var.f()) {
                if (((Boolean) an.f6286i.o()).booleanValue()) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else {
                    z2 = false;
                }
                if (this.f13617e.f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.Yc)).intValue() || !z2) {
                    w8.z.d("loadAd must be called on the main UI thread.");
                }
            }
            z7.d0 d0Var = u7.k.C.f33309c;
            Context context = this.f13614b;
            if (z7.d0.h(context) && b3Var.O == null) {
                int i10 = z7.z.f37050b;
                a8.m.c("Failed to load the ad because app ID is missing.");
                rl0 rl0Var = this.f13618f;
                if (rl0Var != null) {
                    rl0Var.m(s80.M(4, null, null));
                }
            } else if (!i4()) {
                iz.s(context, b3Var.f34029f);
                this.F = null;
                return this.f13615c.a(b3Var, this.f13616d, new up0(this.f13613a), new fl0(this, i4));
            }
            return false;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // v7.k0
    public final void R3(v7.b3 b3Var, v7.a0 a0Var) {
        this.f13618f.f12437d.set(a0Var);
        P1(b3Var);
    }

    @Override // v7.k0
    public final synchronized void V(boolean z2) {
        w8.z.d("setImmersiveMode must be called on the main UI thread.");
        this.G = z2;
    }

    @Override // v7.k0
    public final synchronized void W2(fm fmVar) {
        w8.z.d("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f13615c.f14283f = fmVar;
    }

    @Override // v7.k0
    public final void Z1(v7.a1 a1Var) {
        this.f13618f.f12438e.set(a1Var);
    }

    @Override // v7.k0
    public final synchronized String a() {
        h70 h70Var;
        ea0 ea0Var = this.F;
        if (ea0Var == null || (h70Var = ea0Var.f11931f) == null) {
            return null;
        }
        return h70Var.f8581a;
    }

    @Override // v7.k0
    public final void b4(v7.x xVar) {
        w8.z.d("setAdListener must be called on the main UI thread.");
        this.f13618f.f12434a.set(xVar);
    }

    @Override // v7.k0
    public final synchronized void c0(long j) {
        u60 u60Var;
        ea0 ea0Var = this.F;
        if (ea0Var == null || (u60Var = ea0Var.j) == null) {
            return;
        }
        u60Var.a(j);
    }

    @Override // v7.k0
    public final synchronized boolean d() {
        return false;
    }

    @Override // v7.k0
    public final void e3(v7.v0 v0Var) {
        w8.z.d("setAppEventListener must be called on the main UI thread.");
        this.f13618f.k(v0Var);
    }

    @Override // v7.k0
    public final v7.v0 g() {
        v7.v0 v0Var;
        rl0 rl0Var = this.f13618f;
        synchronized (rl0Var) {
            v0Var = (v7.v0) rl0Var.f12435b.get();
        }
        return v0Var;
    }

    @Override // v7.k0
    public final synchronized void h() {
        w8.z.d("destroy must be called on the main UI thread.");
        ea0 ea0Var = this.F;
        if (ea0Var != null) {
            w70 w70Var = ea0Var.f11928c;
            w70Var.getClass();
            w70Var.v1(new cv(null));
        }
    }

    @Override // v7.k0
    public final synchronized void h0(e9.a aVar) {
        if (this.F == null) {
            int i4 = z7.z.f37050b;
            a8.m.f("Interstitial can not be shown before loaded.");
            this.f13618f.e(s80.M(9, null, null));
        } else {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.P3)).booleanValue()) {
                this.D.f12042b.e(new Throwable().getStackTrace());
            }
            this.F.c((Activity) e9.b.G1(aVar), this.G);
        }
    }

    @Override // v7.k0
    public final synchronized String i() {
        return this.f13616d;
    }

    public final synchronized boolean i4() {
        ea0 ea0Var = this.F;
        return (ea0Var == null || ea0Var.f7599p.f15554b.get()) ? false : true;
    }

    @Override // v7.k0
    public final void k2() {
        w8.z.d("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // v7.k0
    public final v7.x p() {
        return this.f13618f.f();
    }

    @Override // v7.k0
    public final synchronized boolean s() {
        return this.f13615c.b();
    }

    @Override // v7.k0
    public final e9.a zza() {
        return null;
    }

    @Override // v7.k0
    public final synchronized boolean zzc() {
        w8.z.d("isLoaded must be called on the main UI thread.");
        return i4();
    }

    @Override // v7.k0
    public final synchronized void zze() {
        w8.z.d("pause must be called on the main UI thread.");
        ea0 ea0Var = this.F;
        if (ea0Var != null) {
            w70 w70Var = ea0Var.f11928c;
            w70Var.getClass();
            w70Var.v1(new rl(null, 1));
        }
    }

    @Override // v7.k0
    public final synchronized void zzf() {
        w8.z.d("resume must be called on the main UI thread.");
        ea0 ea0Var = this.F;
        if (ea0Var != null) {
            w70 w70Var = ea0Var.f11928c;
            w70Var.getClass();
            w70Var.v1(new pv0(null));
        }
    }

    @Override // v7.k0
    public final Bundle zzj() {
        w8.z.d("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // v7.k0
    public final synchronized void zzk() {
        w8.z.d("showInterstitial must be called on the main UI thread.");
        if (this.F == null) {
            int i4 = z7.z.f37050b;
            a8.m.f("Interstitial can not be shown before loaded.");
            this.f13618f.e(s80.M(9, null, null));
        } else {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.P3)).booleanValue()) {
                this.D.f12042b.e(new Throwable().getStackTrace());
            }
            this.F.c(null, this.G);
        }
    }

    @Override // v7.k0
    public final v7.e3 zzm() {
        return null;
    }

    @Override // v7.k0
    public final synchronized String zzr() {
        h70 h70Var;
        ea0 ea0Var = this.F;
        if (ea0Var == null || (h70Var = ea0Var.f11931f) == null) {
            return null;
        }
        return h70Var.f8581a;
    }

    @Override // v7.k0
    public final synchronized v7.w1 zzs() {
        ea0 ea0Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue() && (ea0Var = this.F) != null) {
            return ea0Var.f11931f;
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
    public final void zzl() {
    }

    @Override // v7.k0
    public final void zzo() {
    }

    @Override // v7.k0
    public final void zzp() {
    }

    @Override // v7.k0
    public final void D1(v7.y2 y2Var) {
    }

    @Override // v7.k0
    public final void G0(v7.e3 e3Var) {
    }

    @Override // v7.k0
    public final void R1(v7.h3 h3Var) {
    }

    @Override // v7.k0
    public final void U2(String str) {
    }

    @Override // v7.k0
    public final void g2(bj bjVar) {
    }

    @Override // v7.k0
    public final void h2(boolean z2) {
    }

    @Override // v7.k0
    public final void k0(v7.u uVar) {
    }

    @Override // v7.k0
    public final void o3(v7.y0 y0Var) {
    }
}

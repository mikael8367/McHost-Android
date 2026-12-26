package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nl0 extends v7.j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v7.x f10928b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f10929c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w40 f10930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f10931e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final se0 f10932f;

    public nl0(Context context, v7.x xVar, rq0 rq0Var, w40 w40Var, se0 se0Var) {
        this.f10927a = context;
        this.f10928b = xVar;
        this.f10929c = rq0Var;
        this.f10930d = w40Var;
        this.f10932f = se0Var;
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.removeAllViews();
        View view = w40Var.f14072m;
        z7.d0 d0Var = u7.k.C.f33309c;
        frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setMinimumHeight(zzm().f34067c);
        frameLayout.setMinimumWidth(zzm().f34070f);
        this.f10931e = frameLayout;
    }

    @Override // v7.k0
    public final v7.a2 B() {
        w40 w40Var = this.f10930d;
        w40Var.getClass();
        try {
            return w40Var.f14075p.mo44zza();
        } catch (uq0 unused) {
            return null;
        }
    }

    @Override // v7.k0
    public final void D1(v7.y2 y2Var) {
        int i4 = z7.z.f37050b;
        a8.m.e("setVideoOptions is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final void G0(v7.e3 e3Var) {
        FrameLayout frameLayout;
        u00 u00Var;
        w8.z.d("setAdSize must be called on the main UI thread.");
        w40 w40Var = this.f10930d;
        if (w40Var == null || (frameLayout = this.f10931e) == null || (u00Var = w40Var.f14073n) == null) {
            return;
        }
        u00Var.f0(y0.a(e3Var));
        frameLayout.setMinimumHeight(e3Var.f34067c);
        frameLayout.setMinimumWidth(e3Var.f34070f);
        w40Var.f14080u = e3Var;
    }

    @Override // v7.k0
    public final void L1(v7.r1 r1Var) {
        if (!((Boolean) v7.r.f34166e.f34169c.a(yl.td)).booleanValue()) {
            int i4 = z7.z.f37050b;
            a8.m.e("setOnPaidEventListener is not supported in Ad Manager AdView returned by AdLoader.");
            return;
        }
        rl0 rl0Var = this.f10929c.f12489c;
        if (rl0Var != null) {
            try {
                if (!r1Var.zzf()) {
                    this.f10932f.b();
                }
            } catch (RemoteException e10) {
                int i10 = z7.z.f37050b;
                a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
            }
            rl0Var.f12436c.set(r1Var);
        }
    }

    @Override // v7.k0
    public final long N() {
        u60 u60Var;
        w40 w40Var = this.f10930d;
        if (w40Var == null || (u60Var = w40Var.j) == null) {
            return 0L;
        }
        return u60Var.f13495a.get();
    }

    @Override // v7.k0
    public final boolean P1(v7.b3 b3Var) {
        int i4 = z7.z.f37050b;
        a8.m.e("loadAd is not supported for an Ad Manager AdView returned from AdLoader.");
        return false;
    }

    @Override // v7.k0
    public final void W2(fm fmVar) {
        int i4 = z7.z.f37050b;
        a8.m.e("setOnCustomRenderedAdLoadedListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final String a() {
        h70 h70Var = this.f10930d.f11931f;
        if (h70Var != null) {
            return h70Var.f8581a;
        }
        return null;
    }

    @Override // v7.k0
    public final void b4(v7.x xVar) {
        int i4 = z7.z.f37050b;
        a8.m.e("setAdListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final void c0(long j) {
        u60 u60Var = this.f10930d.j;
        if (u60Var != null) {
            u60Var.a(j);
        }
    }

    @Override // v7.k0
    public final boolean d() {
        w40 w40Var = this.f10930d;
        return w40Var != null && w40Var.f11927b.f8759q0;
    }

    @Override // v7.k0
    public final void e3(v7.v0 v0Var) {
        rl0 rl0Var = this.f10929c.f12489c;
        if (rl0Var != null) {
            rl0Var.k(v0Var);
        }
    }

    @Override // v7.k0
    public final v7.v0 g() {
        return this.f10929c.f12500o;
    }

    @Override // v7.k0
    public final void h() {
        w8.z.d("destroy must be called on the main UI thread.");
        w70 w70Var = this.f10930d.f11928c;
        w70Var.getClass();
        w70Var.v1(new cv(null));
    }

    @Override // v7.k0
    public final void h2(boolean z2) {
        int i4 = z7.z.f37050b;
        a8.m.e("setManualImpressionsEnabled is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final String i() {
        return this.f10929c.f12493g;
    }

    @Override // v7.k0
    public final void k0(v7.u uVar) {
        int i4 = z7.z.f37050b;
        a8.m.e("setAdClickListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final void k2() {
        int i4 = z7.z.f37050b;
        a8.m.e("setAdMetadataListener is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final void o3(v7.y0 y0Var) {
        int i4 = z7.z.f37050b;
        a8.m.e("setCorrelationIdProvider is not supported in Ad Manager AdView returned by AdLoader.");
    }

    @Override // v7.k0
    public final v7.x p() {
        return this.f10928b;
    }

    @Override // v7.k0
    public final boolean s() {
        return false;
    }

    @Override // v7.k0
    public final e9.a zza() {
        return new e9.b(this.f10931e);
    }

    @Override // v7.k0
    public final boolean zzc() {
        return false;
    }

    @Override // v7.k0
    public final void zze() {
        w8.z.d("destroy must be called on the main UI thread.");
        w70 w70Var = this.f10930d.f11928c;
        w70Var.getClass();
        w70Var.v1(new rl(null, 1));
    }

    @Override // v7.k0
    public final void zzf() {
        w8.z.d("destroy must be called on the main UI thread.");
        w70 w70Var = this.f10930d.f11928c;
        w70Var.getClass();
        w70Var.v1(new pv0(null));
    }

    @Override // v7.k0
    public final Bundle zzj() {
        int i4 = z7.z.f37050b;
        a8.m.e("getAdMetadata is not supported in Ad Manager AdView returned by AdLoader.");
        return new Bundle();
    }

    @Override // v7.k0
    public final void zzl() {
        w90 w90Var = this.f10930d.f14077r;
        synchronized (w90Var) {
            w90Var.v1(o90.C);
        }
    }

    @Override // v7.k0
    public final v7.e3 zzm() {
        w8.z.d("getAdSize must be called on the main UI thread.");
        return bp1.n(this.f10927a, Collections.singletonList(this.f10930d.c()));
    }

    @Override // v7.k0
    public final String zzr() {
        h70 h70Var = this.f10930d.f11931f;
        if (h70Var != null) {
            return h70Var.f8581a;
        }
        return null;
    }

    @Override // v7.k0
    public final v7.w1 zzs() {
        return this.f10930d.f11931f;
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

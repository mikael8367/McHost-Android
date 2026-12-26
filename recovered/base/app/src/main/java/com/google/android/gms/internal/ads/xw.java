package com.google.android.gms.internal.ads;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xw extends lw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qf.g5 f14653a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p7.o f14654b;

    @Override // com.google.android.gms.internal.ads.mw
    public final void Y0(gw gwVar) {
        p7.o oVar = this.f14654b;
        if (oVar != null) {
            oVar.b(new mr(12));
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void y3(v7.z1 z1Var) {
        qf.g5 g5Var = this.f14653a;
        if (g5Var != null) {
            u8.m mVarE = z1Var.e();
            qf.h5 h5Var = g5Var.f30664e;
            h5Var.e(new af.h3(mVarE, h5Var, g5Var.f30665f, g5Var.f30663d, g5Var.f30667h, 7));
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zze() {
        qf.g5 g5Var = this.f14653a;
        if (g5Var != null) {
            g5Var.getClass();
            a8.g gVar = ff.f.f21752a;
            ff.f.a(ff.b.f21739b, ff.d.f21749e, ff.a.f21732a);
            Log.d("MChostAds", "rewarded_showed id=" + g5Var.f30663d);
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzf() {
        qf.g5 g5Var = this.f14653a;
        if (g5Var != null) {
            qf.h5 h5Var = g5Var.f30664e;
            h5Var.e(new af.h3(g5Var.f30663d, h5Var, g5Var.f30665f, g5Var.f30666g, g5Var.f30667h, 6));
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzj() {
        qf.g5 g5Var = this.f14653a;
        if (g5Var != null) {
            g5Var.getClass();
            a8.g gVar = ff.f.f21752a;
            ff.f.a(ff.b.f21739b, ff.d.C, ff.a.f21732a);
            Log.d("MChostAds", "rewarded_impression id=" + g5Var.f30663d);
        }
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzk() {
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzh(int i4) {
    }
}

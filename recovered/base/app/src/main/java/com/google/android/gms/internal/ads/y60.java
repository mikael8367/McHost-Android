package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y60 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14774a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final rt1 f14775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rt1 f14776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rt1 f14777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y50 f14778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y50 f14779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f14780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final nt1 f14781h;

    public y60(e20 e20Var, mt1 mt1Var, mt1 mt1Var2, y50 y50Var, y50 y50Var2, mt1 mt1Var3, nt1 nt1Var) {
        this.f14775b = e20Var;
        this.f14776c = mt1Var;
        this.f14777d = mt1Var2;
        this.f14778e = y50Var;
        this.f14779f = y50Var2;
        this.f14780g = mt1Var3;
        this.f14781h = nt1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14774a) {
            case 0:
                return new x60((Context) this.f14775b.zzb(), this.f14779f.a(), (u00) this.f14781h.zzb(), this.f14778e.b(), (b9.a) this.f14776c.zzb(), (se0) this.f14777d.zzb(), (t60) this.f14780g.zzb());
            default:
                return new ne0(((e20) this.f14775b).a(), (yq0) this.f14776c.zzb(), (se0) this.f14777d.zzb(), this.f14778e.b(), this.f14779f.a(), (ji0) this.f14780g.zzb(), (String) this.f14781h.zzb());
        }
    }

    public y60(mt1 mt1Var, y50 y50Var, nt1 nt1Var, y50 y50Var2, mt1 mt1Var2, mt1 mt1Var3, rt1 rt1Var) {
        this.f14775b = mt1Var;
        this.f14779f = y50Var;
        this.f14781h = nt1Var;
        this.f14778e = y50Var2;
        this.f14776c = mt1Var2;
        this.f14777d = mt1Var3;
        this.f14780g = rt1Var;
    }
}

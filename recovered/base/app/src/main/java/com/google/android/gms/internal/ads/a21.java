package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a21 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final mt1 f6104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final mt1 f6105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final mt1 f6106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final rt1 f6107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rt1 f6108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final rt1 f6109g;

    public /* synthetic */ a21(mt1 mt1Var, mt1 mt1Var2, mt1 mt1Var3, mt1 mt1Var4, Object obj, ot1 ot1Var, int i4) {
        this.f6103a = i4;
        this.f6104b = mt1Var;
        this.f6105c = mt1Var2;
        this.f6106d = mt1Var3;
        this.f6107e = mt1Var4;
        this.f6108f = (rt1) obj;
        this.f6109g = ot1Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final /* bridge */ /* synthetic */ Object zzb() {
        switch (this.f6103a) {
            case 0:
                l31 l31Var = (l31) this.f6104b.zzb();
                u21 u21Var = (u21) this.f6105c.zzb();
                d31 d31Var = (d31) this.f6106d.zzb();
                a41 a41Var = (a41) this.f6107e.zzb();
                oz0 oz0Var = (oz0) this.f6108f.zzb();
                bz0 bz0Var = (bz0) this.f6109g.zzb();
                return new i21(l31Var, u21Var, d31Var, a41Var, oz0Var, bz0Var.a0().D(), bz0Var.a0().E(), bz0Var.a0().F());
            default:
                return new p21((jx0) this.f6104b.zzb(), (f31) this.f6105c.zzb(), (l31) this.f6106d.zzb(), (a41) this.f6107e.zzb(), (ExecutorService) this.f6108f.zzb(), (bz0) this.f6109g.zzb());
        }
    }
}

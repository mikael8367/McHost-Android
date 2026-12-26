package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lf0 extends pw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nf0 f10212a;

    public lf0(nf0 nf0Var) {
        this.f10212a = nf0Var;
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void b(v7.z1 z1Var) {
        nf0 nf0Var = this.f10212a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        int i4 = z1Var.f34185a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdFailedToLoad";
        fjVar.f8024d = Integer.valueOf(i4);
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void e(int i4) {
        nf0 nf0Var = this.f10212a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdFailedToLoad";
        fjVar.f8024d = Integer.valueOf(i4);
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.qw
    public final void zze() {
        nf0 nf0Var = this.f10212a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdLoaded";
        wy0Var.n(fjVar);
    }
}

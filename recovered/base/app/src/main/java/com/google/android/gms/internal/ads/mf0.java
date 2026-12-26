package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mf0 extends lw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nf0 f10593a;

    public mf0(nf0 nf0Var) {
        this.f10593a = nf0Var;
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void Y0(gw gwVar) {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onUserEarnedReward";
        fjVar.f8025e = gwVar.zze();
        fjVar.f8026f = Integer.valueOf(gwVar.zzf());
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void y3(v7.z1 z1Var) {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        int i4 = z1Var.f34185a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdFailedToShow";
        fjVar.f8024d = Integer.valueOf(i4);
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zze() {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdOpened";
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzf() {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdClosed";
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzh(int i4) {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onRewardedAdFailedToShow";
        fjVar.f8024d = Integer.valueOf(i4);
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzj() {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdImpression";
        wy0Var.n(fjVar);
    }

    @Override // com.google.android.gms.internal.ads.mw
    public final void zzk() {
        nf0 nf0Var = this.f10593a;
        wy0 wy0Var = nf0Var.f10884b;
        long j = nf0Var.f10883a;
        fj fjVar = new fj("rewarded");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdClicked";
        wy0Var.n(fjVar);
    }
}

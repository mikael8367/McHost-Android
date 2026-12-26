package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jf0 extends v7.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wy0 f9391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kf0 f9392b;

    public jf0(kf0 kf0Var, wy0 wy0Var) {
        this.f9391a = wy0Var;
        this.f9392b = kf0Var;
    }

    @Override // v7.x
    public final void c() {
        long j = this.f9392b.f9814a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdClosed";
        this.f9391a.n(fjVar);
    }

    @Override // v7.x
    public final void f(int i4) {
        long j = this.f9392b.f9814a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdFailedToLoad";
        fjVar.f8024d = Integer.valueOf(i4);
        this.f9391a.n(fjVar);
    }

    @Override // v7.x
    public final void j(v7.z1 z1Var) {
        long j = this.f9392b.f9814a;
        int i4 = z1Var.f34185a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdFailedToLoad";
        fjVar.f8024d = Integer.valueOf(i4);
        this.f9391a.n(fjVar);
    }

    @Override // v7.x
    public final void zze() {
        long j = this.f9392b.f9814a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdLoaded";
        this.f9391a.n(fjVar);
    }

    @Override // v7.x
    public final void zzf() {
        long j = this.f9392b.f9814a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdOpened";
        this.f9391a.n(fjVar);
    }

    @Override // v7.x
    public final void zzg() {
        long j = this.f9392b.f9814a;
        fj fjVar = new fj("interstitial");
        fjVar.f8021a = Long.valueOf(j);
        fjVar.f8023c = "onAdClicked";
        String strA = fjVar.a();
        hq hqVar = (hq) this.f9391a.f14356b;
        Parcel parcelG1 = hqVar.g1();
        parcelG1.writeString(strA);
        hqVar.G1(parcelG1, 1);
    }

    @Override // v7.x
    public final void zzd() {
    }

    @Override // v7.x
    public final void zzh() {
    }

    @Override // v7.x
    public final void zzi() {
    }
}

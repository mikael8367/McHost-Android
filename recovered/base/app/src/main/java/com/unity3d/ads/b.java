package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LoadListener f18811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f18812c;

    public /* synthetic */ b(LoadListener loadListener, Throwable th2, int i4) {
        this.f18810a = i4;
        this.f18811b = loadListener;
        this.f18812c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18810a) {
            case 0:
                InterstitialAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(this.f18811b, this.f18812c);
                break;
            case 1:
                RewardedAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(this.f18811b, this.f18812c);
                break;
            default:
                RewardedOffersAd$Companion$load$1.invokeSuspend$lambda$3$lambda$2(this.f18811b, this.f18812c);
                break;
        }
    }
}

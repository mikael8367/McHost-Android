package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18791b;

    public /* synthetic */ a(Object obj, int i4) {
        this.f18790a = i4;
        this.f18791b = obj;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18790a) {
            case 0:
                return BannerAd$1$1.AnonymousClass2.emit$lambda$0((BannerAd) this.f18791b);
            case 1:
                return InterstitialAd$1$1.AnonymousClass2.emit$lambda$0((InterstitialAd) this.f18791b);
            case 2:
                return RewardedAd$1$1.AnonymousClass2.emit$lambda$0((RewardedAd) this.f18791b);
            default:
                return RewardedOffersAd$1$1.AnonymousClass2.emit$lambda$0((RewardedOffersAd) this.f18791b);
        }
    }
}

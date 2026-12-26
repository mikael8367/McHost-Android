package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IUnityAdsInitializationListener f18852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Throwable f18853c;

    public /* synthetic */ d(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th2, int i4) {
        this.f18851a = i4;
        this.f18852b = iUnityAdsInitializationListener;
        this.f18853c = th2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18851a) {
            case 0:
                UnityAds.initialize$lambda$9$lambda$8$lambda$7(this.f18852b, this.f18853c);
                break;
            default:
                UnityAds.initialize$lambda$4$lambda$3$lambda$2(this.f18852b, this.f18853c);
                break;
        }
    }
}

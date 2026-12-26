package com.unity3d.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IUnityAdsTokenListener f18814b;

    public /* synthetic */ c(IUnityAdsTokenListener iUnityAdsTokenListener, int i4) {
        this.f18813a = i4;
        this.f18814b = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18813a) {
            case 0:
                this.f18814b.onUnityAdsTokenReady(null);
                break;
            default:
                this.f18814b.onUnityAdsTokenReady(null);
                break;
        }
    }
}

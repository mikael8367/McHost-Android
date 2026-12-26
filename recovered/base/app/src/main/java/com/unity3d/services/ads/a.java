package com.unity3d.services.ads;

import com.unity3d.ads.IUnityAdsInitializationListener;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IUnityAdsInitializationListener f18868b;

    public /* synthetic */ a(IUnityAdsInitializationListener iUnityAdsInitializationListener, int i4) {
        this.f18867a = i4;
        this.f18868b = iUnityAdsInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18867a) {
            case 0:
                UnityAdsImplementation.lambda$initialize$0(this.f18868b);
                break;
            default:
                this.f18868b.onInitializationComplete();
                break;
        }
    }
}

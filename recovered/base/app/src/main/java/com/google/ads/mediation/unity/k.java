package com.google.ads.mediation.unity;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.ads.pq;
import com.google.android.gms.internal.ads.wy0;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements IUnityAdsInitializationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c8.b f5867a;

    public k(c8.b bVar) {
        this.f5867a = bVar;
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationComplete() {
        Log.d(UnityMediationAdapter.TAG, "Unity Ads initialized successfully.");
        wy0 wy0Var = (wy0) this.f5867a;
        wy0Var.getClass();
        try {
            ((pq) wy0Var.f14356b).zze();
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }

    @Override // com.unity3d.ads.IUnityAdsInitializationListener
    public final void onInitializationFailed(UnityAds.UnityAdsInitializationError unityAdsInitializationError, String str) {
        u8.m mVarA = c.a(unityAdsInitializationError, "Unity Ads initialization failed: [" + unityAdsInitializationError + "] " + str);
        Log.d(UnityMediationAdapter.TAG, mVarA.toString());
        String string = mVarA.toString();
        wy0 wy0Var = (wy0) this.f5867a;
        wy0Var.getClass();
        try {
            ((pq) wy0Var.f14356b).R2(string);
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }
}

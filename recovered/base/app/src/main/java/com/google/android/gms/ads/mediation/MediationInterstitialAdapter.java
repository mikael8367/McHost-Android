package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import c8.f;
import c8.g;
import c8.q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface MediationInterstitialAdapter extends g {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestInterstitialAd(Context context, q qVar, Bundle bundle, f fVar, Bundle bundle2);

    void showInterstitial();
}

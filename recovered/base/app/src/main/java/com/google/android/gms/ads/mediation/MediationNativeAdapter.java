package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import c8.g;
import c8.s;
import c8.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface MediationNativeAdapter extends g {
    /* synthetic */ void onDestroy();

    /* synthetic */ void onPause();

    /* synthetic */ void onResume();

    void requestNativeAd(Context context, s sVar, Bundle bundle, v vVar, Bundle bundle2);
}

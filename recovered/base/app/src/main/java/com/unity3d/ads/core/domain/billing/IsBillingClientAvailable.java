package com.unity3d.ads.core.domain.billing;

import com.android.billingclient.api.BillingClient;
import vf.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class IsBillingClientAvailable {
    public final boolean invoke() {
        return !(BillingClient.class instanceof h);
    }
}

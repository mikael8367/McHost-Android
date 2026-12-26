package com.android.billingclient.api;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BillingConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5551a;

    public BillingConfig(String str) {
        this.f5551a = new JSONObject(str).optString("countryCode");
    }

    public String getCountryCode() {
        return this.f5551a;
    }
}

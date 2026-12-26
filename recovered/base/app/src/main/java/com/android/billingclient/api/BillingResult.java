package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.e0;
import com.google.android.gms.internal.play_billing.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BillingResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5591c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5592a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5593b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f5594c;

        public BillingResult build() {
            BillingResult billingResult = new BillingResult();
            billingResult.f5589a = this.f5592a;
            billingResult.f5590b = this.f5593b;
            billingResult.f5591c = this.f5594c;
            return billingResult;
        }

        public Builder setDebugMessage(String str) {
            this.f5594c = str;
            return this;
        }

        public Builder setOnPurchasesUpdatedSubResponseCode(int i4) {
            this.f5593b = i4;
            return this;
        }

        public Builder setResponseCode(int i4) {
            this.f5592a = i4;
            return this;
        }
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f5593b = 0;
        builder.f5594c = "";
        return builder;
    }

    public String getDebugMessage() {
        return this.f5591c;
    }

    public int getOnPurchasesUpdatedSubResponseCode() {
        return this.f5590b;
    }

    public int getResponseCode() {
        return this.f5589a;
    }

    public String toString() {
        int i4 = this.f5589a;
        int i10 = x.f18143a;
        e0 e0Var = com.google.android.gms.internal.play_billing.m.f18032c;
        Integer numValueOf = Integer.valueOf(i4);
        return com.google.android.recaptcha.internal.a.l("Response Code: ", (!e0Var.containsKey(numValueOf) ? com.google.android.gms.internal.play_billing.m.RESPONSE_CODE_UNSPECIFIED : (com.google.android.gms.internal.play_billing.m) e0Var.get(numValueOf)).toString(), ", Debug Message: ", this.f5591c);
    }
}

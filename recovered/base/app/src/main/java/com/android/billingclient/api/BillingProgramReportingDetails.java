package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BillingProgramReportingDetails {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5586b;

    public BillingProgramReportingDetails(String str, int i4) {
        this.f5585a = str;
        this.f5586b = i4;
    }

    public int getBillingProgram() {
        return this.f5586b;
    }

    public String getExternalTransactionToken() {
        return this.f5585a;
    }
}

package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class CreateBillingProgramReportingDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BillingProgramReportingDetails f5602b;

    public CreateBillingProgramReportingDetailsResult(BillingResult billingResult, BillingProgramReportingDetails billingProgramReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f5601a = billingResult;
        this.f5602b = billingProgramReportingDetails;
    }

    public static /* synthetic */ CreateBillingProgramReportingDetailsResult copy$default(CreateBillingProgramReportingDetailsResult createBillingProgramReportingDetailsResult, BillingResult billingResult, BillingProgramReportingDetails billingProgramReportingDetails, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = createBillingProgramReportingDetailsResult.f5601a;
        }
        if ((i4 & 2) != 0) {
            billingProgramReportingDetails = createBillingProgramReportingDetailsResult.f5602b;
        }
        return createBillingProgramReportingDetailsResult.copy(billingResult, billingProgramReportingDetails);
    }

    public final BillingResult component1() {
        return this.f5601a;
    }

    public final BillingProgramReportingDetails component2() {
        return this.f5602b;
    }

    public final CreateBillingProgramReportingDetailsResult copy(BillingResult billingResult, BillingProgramReportingDetails billingProgramReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        return new CreateBillingProgramReportingDetailsResult(billingResult, billingProgramReportingDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateBillingProgramReportingDetailsResult)) {
            return false;
        }
        CreateBillingProgramReportingDetailsResult createBillingProgramReportingDetailsResult = (CreateBillingProgramReportingDetailsResult) obj;
        return kotlin.jvm.internal.m.a(this.f5601a, createBillingProgramReportingDetailsResult.f5601a) && kotlin.jvm.internal.m.a(this.f5602b, createBillingProgramReportingDetailsResult.f5602b);
    }

    public final BillingProgramReportingDetails getBillingProgramReportingDetails() {
        return this.f5602b;
    }

    public final BillingResult getBillingResult() {
        return this.f5601a;
    }

    public int hashCode() {
        int iHashCode = this.f5601a.hashCode() * 31;
        BillingProgramReportingDetails billingProgramReportingDetails = this.f5602b;
        return iHashCode + (billingProgramReportingDetails == null ? 0 : billingProgramReportingDetails.hashCode());
    }

    public String toString() {
        return "CreateBillingProgramReportingDetailsResult(billingResult=" + this.f5601a + ", billingProgramReportingDetails=" + this.f5602b + ")";
    }
}

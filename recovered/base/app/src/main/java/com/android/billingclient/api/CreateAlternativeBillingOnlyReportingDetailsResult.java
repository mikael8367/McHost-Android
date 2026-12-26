package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class CreateAlternativeBillingOnlyReportingDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AlternativeBillingOnlyReportingDetails f5600b;

    public CreateAlternativeBillingOnlyReportingDetailsResult(BillingResult billingResult, AlternativeBillingOnlyReportingDetails alternativeBillingOnlyReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f5599a = billingResult;
        this.f5600b = alternativeBillingOnlyReportingDetails;
    }

    public static /* synthetic */ CreateAlternativeBillingOnlyReportingDetailsResult copy$default(CreateAlternativeBillingOnlyReportingDetailsResult createAlternativeBillingOnlyReportingDetailsResult, BillingResult billingResult, AlternativeBillingOnlyReportingDetails alternativeBillingOnlyReportingDetails, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = createAlternativeBillingOnlyReportingDetailsResult.f5599a;
        }
        if ((i4 & 2) != 0) {
            alternativeBillingOnlyReportingDetails = createAlternativeBillingOnlyReportingDetailsResult.f5600b;
        }
        return createAlternativeBillingOnlyReportingDetailsResult.copy(billingResult, alternativeBillingOnlyReportingDetails);
    }

    public final BillingResult component1() {
        return this.f5599a;
    }

    public final AlternativeBillingOnlyReportingDetails component2() {
        return this.f5600b;
    }

    public final CreateAlternativeBillingOnlyReportingDetailsResult copy(BillingResult billingResult, AlternativeBillingOnlyReportingDetails alternativeBillingOnlyReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        return new CreateAlternativeBillingOnlyReportingDetailsResult(billingResult, alternativeBillingOnlyReportingDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateAlternativeBillingOnlyReportingDetailsResult)) {
            return false;
        }
        CreateAlternativeBillingOnlyReportingDetailsResult createAlternativeBillingOnlyReportingDetailsResult = (CreateAlternativeBillingOnlyReportingDetailsResult) obj;
        return kotlin.jvm.internal.m.a(this.f5599a, createAlternativeBillingOnlyReportingDetailsResult.f5599a) && kotlin.jvm.internal.m.a(this.f5600b, createAlternativeBillingOnlyReportingDetailsResult.f5600b);
    }

    public final AlternativeBillingOnlyReportingDetails getAlternativeBillingOnlyReportingDetails() {
        return this.f5600b;
    }

    public final BillingResult getBillingResult() {
        return this.f5599a;
    }

    public int hashCode() {
        int iHashCode = this.f5599a.hashCode() * 31;
        AlternativeBillingOnlyReportingDetails alternativeBillingOnlyReportingDetails = this.f5600b;
        return iHashCode + (alternativeBillingOnlyReportingDetails == null ? 0 : alternativeBillingOnlyReportingDetails.hashCode());
    }

    public String toString() {
        return "CreateAlternativeBillingOnlyReportingDetailsResult(billingResult=" + this.f5599a + ", alternativeBillingOnlyReportingDetails=" + this.f5600b + ")";
    }
}

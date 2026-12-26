package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class CreateExternalOfferReportingDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExternalOfferReportingDetails f5604b;

    public CreateExternalOfferReportingDetailsResult(BillingResult billingResult, ExternalOfferReportingDetails externalOfferReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f5603a = billingResult;
        this.f5604b = externalOfferReportingDetails;
    }

    public static /* synthetic */ CreateExternalOfferReportingDetailsResult copy$default(CreateExternalOfferReportingDetailsResult createExternalOfferReportingDetailsResult, BillingResult billingResult, ExternalOfferReportingDetails externalOfferReportingDetails, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = createExternalOfferReportingDetailsResult.f5603a;
        }
        if ((i4 & 2) != 0) {
            externalOfferReportingDetails = createExternalOfferReportingDetailsResult.f5604b;
        }
        return createExternalOfferReportingDetailsResult.copy(billingResult, externalOfferReportingDetails);
    }

    public final BillingResult component1() {
        return this.f5603a;
    }

    public final ExternalOfferReportingDetails component2() {
        return this.f5604b;
    }

    public final CreateExternalOfferReportingDetailsResult copy(BillingResult billingResult, ExternalOfferReportingDetails externalOfferReportingDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        return new CreateExternalOfferReportingDetailsResult(billingResult, externalOfferReportingDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CreateExternalOfferReportingDetailsResult)) {
            return false;
        }
        CreateExternalOfferReportingDetailsResult createExternalOfferReportingDetailsResult = (CreateExternalOfferReportingDetailsResult) obj;
        return kotlin.jvm.internal.m.a(this.f5603a, createExternalOfferReportingDetailsResult.f5603a) && kotlin.jvm.internal.m.a(this.f5604b, createExternalOfferReportingDetailsResult.f5604b);
    }

    public final BillingResult getBillingResult() {
        return this.f5603a;
    }

    public final ExternalOfferReportingDetails getExternalOfferReportingDetails() {
        return this.f5604b;
    }

    public int hashCode() {
        int iHashCode = this.f5603a.hashCode() * 31;
        ExternalOfferReportingDetails externalOfferReportingDetails = this.f5604b;
        return iHashCode + (externalOfferReportingDetails == null ? 0 : externalOfferReportingDetails.hashCode());
    }

    public String toString() {
        return "CreateExternalOfferReportingDetailsResult(billingResult=" + this.f5603a + ", externalOfferReportingDetails=" + this.f5604b + ")";
    }
}

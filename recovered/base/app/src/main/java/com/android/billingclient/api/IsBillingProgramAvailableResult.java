package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class IsBillingProgramAvailableResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BillingProgramAvailabilityDetails f5626b;

    public IsBillingProgramAvailableResult(BillingResult billingResult, BillingProgramAvailabilityDetails billingProgramAvailabilityDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        kotlin.jvm.internal.m.f(billingProgramAvailabilityDetails, "billingProgramAvailabilityDetails");
        this.f5625a = billingResult;
        this.f5626b = billingProgramAvailabilityDetails;
    }

    public static /* synthetic */ IsBillingProgramAvailableResult copy$default(IsBillingProgramAvailableResult isBillingProgramAvailableResult, BillingResult billingResult, BillingProgramAvailabilityDetails billingProgramAvailabilityDetails, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = isBillingProgramAvailableResult.f5625a;
        }
        if ((i4 & 2) != 0) {
            billingProgramAvailabilityDetails = isBillingProgramAvailableResult.f5626b;
        }
        return isBillingProgramAvailableResult.copy(billingResult, billingProgramAvailabilityDetails);
    }

    public final BillingResult component1() {
        return this.f5625a;
    }

    public final BillingProgramAvailabilityDetails component2() {
        return this.f5626b;
    }

    public final IsBillingProgramAvailableResult copy(BillingResult billingResult, BillingProgramAvailabilityDetails billingProgramAvailabilityDetails) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        kotlin.jvm.internal.m.f(billingProgramAvailabilityDetails, "billingProgramAvailabilityDetails");
        return new IsBillingProgramAvailableResult(billingResult, billingProgramAvailabilityDetails);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IsBillingProgramAvailableResult)) {
            return false;
        }
        IsBillingProgramAvailableResult isBillingProgramAvailableResult = (IsBillingProgramAvailableResult) obj;
        return kotlin.jvm.internal.m.a(this.f5625a, isBillingProgramAvailableResult.f5625a) && kotlin.jvm.internal.m.a(this.f5626b, isBillingProgramAvailableResult.f5626b);
    }

    public final BillingProgramAvailabilityDetails getBillingProgramAvailabilityDetails() {
        return this.f5626b;
    }

    public final BillingResult getBillingResult() {
        return this.f5625a;
    }

    public int hashCode() {
        return this.f5626b.hashCode() + (this.f5625a.hashCode() * 31);
    }

    public String toString() {
        return "IsBillingProgramAvailableResult(billingResult=" + this.f5625a + ", billingProgramAvailabilityDetails=" + this.f5626b + ")";
    }
}

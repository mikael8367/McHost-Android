package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class PurchasesResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5712b;

    public PurchasesResult(BillingResult billingResult, List<? extends Purchase> purchasesList) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        kotlin.jvm.internal.m.f(purchasesList, "purchasesList");
        this.f5711a = billingResult;
        this.f5712b = purchasesList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PurchasesResult copy$default(PurchasesResult purchasesResult, BillingResult billingResult, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = purchasesResult.f5711a;
        }
        if ((i4 & 2) != 0) {
            list = purchasesResult.f5712b;
        }
        return purchasesResult.copy(billingResult, list);
    }

    public final BillingResult component1() {
        return this.f5711a;
    }

    public final List<Purchase> component2() {
        return this.f5712b;
    }

    public final PurchasesResult copy(BillingResult billingResult, List<? extends Purchase> purchasesList) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        kotlin.jvm.internal.m.f(purchasesList, "purchasesList");
        return new PurchasesResult(billingResult, purchasesList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchasesResult)) {
            return false;
        }
        PurchasesResult purchasesResult = (PurchasesResult) obj;
        return kotlin.jvm.internal.m.a(this.f5711a, purchasesResult.f5711a) && kotlin.jvm.internal.m.a(this.f5712b, purchasesResult.f5712b);
    }

    public final BillingResult getBillingResult() {
        return this.f5711a;
    }

    public final List<Purchase> getPurchasesList() {
        return this.f5712b;
    }

    public int hashCode() {
        return this.f5712b.hashCode() + (this.f5711a.hashCode() * 31);
    }

    public String toString() {
        return "PurchasesResult(billingResult=" + this.f5711a + ", purchasesList=" + this.f5712b + ")";
    }
}

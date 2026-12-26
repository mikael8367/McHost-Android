package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ProductDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingResult f5690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5691b;

    public ProductDetailsResult(BillingResult billingResult, List<ProductDetails> list) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        this.f5690a = billingResult;
        this.f5691b = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailsResult copy$default(ProductDetailsResult productDetailsResult, BillingResult billingResult, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            billingResult = productDetailsResult.f5690a;
        }
        if ((i4 & 2) != 0) {
            list = productDetailsResult.f5691b;
        }
        return productDetailsResult.copy(billingResult, list);
    }

    public final BillingResult component1() {
        return this.f5690a;
    }

    public final List<ProductDetails> component2() {
        return this.f5691b;
    }

    public final ProductDetailsResult copy(BillingResult billingResult, List<ProductDetails> list) {
        kotlin.jvm.internal.m.f(billingResult, "billingResult");
        return new ProductDetailsResult(billingResult, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetailsResult)) {
            return false;
        }
        ProductDetailsResult productDetailsResult = (ProductDetailsResult) obj;
        return kotlin.jvm.internal.m.a(this.f5690a, productDetailsResult.f5690a) && kotlin.jvm.internal.m.a(this.f5691b, productDetailsResult.f5691b);
    }

    public final BillingResult getBillingResult() {
        return this.f5690a;
    }

    public final List<ProductDetails> getProductDetailsList() {
        return this.f5691b;
    }

    public int hashCode() {
        int iHashCode = this.f5690a.hashCode() * 31;
        List list = this.f5691b;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ProductDetailsResult(billingResult=" + this.f5690a + ", productDetailsList=" + this.f5691b + ")";
    }
}

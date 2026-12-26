package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class QueryProductDetailsResult {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f5719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f5720b;

    public QueryProductDetailsResult(List list, List list2) {
        this.f5719a = list;
        this.f5720b = list2;
    }

    public static QueryProductDetailsResult create(List<ProductDetails> list, List<UnfetchedProduct> list2) {
        return new QueryProductDetailsResult(list, list2);
    }

    public List<ProductDetails> getProductDetailsList() {
        return this.f5719a;
    }

    public List<UnfetchedProduct> getUnfetchedProductList() {
        return this.f5720b;
    }
}

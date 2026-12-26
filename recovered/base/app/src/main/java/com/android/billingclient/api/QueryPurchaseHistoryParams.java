package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class QueryPurchaseHistoryParams {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5721a;

        public QueryPurchaseHistoryParams build() {
            if (this.f5721a != null) {
                return new QueryPurchaseHistoryParams();
            }
            throw new IllegalArgumentException("Product type must be set");
        }

        public Builder setProductType(String str) {
            this.f5721a = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}

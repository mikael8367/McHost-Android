package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class QueryPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5723b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5725b;

        public QueryPurchasesParams build() {
            String str = this.f5724a;
            if (str == null) {
                throw new IllegalArgumentException("Product type must be set");
            }
            if (!this.f5725b || str.equals("subs")) {
                return new QueryPurchasesParams(this);
            }
            throw new IllegalArgumentException("includeSuspendedSubscriptions is only supported for subscription purchases");
        }

        public Builder includeSuspendedSubscriptions(boolean z2) {
            this.f5725b = z2;
            return this;
        }

        public Builder setProductType(String str) {
            this.f5724a = str;
            return this;
        }
    }

    public /* synthetic */ QueryPurchasesParams(Builder builder) {
        this.f5722a = builder.f5724a;
        this.f5723b = builder.f5725b;
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f5725b = false;
        return builder;
    }

    public boolean getIncludeSuspendedSubscriptions() {
        return this.f5723b;
    }

    public final String zza() {
        return this.f5722a;
    }
}

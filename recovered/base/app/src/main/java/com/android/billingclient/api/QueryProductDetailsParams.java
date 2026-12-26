package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.v;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class QueryProductDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f5713a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v f5714a;

        public QueryProductDetailsParams build() {
            if (this.f5714a != null) {
                return new QueryProductDetailsParams(this);
            }
            throw new IllegalArgumentException("Product list must be set to a non empty list.");
        }

        public Builder setProductList(List<Product> list) {
            if (list == null || list.isEmpty()) {
                throw new IllegalArgumentException("Product list cannot be empty.");
            }
            HashSet hashSet = new HashSet();
            for (Product product : list) {
                if (!"play_pass_subs".equals(product.zzb())) {
                    hashSet.add(product.zzb());
                }
            }
            if (hashSet.size() > 1) {
                throw new IllegalArgumentException("All products should be of the same product type.");
            }
            this.f5714a = v.j(list);
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Product {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f5716b;

        /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
        public static class Builder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f5717a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public String f5718b;

            public Product build() {
                String str = this.f5718b;
                if ("first_party".equals(str)) {
                    throw new IllegalArgumentException("Serialized doc id must be provided for first party products.");
                }
                if (this.f5717a == null) {
                    throw new IllegalArgumentException("Product id must be provided.");
                }
                if (str != null) {
                    return new Product(this);
                }
                throw new IllegalArgumentException("Product type must be provided.");
            }

            public Builder setProductId(String str) {
                this.f5717a = str;
                return this;
            }

            public Builder setProductType(String str) {
                this.f5718b = str;
                return this;
            }
        }

        public /* synthetic */ Product(Builder builder) {
            this.f5715a = builder.f5717a;
            this.f5716b = builder.f5718b;
        }

        public static Builder newBuilder() {
            return new Builder();
        }

        public final String zza() {
            return this.f5715a;
        }

        public final String zzb() {
            return this.f5716b;
        }
    }

    public /* synthetic */ QueryProductDetailsParams(Builder builder) {
        this.f5713a = builder.f5714a;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final v zza() {
        return this.f5713a;
    }

    public final String zzb() {
        return ((Product) this.f5713a.get(0)).zzb();
    }
}

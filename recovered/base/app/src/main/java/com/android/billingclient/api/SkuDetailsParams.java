package com.android.billingclient.api;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class SkuDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f5728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f5729b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f5730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f5731b;

        public SkuDetailsParams build() {
            String str = this.f5730a;
            if (str == null) {
                throw new IllegalArgumentException("SKU type must be set");
            }
            if (this.f5731b == null) {
                throw new IllegalArgumentException("SKU list must be set");
            }
            SkuDetailsParams skuDetailsParams = new SkuDetailsParams();
            skuDetailsParams.f5728a = str;
            skuDetailsParams.f5729b = this.f5731b;
            return skuDetailsParams;
        }

        public Builder setSkusList(List<String> list) {
            this.f5731b = new ArrayList(list);
            return this;
        }

        public Builder setType(String str) {
            this.f5730a = str;
            return this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public String getSkuType() {
        return this.f5728a;
    }

    public List<String> getSkusList() {
        return this.f5729b;
    }
}

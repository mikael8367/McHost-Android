package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class PendingPurchasesParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5635a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f5636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5637b;

        public PendingPurchasesParams build() {
            if (this.f5636a) {
                return new PendingPurchasesParams(this.f5637b);
            }
            throw new IllegalArgumentException("Pending purchases for one-time products must be supported.");
        }

        public Builder enableOneTimeProducts() {
            this.f5636a = true;
            return this;
        }

        public Builder enablePrepaidPlans() {
            this.f5637b = true;
            return this;
        }
    }

    public PendingPurchasesParams(boolean z2) {
        this.f5635a = z2;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}

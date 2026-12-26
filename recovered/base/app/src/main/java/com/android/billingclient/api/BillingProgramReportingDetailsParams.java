package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class BillingProgramReportingDetailsParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5587a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5588a;

        public BillingProgramReportingDetailsParams build() {
            if (this.f5588a != 0) {
                return new BillingProgramReportingDetailsParams(this);
            }
            throw new IllegalArgumentException("Billing program is not specified.");
        }

        public Builder setBillingProgram(int i4) {
            this.f5588a = i4;
            return this;
        }
    }

    public BillingProgramReportingDetailsParams(Builder builder) {
        this.f5587a = builder.f5588a;
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f5588a = 0;
        return builder;
    }

    public int getBillingProgram() {
        return this.f5587a;
    }
}

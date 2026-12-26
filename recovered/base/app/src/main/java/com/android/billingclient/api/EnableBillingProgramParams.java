package com.android.billingclient.api;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class EnableBillingProgramParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeveloperProvidedBillingListener f5617b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public DeveloperProvidedBillingListener f5619b;

        public EnableBillingProgramParams build() {
            return new EnableBillingProgramParams(this);
        }

        public Builder setBillingProgram(int i4) {
            this.f5618a = i4;
            return this;
        }

        public Builder setDeveloperProvidedBillingListener(DeveloperProvidedBillingListener developerProvidedBillingListener) {
            this.f5619b = developerProvidedBillingListener;
            return this;
        }
    }

    public /* synthetic */ EnableBillingProgramParams(Builder builder) {
        this.f5616a = builder.f5618a;
        this.f5617b = builder.f5619b;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public int getBillingProgram() {
        return this.f5616a;
    }

    public DeveloperProvidedBillingListener getDeveloperProvidedBillingListener() {
        return this.f5617b;
    }
}

package com.android.billingclient.api;

import android.net.Uri;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class DeveloperBillingOptionParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5607c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uri f5608a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5609b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5610c;

        public DeveloperBillingOptionParams build() {
            if (this.f5610c == 0) {
                throw new IllegalArgumentException("Billing program is required.");
            }
            Uri uri = this.f5608a;
            if (uri == null || uri.getScheme() != null) {
                return new DeveloperBillingOptionParams(this.f5608a, this.f5609b, this.f5610c);
            }
            throw new IllegalArgumentException("URI must have a scheme.");
        }

        public Builder setBillingProgram(int i4) {
            this.f5610c = i4;
            return this;
        }

        public Builder setLaunchMode(int i4) {
            this.f5609b = i4;
            return this;
        }

        public Builder setLinkUri(Uri uri) {
            this.f5608a = uri;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LaunchMode {
        public static final int CALLER_WILL_LAUNCH_LINK = 2;
        public static final int LAUNCH_IN_EXTERNAL_BROWSER_OR_APP = 1;
        public static final int LAUNCH_MODE_UNSPECIFIED = 0;
    }

    public /* synthetic */ DeveloperBillingOptionParams(Uri uri, int i4, int i10) {
        this.f5605a = uri;
        this.f5606b = i4;
        this.f5607c = i10;
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f5609b = 0;
        builder.f5610c = 0;
        return builder;
    }

    public int getBillingProgram() {
        return this.f5607c;
    }

    public int getLaunchMode() {
        return this.f5606b;
    }

    public Uri getLinkUri() {
        return this.f5605a;
    }
}

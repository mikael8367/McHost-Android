package com.android.billingclient.api;

import android.net.Uri;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class LaunchExternalLinkParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f5627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5630d;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uri f5631a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5632b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5633c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f5634d;

        public LaunchExternalLinkParams build() {
            int i4 = this.f5633c;
            if (i4 == 0) {
                throw new IllegalArgumentException("Link type is required.");
            }
            int i10 = this.f5632b;
            if (i10 == 0) {
                throw new IllegalArgumentException("Launch mode is required.");
            }
            if (i10 != 1 && i4 == 2) {
                throw new IllegalArgumentException("App downloads must launch in an external browser or app.");
            }
            if (this.f5634d == 0) {
                throw new IllegalArgumentException("Billing program is required.");
            }
            Uri uri = this.f5631a;
            if (uri == null) {
                throw new IllegalArgumentException("URI must be set.");
            }
            if (uri.getScheme() != null) {
                return new LaunchExternalLinkParams(this.f5631a, this.f5632b, this.f5633c, this.f5634d);
            }
            throw new IllegalArgumentException("URI must have a scheme.");
        }

        public Builder setBillingProgram(int i4) {
            this.f5634d = i4;
            return this;
        }

        public Builder setLaunchMode(int i4) {
            this.f5632b = i4;
            return this;
        }

        public Builder setLinkType(int i4) {
            this.f5633c = i4;
            return this;
        }

        public Builder setLinkUri(Uri uri) {
            this.f5631a = uri;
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

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    @Retention(RetentionPolicy.SOURCE)
    public @interface LinkType {
        public static final int LINK_TO_APP_DOWNLOAD = 2;
        public static final int LINK_TO_DIGITAL_CONTENT_OFFER = 1;
        public static final int LINK_TYPE_UNSPECIFIED = 0;
    }

    public /* synthetic */ LaunchExternalLinkParams(Uri uri, int i4, int i10, int i11) {
        this.f5627a = uri;
        this.f5628b = i4;
        this.f5629c = i10;
        this.f5630d = i11;
    }

    public static Builder newBuilder() {
        Builder builder = new Builder();
        builder.f5632b = 0;
        builder.f5633c = 0;
        builder.f5634d = 0;
        return builder;
    }

    public int getBillingProgram() {
        return this.f5630d;
    }

    public int getLaunchMode() {
        return this.f5628b;
    }

    public int getLinkType() {
        return this.f5629c;
    }

    public Uri getLinkUri() {
        return this.f5627a;
    }
}

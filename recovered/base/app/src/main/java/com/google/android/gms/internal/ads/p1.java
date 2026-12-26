package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.view.Surface;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m1 f11475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11476d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f11477e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11478f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f11479g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f11480h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11481i = 0;
    public long j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f11482k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f11483l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f11484m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f11485n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f11486o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f11487p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f11488q;

    public p1(Context context) {
        this.f11473a = context;
    }

    public final void a() {
        this.f11486o = -1L;
        this.f11483l = -1L;
        this.f11485n = -9223372036854775807L;
        this.j = 0L;
        this.f11482k = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    public final void b(boolean z2) {
        Surface surface;
        float f10;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f11477e) == null || this.f11481i == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f11476d) {
            float f11 = this.f11478f;
            if (f11 != -1.0f) {
                f10 = f11 * this.f11480h;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z2 || this.f11479g != f10) {
            this.f11479g = f10;
            try {
                this.f11477e.setFrameRate(f10, f10 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : 1);
            } catch (IllegalStateException e10) {
                yv0.I("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    public final void c() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f11477e) == null || this.f11481i == Integer.MIN_VALUE || this.f11479g == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || !surface.isValid()) {
            return;
        }
        this.f11479g = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        try {
            this.f11477e.setFrameRate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0);
        } catch (IllegalStateException e10) {
            yv0.I("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
        }
    }
}

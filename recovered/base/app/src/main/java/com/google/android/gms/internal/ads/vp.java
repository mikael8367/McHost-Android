package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f13960a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13961b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f13962c = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f13963d = new AtomicBoolean(false);

    public final synchronized boolean a(boolean z2) {
        if (!this.f13963d.get()) {
            return z2;
        }
        return this.f13960a;
    }
}

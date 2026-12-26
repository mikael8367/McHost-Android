package com.google.android.gms.internal.ads;

import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class tb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final tb f13197d = new tb(1.0f, 1.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f13198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f13199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13200c;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
    }

    public tb(float f10, float f11) {
        iz.l(f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        iz.l(f11 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f13198a = f10;
        this.f13199b = f11;
        this.f13200c = Math.round(f10 * 1000.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && tb.class == obj.getClass()) {
            tb tbVar = (tb) obj;
            if (this.f13198a == tbVar.f13198a && this.f13199b == tbVar.f13199b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.f13199b) + ((Float.floatToRawIntBits(this.f13198a) + 527) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f13198a), Float.valueOf(this.f13199b)};
        String str = zr0.f15760a;
        return String.format(Locale.US, "PlaybackParameters(speed=%.2f, pitch=%.2f)", objArr);
    }
}

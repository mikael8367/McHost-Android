package com.unity3d.ads.gatewayclient;

import com.google.android.recaptcha.internal.a;
import l.c;
import s.f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RequestPolicy {
    private final int connectTimeout;
    private final int maxDuration;
    private final int overallTimeout;
    private final int readTimeout;
    private final float retryJitterPct;
    private final int retryMaxInterval;
    private final float retryScalingFactor;
    private final int retryWaitBase;
    private final boolean shouldStoreLocally;
    private final int writeTimeout;

    public RequestPolicy(int i4, int i10, int i11, float f10, float f11, int i12, int i13, int i14, int i15, boolean z2) {
        this.maxDuration = i4;
        this.retryMaxInterval = i10;
        this.retryWaitBase = i11;
        this.retryJitterPct = f10;
        this.retryScalingFactor = f11;
        this.connectTimeout = i12;
        this.readTimeout = i13;
        this.writeTimeout = i14;
        this.overallTimeout = i15;
        this.shouldStoreLocally = z2;
    }

    public static /* synthetic */ RequestPolicy copy$default(RequestPolicy requestPolicy, int i4, int i10, int i11, float f10, float f11, int i12, int i13, int i14, int i15, boolean z2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i4 = requestPolicy.maxDuration;
        }
        if ((i16 & 2) != 0) {
            i10 = requestPolicy.retryMaxInterval;
        }
        if ((i16 & 4) != 0) {
            i11 = requestPolicy.retryWaitBase;
        }
        if ((i16 & 8) != 0) {
            f10 = requestPolicy.retryJitterPct;
        }
        if ((i16 & 16) != 0) {
            f11 = requestPolicy.retryScalingFactor;
        }
        if ((i16 & 32) != 0) {
            i12 = requestPolicy.connectTimeout;
        }
        if ((i16 & 64) != 0) {
            i13 = requestPolicy.readTimeout;
        }
        if ((i16 & 128) != 0) {
            i14 = requestPolicy.writeTimeout;
        }
        if ((i16 & 256) != 0) {
            i15 = requestPolicy.overallTimeout;
        }
        if ((i16 & 512) != 0) {
            z2 = requestPolicy.shouldStoreLocally;
        }
        int i17 = i15;
        boolean z8 = z2;
        int i18 = i13;
        int i19 = i14;
        float f12 = f11;
        int i20 = i12;
        return requestPolicy.copy(i4, i10, i11, f10, f12, i20, i18, i19, i17, z8);
    }

    public final int component1() {
        return this.maxDuration;
    }

    public final boolean component10() {
        return this.shouldStoreLocally;
    }

    public final int component2() {
        return this.retryMaxInterval;
    }

    public final int component3() {
        return this.retryWaitBase;
    }

    public final float component4() {
        return this.retryJitterPct;
    }

    public final float component5() {
        return this.retryScalingFactor;
    }

    public final int component6() {
        return this.connectTimeout;
    }

    public final int component7() {
        return this.readTimeout;
    }

    public final int component8() {
        return this.writeTimeout;
    }

    public final int component9() {
        return this.overallTimeout;
    }

    public final RequestPolicy copy(int i4, int i10, int i11, float f10, float f11, int i12, int i13, int i14, int i15, boolean z2) {
        return new RequestPolicy(i4, i10, i11, f10, f11, i12, i13, i14, i15, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestPolicy)) {
            return false;
        }
        RequestPolicy requestPolicy = (RequestPolicy) obj;
        return this.maxDuration == requestPolicy.maxDuration && this.retryMaxInterval == requestPolicy.retryMaxInterval && this.retryWaitBase == requestPolicy.retryWaitBase && Float.compare(this.retryJitterPct, requestPolicy.retryJitterPct) == 0 && Float.compare(this.retryScalingFactor, requestPolicy.retryScalingFactor) == 0 && this.connectTimeout == requestPolicy.connectTimeout && this.readTimeout == requestPolicy.readTimeout && this.writeTimeout == requestPolicy.writeTimeout && this.overallTimeout == requestPolicy.overallTimeout && this.shouldStoreLocally == requestPolicy.shouldStoreLocally;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final int getMaxDuration() {
        return this.maxDuration;
    }

    public final int getOverallTimeout() {
        return this.overallTimeout;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final float getRetryJitterPct() {
        return this.retryJitterPct;
    }

    public final int getRetryMaxInterval() {
        return this.retryMaxInterval;
    }

    public final float getRetryScalingFactor() {
        return this.retryScalingFactor;
    }

    public final int getRetryWaitBase() {
        return this.retryWaitBase;
    }

    public final boolean getShouldStoreLocally() {
        return this.shouldStoreLocally;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        return Boolean.hashCode(this.shouldStoreLocally) + a.u(this.overallTimeout, a.u(this.writeTimeout, a.u(this.readTimeout, a.u(this.connectTimeout, f0.d(this.retryScalingFactor, f0.d(this.retryJitterPct, a.u(this.retryWaitBase, a.u(this.retryMaxInterval, Integer.hashCode(this.maxDuration) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("RequestPolicy(maxDuration=");
        sb2.append(this.maxDuration);
        sb2.append(", retryMaxInterval=");
        sb2.append(this.retryMaxInterval);
        sb2.append(", retryWaitBase=");
        sb2.append(this.retryWaitBase);
        sb2.append(", retryJitterPct=");
        sb2.append(this.retryJitterPct);
        sb2.append(", retryScalingFactor=");
        sb2.append(this.retryScalingFactor);
        sb2.append(", connectTimeout=");
        sb2.append(this.connectTimeout);
        sb2.append(", readTimeout=");
        sb2.append(this.readTimeout);
        sb2.append(", writeTimeout=");
        sb2.append(this.writeTimeout);
        sb2.append(", overallTimeout=");
        sb2.append(this.overallTimeout);
        sb2.append(", shouldStoreLocally=");
        return c.o(sb2, this.shouldStoreLocally, ')');
    }
}

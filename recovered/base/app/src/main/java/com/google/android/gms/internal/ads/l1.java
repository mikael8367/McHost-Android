package com.google.android.gms.internal.ads;

import android.util.Range;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f10004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f10006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Range f10007d;

    public l1() {
        Range range = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d));
        this.f10007d = range;
        this.f10006c = ((Double) range.getUpper()).doubleValue();
        this.f10004a = -9223372036854775807L;
        this.f10005b = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    public final void a(long j, long j10) {
        double dDoubleValue;
        iz.l(j != -9223372036854775807L);
        iz.l(j10 != -9223372036854775807L);
        long j11 = this.f10004a;
        if (j11 != -9223372036854775807L) {
            long j12 = this.f10005b;
            if (j12 == -9223372036854775807L || j == j11) {
                dDoubleValue = ((Double) this.f10007d.getUpper()).doubleValue();
            } else {
                dDoubleValue = (j10 - j12) / (j - j11);
            }
        } else {
            dDoubleValue = ((Double) this.f10007d.getUpper()).doubleValue();
        }
        this.f10006c = (((Double) this.f10007d.clamp(Double.valueOf(dDoubleValue))).doubleValue() * 0.20000000298023224d) + (this.f10006c * 0.800000011920929d);
        this.f10004a = j;
        this.f10005b = j10;
    }

    public final void b(float f10) {
        iz.l(f10 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.f10007d = new Range(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        c();
    }

    public final void c() {
        this.f10006c = ((Double) this.f10007d.getUpper()).doubleValue();
        this.f10004a = -9223372036854775807L;
        this.f10005b = -9223372036854775807L;
    }
}

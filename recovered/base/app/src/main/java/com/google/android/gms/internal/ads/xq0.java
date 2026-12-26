package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xq0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f14618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f14619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ThreadLocal f14621d = new ThreadLocal();

    public xq0() {
        b(0L);
    }

    public final synchronized long a() {
        long j = this.f14618a;
        if (j == Long.MAX_VALUE || j == 9223372036854775806L) {
            return -9223372036854775807L;
        }
        return j;
    }

    public final synchronized void b(long j) {
        this.f14618a = j;
        this.f14619b = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f14620c = -9223372036854775807L;
    }

    public final synchronized long c(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j10 = this.f14620c;
            if (j10 != -9223372036854775807L) {
                long jW = zr0.w(j10, 90000L, 1000000L, RoundingMode.DOWN);
                long j11 = (4294967296L + jW) / 8589934592L;
                long j12 = (((-1) + j11) * 8589934592L) + j;
                long j13 = (j11 * 8589934592L) + j;
                j = Math.abs(j12 - jW) < Math.abs(j13 - jW) ? j12 : j13;
            }
            return e(zr0.w(j, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long d(long j) {
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            long j10 = this.f14620c;
            if (j10 != -9223372036854775807L) {
                long jW = zr0.w(j10, 90000L, 1000000L, RoundingMode.DOWN);
                long j11 = jW / 8589934592L;
                long j12 = (j11 * 8589934592L) + j;
                j = j12 >= jW ? j12 : ((j11 + 1) * 8589934592L) + j;
            }
            return e(zr0.w(j, 1000000L, 90000L, RoundingMode.DOWN));
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized long e(long j) {
        long j10;
        if (j == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        try {
            synchronized (this) {
                if (!(this.f14619b != -9223372036854775807L)) {
                    long jLongValue = this.f14618a;
                    if (jLongValue == 9223372036854775806L) {
                        Long l10 = (Long) this.f14621d.get();
                        if (l10 == null) {
                            throw null;
                        }
                        jLongValue = l10.longValue();
                    }
                    this.f14619b = jLongValue - j;
                    notifyAll();
                }
                this.f14620c = j;
                j10 = j + this.f14619b;
            }
            return j10;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}

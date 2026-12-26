package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import java.security.SecureRandom;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class xf {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final xf f17800c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f17801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f17802b;

    static {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            f17800c = new xf(UUID.randomUUID(), new SecureRandom().nextLong());
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public xf(UUID uuid, long j) {
        this.f17801a = uuid;
        this.f17802b = new AtomicLong((j ^ 25214903917L) & 281474976710655L);
    }

    public final long a() {
        AtomicLong atomicLong;
        long j;
        long j10;
        long j11;
        do {
            atomicLong = this.f17802b;
            j = atomicLong.get();
            j10 = ((j * 25214903917L) + 11) & 281474976710655L;
            j11 = ((25214903917L * j10) + 11) & 281474976710655L;
        } while (!atomicLong.compareAndSet(j, j11));
        return (((long) ((int) (j10 >>> 16))) << 32) + ((long) ((int) (j11 >>> 16)));
    }

    public final UUID b() {
        long jA = a() & (-61441);
        long jA2 = a() >>> 2;
        UUID uuid = this.f17801a;
        return new UUID(jA ^ uuid.getMostSignificantBits(), jA2 ^ uuid.getLeastSignificantBits());
    }
}

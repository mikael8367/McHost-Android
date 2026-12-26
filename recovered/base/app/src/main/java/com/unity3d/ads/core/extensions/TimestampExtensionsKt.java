package com.unity3d.ads.core.extensions;

import com.google.protobuf.Timestamp;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class TimestampExtensionsKt {
    public static final long duration(long j) {
        return System.nanoTime() - j;
    }

    public static final Timestamp fromMillis(long j) {
        long j10 = 1000;
        Timestamp timestampBuild = Timestamp.newBuilder().setSeconds(j / j10).setNanos((int) ((j % j10) * ((long) 1000000))).build();
        m.e(timestampBuild, "build(...)");
        return timestampBuild;
    }
}

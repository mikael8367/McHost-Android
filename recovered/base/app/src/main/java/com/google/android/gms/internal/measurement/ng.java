package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import cf.nj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nj f17498a;

    static {
        mg mgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            mgVar = new mg(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            mgVar = new mg(1);
        }
        f17498a = mgVar;
    }
}

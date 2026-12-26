package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;
import cf.nh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final nh f18057a;

    static {
        n nVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            nVar = new n(0);
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            nVar = new n(1);
        }
        f18057a = nVar;
    }
}

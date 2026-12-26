package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;
import cf.nh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends nh {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18041e;

    @Override // cf.nh
    public final long o() {
        switch (this.f18041e) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}

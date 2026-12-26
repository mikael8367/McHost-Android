package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import cf.nj;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mg extends nj {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f17466f;

    public /* synthetic */ mg(int i4) {
        this.f17466f = i4;
    }

    @Override // cf.nj
    public final long v() {
        switch (this.f17466f) {
            case 0:
                return SystemClock.elapsedRealtimeNanos();
            default:
                return SystemClock.elapsedRealtime() * 1000000;
        }
    }
}

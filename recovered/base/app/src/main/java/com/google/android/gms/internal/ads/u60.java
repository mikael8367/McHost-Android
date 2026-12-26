package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u60 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f13495a;

    public u60(nq0 nq0Var) {
        AtomicLong atomicLong = new AtomicLong();
        this.f13495a = atomicLong;
        atomicLong.set(((rq0) nq0Var.f10970a.f8039b).f12506u.get());
    }

    public final void a(long j) {
        this.f13495a.set(j);
    }
}

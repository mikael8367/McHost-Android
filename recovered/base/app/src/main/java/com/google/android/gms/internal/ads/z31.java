package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z31 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a01 f15538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f15539b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15540c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f15541d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Throwable f15542e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15543f;

    public z31(int i4, a01 a01Var) {
        this.f15543f = i4;
        this.f15538a = a01Var;
    }

    public final void a() {
        if (this.f15539b.get()) {
            throw new IllegalStateException("Finished trace.");
        }
        this.f15540c = SystemClock.uptimeMillis();
    }

    public final void b(Throwable th2) {
        if (this.f15539b.get()) {
            throw new IllegalStateException("Finished trace.");
        }
        this.f15542e = th2;
    }

    public final void c() {
        AtomicBoolean atomicBoolean = this.f15539b;
        if (atomicBoolean.getAndSet(true)) {
            throw new IllegalStateException("Finished trace.");
        }
        this.f15541d = SystemClock.uptimeMillis();
        ((d01) this.f15538a).a(this.f15543f - 1, atomicBoolean.get() ? this.f15541d - this.f15540c : -1L, this.f15542e, null);
    }
}

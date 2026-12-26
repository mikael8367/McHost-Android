package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z50 implements y7.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y70 f15553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f15554b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f15555c = new AtomicBoolean(false);

    public z50(y70 y70Var) {
        this.f15553a = y70Var;
    }

    @Override // y7.k
    public final void i0() {
        AtomicBoolean atomicBoolean = this.f15555c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.f15553a.v1(x70.f14475e);
    }

    @Override // y7.k
    public final void t2(int i4) {
        this.f15554b.set(true);
        AtomicBoolean atomicBoolean = this.f15555c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        this.f15553a.v1(x70.f14475e);
    }

    @Override // y7.k
    public final void zzh() {
        this.f15553a.v1(x70.f14472b);
    }

    @Override // y7.k
    public final void J0() {
    }

    @Override // y7.k
    public final void M1() {
    }

    @Override // y7.k
    public final void O3() {
    }

    @Override // y7.k
    public final void Z() {
    }

    @Override // y7.k
    public final void g1() {
    }

    @Override // y7.k
    public final void m0() {
    }

    @Override // y7.k
    public final void u0() {
    }

    @Override // y7.k
    public final void z1() {
    }
}

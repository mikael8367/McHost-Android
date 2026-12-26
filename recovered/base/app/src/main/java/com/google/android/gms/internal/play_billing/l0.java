package com.google.android.gms.internal.play_billing;

import cf.hj;
import cf.nj;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends hj {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f18026e = AtomicReferenceFieldUpdater.newUpdater(o0.class, Thread.class, "a");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f18027f = AtomicReferenceFieldUpdater.newUpdater(o0.class, o0.class, "b");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f18028g = AtomicReferenceFieldUpdater.newUpdater(p0.class, o0.class, "c");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f18029h = AtomicReferenceFieldUpdater.newUpdater(p0.class, j0.class, "b");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f18030i = AtomicReferenceFieldUpdater.newUpdater(p0.class, Object.class, "a");

    @Override // cf.hj
    public final void A(o0 o0Var, o0 o0Var2) {
        f18027f.lazySet(o0Var, o0Var2);
    }

    @Override // cf.hj
    public final void B(o0 o0Var, Thread thread) {
        f18026e.lazySet(o0Var, thread);
    }

    @Override // cf.hj
    public final boolean C(y0 y0Var, j0 j0Var, j0 j0Var2) {
        return nj.A(f18029h, y0Var, j0Var, j0Var2);
    }

    @Override // cf.hj
    public final boolean D(p0 p0Var, Object obj, Object obj2) {
        return nj.A(f18030i, p0Var, obj, obj2);
    }

    @Override // cf.hj
    public final boolean E(p0 p0Var, o0 o0Var, o0 o0Var2) {
        return nj.A(f18028g, p0Var, o0Var, o0Var2);
    }

    @Override // cf.hj
    public final j0 x(y0 y0Var) {
        return (j0) f18029h.getAndSet(y0Var, j0.f18010d);
    }

    @Override // cf.hj
    public final o0 z(y0 y0Var) {
        return (o0) f18028g.getAndSet(y0Var, o0.f18058c);
    }
}

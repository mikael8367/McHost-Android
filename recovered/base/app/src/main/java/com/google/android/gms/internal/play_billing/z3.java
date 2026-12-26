package com.google.android.gms.internal.play_billing;

import cf.pj;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z3 extends pj {
    public final AtomicReferenceFieldUpdater C;
    public final AtomicReferenceFieldUpdater D;
    public final AtomicReferenceFieldUpdater E;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f18167e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f18168f;

    public z3(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f18167e = atomicReferenceFieldUpdater;
        this.f18168f = atomicReferenceFieldUpdater2;
        this.C = atomicReferenceFieldUpdater3;
        this.D = atomicReferenceFieldUpdater4;
        this.E = atomicReferenceFieldUpdater5;
    }

    @Override // cf.pj
    public final boolean A(z4 z4Var, y4 y4Var, y4 y4Var2) {
        return kb.a2.q(this.C, z4Var, y4Var, y4Var2);
    }

    @Override // cf.pj
    public final void w(y4 y4Var, y4 y4Var2) {
        this.f18168f.lazySet(y4Var, y4Var2);
    }

    @Override // cf.pj
    public final void x(y4 y4Var, Thread thread) {
        this.f18167e.lazySet(y4Var, thread);
    }

    @Override // cf.pj
    public final boolean y(z4 z4Var, u2 u2Var, u2 u2Var2) {
        return kb.a2.q(this.D, z4Var, u2Var, u2Var2);
    }

    @Override // cf.pj
    public final boolean z(z4 z4Var, Object obj, Object obj2) {
        return kb.a2.q(this.E, z4Var, obj, obj2);
    }
}

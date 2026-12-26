package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u91 extends yv0 {

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f13530o0 = AtomicReferenceFieldUpdater.newUpdater(w91.class, Set.class, "D");

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f13531p0 = AtomicIntegerFieldUpdater.newUpdater(w91.class, "E");

    @Override // com.google.android.gms.internal.ads.yv0
    public final void g(t91 t91Var, Set set) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f13530o0;
            if (atomicReferenceFieldUpdater.compareAndSet(t91Var, null, set)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(t91Var) == null);
    }

    @Override // com.google.android.gms.internal.ads.yv0
    public final int r(t91 t91Var) {
        return f13531p0.decrementAndGet(t91Var);
    }
}

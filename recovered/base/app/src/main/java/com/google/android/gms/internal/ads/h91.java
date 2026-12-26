package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h91 extends s80 {
    public static final AtomicReferenceFieldUpdater L = AtomicReferenceFieldUpdater.newUpdater(n91.class, Thread.class, "a");
    public static final AtomicReferenceFieldUpdater M = AtomicReferenceFieldUpdater.newUpdater(n91.class, n91.class, "b");
    public static final AtomicReferenceFieldUpdater N = AtomicReferenceFieldUpdater.newUpdater(o91.class, n91.class, "c");
    public static final AtomicReferenceFieldUpdater O = AtomicReferenceFieldUpdater.newUpdater(o91.class, d91.class, "b");
    public static final AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(o91.class, Object.class, "a");

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean J(o91 o91Var, n91 n91Var, n91 n91Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = N;
            if (atomicReferenceFieldUpdater.compareAndSet(o91Var, n91Var, n91Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(o91Var) == n91Var);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean P(g91 g91Var, d91 d91Var, d91 d91Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = O;
            if (atomicReferenceFieldUpdater.compareAndSet(g91Var, d91Var, d91Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(g91Var) == d91Var);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final n91 R(g91 g91Var) {
        return (n91) N.getAndSet(g91Var, n91.f10817c);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final d91 W(g91 g91Var) {
        return (d91) O.getAndSet(g91Var, d91.f7206d);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final boolean b0(o91 o91Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = P;
            if (atomicReferenceFieldUpdater.compareAndSet(o91Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(o91Var) == obj);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void o(n91 n91Var, Thread thread) {
        L.lazySet(n91Var, thread);
    }

    @Override // com.google.android.gms.internal.ads.s80
    public final void y(n91 n91Var, n91 n91Var2) {
        M.lazySet(n91Var, n91Var2);
    }
}

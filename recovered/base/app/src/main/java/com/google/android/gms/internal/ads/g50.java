package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g50 implements ei {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u00 f8187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference f8189c = new AtomicReference();

    public g50(u00 u00Var, Executor executor) {
        this.f8187a = u00Var;
        this.f8188b = executor;
    }

    @Override // com.google.android.gms.internal.ads.ei
    public final synchronized void s(di diVar) {
        u00 u00Var = this.f8187a;
        if (u00Var != null) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15271we)).booleanValue()) {
                if (diVar.j) {
                    AtomicReference atomicReference = this.f8189c;
                    Boolean bool = Boolean.TRUE;
                    if (!bool.equals(atomicReference.getAndSet(bool))) {
                        this.f8188b.execute(new e10(u00Var, 3));
                    }
                } else {
                    AtomicReference atomicReference2 = this.f8189c;
                    Boolean bool2 = Boolean.FALSE;
                    if (!bool2.equals(atomicReference2.getAndSet(bool2))) {
                        this.f8188b.execute(new e10(u00Var, 2));
                    }
                }
            }
        }
    }
}

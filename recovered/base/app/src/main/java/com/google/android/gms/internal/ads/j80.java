package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j80 extends xo1 implements t70, h80 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hq0 f9317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f9318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final nq0 f9319d;

    public j80(Set set, hq0 hq0Var, nq0 nq0Var) {
        super(set);
        this.f9318c = new AtomicBoolean();
        this.f9317b = hq0Var;
        this.f9319d = nq0Var;
    }

    public final void A1() {
        v7.f3 f3Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15067k9)).booleanValue() && (f3Var = this.f9317b.f8738e0) != null && f3Var.f34087a == 3 && this.f9318c.compareAndSet(false, true)) {
            v1(new dl0(f3Var, 19));
        }
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        int i4 = this.f9317b.f8731b;
        if (i4 == 2 || i4 == 5 || i4 == 4 || i4 == 6 || i4 == 7) {
            A1();
        }
    }

    @Override // com.google.android.gms.internal.ads.xo1
    public final void zzl() {
        if (this.f9317b.f8731b == 1) {
            A1();
        }
    }
}

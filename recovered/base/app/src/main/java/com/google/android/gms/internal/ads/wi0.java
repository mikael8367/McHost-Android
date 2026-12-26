package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wi0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final vi0 f14218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y41 f14219b;

    public wi0(vi0 vi0Var, y41 y41Var) {
        this.f14218a = vi0Var;
        this.f14219b = y41Var;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        return r41.V(this.f14218a.a(nq0Var, hq0Var), this.f14219b, ky.f9963a);
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        return this.f14218a.b(nq0Var, hq0Var);
    }
}

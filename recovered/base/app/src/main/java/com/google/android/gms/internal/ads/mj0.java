package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class mj0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v20 f10616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f10617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yd0 f10618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rq0 f10619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f10620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final y41 f10621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final qe0 f10622g;

    public mj0(v20 v20Var, Context context, Executor executor, yd0 yd0Var, rq0 rq0Var, y41 y41Var, qe0 qe0Var) {
        this.f10617b = context;
        this.f10616a = v20Var;
        this.f10620e = executor;
        this.f10618c = yd0Var;
        this.f10619d = rq0Var;
        this.f10621f = y41Var;
        this.f10622g = qe0Var;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        return r41.T(na1.f10830b, new v50(4, this, nq0Var, hq0Var), this.f10620e);
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        lq0 lq0Var = hq0Var.f8762s;
        return (lq0Var == null || lq0Var.f10301a == null) ? false : true;
    }
}

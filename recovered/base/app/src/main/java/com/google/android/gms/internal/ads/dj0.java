package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dj0 implements vi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t20 f7295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final yd0 f7296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final rq0 f7297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f7298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a8.a f7299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final vp f7300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f7301g = ((Boolean) v7.r.f34166e.f34169c.a(yl.Ba)).booleanValue();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oi0 f7302h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final qe0 f7303i;
    public final se0 j;

    public dj0(t20 t20Var, Executor executor, yd0 yd0Var, rq0 rq0Var, a8.a aVar, vp vpVar, oi0 oi0Var, qe0 qe0Var, se0 se0Var) {
        this.f7295a = t20Var;
        this.f7298d = executor;
        this.f7296b = yd0Var;
        this.f7297c = rq0Var;
        this.f7299e = aVar;
        this.f7300f = vpVar;
        this.f7302h = oi0Var;
        this.f7303i = qe0Var;
        this.j = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        o90 o90Var = new o90(14);
        na1 na1Var = na1.f10830b;
        v50 v50Var = new v50(this, hq0Var, nq0Var, o90Var, 3);
        Executor executor = this.f7298d;
        q91 q91VarT = r41.T(na1Var, v50Var, executor);
        q91VarT.a(new df(4), executor);
        return q91VarT;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        lq0 lq0Var = hq0Var.f8762s;
        return (lq0Var == null || lq0Var.f10301a == null) ? false : true;
    }
}

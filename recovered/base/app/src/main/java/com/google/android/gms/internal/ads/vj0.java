package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vj0 implements vi0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f13900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yd0 f13901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final rq0 f13902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f13903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a8.a f13904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final vp f13905g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final oi0 f13907i;
    public final qe0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final se0 f13908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f13909l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13899a = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f13906h = ((Boolean) v7.r.f34166e.f34169c.a(yl.Ba)).booleanValue();

    public vj0(Context context, a8.a aVar, rq0 rq0Var, Executor executor, y20 y20Var, yd0 yd0Var, vp vpVar, oi0 oi0Var, qe0 qe0Var, se0 se0Var) {
        this.f13900b = context;
        this.f13902d = rq0Var;
        this.f13909l = y20Var;
        this.f13903e = executor;
        this.f13904f = aVar;
        this.f13901c = yd0Var;
        this.f13905g = vpVar;
        this.f13907i = oi0Var;
        this.j = qe0Var;
        this.f13908k = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final ListenableFuture a(nq0 nq0Var, hq0 hq0Var) {
        switch (this.f13899a) {
            case 0:
                o90 o90Var = new o90(14);
                na1 na1Var = na1.f10830b;
                v50 v50Var = new v50(this, hq0Var, nq0Var, o90Var, 7);
                Executor executor = this.f13903e;
                q91 q91VarT = r41.T(na1Var, v50Var, executor);
                q91VarT.a(new df(5), executor);
                return q91VarT;
            default:
                o90 o90Var2 = new o90(14);
                na1 na1Var2 = na1.f10830b;
                v50 v50Var2 = new v50(this, hq0Var, nq0Var, o90Var2, 9);
                Executor executor2 = this.f13903e;
                q91 q91VarT2 = r41.T(na1Var2, v50Var2, executor2);
                q91VarT2.a(new df(6), executor2);
                return q91VarT2;
        }
    }

    @Override // com.google.android.gms.internal.ads.vi0
    public final boolean b(nq0 nq0Var, hq0 hq0Var) {
        switch (this.f13899a) {
            case 0:
                lq0 lq0Var = hq0Var.f8762s;
                return (lq0Var == null || lq0Var.f10301a == null) ? false : true;
            default:
                lq0 lq0Var2 = hq0Var.f8762s;
                return (lq0Var2 == null || lq0Var2.f10301a == null) ? false : true;
        }
    }

    public vj0(Context context, a8.a aVar, rq0 rq0Var, Executor executor, b30 b30Var, yd0 yd0Var, vp vpVar, oi0 oi0Var, qe0 qe0Var, se0 se0Var) {
        this.f13900b = context;
        this.f13902d = rq0Var;
        this.f13909l = b30Var;
        this.f13903e = executor;
        this.f13904f = aVar;
        this.f13901c = yd0Var;
        this.f13905g = vpVar;
        this.f13907i = oi0Var;
        this.j = qe0Var;
        this.f13908k = se0Var;
    }
}

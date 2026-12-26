package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class wt0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f14296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sa1 f14297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a8.p f14298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ut0 f14299e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final rs0 f14300f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y10 f14301g;

    public wt0(Context context, jy jyVar, sa1 sa1Var, a8.p pVar, ut0 ut0Var, rs0 rs0Var, y10 y10Var) {
        this.f14295a = context;
        this.f14296b = jyVar;
        this.f14297c = sa1Var;
        this.f14298d = pVar;
        this.f14299e = ut0Var;
        this.f14300f = rs0Var;
        this.f14301g = y10Var;
    }

    public final void a(List list, xc.c cVar) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b((String) it.next(), cVar, null, null);
        }
    }

    public final void b(String str, xc.c cVar, qs0 qs0Var, j80 j80Var) {
        ListenableFuture listenableFutureI;
        ms0 ms0VarC = null;
        if (rs0.a() && ((Boolean) xm.f14594d.o()).booleanValue()) {
            ms0VarC = ms0.c(this.f14295a, 14);
            ms0VarC.zza();
        }
        ms0 ms0Var = ms0VarC;
        if (cVar != null) {
            listenableFutureI = new n8((a8.l) cVar.f35910b, this.f14298d, this.f14297c, this.f14299e, this.f14301g, 9).c(str);
        } else {
            listenableFutureI = ((jy) this.f14297c).I(new a6.u(10, this, str, false));
        }
        ListenableFuture listenableFuture = listenableFutureI;
        listenableFuture.a(new ka1(0, listenableFuture, new hx(24, this, ms0Var, qs0Var, j80Var, false)), this.f14296b);
    }
}

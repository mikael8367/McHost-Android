package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fc0 implements t70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ib0 f7979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final jb0 f7980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Executor f7981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Executor f7982d;

    public fc0(ib0 ib0Var, jb0 jb0Var, Executor executor, jy jyVar) {
        this.f7979a = ib0Var;
        this.f7980b = jb0Var;
        this.f7981c = executor;
        this.f7982d = jyVar;
    }

    @Override // com.google.android.gms.internal.ads.t70
    public final void x() {
        ListenableFuture listenableFuture;
        ListenableFuture listenableFuture2;
        my myVar;
        if (this.f7980b.f9346e) {
            ib0 ib0Var = this.f7979a;
            ti0 ti0VarK = ib0Var.k();
            if (ti0VarK == null) {
                synchronized (ib0Var) {
                    listenableFuture = ib0Var.f8993m;
                }
                if (listenableFuture != null && ((Boolean) v7.r.f34166e.f34169c.a(yl.E6)).booleanValue()) {
                    synchronized (ib0Var) {
                        listenableFuture2 = ib0Var.f8993m;
                    }
                    synchronized (ib0Var) {
                        myVar = ib0Var.f8994n;
                    }
                    if (listenableFuture2 == null || myVar == null) {
                        return;
                    }
                    z91 z91Var = new z91(v61.o(new ListenableFuture[]{listenableFuture2, myVar}), false);
                    z91Var.a(new ka1(0, z91Var, new vf(this, 20)), this.f7982d);
                    return;
                }
            }
            if (ti0VarK != null) {
                u00 u00VarJ = ib0Var.j();
                u00 u00VarH = ib0Var.h();
                if (u00VarJ == null) {
                    u00VarJ = u00VarH == null ? null : u00VarH;
                }
                if (u00VarJ != null) {
                    this.f7981c.execute(new e10(u00VarJ, 5));
                }
            }
        }
    }
}

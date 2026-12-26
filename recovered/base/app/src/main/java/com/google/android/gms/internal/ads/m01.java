package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m01 implements xz0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bz0 f10407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l01 f10408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j01 f10409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExecutorService f10410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a41 f10411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicReference f10412f = new AtomicReference();

    public m01(bz0 bz0Var, l01 l01Var, j01 j01Var, ExecutorService executorService, a41 a41Var) {
        this.f10407a = bz0Var;
        this.f10408b = l01Var;
        this.f10409c = j01Var;
        this.f10410d = executorService;
        this.f10411e = a41Var;
    }

    @Override // com.google.android.gms.internal.ads.xz0
    public final ListenableFuture zza() {
        bz0 bz0Var = this.f10407a;
        int iL = bz0Var.L();
        boolean zR = bz0Var.R();
        l01 l01Var = this.f10408b;
        l01Var.getClass();
        ga1 ga1VarS = ga1.s(r41.F(l01Var.f9999e, new k01(l01Var, iL)));
        o30 o30Var = o30.f11165n;
        da1 da1Var = da1.f7227a;
        q91 q91VarT = r41.T(ga1VarS, o30Var, da1Var);
        if (zR && iL != l01Var.f10001g) {
            q91VarT = r41.T(r41.N(ga1.s(q91VarT), Throwable.class, k6.f9716w, da1Var), new mq(l01Var), da1Var);
        }
        r91 r91VarV = r41.V(ga1.s(q91VarT), new pv(this, 9), da1Var);
        r91VarV.a(new ka1(0, r91VarV, new sq0(this, 6)), this.f10410d);
        return r91VarV;
    }
}

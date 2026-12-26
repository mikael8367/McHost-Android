package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ky0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.b f9972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ py0 f9974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9975e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f9974d = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f9973c = obj;
        this.f9975e |= Integer.MIN_VALUE;
        return py0.j(this.f9974d, this);
    }
}

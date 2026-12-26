package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hy0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.b f8839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ py0 f8842d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f8842d = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f8841c = obj;
        this.f8843e |= Integer.MIN_VALUE;
        return py0.f(this.f8842d, this);
    }
}

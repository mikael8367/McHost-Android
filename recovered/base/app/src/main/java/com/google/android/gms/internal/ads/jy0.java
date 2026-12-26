package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class jy0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.b f9541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f9543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ py0 f9544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f9546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f9544d = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f9543c = obj;
        this.f9545e |= Integer.MIN_VALUE;
        return py0.e(this.f9544d, null, this);
    }
}

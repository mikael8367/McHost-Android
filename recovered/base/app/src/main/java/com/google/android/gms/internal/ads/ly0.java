package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ly0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f10384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f10385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f10386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ py0 f10387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f10387d = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f10386c = obj;
        this.f10388e |= Integer.MIN_VALUE;
        return py0.h(this.f10387d, this);
    }
}

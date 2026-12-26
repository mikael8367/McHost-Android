package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dy0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.b f7460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ py0 f7462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7463e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dy0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f7462d = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f7461c = obj;
        this.f7463e |= Integer.MIN_VALUE;
        return this.f7462d.b(0L, this);
    }
}

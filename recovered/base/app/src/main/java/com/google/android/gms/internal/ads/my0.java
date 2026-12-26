package com.google.android.gms.internal.ads;

import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class my0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Mutex f10715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f10716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ py0 f10717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10718d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my0(py0 py0Var, cg.c cVar) {
        super(cVar);
        this.f10717c = py0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f10716b = obj;
        this.f10718d |= Integer.MIN_VALUE;
        return py0.d(this.f10717c, this);
    }
}

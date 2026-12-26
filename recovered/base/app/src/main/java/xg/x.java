package xg;

import df.b3;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b3 f36207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f36208d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(b3 b3Var, ag.c cVar) {
        super(cVar);
        this.f36207c = b3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36205a = obj;
        this.f36206b |= Integer.MIN_VALUE;
        return this.f36207c.collect(null, this);
    }
}

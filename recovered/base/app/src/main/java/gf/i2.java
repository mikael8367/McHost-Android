package gf;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f22485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f22486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f22487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f22488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.f22487e = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f22486d = obj;
        this.f22488f |= Integer.MIN_VALUE;
        Set set = l2.Q1;
        return this.f22487e.n0(null, 0L, this);
    }
}

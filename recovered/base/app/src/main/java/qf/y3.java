package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z3 f31146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31147c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(z3 z3Var, cg.c cVar) {
        super(cVar);
        this.f31146b = z3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31145a = obj;
        this.f31147c |= Integer.MIN_VALUE;
        return this.f31146b.a(null, this);
    }
}

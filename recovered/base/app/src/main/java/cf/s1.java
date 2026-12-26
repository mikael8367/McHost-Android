package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w1 f4799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4800d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(w1 w1Var, cg.c cVar) {
        super(cVar);
        this.f4799c = w1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4798b = obj;
        this.f4800d |= Integer.MIN_VALUE;
        return this.f4799c.m(0, null, 0, 0, null, 0, null, null, this);
    }
}

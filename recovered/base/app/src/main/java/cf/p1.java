package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f4548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f4549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w1 f4550c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(w1 w1Var, cg.c cVar) {
        super(cVar);
        this.f4550c = w1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4549b = obj;
        this.f4551d |= Integer.MIN_VALUE;
        return this.f4550c.k(0L, this);
    }
}

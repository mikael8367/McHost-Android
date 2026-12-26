package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f33121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n0 f33123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33124d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(n0 n0Var, cg.c cVar) {
        super(cVar);
        this.f33123c = n0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33122b = obj;
        this.f33124d |= Integer.MIN_VALUE;
        return this.f33123c.A0(this);
    }
}

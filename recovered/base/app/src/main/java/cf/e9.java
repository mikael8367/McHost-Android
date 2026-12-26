package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f3596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h9 f3597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3598c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(h9 h9Var, cg.c cVar) {
        super(cVar);
        this.f3597b = h9Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3596a = obj;
        this.f3598c |= Integer.MIN_VALUE;
        return this.f3597b.j(this);
    }
}

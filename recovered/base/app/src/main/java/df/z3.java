package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f20311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l4 f20312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.f20312b = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f20311a = obj;
        this.f20313c |= Integer.MIN_VALUE;
        return this.f20312b.D(this);
    }
}

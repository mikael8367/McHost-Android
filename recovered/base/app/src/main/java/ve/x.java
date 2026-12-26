package ve;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f34431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d0 f34432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34433c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(d0 d0Var, cg.c cVar) {
        super(cVar);
        this.f34432b = d0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34431a = obj;
        this.f34433c |= Integer.MIN_VALUE;
        return this.f34432b.p(null, this);
    }
}

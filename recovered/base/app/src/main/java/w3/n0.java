package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f34613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34614f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(p0 p0Var, cg.c cVar) {
        super(cVar);
        this.f34613e = p0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34612d = obj;
        this.f34614f |= Integer.MIN_VALUE;
        return this.f34613e.c(null, this);
    }
}

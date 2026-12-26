package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b2 f33888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public vf.a f33889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kg.a f33890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f33892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b2 f33893f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var, cg.c cVar) {
        super(cVar);
        this.f33893f = b2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33892e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f33893f.a(null, null, this);
    }
}

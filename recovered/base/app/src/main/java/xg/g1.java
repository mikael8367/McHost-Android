package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g1 extends cg.c {
    public final /* synthetic */ h1 C;
    public int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h1 f36085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f36086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i1 f36087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ug.i1 f36088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36089e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f36090f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, ag.c cVar) {
        super(cVar);
        this.C = h1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.f36090f = obj;
        this.D |= Integer.MIN_VALUE;
        this.C.collect(null, this);
        return bg.a.f2840a;
    }
}

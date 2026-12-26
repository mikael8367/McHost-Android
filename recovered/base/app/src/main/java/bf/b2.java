package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f2352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2353f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(c2 c2Var, cg.c cVar) {
        super(cVar);
        this.f2352e = c2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2351d = obj;
        this.f2353f |= Integer.MIN_VALUE;
        return c2.b(this.f2352e, 0L, this);
    }
}

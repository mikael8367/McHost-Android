package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f2471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2472f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(c2 c2Var, cg.c cVar) {
        super(cVar);
        this.f2471e = c2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2470d = obj;
        this.f2472f |= Integer.MIN_VALUE;
        return this.f2471e.c(null, 0L, 0L, this);
    }
}

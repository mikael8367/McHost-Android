package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class s0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x0 f2708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f2709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f2712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2713f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(x0 x0Var, ag.c cVar) {
        super(cVar);
        this.f2712e = x0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2711d = obj;
        this.f2713f |= Integer.MIN_VALUE;
        return x0.w(this.f2712e, null, 0L, this);
    }
}

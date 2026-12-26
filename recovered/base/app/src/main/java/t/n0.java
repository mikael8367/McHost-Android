package t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 extends kotlin.jvm.internal.n implements kg.c {
    public final /* synthetic */ kg.c C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f32424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f32426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f32427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f32428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f32429f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(kotlin.jvm.internal.c0 c0Var, Object obj, e eVar, n nVar, i iVar, float f10, kg.c cVar) {
        super(1);
        this.f32424a = c0Var;
        this.f32425b = obj;
        this.f32426c = eVar;
        this.f32427d = nVar;
        this.f32428e = iVar;
        this.f32429f = f10;
        this.C = cVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        e eVar = this.f32426c;
        g gVar = new g(this.f32425b, eVar.c(), this.f32427d, jLongValue, eVar.g(), jLongValue, new m0(0, this.f32428e));
        c.k(gVar, jLongValue, this.f32429f, this.f32426c, this.f32428e, this.C);
        this.f32424a.f26126a = gVar;
        return vf.r.f34459a;
    }
}

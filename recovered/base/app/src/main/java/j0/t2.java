package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ float C;
    public final /* synthetic */ float D;
    public final /* synthetic */ int E;
    public final /* synthetic */ int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0.a f24577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f24581e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r2 f24582f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(t0.a aVar, x0.o oVar, kg.e eVar, kg.e eVar2, kg.e eVar3, r2 r2Var, float f10, float f11, int i4, int i10) {
        super(2);
        this.f24577a = aVar;
        this.f24578b = oVar;
        this.f24579c = eVar;
        this.f24580d = eVar2;
        this.f24581e = eVar3;
        this.f24582f = r2Var;
        this.C = f10;
        this.D = f11;
        this.E = i4;
        this.F = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        x2.a(this.f24577a, this.f24578b, this.f24579c, this.f24580d, this.f24581e, this.f24582f, this.C, this.D, (l0.o) obj, l0.p.X(this.E | 1), this.F);
        return vf.r.f34459a;
    }
}

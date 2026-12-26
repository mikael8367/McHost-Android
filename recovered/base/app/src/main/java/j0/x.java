package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24695a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t.g0 f24696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f24697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u.n1 f24698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0.o f24699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t0.a f24700f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(t.g0 g0Var, l0.t0 t0Var, u.n1 n1Var, x0.o oVar, t0.a aVar) {
        super(2);
        this.f24696b = g0Var;
        this.f24697c = t0Var;
        this.f24698d = n1Var;
        this.f24699e = oVar;
        this.f24700f = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24695a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    d3.a(this.f24696b, this.f24697c, this.f24698d, this.f24699e, this.f24700f, oVar, 48);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iX = l0.p.X(49);
                d3.a(this.f24696b, this.f24697c, this.f24698d, this.f24699e, this.f24700f, (l0.o) obj, iX);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(t.g0 g0Var, l0.t0 t0Var, u.n1 n1Var, x0.o oVar, t0.a aVar, int i4) {
        super(2);
        this.f24696b = g0Var;
        this.f24697c = t0Var;
        this.f24698d = n1Var;
        this.f24699e = oVar;
        this.f24700f = aVar;
    }
}

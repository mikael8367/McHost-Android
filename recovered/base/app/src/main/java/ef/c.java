package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f20920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f20921c;

    public /* synthetic */ c(q1 q1Var, kg.c cVar, int i4, int i10) {
        this.f20919a = i10;
        this.f20920b = q1Var;
        this.f20921c = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f20919a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                a.b(this.f20920b, this.f20921c, oVar, l0.p.X(1));
                break;
            case 1:
                p1.a(this.f20920b, this.f20921c, oVar, l0.p.X(1));
                break;
            case 2:
                p1.q(this.f20920b, this.f20921c, oVar, l0.p.X(1));
                break;
            default:
                p1.q(this.f20920b, this.f20921c, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}

package ef;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f20905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f20906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f20907d;

    public /* synthetic */ a1(q1 q1Var, boolean z2, kg.a aVar, int i4, int i10) {
        this.f20904a = i10;
        this.f20905b = q1Var;
        this.f20906c = z2;
        this.f20907d = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f20904a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                p1.d(this.f20905b, this.f20906c, this.f20907d, oVar, l0.p.X(1));
                break;
            case 1:
                p1.B(this.f20905b, this.f20906c, this.f20907d, oVar, l0.p.X(1));
                break;
            default:
                p1.E(this.f20905b, this.f20906c, this.f20907d, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}

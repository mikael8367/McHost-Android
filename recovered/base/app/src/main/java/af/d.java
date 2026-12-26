package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f491a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f495e;

    public /* synthetic */ d(a3 a3Var, long j, x0.o oVar, kg.a aVar, int i4) {
        this.f494d = a3Var;
        this.f492b = j;
        this.f495e = oVar;
        this.f493c = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f491a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                j.a((a3) this.f494d, this.f492b, (x0.o) this.f495e, this.f493c, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(7);
                c.v((o3) this.f494d, (o2) this.f495e, this.f492b, this.f493c, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ d(o3 o3Var, o2 o2Var, long j, kg.a aVar, int i4) {
        this.f494d = o3Var;
        this.f495e = o2Var;
        this.f492b = j;
        this.f493c = aVar;
    }
}

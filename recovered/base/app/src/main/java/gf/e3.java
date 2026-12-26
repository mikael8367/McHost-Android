package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f22398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f22399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f22400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f22401e;

    public /* synthetic */ e3(long j, long j10, kg.a aVar, Object obj, int i4, int i10) {
        this.f22397a = i10;
        this.f22398b = j;
        this.f22399c = j10;
        this.f22400d = aVar;
        this.f22401e = obj;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f22397a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                c3.b(this.f22398b, this.f22399c, this.f22400d, (kg.a) this.f22401e, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(1);
                c3.f(this.f22398b, this.f22399c, this.f22400d, (String) this.f22401e, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }
}

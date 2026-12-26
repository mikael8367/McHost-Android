package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1.f f27448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f27449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f27450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.a f27451e;

    public /* synthetic */ q3(h1.f fVar, String str, boolean z2, kg.a aVar, int i4, int i10) {
        this.f27447a = i10;
        this.f27448b = fVar;
        this.f27449c = str;
        this.f27450d = z2;
        this.f27451e = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f27447a) {
            case 0:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(385);
                x.h0(this.f27448b, this.f27449c, this.f27450d, this.f27451e, (l0.o) obj, iX);
                break;
            default:
                ((Integer) obj2).getClass();
                int iX2 = l0.p.X(1);
                g6.j(this.f27448b, this.f27449c, this.f27450d, this.f27451e, (l0.o) obj, iX2);
                break;
        }
        return vf.r.f34459a;
    }
}

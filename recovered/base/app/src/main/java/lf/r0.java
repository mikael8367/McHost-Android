package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f27465b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f27466c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.a f27467d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f27468e;

    public /* synthetic */ r0(String str, kg.a aVar, kg.a aVar2, int i4, int i10) {
        this.f27464a = i10;
        this.f27465b = str;
        this.f27466c = aVar;
        this.f27467d = aVar2;
        this.f27468e = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27464a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                x.S(this.f27465b, this.f27466c, this.f27467d, oVar, l0.p.X(this.f27468e | 1));
                break;
            default:
                ze.c.a(this.f27465b, this.f27466c, this.f27467d, oVar, l0.p.X(this.f27468e | 1));
                break;
        }
        return vf.r.f34459a;
    }
}

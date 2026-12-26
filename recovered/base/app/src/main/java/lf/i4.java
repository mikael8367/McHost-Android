package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i4 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xe.i f27043b;

    public /* synthetic */ i4(xe.i iVar, int i4, int i10) {
        this.f27042a = i10;
        this.f27043b = iVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27042a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                x.E0(this.f27043b, oVar, l0.p.X(1));
                break;
            default:
                ze.c.b(this.f27043b, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}

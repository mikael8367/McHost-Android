package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c6 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26805b;

    public /* synthetic */ c6(String str, int i4) {
        this.f26804a = i4;
        this.f26805b = str;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26804a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    j0.a7.b(g6.b(this.f26805b), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24020o;
                    j0.a7.b(this.f26805b, androidx.compose.foundation.layout.a.k(x0.l.f35300a, 6, 2), q6.f27456a, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, b0Var, oVar2, 432, 3072, 57336);
                }
                return vf.r.f34459a;
            case 2:
                ((Integer) obj2).getClass();
                x6.A(this.f26805b, (l0.o) obj, l0.p.X(1));
                break;
            case 3:
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    j0.a7.b(this.f26805b, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                }
                return vf.r.f34459a;
            default:
                ((Integer) obj2).getClass();
                ze.c.c(this.f26805b, (l0.o) obj, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ c6(String str, int i4, int i10) {
        this.f26804a = i10;
        this.f26805b = str;
    }
}

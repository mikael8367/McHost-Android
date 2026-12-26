package bf;

import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f2814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f2815c;

    public /* synthetic */ y0(String str, kg.a aVar) {
        this.f2813a = 1;
        this.f2814b = aVar;
        this.f2815c = str;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f2813a;
        kg.a aVar = this.f2814b;
        vf.r rVar = vf.r.f34459a;
        String str = this.f2815c;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                a.h(str, aVar, (l0.o) obj, l0.p.X(1));
                break;
            case 1:
                l0.o oVar = (l0.o) obj;
                int i10 = 2;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.u0 u0Var = j0.n0.f24398a;
                    of.f0.a(this.f2814b, null, false, null, j0.n0.a(of.k.A, of.k.f28724a, 0L, 0L, oVar, 12), null, null, t0.f.b(oVar, 365195396, new ef.k0(str, i10)), oVar, 805306368, 494);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                lf.x.k(str, aVar, (l0.o) obj, l0.p.X(1));
                break;
            default:
                ((Integer) obj2).getClass();
                x6.z(str, aVar, (l0.o) obj, l0.p.X(1));
                break;
        }
        return rVar;
    }

    public /* synthetic */ y0(String str, kg.a aVar, int i4, int i10) {
        this.f2813a = i10;
        this.f2815c = str;
        this.f2814b = aVar;
    }
}

package kf;

import gf.l2;
import gf.s2;
import l0.t0;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f25934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f25936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f25937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f25938f;

    public /* synthetic */ b0(h1.f fVar, String str, String str2, kg.a aVar, int i4) {
        this.f25933a = 1;
        this.f25934b = str;
        this.f25935c = fVar;
        this.f25936d = str2;
        this.f25937e = aVar;
        this.f25938f = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f25933a;
        vf.r rVar = vf.r.f34459a;
        int i10 = this.f25938f;
        Object obj3 = this.f25937e;
        Object obj4 = this.f25936d;
        Object obj5 = this.f25935c;
        switch (i4) {
            case 0:
                ((Integer) obj2).getClass();
                h0.r(l0.p.X(i10 | 1), (h1.f) obj5, this.f25934b, (String) obj4, (kg.a) obj3, (l0.o) obj);
                break;
            case 1:
                ((Integer) obj2).intValue();
                lf.x.I(l0.p.X(i10 | 1), (h1.f) obj5, this.f25934b, (String) obj4, (kg.a) obj3, (l0.o) obj);
                break;
            default:
                l2 l2Var = (l2) obj5;
                t0 t0Var = (t0) obj4;
                t0 t0Var2 = (t0) obj3;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (!zBooleanValue) {
                        oVar.W(1926087559);
                        oVar.W(-1746271574);
                        boolean zI = oVar.i(l2Var);
                        String str = this.f25934b;
                        boolean zG = zI | oVar.g(str);
                        Object objM = oVar.M();
                        if (zG || objM == o0Var) {
                            objM = new s(l2Var, str, t0Var2, 1);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        u0 u0Var = j0.n0.f24398a;
                        of.f0.a((kg.a) objM, null, false, null, j0.n0.a(of.k.A, 0L, 0L, 0L, oVar, 14), null, null, t0.f.b(oVar, 38785137, new e(i10, 0)), oVar, 805306368, 494);
                        oVar.s(false);
                    } else {
                        oVar.W(1926077464);
                        oVar.W(5004770);
                        boolean zI2 = oVar.i(l2Var);
                        Object objM2 = oVar.M();
                        if (zI2 || objM2 == o0Var) {
                            objM2 = new s2(l2Var, 24);
                            oVar.i0(objM2);
                        }
                        oVar.s(false);
                        u0 u0Var2 = j0.n0.f24398a;
                        of.f0.a((kg.a) objM2, null, false, null, j0.n0.a(of.k.f28729f, 0L, 0L, 0L, oVar, 14), null, null, i0.f25987q, oVar, 805306368, 494);
                        oVar.s(false);
                    }
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ b0(Object obj, String str, Object obj2, Object obj3, int i4, int i10) {
        this.f25933a = i10;
        this.f25935c = obj;
        this.f25934b = str;
        this.f25936d = obj2;
        this.f25937e = obj3;
        this.f25938f = i4;
    }
}

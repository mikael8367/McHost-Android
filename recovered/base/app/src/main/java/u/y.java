package u;

import cf.pc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y implements q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y f33185b = new y(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y f33186c = new y(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33187a;

    public /* synthetic */ y(int i4) {
        this.f33187a = i4;
    }

    @Override // u.q0
    public final r0 a(w.k kVar, l0.o oVar) throws Throwable {
        switch (this.f33187a) {
            case 0:
                l0.o0 o0Var = l0.o0.f26392e;
                oVar.W(1683566979);
                oVar.W(-1692965168);
                oVar.W(-492369756);
                Object objM = oVar.M();
                Object obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = l0.p.M(Boolean.FALSE, o0Var);
                    oVar.i0(objM);
                }
                oVar.s(false);
                l0.t0 t0Var = (l0.t0) objM;
                oVar.W(727844388);
                boolean zG = oVar.g(kVar) | oVar.g(t0Var);
                Object objM2 = oVar.M();
                ag.c cVar = null;
                if (zG || objM2 == obj) {
                    objM2 = new w.g(kVar, t0Var, cVar, 2);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                l0.p.h(kVar, (kg.e) objM2, oVar);
                oVar.s(false);
                oVar.W(1206586544);
                oVar.W(-492369756);
                Object objM3 = oVar.M();
                if (objM3 == obj) {
                    objM3 = l0.p.M(Boolean.FALSE, o0Var);
                    oVar.i0(objM3);
                }
                oVar.s(false);
                l0.t0 t0Var2 = (l0.t0) objM3;
                oVar.W(1135049322);
                boolean zG2 = oVar.g(kVar) | oVar.g(t0Var2);
                Object objM4 = oVar.M();
                if (zG2 || objM4 == obj) {
                    objM4 = new w.g(kVar, t0Var2, cVar, 1);
                    oVar.i0(objM4);
                }
                oVar.s(false);
                l0.p.h(kVar, (kg.e) objM4, oVar);
                oVar.s(false);
                l0.t0 t0VarE = pc.e(kVar, oVar, 0);
                oVar.W(1157296644);
                boolean zG3 = oVar.g(kVar);
                Object objM5 = oVar.M();
                if (zG3 || objM5 == obj) {
                    objM5 = new x(t0Var, t0Var2, t0VarE);
                    oVar.i0(objM5);
                }
                oVar.s(false);
                x xVar = (x) objM5;
                oVar.s(false);
                return xVar;
            default:
                oVar.W(285654452);
                oVar.s(false);
                return a1.f33046b;
        }
    }
}

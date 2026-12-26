package kf;

import ef.b1;
import gf.l2;
import gf.s2;
import l0.t0;
import qf.h3;
import qf.j3;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f26002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f26003c;

    public /* synthetic */ k(l2 l2Var, t0 t0Var, int i4) {
        this.f26001a = i4;
        this.f26002b = l2Var;
        this.f26003c = t0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f26001a;
        vf.r rVar = vf.r.f34459a;
        l0.o0 o0Var = l0.k.f26310a;
        t0 t0Var = this.f26003c;
        l2 l2Var = this.f26002b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((3 & ((Integer) obj2).intValue()) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        oVar.W(-1609845633);
                    } else {
                        oVar.W(-744670172);
                        oVar.W(5004770);
                        boolean zI = oVar.i(l2Var);
                        Object objM = oVar.M();
                        if (zI || objM == o0Var) {
                            objM = new s2(l2Var, 21);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        of.f0.o((kg.a) objM, null, false, null, null, null, null, i0.f25988r, oVar, 805306368, 510);
                    }
                    oVar.s(false);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    oVar2.W(5004770);
                    boolean zI2 = oVar2.i(l2Var);
                    Object objM2 = oVar2.M();
                    if (zI2 || objM2 == o0Var) {
                        objM2 = new s2(l2Var, 2);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    boolean z2 = !((Boolean) t0Var.getValue()).booleanValue();
                    u0 u0Var = j0.n0.f24398a;
                    long j = of.k.f28729f;
                    of.f0.a((kg.a) objM2, null, z2, null, j0.n0.a(j, 0L, d1.u.c(0.75f, j), 0L, oVar2, 10), null, null, t0.f.b(oVar2, -1393010799, new b1(t0Var, 3)), oVar2, 805306368, 490);
                }
                break;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((3 & ((Integer) obj2).intValue()) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    oVar3.W(5004770);
                    boolean zI3 = oVar3.i(l2Var);
                    Object objM3 = oVar3.M();
                    if (zI3 || objM3 == o0Var) {
                        objM3 = new s2(l2Var, 19);
                        oVar3.i0(objM3);
                    }
                    kg.a aVar = (kg.a) objM3;
                    oVar3.s(false);
                    u0 u0Var2 = j0.n0.f24398a;
                    of.f0.a(aVar, null, false, null, j0.n0.a(((j3) t0Var.getValue()) instanceof h3 ? of.k.f28729f : of.k.f28726c, 0L, 0L, 0L, oVar3, 14), null, null, t0.f.b(oVar3, -107948270, new b1(t0Var, 4)), oVar3, 805306368, 494);
                }
                break;
            default:
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    oVar4.W(-1633490746);
                    boolean zI4 = oVar4.i(l2Var);
                    Object objM4 = oVar4.M();
                    if (zI4 || objM4 == o0Var) {
                        objM4 = new d(l2Var, t0Var, 2);
                        oVar4.i0(objM4);
                    }
                    oVar4.s(false);
                    of.f0.o((kg.a) objM4, null, false, null, null, null, null, i0.f25973b, oVar4, 805306368, 510);
                }
                break;
        }
        return rVar;
    }
}

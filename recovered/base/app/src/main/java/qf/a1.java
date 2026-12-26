package qf;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v0.r f30497a = new v0.r();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0.i2 f30498b = new l0.i2(new lf.y1(28));

    public static final void a(int i4, l0.o oVar) {
        oVar.X(-192348052);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new lf.e4(17);
                oVar.i0(objM);
            }
            oVar.s(false);
            l0.p.e(vf.r.f34459a, (kg.c) objM, oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p3.b(i4, 3);
        }
    }

    public static final void b(final kg.a onBack, final t0.a aVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        final kg.a aVar2;
        final t0.a aVar3;
        kotlin.jvm.internal.m.f(onBack, "onBack");
        oVar.X(207899961);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(onBack) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(aVar) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
            aVar2 = onBack;
            aVar3 = aVar;
        } else {
            if (!((Boolean) oVar.l(f30498b)).booleanValue()) {
                oVar.W(205097147);
                cf.j5.a(onBack, new q2.p(23), t0.f.b(oVar, -1366085525, new lf.n4(aVar, 5)), oVar, (i10 & 14) | 432);
                oVar.s(false);
                l0.i1 i1VarW = oVar.w();
                if (i1VarW != null) {
                    final int i11 = 0;
                    i1VarW.f26296d = new kg.e() { // from class: qf.x0
                        @Override // kg.e
                        public final Object invoke(Object obj, Object obj2) throws Throwable {
                            int i12 = i11;
                            l0.o oVar2 = (l0.o) obj;
                            ((Integer) obj2).getClass();
                            switch (i12) {
                                case 0:
                                    a1.b(onBack, aVar, oVar2, l0.p.X(i4 | 1));
                                    break;
                                default:
                                    a1.b(onBack, aVar, oVar2, l0.p.X(i4 | 1));
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    return;
                }
                return;
            }
            oVar.W(205233609);
            oVar.s(false);
            oVar.W(1849434622);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = new s0();
                oVar.i0(objM);
            }
            s0 s0Var = (s0) objM;
            oVar.s(false);
            oVar.W(-43352356);
            q5.j jVar = new q5.j(oVar.c().e(), 24);
            oVar.s(false);
            oVar.W(-1224400529);
            boolean zG = ((i10 & 14) == 4) | oVar.g(jVar) | ((i10 & 112) == 32);
            Object objM2 = oVar.M();
            if (zG || objM2 == o0Var) {
                aVar2 = onBack;
                aVar3 = aVar;
                af.j0 j0Var = new af.j0(s0Var, jVar, aVar2, aVar3, 14);
                oVar.i0(j0Var);
                objM2 = j0Var;
            } else {
                aVar2 = onBack;
                aVar3 = aVar;
            }
            oVar.s(false);
            l0.p.j((kg.a) objM2, oVar);
            oVar.W(5004770);
            Object objM3 = oVar.M();
            if (objM3 == o0Var) {
                objM3 = new kf.y(s0Var, 10);
                oVar.i0(objM3);
            }
            oVar.s(false);
            l0.p.e(s0Var, (kg.c) objM3, oVar);
        }
        l0.i1 i1VarW2 = oVar.w();
        if (i1VarW2 != null) {
            final int i12 = 1;
            i1VarW2.f26296d = new kg.e() { // from class: qf.x0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    int i13 = i12;
                    l0.o oVar2 = (l0.o) obj;
                    ((Integer) obj2).getClass();
                    switch (i13) {
                        case 0:
                            a1.b(aVar2, aVar3, oVar2, l0.p.X(i4 | 1));
                            break;
                        default:
                            a1.b(aVar2, aVar3, oVar2, l0.p.X(i4 | 1));
                            break;
                    }
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void c(int i4, l0.o oVar) {
        oVar.X(276452675);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new lf.e4(18);
                oVar.i0(objM);
            }
            oVar.s(false);
            l0.p.e(vf.r.f34459a, (kg.c) objM, oVar);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p3.b(i4, 2);
        }
    }

    public static final void d(t0.a aVar, l0.o oVar, int i4) {
        oVar.X(1965875522);
        if ((i4 & 3) != 2 || !oVar.E()) {
            l0.p.a(f30498b.a(Boolean.TRUE), t0.f.b(oVar, 2080568450, new lf.n4(aVar, 3)), oVar, 48);
            ListIterator listIterator = f30497a.listIterator();
            while (true) {
                s1.q qVar = (s1.q) listIterator;
                if (!qVar.hasNext()) {
                    break;
                }
                s0 s0Var = (s0) qVar.next();
                oVar.U(1164485110, s0Var);
                ((kg.e) s0Var.f30996a.getValue()).invoke(oVar, 0);
                oVar.s(false);
            }
        } else {
            oVar.Q();
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new lf.n4(aVar, i4, 4);
        }
    }
}

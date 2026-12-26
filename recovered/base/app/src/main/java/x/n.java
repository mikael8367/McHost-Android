package x;

import j0.u5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f35228a = new p(x0.b.f35284a, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f35229b = m.f35220b;

    public static final void a(x0.o oVar, l0.o oVar2, int i4) {
        int i10;
        oVar2.X(-211209833);
        if ((i4 & 14) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i10 & 11) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(544976794);
            int i11 = oVar2.P;
            x0.o oVarC = x0.a.c(oVar2, oVar);
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            oVar2.W(1405779621);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(new d0.r(5, iVar));
            } else {
                oVar2.l0();
            }
            l0.p.V(f35229b, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            l0.p.V(oVarC, s1.j.f31845d, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u5(oVar, i4, 1);
        }
    }

    public static final void b(q1.p0 p0Var, q1.q0 q0Var, q1.g0 g0Var, m2.l lVar, int i4, int i10, x0.g gVar) {
        x0.g gVar2;
        Object objF = g0Var.F();
        k kVar = objF instanceof k ? (k) objF : null;
        q1.p0.f(p0Var, q0Var, ((kVar == null || (gVar2 = kVar.J) == null) ? gVar : gVar2).a(cf.e1.a(q0Var.f30208a, q0Var.f30209b), cf.e1.a(i4, i10), lVar));
    }

    public static final q1.h0 c(x0.g gVar, boolean z2, l0.o oVar) {
        q1.h0 h0Var;
        oVar.W(56522820);
        if (!kotlin.jvm.internal.m.a(gVar, x0.b.f35284a) || z2) {
            Boolean boolValueOf = Boolean.valueOf(z2);
            oVar.W(511388516);
            boolean zG = oVar.g(boolValueOf) | oVar.g(gVar);
            Object objM = oVar.M();
            if (zG || objM == l0.k.f26310a) {
                objM = new p(gVar, z2);
                oVar.i0(objM);
            }
            oVar.s(false);
            h0Var = (q1.h0) objM;
        } else {
            h0Var = f35228a;
        }
        oVar.s(false);
        return h0Var;
    }
}

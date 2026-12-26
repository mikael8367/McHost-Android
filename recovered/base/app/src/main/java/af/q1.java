package af;

import cf.u5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f773b;

    public /* synthetic */ q1(Object obj, int i4) {
        this.f772a = i4;
        this.f773b = obj;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f772a;
        x0.l lVar = x0.l.f35300a;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f773b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    a7.b(((a3) obj3).f417c, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((3 & ((Number) obj2).intValue()) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 14);
                    u5 u5Var = (u5) obj3;
                    oVar2.W(-483455358);
                    q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                    String str = u5Var.f4981b;
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24014h, oVar2, 0, 0, 65534);
                    String strB = qf.c.b(new Object[]{u5Var.f4982c}, R.string.t_c4234de736, "%1$s · Installed manually");
                    long j = of.k.f28743u;
                    a7.b(strB, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 384, 0, 131066);
                    a7.b(qf.c.b(new Object[]{u5Var.f4980a}, R.string.t_af04223548, "%1$s · Manage through Files. Automatic updates are disabled."), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar, 12, 10);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(3);
                    lf.a0 a0Var = (lf.a0) obj3;
                    oVar3.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(fVar, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i11 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarK);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar3, i11, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar3), oVar3, 2058660585);
                    a7.b(a0Var.f26651a, null, of.k.f28729f, cf.g1.j(13), f2.s.D, f2.i.f21543c, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 200064, 0, 130962);
                    a7.b(a0Var.f26652b, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                    l.c.w(oVar3, false, true, false, false);
                }
                break;
        }
        return rVar;
    }
}

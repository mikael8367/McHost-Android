package lf;

import cf.ek;
import cf.me;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ we.b f27194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gf.u f27196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27198e;

    public m3(we.b bVar, l0.t0 t0Var, gf.u uVar, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f27194a = bVar;
        this.f27195b = t0Var;
        this.f27196c = uVar;
        this.f27197d = t0Var2;
        this.f27198e = t0Var3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        String strF;
        boolean z8;
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 14);
            x.d dVar = x.i.f35174a;
            x.f fVar = new x.f(6);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarJ);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar, i4, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            we.b bVar = this.f27194a;
            String str = bVar.f34974d;
            String str2 = bVar.f34972b;
            String str3 = bVar.j;
            j0.a7.b(kotlin.jvm.internal.m.a(str, str3) ? str2 : str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24014h, oVar, 0, 0, 65534);
            j0.a7.b(qf.c.b(new Object[]{sg.k.s0(str3) ? str : str3}, R.string.t_6f485918a7, "%1$s · Modrinth"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
            l0.t0 t0Var = this.f27195b;
            me meVar = (me) ((gf.m) t0Var.getValue()).f22645q.get(str2);
            ek ekVar = meVar != null ? meVar.f4337a : null;
            int i10 = ekVar == null ? -1 : l3.f27153a[ekVar.ordinal()];
            if (i10 == -1) {
                z2 = false;
                strF = qf.c.f(R.string.t_56a2999cd9, "Check for compatible updates");
            } else if (i10 == 1) {
                z2 = false;
                strF = qf.c.f(R.string.t_82fb1d5144, "Up to date");
            } else if (i10 == 2) {
                z2 = false;
                strF = qf.c.b(new Object[]{meVar.f4338b}, R.string.t_a5027da26b, "Update available: %1$s");
            } else if (i10 == 3) {
                z2 = false;
                strF = qf.c.f(R.string.t_2c3488c1dc, "No compatible update");
            } else {
                if (i10 != 4) {
                    throw new bb.m(false);
                }
                strF = qf.c.f(R.string.t_f57a8ad55d, "Update check failed — retry");
                z2 = false;
            }
            j0.a7.b(strF, null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
            oVar.W(693286680);
            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, x0.b.E, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            oVar.W(-1633490746);
            gf.u uVar = this.f27196c;
            boolean zI = oVar.i(uVar) | oVar.g(bVar);
            Object objM = oVar.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (zI || objM == o0Var) {
                objM = new bf.v2(9, uVar, bVar);
                oVar.i0(objM);
            }
            oVar.s(false);
            of.f0.o((kg.a) objM, null, !((gf.m) t0Var.getValue()).j, null, null, null, null, q.D0, oVar, 805306368, 506);
            if ((meVar != null ? meVar.f4337a : null) == ek.f3639b) {
                oVar.W(864670070);
                oVar.W(-1633490746);
                boolean zG = oVar.g(bVar);
                Object objM2 = oVar.M();
                if (zG || objM2 == o0Var) {
                    objM2 = new k3(bVar, this.f27197d, 0);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                of.f0.o((kg.a) objM2, null, !((gf.m) t0Var.getValue()).f22639k, null, null, null, null, q.E0, oVar, 805306368, 506);
            } else {
                oVar.W(1035100053);
            }
            oVar.s(false);
            oVar.W(-1633490746);
            boolean zG2 = oVar.g(bVar);
            Object objM3 = oVar.M();
            if (zG2 || objM3 == o0Var) {
                z8 = true;
                objM3 = new k3(bVar, this.f27198e, 1);
                oVar.i0(objM3);
            } else {
                z8 = true;
            }
            oVar.s(false);
            of.f0.o((kg.a) objM3, null, !((gf.m) t0Var.getValue()).f22639k, null, null, null, null, q.F0, oVar, 805306368, 506);
            l.c.w(oVar, false, z8, false, false);
            l.c.w(oVar, false, z8, false, false);
        }
        return vf.r.f34459a;
    }
}

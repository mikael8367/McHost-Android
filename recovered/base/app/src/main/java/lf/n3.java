package lf;

import com.fatfrog.mchost.R;
import java.io.File;
import java.text.DateFormat;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27232a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f27235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f27236e;

    public n3(cf.i0 i0Var, t1.r0 r0Var, l0.t0 t0Var, l0.t0 t0Var2) {
        this.f27235d = i0Var;
        this.f27236e = r0Var;
        this.f27233b = t0Var;
        this.f27234c = t0Var2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x011d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0121  */
    /* JADX WARN: Code duplicated, block: B:32:0x0141  */
    /* JADX WARN: Code duplicated, block: B:38:0x015e  */
    /* JADX WARN: Code duplicated, block: B:44:0x01a0  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        vf.r rVar;
        int i4;
        boolean zI;
        Object objM;
        boolean z8;
        boolean zI2;
        Object objM2;
        boolean z10;
        int i10 = this.f27232a;
        vf.r rVar2 = vf.r.f34459a;
        Object obj3 = this.f27236e;
        l0.t0 t0Var = this.f27234c;
        l0.t0 t0Var2 = this.f27233b;
        Object obj4 = this.f27235d;
        x0.l lVar = x0.l.f35300a;
        l0.o0 o0Var = l0.k.f26310a;
        switch (i10) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(lVar, 14);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(6);
                    cf.i0 i0Var = (cf.i0) obj4;
                    t1.r0 r0Var = (t1.r0) obj3;
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i11 = oVar.P;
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
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    String str = i0Var.f3948c;
                    String str2 = i0Var.f3949d;
                    j0.a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24014h, oVar, 0, 0, 65534);
                    j0.a7.b(qf.c.b(new Object[]{i0Var.f3951f, str2}, R.string.cf_installed_line, "%1$s · %2$s · CurseForge"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    x.l(i0Var.f3948c, str2, null, null, false, false, oVar, 28032, 32);
                    oVar.W(693286680);
                    q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, x0.b.E, oVar);
                    oVar.W(-1323940314);
                    int i12 = oVar.P;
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
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar, i12, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    if (sg.k.s0(i0Var.f3952g)) {
                        z2 = false;
                        oVar.W(1418915332);
                    } else {
                        oVar.W(-231327914);
                        oVar.W(-1746271574);
                        boolean zI3 = oVar.i(r0Var) | oVar.g(i0Var);
                        Object objM3 = oVar.M();
                        if (zI3 || objM3 == o0Var) {
                            objM3 = new bf.v2(10, r0Var, i0Var);
                            oVar.i0(objM3);
                        }
                        z2 = false;
                        oVar.s(false);
                        of.f0.o((kg.a) objM3, null, false, null, null, null, null, q.G0, oVar, 805306368, 510);
                    }
                    oVar.s(z2);
                    oVar.W(-1633490746);
                    boolean zG = oVar.g(i0Var);
                    Object objM4 = oVar.M();
                    if (zG || objM4 == o0Var) {
                        objM4 = new bf.v2(11, i0Var, t0Var2);
                        oVar.i0(objM4);
                    }
                    oVar.s(false);
                    of.f0.o((kg.a) objM4, null, !((gf.m) t0Var.getValue()).f22639k, null, null, null, null, q.H0, oVar, 805306368, 506);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                }
                return rVar2;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                    return rVar2;
                }
                x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.layout.c.f1153a, 12);
                File file = (File) obj4;
                l0.t0 t0Var3 = (l0.t0) obj3;
                oVar2.W(-483455358);
                q1.h0 h0VarA3 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                oVar2.W(-1323940314);
                int i13 = oVar2.P;
                l0.e1 e1VarO3 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH3 = q1.v0.h(oVarJ2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                s1.h hVar4 = s1.j.f31847f;
                l0.p.V(h0VarA3, hVar4, oVar2);
                s1.h hVar5 = s1.j.f31846e;
                l0.p.V(e1VarO3, hVar5, oVar2);
                s1.h hVar6 = s1.j.f31848g;
                if (!oVar2.O) {
                    rVar = rVar2;
                    if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                    }
                    l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                    String str3 = DateFormat.getDateTimeInstance(2, 3).format(new Date(file.lastModified()));
                    kotlin.jvm.internal.m.e(str3, "format(...)");
                    j0.a7.b(str3, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i, oVar2, 0, 0, 65534);
                    oVar2.W(693286680);
                    q1.h0 h0VarA4 = x.a1.a(x.i.f35174a, x0.b.E, oVar2);
                    oVar2.W(-1323940314);
                    i4 = oVar2.P;
                    l0.e1 e1VarO4 = oVar2.o();
                    t0.a aVarH4 = q1.v0.h(lVar);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA4, hVar4, oVar2);
                    l0.p.V(e1VarO4, hVar5, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar2, i4, hVar6);
                    }
                    l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
                    oVar2.W(-1633490746);
                    zI = oVar2.i(file);
                    objM = oVar2.M();
                    if (!zI || objM == o0Var) {
                        z8 = false;
                        objM = new s7(file, t0Var2, 0);
                        oVar2.i0(objM);
                    } else {
                        z8 = false;
                    }
                    oVar2.s(z8);
                    of.f0.o((kg.a) objM, null, !x6.d(t0Var), null, null, null, null, x.f27731s, oVar2, 805306368, 506);
                    oVar2.W(-1633490746);
                    zI2 = oVar2.i(file);
                    objM2 = oVar2.M();
                    if (!zI2 || objM2 == o0Var) {
                        z10 = true;
                        objM2 = new s7(file, t0Var3, 1);
                        oVar2.i0(objM2);
                    } else {
                        z10 = true;
                    }
                    oVar2.s(false);
                    of.f0.o((kg.a) objM2, null, !((Boolean) t0Var.getValue()).booleanValue(), null, null, null, null, x.f27732t, oVar2, 805306368, 506);
                    l.c.w(oVar2, false, z10, false, false);
                    l.c.w(oVar2, false, z10, false, false);
                    return rVar;
                }
                rVar = rVar2;
                l.c.r(i13, oVar2, i13, hVar6);
                l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                String str4 = DateFormat.getDateTimeInstance(2, 3).format(new Date(file.lastModified()));
                kotlin.jvm.internal.m.e(str4, "format(...)");
                j0.a7.b(str4, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i, oVar2, 0, 0, 65534);
                oVar2.W(693286680);
                q1.h0 h0VarA5 = x.a1.a(x.i.f35174a, x0.b.E, oVar2);
                oVar2.W(-1323940314);
                i4 = oVar2.P;
                l0.e1 e1VarO5 = oVar2.o();
                t0.a aVarH5 = q1.v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA5, hVar4, oVar2);
                l0.p.V(e1VarO5, hVar5, oVar2);
                if (oVar2.O) {
                    l.c.r(i4, oVar2, i4, hVar6);
                } else {
                    l.c.r(i4, oVar2, i4, hVar6);
                }
                l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                oVar2.W(-1633490746);
                zI = oVar2.i(file);
                objM = oVar2.M();
                if (zI) {
                    z8 = false;
                    objM = new s7(file, t0Var2, 0);
                    oVar2.i0(objM);
                } else {
                    z8 = false;
                    objM = new s7(file, t0Var2, 0);
                    oVar2.i0(objM);
                }
                oVar2.s(z8);
                of.f0.o((kg.a) objM, null, !x6.d(t0Var), null, null, null, null, x.f27731s, oVar2, 805306368, 506);
                oVar2.W(-1633490746);
                zI2 = oVar2.i(file);
                objM2 = oVar2.M();
                if (zI2) {
                    z10 = true;
                    objM2 = new s7(file, t0Var3, 1);
                    oVar2.i0(objM2);
                } else {
                    z10 = true;
                    objM2 = new s7(file, t0Var3, 1);
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                of.f0.o((kg.a) objM2, null, !((Boolean) t0Var.getValue()).booleanValue(), null, null, null, null, x.f27732t, oVar2, 805306368, 506);
                l.c.w(oVar2, false, z10, false, false);
                l.c.w(oVar2, false, z10, false, false);
                return rVar;
        }
    }

    public n3(File file, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3) {
        this.f27235d = file;
        this.f27233b = t0Var;
        this.f27234c = t0Var2;
        this.f27236e = t0Var3;
    }
}

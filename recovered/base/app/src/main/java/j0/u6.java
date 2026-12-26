package j0;

import cf.pc;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24628b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f24633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f24634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final x0.o f24635i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f24627a = cf.v.a(0, 0, 0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24629c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f24630d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f24631e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f24632f = 24;

    static {
        float f10 = 16;
        f24628b = f10;
        f24633g = f10;
        f24634h = f10;
        float f11 = 48;
        f24635i = androidx.compose.foundation.layout.c.a(x0.l.f35300a, f11, f11);
    }

    public static final void a(String str, kg.e eVar, g2.d0 d0Var, kg.e eVar2, kg.e eVar3, kg.e eVar4, kg.e eVar5, kg.e eVar6, kg.e eVar7, boolean z2, boolean z8, boolean z10, w.k kVar, x.t0 t0Var, m6 m6Var, t0.a aVar, l0.o oVar, int i4, int i10) {
        int i11;
        kg.e eVar8;
        kg.e eVar9;
        int i12;
        n2 n2Var;
        oVar.X(-947035500);
        if ((i4 & 6) == 0) {
            i11 = (oVar.g(x6.f24735a) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar.g(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            eVar8 = eVar;
            i11 |= oVar.i(eVar8) ? 256 : 128;
        } else {
            eVar8 = eVar;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar.g(d0Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar.i(eVar2) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            eVar9 = eVar3;
            i11 |= oVar.i(eVar9) ? 131072 : 65536;
        } else {
            eVar9 = eVar3;
        }
        if ((i4 & 1572864) == 0) {
            i11 |= oVar.i(eVar4) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i11 |= oVar.i(eVar5) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i11 |= oVar.i(null) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= oVar.i(eVar6) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVar.i(eVar7) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVar.h(z8) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= oVar.h(z10) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= oVar.g(kVar) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i12 |= oVar.g(t0Var) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= oVar.g(m6Var) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= oVar.i(aVar) ? 8388608 : 4194304;
        }
        if ((i11 & 306783379) == 306783378 && (i12 & 4793491) == 4793490 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(-646389284);
            boolean z11 = ((i11 & 112) == 32) | ((i11 & 7168) == 2048);
            Object objM = oVar.M();
            if (z11 || objM == l0.k.f26310a) {
                objM = d0Var.a(new a2.g(6, str, null));
                oVar.i0(objM);
            }
            oVar.s(false);
            String str2 = ((g2.b0) objM).f21824a.f79a;
            if (((Boolean) pc.e(kVar, oVar, (i12 >> 12) & 14).getValue()).booleanValue()) {
                n2Var = n2.f24403a;
            } else {
                n2Var = str2.length() == 0 ? n2.f24404b : n2.f24405c;
            }
            t6 t6Var = new t6(m6Var, z8, z10, kVar);
            l0.i2 i2Var = d7.f24060a;
            c7 c7Var = (c7) oVar.l(i2Var);
            a2.b0 b0Var = c7Var.j;
            a2.b0 b0Var2 = c7Var.f24017l;
            long jB = b0Var.b();
            long j = d1.u.f19349g;
            boolean z12 = (d1.u.d(jB, j) && !d1.u.d(b0Var2.b(), j)) || (!d1.u.d(b0Var.b(), j) && d1.u.d(b0Var2.b(), j));
            j5 j5Var = j5.f24259a;
            oVar.W(-646388325);
            long jB2 = ((c7) oVar.l(i2Var)).f24017l.b();
            oVar.W(-646388264);
            if (z12 && jB2 == j) {
                jB2 = ((d1.u) t6Var.invoke(n2Var, oVar, 0)).f19351a;
            }
            oVar.s(false);
            oVar.s(false);
            oVar.W(-646388132);
            long jB3 = ((c7) oVar.l(i2Var)).j.b();
            oVar.W(-646388071);
            if (z12 && jB3 == j) {
                jB3 = ((d1.u) t6Var.invoke(n2Var, oVar, 0)).f19351a;
            }
            oVar.s(false);
            oVar.s(false);
            j5Var.a(n2Var, jB2, jB3, t6Var, eVar2 != null, t0.f.b(oVar, 1290853831, new r6(eVar2, m6Var, z8, z10, kVar, eVar9, str2, eVar6, eVar4, eVar5, eVar7, eVar8, z2, t0Var, z12, b0Var, b0Var2, aVar)), oVar, 1769472);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s6(str, eVar, d0Var, eVar2, eVar3, eVar4, eVar5, eVar6, eVar7, z2, z8, z10, kVar, t0Var, m6Var, aVar, i4, i10);
        }
    }

    public static final void b(long j, a2.b0 b0Var, kg.e eVar, l0.o oVar, int i4, int i10) {
        int i11;
        long j10;
        l0.o oVar2;
        kg.e eVar2;
        a2.b0 b0Var2;
        oVar.X(-1520066345);
        int i12 = (oVar.f(j) ? 4 : 2) | i4;
        int i13 = i10 & 2;
        if (i13 != 0) {
            i11 = i12 | 48;
        } else {
            i11 = i12 | (oVar.g(b0Var) ? 32 : 16);
        }
        int i14 = i11 | (oVar.i(eVar) ? 256 : 128);
        if ((i14 & 147) == 146 && oVar.E()) {
            oVar.Q();
            j10 = j;
            oVar2 = oVar;
            eVar2 = eVar;
            b0Var2 = b0Var;
        } else {
            if (i13 != 0) {
                b0Var = null;
            }
            a2.b0 b0Var3 = b0Var;
            t0.a aVarB = t0.f.b(oVar, 1449369305, new o6(j, eVar, 2));
            if (b0Var3 != null) {
                oVar.W(1830467586);
                j10 = j;
                oVar2 = oVar;
                t1.o(j10, b0Var3, eVar, oVar2, i14 & 1022);
                eVar2 = eVar;
                oVar2.s(false);
            } else {
                j10 = j;
                oVar2 = oVar;
                eVar2 = eVar;
                oVar2.W(1830467667);
                aVarB.invoke(oVar2, 6);
                oVar2.s(false);
            }
            b0Var2 = b0Var3;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l4(j10, b0Var2, eVar2, i4, i10);
        }
    }

    public static final Object c(q1.g0 g0Var) {
        Object objF = g0Var.F();
        q1.s sVar = objF instanceof q1.s ? (q1.s) objF : null;
        if (sVar != null) {
            return sVar.J;
        }
        return null;
    }
}

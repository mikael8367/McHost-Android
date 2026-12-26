package q1;

import cf.l3;
import com.unity3d.services.UnityAdsConstants;
import d0.y1;
import kb.a2;
import l0.e1;
import l0.i1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l0 f30227a = new l0(4);

    public static final long a(float f10, float f11) {
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
        int i4 = u0.f30220b;
        return jFloatToRawIntBits;
    }

    public static final void b(y0 y0Var, x0.o oVar, kg.e eVar, l0.o oVar2, int i4) throws Throwable {
        oVar2.X(-511989831);
        int i10 = oVar2.P;
        l0.m mVarQ = l0.p.Q(oVar2);
        x0.o oVarC = x0.a.c(oVar2, oVar);
        e1 e1VarO = oVar2.o();
        oVar2.W(1405779621);
        oVar2.Z();
        int i11 = 0;
        if (oVar2.O) {
            oVar2.n(new e(i11, 2));
        } else {
            oVar2.l0();
        }
        l0.p.V(y0Var, y0Var.f30244c, oVar2);
        l0.p.V(mVarQ, y0Var.f30245d, oVar2);
        l0.p.V(eVar, y0Var.f30246e, oVar2);
        s1.k.f31854y.getClass();
        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
        l0.p.V(oVarC, s1.j.f31845d, oVar2);
        s1.h hVar = s1.j.f31848g;
        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
            l.c.r(i10, oVar2, i10, hVar);
        }
        oVar2.s(true);
        oVar2.s(false);
        if (!oVar2.E()) {
            l0.p.j(new a2.a(y0Var, 26), oVar2);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.a(y0Var, oVar, eVar, i4, 1);
        }
    }

    public static final void c(x0.o oVar, kg.e eVar, l0.o oVar2, int i4, int i10) throws Throwable {
        int i11;
        oVar2.X(-1298353104);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i4 | 6;
        } else if ((i4 & 14) == 0) {
            i11 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 112) == 0) {
            i11 |= oVar2.i(eVar) ? 32 : 16;
        }
        if ((i11 & 91) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            if (i12 != 0) {
                oVar = x0.l.f35300a;
            }
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            if (objM == l0.k.f26310a) {
                objM = new y0(l0.f30196b);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            int i13 = i11 << 3;
            b((y0) objM, oVar, eVar, oVar2, (i13 & 896) | (i13 & 112) | 8);
        }
        x0.o oVar3 = oVar;
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f0.x(oVar3, eVar, i4, i10, 1);
        }
    }

    public static final c1.d d(r rVar) {
        r rVarG = rVar.G();
        return rVarG != null ? rVarG.y(rVar, true) : new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, (int) (rVar.l() >> 32), (int) (rVar.l() & 4294967295L));
    }

    public static final c1.d e(r rVar) {
        r rVarF = f(rVar);
        c1.d dVarY = f(rVar).y(rVar, true);
        float fL = (int) (rVarF.l() >> 32);
        float fL2 = (int) (rVarF.l() & 4294967295L);
        float fM = l3.m(dVarY.f2942a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fL);
        float fM2 = l3.m(dVarY.f2943b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fL2);
        float fM3 = l3.m(dVarY.f2944c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fL);
        float fM4 = l3.m(dVarY.f2945d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fL2);
        if (fM == fM3 || fM2 == fM4) {
            return c1.d.f2941e;
        }
        long jD = rVarF.d(d9.a.a(fM, fM2));
        long jD2 = rVarF.d(d9.a.a(fM3, fM2));
        long jD3 = rVarF.d(d9.a.a(fM3, fM4));
        long jD4 = rVarF.d(d9.a.a(fM, fM4));
        float fD = c1.c.d(jD);
        float[] fArr = {c1.c.d(jD2), c1.c.d(jD4), c1.c.d(jD3)};
        for (int i4 = 0; i4 < 3; i4++) {
            fD = Math.min(fD, fArr[i4]);
        }
        float fE = c1.c.e(jD);
        float[] fArr2 = {c1.c.e(jD2), c1.c.e(jD4), c1.c.e(jD3)};
        for (int i10 = 0; i10 < 3; i10++) {
            fE = Math.min(fE, fArr2[i10]);
        }
        float fD2 = c1.c.d(jD);
        float[] fArr3 = {c1.c.d(jD2), c1.c.d(jD4), c1.c.d(jD3)};
        for (int i11 = 0; i11 < 3; i11++) {
            fD2 = Math.max(fD2, fArr3[i11]);
        }
        float fE2 = c1.c.e(jD);
        float[] fArr4 = {c1.c.e(jD2), c1.c.e(jD4), c1.c.e(jD3)};
        for (int i12 = 0; i12 < 3; i12++) {
            fE2 = Math.max(fE2, fArr4[i12]);
        }
        return new c1.d(fD, fE, fD2, fE2);
    }

    public static final r f(r rVar) {
        r rVar2;
        r rVarG = rVar.G();
        while (true) {
            r rVar3 = rVarG;
            rVar2 = rVar;
            rVar = rVar3;
            if (rVar == null) {
                break;
            }
            rVarG = rVar.G();
        }
        s1.w0 w0Var = rVar2 instanceof s1.w0 ? (s1.w0) rVar2 : null;
        if (w0Var == null) {
            return rVar2;
        }
        s1.w0 w0Var2 = w0Var.G;
        while (true) {
            s1.w0 w0Var3 = w0Var2;
            s1.w0 w0Var4 = w0Var;
            w0Var = w0Var3;
            if (w0Var == null) {
                return w0Var4;
            }
            w0Var2 = w0Var.G;
        }
    }

    public static final s1.p0 g(s1.p0 p0Var) {
        androidx.compose.ui.node.a aVar = p0Var.E.E;
        while (true) {
            androidx.compose.ui.node.a aVarR = aVar.r();
            androidx.compose.ui.node.a aVar2 = null;
            if ((aVarR != null ? aVarR.f1214c : null) == null) {
                s1.p0 p0VarC0 = ((s1.w0) aVar.S.f6748d).C0();
                kotlin.jvm.internal.m.c(p0VarC0);
                return p0VarC0;
            }
            androidx.compose.ui.node.a aVarR2 = aVar.r();
            if (aVarR2 != null) {
                aVar2 = aVarR2.f1214c;
            }
            kotlin.jvm.internal.m.c(aVar2);
            androidx.compose.ui.node.a aVarR3 = aVar.r();
            kotlin.jvm.internal.m.c(aVarR3);
            aVar = aVarR3.f1214c;
            kotlin.jvm.internal.m.c(aVar);
        }
    }

    public static final t0.a h(x0.o oVar) {
        return new t0.a(-1586257396, new y1(oVar, 4), true);
    }

    public static final x0.o i(x0.o oVar, kg.c cVar) {
        return oVar.j(new n0(cVar));
    }

    public static final long j(r rVar) {
        int i4 = c1.c.f2939e;
        return rVar.Q(c1.c.f2936b);
    }

    public static final long k(long j, long j10) {
        float fD = c1.f.d(j);
        long j11 = u0.f30219a;
        if (j10 == j11) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32)) * fD;
        float fB = c1.f.b(j);
        if (j10 != j11) {
            return a2.a(fIntBitsToFloat, Float.intBitsToFloat((int) (j10 & 4294967295L)) * fB);
        }
        throw new IllegalStateException("ScaleFactor is unspecified");
    }
}

package j0;

import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class d3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24039a = 48;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24040b = 12;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24041c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f24042d = 112;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f24043e = 280;

    public static final void a(t.g0 g0Var, l0.t0 t0Var, u.n1 n1Var, x0.o oVar, t0.a aVar, l0.o oVar2, int i4) {
        t.b1 b1VarP;
        boolean z2;
        oVar2.X(-1289304092);
        if (((i4 | (oVar2.g(g0Var) ? 4 : 2) | (oVar2.g(n1Var) ? 256 : 128) | (oVar2.g(oVar) ? 2048 : 1024) | (oVar2.i(aVar) ? 16384 : 8192)) & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(882913843);
            oVar2.W(1643203617);
            oVar2.W(1157296644);
            boolean zG = oVar2.g(g0Var);
            Object objM = oVar2.M();
            Object obj = l0.k.f26310a;
            if (zG || objM == obj) {
                objM = new t.y0(g0Var, "DropDownMenu", 0);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            t.y0 y0Var = (t.y0) objM;
            y0Var.a(g0Var.f32385c.getValue(), oVar2, 0);
            l0.a1 a1Var = y0Var.f32481c;
            oVar2.W(1951103416);
            boolean zG2 = oVar2.g(y0Var);
            Object objM2 = oVar2.M();
            if (zG2 || objM2 == obj) {
                objM2 = new t.a1(y0Var, 0);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            l0.p.e(y0Var, (kg.c) objM2, oVar2);
            oVar2.s(false);
            oVar2.s(false);
            oVar2.W(-1338768149);
            t.c1 c1Var = t.d1.f32361a;
            oVar2.W(-142660079);
            boolean zBooleanValue = ((Boolean) y0Var.b()).booleanValue();
            oVar2.W(2092995144);
            float f10 = zBooleanValue ? 1.0f : 0.8f;
            oVar2.s(false);
            Float fValueOf = Float.valueOf(f10);
            boolean zBooleanValue2 = ((Boolean) a1Var.getValue()).booleanValue();
            oVar2.W(2092995144);
            float f11 = zBooleanValue2 ? 1.0f : 0.8f;
            oVar2.s(false);
            Float fValueOf2 = Float.valueOf(f11);
            t.u0 u0VarC = y0Var.c();
            oVar2.W(-952455731);
            Boolean bool = Boolean.FALSE;
            Boolean bool2 = Boolean.TRUE;
            if (u0VarC.b(bool, bool2)) {
                b1VarP = t.c.p(120, 0, t.v.f32462b, 2);
                z2 = false;
            } else {
                b1VarP = t.c.p(1, 74, null, 4);
                z2 = false;
            }
            oVar2.s(z2);
            Object objJ = t.c.j(y0Var, fValueOf, fValueOf2, b1VarP, c1Var, oVar2);
            oVar2.s(z2);
            oVar2.s(z2);
            oVar2.W(-1338768149);
            oVar2.W(-142660079);
            boolean zBooleanValue3 = ((Boolean) y0Var.b()).booleanValue();
            oVar2.W(1546829492);
            float f12 = zBooleanValue3 ? 1.0f : 0.0f;
            oVar2.s(false);
            Float fValueOf3 = Float.valueOf(f12);
            boolean zBooleanValue4 = ((Boolean) a1Var.getValue()).booleanValue();
            oVar2.W(1546829492);
            float f13 = zBooleanValue4 ? 1.0f : 0.0f;
            oVar2.s(false);
            Float fValueOf4 = Float.valueOf(f13);
            t.u0 u0VarC2 = y0Var.c();
            oVar2.W(-1498621383);
            t.b1 b1VarP2 = u0VarC2.b(bool, bool2) ? t.c.p(30, 0, null, 6) : t.c.p(75, 0, null, 6);
            oVar2.s(false);
            Object objJ2 = t.c.j(y0Var, fValueOf3, fValueOf4, b1VarP2, c1Var, oVar2);
            oVar2.s(false);
            oVar2.s(false);
            oVar2.W(1402453378);
            boolean zG3 = oVar2.g(objJ) | oVar2.g(objJ2);
            Object objM3 = oVar2.M();
            if (zG3 || objM3 == obj) {
                objM3 = new b1.e(5, t0Var, objJ, objJ2);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            x0.o oVarA = androidx.compose.ui.graphics.a.a(x0.l.f35300a, (kg.c) objM3);
            d1.m0 m0VarA = b5.a(k0.q.f25345b, oVar2);
            long jC = k1.c((i1) oVar2.l(k1.f24278a), 35);
            float f14 = k0.q.f25344a;
            k6.a(oVarA, m0VarA, jC, 0L, f14, f14, null, t0.f.b(oVar2, -1266256833, new d0.m0(oVar, n1Var, aVar, 2)), oVar2, 12804096, 72);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(g0Var, t0Var, n1Var, oVar, aVar, i4);
        }
    }

    public static final void b(t0.a aVar, kg.a aVar2, x0.o oVar, kg.e eVar, kg.e eVar2, boolean z2, b3 b3Var, x.t0 t0Var, w.k kVar, l0.o oVar2, int i4) {
        int i10;
        kg.a aVar3;
        kg.e eVar3;
        b3 b3Var2;
        w.k kVar2;
        oVar2.X(-1564716777);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            aVar3 = aVar2;
            i10 |= oVar2.i(aVar3) ? 32 : 16;
        } else {
            aVar3 = aVar2;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.g(oVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            eVar3 = eVar;
            i10 |= oVar2.i(eVar3) ? 2048 : 1024;
        } else {
            eVar3 = eVar;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(eVar2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.h(z2) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            b3Var2 = b3Var;
            i10 |= oVar2.g(b3Var2) ? 1048576 : 524288;
        } else {
            b3Var2 = b3Var;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar2.g(t0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            kVar2 = kVar;
            i10 |= oVar2.g(kVar2) ? 67108864 : 33554432;
        } else {
            kVar2 = kVar;
        }
        if ((i10 & 38347923) == 38347922 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarI = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.a.e(oVar, kVar2, i0.m.a(true, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar2, 6, 6), z2, null, aVar3, 24).j(androidx.compose.foundation.layout.c.f1153a), f24042d, k0.q.f25346c, f24043e, 8), t0Var);
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA = x.a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarI);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            a7.a(d7.a((c7) oVar2.l(d7.f24060a), k0.q.f25349f), t0.f.b(oVar2, 1065051884, new c3(eVar3, b3Var2, z2, eVar2, aVar)), oVar2, 48);
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y0(aVar, aVar2, oVar, eVar, eVar2, z2, b3Var, t0Var, kVar, i4);
        }
    }
}

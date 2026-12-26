package j0;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class f6 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f24128d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f24130f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24125a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24126b = 30;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f24127c = 16;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f24129e = 6;

    static {
        float f10 = 8;
        f24128d = f10;
        f24130f = f10;
    }

    public static final void a(x0.o oVar, kg.e eVar, kg.e eVar2, d1.m0 m0Var, long j, long j10, long j11, long j12, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        int i10;
        kg.e eVar3;
        kg.e eVar4;
        d1.m0 m0Var2;
        int i11;
        t0.a aVar2;
        oVar2.X(-1235788955);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            eVar3 = eVar;
            i10 |= oVar2.i(eVar3) ? 32 : 16;
        } else {
            eVar3 = eVar;
        }
        if ((i4 & 384) == 0) {
            eVar4 = eVar2;
            i10 |= oVar2.i(eVar4) ? 256 : 128;
        } else {
            eVar4 = eVar2;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.h(false) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            m0Var2 = m0Var;
            i10 |= oVar2.g(m0Var2) ? 16384 : 8192;
        } else {
            m0Var2 = m0Var;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.f(j) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i10 |= oVar2.f(j10) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar2.f(j11) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i11 = i10 | (oVar2.f(j12) ? 67108864 : 33554432);
        } else {
            i11 = i10;
        }
        if ((805306368 & i4) == 0) {
            aVar2 = aVar;
            i11 |= oVar2.i(aVar2) ? 536870912 : 268435456;
        } else {
            aVar2 = aVar;
        }
        if ((306783379 & i11) == 306783378 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.S();
            if ((i4 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            float f10 = k0.y.f25406a;
            t0.a aVarB = t0.f.b(oVar2, -1829663446, new c6(eVar3, aVar2, eVar4, j11, j12));
            int i12 = i11 >> 9;
            k6.a(oVar, m0Var2, j, j10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, null, aVarB, oVar2, (i11 & 14) | 12779520 | (i12 & 112) | (i12 & 896) | (i12 & 7168), 80);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d6(oVar, eVar, eVar2, m0Var, j, j10, j11, j12, aVar, i4);
        }
    }

    public static final void b(v5 v5Var, x0.o oVar, d1.m0 m0Var, long j, long j10, long j11, long j12, long j13, l0.o oVar2, int i4) throws Throwable {
        int i10;
        long jD;
        long jD2;
        int i11;
        long j14;
        long j15;
        long j16;
        d1.m0 m0Var2;
        x0.o oVar3;
        x0.o oVar4;
        d1.m0 m0Var3;
        long j17;
        long j18;
        long j19;
        oVar2.X(274621471);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.g(v5Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        int i12 = i10 | 432;
        if ((i4 & 3072) == 0) {
            i12 = i10 | 1456;
        }
        if ((i4 & 24576) == 0) {
            i12 |= 8192;
        }
        if ((196608 & i4) == 0) {
            i12 |= 65536;
        }
        if ((1572864 & i4) == 0) {
            i12 |= 524288;
        }
        if ((12582912 & i4) == 0) {
            i12 |= 4194304;
        }
        if ((100663296 & i4) == 0) {
            i12 |= 33554432;
        }
        if ((38347923 & i12) == 38347922 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            m0Var3 = m0Var;
            j17 = j;
            j18 = j10;
            j19 = j11;
            j15 = j12;
            j16 = j13;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                oVar2.W(-551629101);
                d1.m0 m0VarA = b5.a(k0.y.f25407b, oVar2);
                oVar2.s(false);
                oVar2.W(987938253);
                jD = k1.d(6, oVar2);
                oVar2.s(false);
                oVar2.W(1021310823);
                jD2 = k1.d(k0.y.f25409d, oVar2);
                oVar2.s(false);
                oVar2.W(743425465);
                long jD3 = k1.d(5, oVar2);
                oVar2.s(false);
                oVar2.W(-1313141593);
                long jD4 = k1.d(5, oVar2);
                oVar2.s(false);
                oVar2.W(-528602817);
                long jD5 = k1.d(k0.y.f25408c, oVar2);
                oVar2.s(false);
                i11 = i12 & (-268434433);
                j14 = jD3;
                j15 = jD4;
                j16 = jD5;
                m0Var2 = m0VarA;
                oVar3 = x0.l.f35300a;
            } else {
                oVar2.Q();
                m0Var2 = m0Var;
                jD = j;
                jD2 = j10;
                j14 = j11;
                j15 = j12;
                j16 = j13;
                i11 = i12 & (-268434433);
                oVar3 = oVar;
            }
            oVar2.t();
            v5Var.f24655a.getClass();
            v5Var.f24655a.getClass();
            a(androidx.compose.foundation.layout.a.j(oVar3, 12), null, null, m0Var2, jD, jD2, j15, j16, t0.f.b(oVar2, -1266389126, new t5(v5Var, 1)), oVar2, ((i11 << 3) & 7168) | 805306368);
            oVar4 = oVar3;
            m0Var3 = m0Var2;
            j17 = jD;
            j18 = jD2;
            j19 = j14;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e6(v5Var, oVar4, m0Var3, j17, j18, j19, j15, j16, i4);
        }
    }

    public static final void c(t0.a aVar, kg.e eVar, kg.e eVar2, a2.b0 b0Var, long j, long j10, l0.o oVar, int i4) throws Throwable {
        int i10;
        kg.e eVar3;
        a2.b0 b0Var2;
        kg.e eVar4;
        boolean z2;
        boolean z8;
        long j11;
        oVar.X(-903235475);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(aVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(eVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(eVar2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar.g(b0Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.f(j) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar.f(j10) ? 131072 : 65536;
        }
        if ((74899 & i10) == 74898 && oVar.E()) {
            oVar.Q();
            j11 = j10;
            eVar3 = eVar;
            b0Var2 = b0Var;
            eVar4 = eVar2;
        } else {
            float f10 = eVar2 == null ? f24128d : 0;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, f24127c, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
            oVar.W(44739392);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new b1(2);
                oVar.i0(objM);
            }
            q1.h0 h0Var = (q1.h0) objM;
            oVar.s(false);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            int i12 = i10;
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0Var, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.ui.layout.a.c(lVar, "text"), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f24129e, 1);
            oVar.W(733328855);
            x0.g gVar = x0.b.f35284a;
            q1.h0 h0VarC = x.n.c(gVar, false, oVar);
            oVar.W(-1323940314);
            int i13 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(oVarL);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar, i13, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            aVar.invoke(oVar, Integer.valueOf(i12 & 14));
            boolean z10 = false;
            oVar.s(false);
            oVar.s(true);
            oVar.s(false);
            oVar.s(false);
            oVar.W(-167734260);
            if (eVar != null) {
                x0.o oVarC = androidx.compose.ui.layout.a.c(lVar, HandleInvocationsFromAdViewer.KEY_ACTION);
                oVar.W(733328855);
                q1.h0 h0VarC2 = x.n.c(gVar, false, oVar);
                oVar.W(-1323940314);
                int i14 = oVar.P;
                l0.e1 e1VarO3 = oVar.o();
                t0.a aVarH3 = q1.v0.h(oVarC);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC2, hVar, oVar);
                l0.p.V(e1VarO3, hVar2, oVar);
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                    l.c.r(i14, oVar, i14, hVar3);
                }
                l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                b0Var2 = b0Var;
                eVar3 = eVar;
                l0.p.c(new l0.h1[]{s1.f24544a.a(new d1.u(j)), a7.f23934a.a(b0Var2)}, eVar3, oVar, i12 & 112);
                z10 = false;
                l.c.w(oVar, false, true, false, false);
            } else {
                eVar3 = eVar;
                b0Var2 = b0Var;
            }
            oVar.s(z10);
            oVar.W(44738899);
            if (eVar2 != null) {
                x0.o oVarC2 = androidx.compose.ui.layout.a.c(lVar, "dismissAction");
                oVar.W(733328855);
                q1.h0 h0VarC3 = x.n.c(gVar, z10, oVar);
                oVar.W(-1323940314);
                int i15 = oVar.P;
                l0.e1 e1VarO4 = oVar.o();
                t0.a aVarH4 = q1.v0.h(oVarC2);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC3, hVar, oVar);
                l0.p.V(e1VarO4, hVar2, oVar);
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar, i15, hVar3);
                }
                l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
                j11 = j10;
                eVar4 = eVar2;
                l0.p.a(s1.f24544a.a(new d1.u(j11)), eVar4, oVar, (i12 >> 3) & 112);
                z8 = true;
                z2 = false;
                l.c.w(oVar, false, true, false, false);
            } else {
                eVar4 = eVar2;
                z2 = z10;
                z8 = true;
                j11 = j10;
            }
            l.c.w(oVar, z2, z2, z8, z2);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a6(aVar, eVar3, eVar4, b0Var2, j, j11, i4);
        }
    }
}

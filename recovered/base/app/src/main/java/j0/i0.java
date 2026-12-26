package j0;

import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f24199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f24200b;

    static {
        float f10 = 16;
        if (Float.isNaN(0.8f) || Float.isNaN(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) || Float.isNaN(0.8f) || Float.isNaN(0.15f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: 0.8, 0.0, 0.8, 0.15.".toString());
        }
        float f11 = 4;
        f24199a = f11;
        f24200b = f10 - f11;
    }

    public static final void a(t0.a aVar, x0.o oVar, t0.a aVar2, t0.a aVar3, x.h1 h1Var, b7 b7Var, l0.o oVar2, int i4) throws Throwable {
        int i10;
        x0.o oVar3;
        x.h1 h1Var2;
        x0.o oVar4;
        x.h1 h1Var3;
        oVar2.X(-2139286460);
        int i11 = i4 | 8240 | (oVar2.g(b7Var) ? 131072 : 65536) | 1572864;
        if ((599187 & i11) == 599186 && oVar2.E()) {
            oVar2.Q();
            oVar4 = oVar;
            h1Var3 = h1Var;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                oVar2.W(2143182847);
                oVar2.W(1816710665);
                oVar2.W(-282936756);
                WeakHashMap weakHashMap = x.i1.f35183v;
                x.a aVar4 = x.b.e(oVar2).f35190g;
                oVar2.s(false);
                oVar2.s(false);
                x.p0 p0Var = new x.p0(aVar4, s5.r.f32042i | 16);
                oVar2.s(false);
                i10 = i11 & (-57345);
                oVar3 = x0.l.f35300a;
                h1Var2 = p0Var;
            } else {
                oVar2.Q();
                h1Var2 = h1Var;
                i10 = i11 & (-57345);
                oVar3 = oVar;
            }
            oVar2.t();
            b(oVar3, aVar, d7.a((c7) oVar2.l(d7.f24060a), k0.a0.f25172c), true, aVar2, aVar3, h1Var2, b7Var, oVar2, ((i10 << 6) & 29360128) | 100887606);
            oVar4 = oVar3;
            h1Var3 = h1Var2;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b0(aVar, oVar4, aVar2, aVar3, h1Var3, b7Var, i4);
        }
    }

    public static final void b(x0.o oVar, t0.a aVar, a2.b0 b0Var, boolean z2, t0.a aVar2, kg.f fVar, x.h1 h1Var, b7 b7Var, l0.o oVar2, int i4) throws Throwable {
        int i10;
        a2.b0 b0Var2;
        boolean z8;
        oVar2.X(1841601619);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.g(oVar) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.i(aVar) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            b0Var2 = b0Var;
            i10 |= oVar2.g(b0Var2) ? 256 : 128;
        } else {
            b0Var2 = b0Var;
        }
        if ((i4 & 3072) == 0) {
            z8 = z2;
            i10 |= oVar2.h(z8) ? 2048 : 1024;
        } else {
            z8 = z2;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(aVar2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i10 |= oVar2.i(fVar) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i10 |= oVar2.g(h1Var) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i10 |= oVar2.g(b7Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i10 |= oVar2.g(null) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && oVar2.E()) {
            oVar2.Q();
        } else {
            float f10 = -((m2.b) oVar2.l(t1.c1.f32534e)).W(k0.a0.f25170a);
            oVar2.W(-1008351447);
            boolean zD = ((i10 & 234881024) == 67108864) | oVar2.d(f10);
            Object objM = oVar2.M();
            if (zD || objM == l0.k.f26310a) {
                objM = new j1(0, 10);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            l0.p.j((kg.a) objM, oVar2);
            l0.h2 h2VarA = s.j0.a(d1.h0.p(t.v.f32463c.a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), b7Var.f23967a, b7Var.f23968b), t.c.o(5, null), null, oVar2, 48, 12);
            t0.a aVarB = t0.f.b(oVar2, 1520880938, new d0.s(fVar, 4));
            oVar2.W(-1008350212);
            oVar2.s(false);
            k6.a(oVar.j(x0.l.f35300a), null, ((d1.u) h2VarA.getValue()).f19351a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar2, 376925230, new c0(h1Var, b7Var, aVar, b0Var2, z8, aVar2, aVarB)), oVar2, 12582912, 122);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0(oVar, aVar, b0Var, z2, aVar2, fVar, h1Var, b7Var, i4);
        }
    }

    public static final void c(x0.o oVar, t0.a aVar, kg.f fVar, x.h1 h1Var, b7 b7Var, l0.o oVar2, int i4) {
        int i10;
        x.h1 h1Var2;
        x0.o oVar3;
        kg.f fVar2;
        x.h1 h1Var3;
        t0.a aVar2 = ze.c.j;
        oVar2.X(1906353009);
        int i11 = i4 | 11312 | (oVar2.g(b7Var) ? 131072 : 65536) | 1572864;
        if ((599187 & i11) == 599186 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
            fVar2 = fVar;
            h1Var3 = h1Var;
        } else {
            oVar2.S();
            if ((i4 & 1) == 0 || oVar2.C()) {
                fVar = n1.f24402a;
                oVar2.W(2143182847);
                oVar2.W(1816710665);
                oVar2.W(-282936756);
                WeakHashMap weakHashMap = x.i1.f35183v;
                x.a aVar3 = x.b.e(oVar2).f35190g;
                oVar2.s(false);
                oVar2.s(false);
                x.p0 p0Var = new x.p0(aVar3, s5.r.f32042i | 16);
                oVar2.s(false);
                i10 = i11 & (-57345);
                oVar = x0.l.f35300a;
                h1Var2 = p0Var;
            } else {
                oVar2.Q();
                i10 = i11 & (-57345);
                h1Var2 = h1Var;
            }
            int i12 = i10;
            x0.o oVar4 = oVar;
            kg.f fVar3 = fVar;
            oVar2.t();
            b(oVar4, aVar2, d7.a((c7) oVar2.l(d7.f24060a), k0.a0.f25172c), false, aVar, fVar3, h1Var2, b7Var, oVar2, ((i12 << 6) & 29360128) | 100887606);
            oVar3 = oVar4;
            fVar2 = fVar3;
            h1Var3 = h1Var2;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new e0(oVar3, aVar, fVar2, h1Var3, b7Var, i4);
        }
    }

    public static final void d(x0.o oVar, float f10, long j, long j10, long j11, t0.a aVar, a2.b0 b0Var, x.g gVar, x.e eVar, t0.a aVar2, t0.a aVar3, l0.o oVar2, int i4, int i10) throws Throwable {
        x0.o oVar3;
        int i11;
        int i12;
        long j12;
        t0.a aVar4 = aVar3;
        oVar2.X(-6794037);
        if ((i4 & 6) == 0) {
            oVar3 = oVar;
            i11 = i4 | (oVar2.g(oVar3) ? 4 : 2);
        } else {
            oVar3 = oVar;
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar2.d(f10) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar2.f(j) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i11 |= oVar2.f(j10) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i11 |= oVar2.f(j11) ? 16384 : 8192;
        }
        if ((i4 & 196608) == 0) {
            i11 |= oVar2.i(aVar) ? 131072 : 65536;
        }
        if ((i4 & 1572864) == 0) {
            i11 |= oVar2.g(b0Var) ? 1048576 : 524288;
        }
        if ((i4 & 12582912) == 0) {
            i11 |= oVar2.d(1.0f) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i11 |= oVar2.g(gVar) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i11 |= oVar2.g(eVar) ? 536870912 : 268435456;
        }
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVar2.e(0) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVar2.h(false) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= oVar2.i(aVar2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= oVar2.i(aVar4) ? 2048 : 1024;
        }
        int i13 = i12;
        if ((i11 & 306783379) == 306783378 && (i13 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
            j12 = j11;
        } else {
            oVar2.W(1019460550);
            boolean z2 = ((i11 & 112) == 32) | ((i11 & 1879048192) == 536870912) | ((i11 & 234881024) == 67108864) | ((i13 & 14) == 4);
            Object objM = oVar2.M();
            if (z2 || objM == l0.k.f26310a) {
                objM = new g0(f10, eVar, gVar);
                oVar2.i0(objM);
            }
            q1.h0 h0Var = (q1.h0) objM;
            oVar2.s(false);
            oVar2.W(-1323940314);
            int i14 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVar3);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0Var, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar2, i14, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.l lVar = x0.l.f35300a;
            x0.o oVarC = androidx.compose.ui.layout.a.c(lVar, "navigationIcon");
            float f11 = f24199a;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(oVarC, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
            oVar2.W(733328855);
            x0.g gVar2 = x0.b.f35284a;
            q1.h0 h0VarC = x.n.c(gVar2, false, oVar2);
            oVar2.W(-1323940314);
            int i15 = oVar2.P;
            l0.e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = q1.v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i15))) {
                l.c.r(i15, oVar2, i15, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            l0.e0 e0Var = s1.f24544a;
            l0.p.a(e0Var.a(new d1.u(j)), aVar2, oVar2, (i13 >> 3) & 112);
            l.c.w(oVar2, false, true, false, false);
            x0.o oVarB = androidx.compose.ui.graphics.a.b(androidx.compose.foundation.layout.a.l(androidx.compose.ui.layout.a.c(lVar, "title"), f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2).j(lVar), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131067);
            oVar2.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
            oVar2.W(-1323940314);
            int i16 = oVar2.P;
            l0.e1 e1VarO3 = oVar2.o();
            t0.a aVarH3 = q1.v0.h(oVarB);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC2, hVar, oVar2);
            l0.p.V(e1VarO3, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                l.c.r(i16, oVar2, i16, hVar3);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            int i17 = i11 >> 9;
            t1.o(j10, b0Var, aVar, oVar2, (i17 & 14) | ((i11 >> 15) & 112) | (i17 & 896));
            l.c.w(oVar2, false, true, false, false);
            x0.o oVarN2 = androidx.compose.foundation.layout.a.n(androidx.compose.ui.layout.a.c(lVar, "actionIcons"), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11);
            oVar2.W(733328855);
            q1.h0 h0VarC3 = x.n.c(gVar2, false, oVar2);
            oVar2.W(-1323940314);
            int i18 = oVar2.P;
            l0.e1 e1VarO4 = oVar2.o();
            t0.a aVarH4 = q1.v0.h(oVarN2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC3, hVar, oVar2);
            l0.p.V(e1VarO4, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i18))) {
                l.c.r(i18, oVar2, i18, hVar3);
            }
            aVarH4.invoke(new l0.r1(oVar2), oVar2, 0);
            oVar2.W(2058660585);
            j12 = j11;
            aVar4 = aVar3;
            l0.p.a(e0Var.a(new d1.u(j12)), aVar4, oVar2, (i13 >> 6) & 112);
            l.c.w(oVar2, false, true, false, false);
            com.google.android.recaptcha.internal.a.t(oVar2, false, true, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new h0(oVar, f10, j, j10, j12, aVar, b0Var, gVar, eVar, aVar2, aVar4, i4, i10);
        }
    }
}

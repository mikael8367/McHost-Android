package jf;

import af.x0;
import androidx.lifecycle.v;
import androidx.room.k0;
import bf.r2;
import cf.n5;
import com.unity3d.services.UnityAdsConstants;
import ea.z;
import l0.e1;
import l0.i1;
import l0.o0;
import l0.t0;
import l0.y0;
import q1.h0;
import q1.v0;
import t1.c1;
import t1.n0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f25016a = 38;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f25017b = (float) 2.5d;

    public static final void a(x0.o oVar, kg.e eVar, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        Object objI;
        boolean z2;
        x0.o oVar3;
        oVar2.X(2000898494);
        if (((i4 | 6) & 147) == 146 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
        } else {
            i iVar = (i) oVar2.l(o.f25047a);
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            if (objM == l0.k.f26310a) {
                try {
                    objI = Class.forName("com.mcdroid.EnglishTestRunner");
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                objM = Boolean.valueOf(!(objI instanceof vf.h));
                oVar2.i0(objM);
            }
            boolean zBooleanValue = ((Boolean) objM).booleanValue();
            oVar2.s(false);
            boolean z8 = (zBooleanValue || iVar.f25035b || iVar.f25034a == d.f25020c) ? false : true;
            oVar2.W(733328855);
            x0.g gVar = x0.b.f35284a;
            h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar2 = s1.j.f31843b;
            x0.l lVar = x0.l.f35300a;
            t0.a aVarH = v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar2);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            if (eVar != null) {
                oVar2.W(428508804);
                x0.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, f25016a);
                x0.g gVar2 = x0.b.f35289f;
                oVar2.W(733328855);
                h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
                oVar2.W(-1323940314);
                int i11 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = v0.h(oVarG);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC2, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar2, i11, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                eVar.invoke(oVar2, 6);
                z2 = false;
                oVar2.s(false);
                oVar2.s(true);
                com.google.android.recaptcha.internal.a.t(oVar2, false, false, false);
            } else {
                z2 = false;
                oVar2.W(398963294);
                oVar2.s(false);
            }
            x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f25016a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            oVar2.W(733328855);
            h0 h0VarC3 = x.n.c(gVar, z2, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            e1 e1VarO3 = oVar2.o();
            t0.a aVarH3 = v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar2);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC3, hVar, oVar2);
            l0.p.V(e1VarO3, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
            aVar.invoke(oVar2, 6);
            oVar2.s(false);
            oVar2.s(true);
            oVar2.s(false);
            oVar2.s(false);
            if (z8) {
                oVar2.W(428514375);
                b(androidx.compose.foundation.layout.b.f1152a.b(), eVar != null, oVar2, 0);
            } else {
                oVar2.W(399108126);
            }
            oVar2.s(false);
            l.c.w(oVar2, false, true, false, false);
            oVar3 = lVar;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x0(oVar3, eVar, aVar, i4);
        }
    }

    public static final void b(x0.o oVar, boolean z2, l0.o oVar2, int i4) throws Throwable {
        y0 y0Var;
        t0 t0Var;
        androidx.lifecycle.p pVar;
        oVar2.X(611762023);
        int i10 = (oVar2.g(oVar) ? 4 : 2) | i4 | (oVar2.h(z2) ? 32 : 16);
        if ((i10 & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = l0.p.M(null, o0.f26392e);
                oVar2.i0(objM);
            }
            t0 t0Var2 = (t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar2, false);
            if (objH == o0Var) {
                objH = l0.p.L(0L);
                oVar2.i0(objH);
            }
            y0 y0Var2 = (y0) objH;
            oVar2.s(false);
            androidx.lifecycle.p lifecycle = ((v) oVar2.l(n0.f32619d)).getLifecycle();
            oVar2.W(-1224400529);
            boolean zI = ((i10 & 112) == 32) | oVar2.i(lifecycle);
            Object objM2 = oVar2.M();
            if (zI || objM2 == o0Var) {
                y0Var = y0Var2;
                t0Var = t0Var2;
                pVar = lifecycle;
                k0 k0Var = new k0(pVar, z2, t0Var, y0Var, null, 8);
                oVar2.i0(k0Var);
                objM2 = k0Var;
            } else {
                y0Var = y0Var2;
                t0Var = t0Var2;
                pVar = lifecycle;
            }
            oVar2.s(false);
            l0.p.h(pVar, (kg.e) objM2, oVar2);
            z.a(oVar, null, t0.f.b(oVar2, -1096235843, new r2(5, oVar2.l(c1.f32534e), (Object) y0Var, t0Var)), oVar2, (i10 & 14) | 3072, 6);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b(oVar, z2, i4);
        }
    }
}

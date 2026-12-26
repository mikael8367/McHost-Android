package ff;

import af.i0;
import af.p2;
import af.w0;
import af.y0;
import af.z;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import d1.m0;
import d1.u;
import df.n1;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.w;
import kf.k0;
import kotlin.jvm.internal.m;
import l0.e1;
import l0.i1;
import l0.i2;
import l0.o;
import l0.o0;
import l0.p;
import l0.r1;
import l0.t0;
import of.f0;
import q1.h0;
import q1.v0;
import x.a1;
import x.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f21763a = new t0.a(964340108, new bf.c(25), false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t0.a f21764b = new t0.a(1452387214, new bf.c(26), false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t0.a f21765c = new t0.a(893623314, new bf.b(18), false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t0.a f21766d = new t0.a(-1009836781, new bf.b(19), false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t0.a f21767e = new t0.a(1145144327, new bf.c(27), false);

    public static final void a(int i4, String str, String str2, kg.c cVar, o oVar, boolean z2) {
        String str3;
        o oVar2 = oVar;
        oVar2.X(1981222897);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(str2) ? 32 : 16) | (oVar.h(z2) ? 256 : 128) | (oVar2.i(cVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
            str3 = str;
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            x0.f fVar = x0.b.F;
            oVar2.W(693286680);
            h0 h0VarA = a1.a(x.i.f35174a, fVar, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(fillElement);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            x0.o oVarN = androidx.compose.foundation.layout.a.n(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11);
            oVar2.W(-483455358);
            h0 h0VarA2 = s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            e1 e1VarO2 = oVar2.o();
            t0.a aVarH2 = v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            p.V(h0VarA2, hVar, oVar2);
            p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            i2 i2Var = d7.f24060a;
            int i13 = i10 & 14;
            a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).j, oVar, i13, 0, 65534);
            a7.b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, (i10 >> 3) & 14, 0, 65534);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            oVar2.W(5004770);
            boolean z8 = i13 == 4;
            Object objM = oVar2.M();
            if (z8 || objM == l0.k.f26310a) {
                str3 = str;
                objM = new p2(str3, 15);
                oVar2.i0(objM);
            } else {
                str3 = str;
            }
            oVar2.s(false);
            f0.n(z2, cVar, y1.l.a(x0.l.f35300a, false, (kg.c) objM), false, null, null, oVar2, (i10 >> 6) & 126, 120);
            l.c.w(oVar2, false, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new j(str3, str2, z2, cVar, i4);
        }
    }

    public static final void b(int i4, o oVar) {
        o oVar2 = oVar;
        oVar2.X(65427568);
        if (i4 == 0 && oVar2.E()) {
            oVar2.Q();
        } else {
            t0 t0VarY = p.y(f.f21755d, oVar2);
            x.d dVar = x.i.f35174a;
            h0 h0VarA = s.a(x8.b.e(8, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(x0.l.f35300a);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            p.V(h0VarA, s1.j.f31847f, oVar2);
            p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            ze.c.e(0, oVar2);
            String strF = qf.c.f(R.string.tm_usage_title, "Usage statistics");
            String strF2 = qf.c.f(R.string.tm_usage_desc_ads, "Help improve McHost with app usage and screen statistics. Outside the EEA, UK and Switzerland, this also lets Google use your advertising ID and in-app events (such as a running server) to measure which ad brought you to McHost — never for personalised ads.");
            boolean z2 = ((h) t0VarY.getValue()).f21768a;
            oVar2.W(5004770);
            boolean zG = oVar2.g(t0VarY);
            Object objM = oVar2.M();
            o0 o0Var = l0.k.f26310a;
            if (zG || objM == o0Var) {
                objM = new z(t0VarY, 11);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            a(0, strF, strF2, (kg.c) objM, oVar2, z2);
            String strF3 = qf.c.f(R.string.tm_diag_title, "Crash and performance reports");
            String strF4 = qf.c.f(R.string.tm_diag_desc, "Share app crash reports, device information and performance measurements with Firebase.");
            boolean z8 = ((h) t0VarY.getValue()).f21769b;
            oVar2.W(5004770);
            boolean zG2 = oVar2.g(t0VarY);
            Object objM2 = oVar2.M();
            if (zG2 || objM2 == o0Var) {
                objM2 = new z(t0VarY, 12);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            a(0, strF3, strF4, (kg.c) objM2, oVar2, z8);
            a7.b(qf.c.f(R.string.tm_note, "Off by default. You can change these choices any time. Server files and console logs are not attached."), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar, 0, 0, 65534);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.b(i4, 20);
        }
    }

    public static final void c(int i4, o oVar) {
        oVar.X(-1050156900);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1849434622);
            Object objM = oVar.M();
            o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = p.M(Boolean.FALSE, o0.f26392e);
                oVar.i0(objM);
            }
            t0 t0Var = (t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar, false);
            if (objH == o0Var) {
                objH = new n1(15);
                oVar.i0(objH);
            }
            kg.c cVar = (kg.c) objH;
            Object objH2 = com.google.android.recaptcha.internal.a.h(5004770, oVar, false);
            if (objH2 == o0Var) {
                objH2 = new i0(t0Var, 25);
                oVar.i0(objH2);
            }
            oVar.s(false);
            d(54, (kg.a) objH2, cVar, oVar);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar.W(116541956);
                k0 k0Var = k0.f26004a;
                oVar.W(5004770);
                Object objM2 = oVar.M();
                if (objM2 == o0Var) {
                    objM2 = new i0(t0Var, 26);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                kf.h0.s(k0Var, (kg.a) objM2, oVar, 54);
            } else {
                oVar.W(-682097466);
            }
            oVar.s(false);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.b(i4, 21);
        }
    }

    public static final void d(int i4, kg.a onPrivacy, kg.c onChoice, o oVar) {
        m.f(onChoice, "onChoice");
        m.f(onPrivacy, "onPrivacy");
        oVar.X(1244242631);
        if ((i4 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            long j = u.f19345c;
            long jD = d1.h0.d(4280229663L);
            long jD2 = d1.h0.d(4280229663L);
            float f10 = 0;
            m0 m0VarA = of.h0.a(24);
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new w0(8);
                oVar.i0(objM);
            }
            oVar.s(false);
            w.a((kg.a) objM, t0.f.b(oVar, -1985930993, new k(onChoice, 0)), null, t0.f.b(oVar, -1497883887, new k(onChoice, 1)), f21765c, f21766d, t0.f.b(oVar, 1381670420, new y0(6, onPrivacy)), m0VarA, j, 0L, jD, jD2, f10, null, oVar, 102460470, 438, 8708);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l(onChoice, onPrivacy, i4, 0);
        }
    }
}

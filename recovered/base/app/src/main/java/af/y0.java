package af;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import lf.q6;
import lf.x6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y0 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f940b;

    public /* synthetic */ y0(int i4, kg.a aVar) {
        this.f939a = i4;
        this.f940b = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:179:0x0474  */
    /* JADX WARN: Code duplicated, block: B:211:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:271:0x0655  */
    /* JADX WARN: Code duplicated, block: B:287:0x069e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0168  */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        String str;
        String str2;
        Object objI;
        Object objI2;
        String str3;
        Object objI3;
        String str4;
        Object objI4;
        String str5;
        Object objI5;
        switch (this.f939a) {
            case 0:
                kg.a aVar = this.f940b;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.o(aVar, null, false, null, null, null, null, c.f461o, oVar, 805306368, 510);
                }
                return vf.r.f34459a;
            case 1:
                kg.a aVar2 = this.f940b;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    of.f0.o(aVar2, null, false, null, null, null, null, bf.a.f2309i, oVar2, 805306368, 510);
                }
                return vf.r.f34459a;
            case 2:
                ((Integer) obj2).getClass();
                bf.a.e(this.f940b, (l0.o) obj, l0.p.X(7));
                break;
            case 3:
                kg.a aVar3 = this.f940b;
                l0.o oVar3 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    of.f0.o(aVar3, null, false, null, null, null, null, bf.a.M, oVar3, 805306368, 510);
                }
                return vf.r.f34459a;
            case 4:
                kg.a aVar4 = this.f940b;
                l0.o oVar4 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    of.f0.o(aVar4, null, false, null, null, null, null, ef.a.f20883d, oVar4, 805306368, 510);
                }
                return vf.r.f34459a;
            case 5:
                kg.a aVar5 = this.f940b;
                l0.o oVar5 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    of.f0.o(aVar5, null, false, null, null, null, null, ef.a.f20887h, oVar5, 805306368, 510);
                }
                return vf.r.f34459a;
            case 6:
                kg.a aVar6 = this.f940b;
                l0.o oVar6 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar6.E()) {
                    x0.o oVarO = kb.a2.o(x0.l.f35300a, kb.a2.l(oVar6));
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(12);
                    oVar6.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar6);
                    oVar6.W(-1323940314);
                    int i4 = oVar6.P;
                    l0.e1 e1VarO = oVar6.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarO);
                    oVar6.Z();
                    if (oVar6.O) {
                        oVar6.n(iVar);
                    } else {
                        oVar6.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar6);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar6);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar6.O || !kotlin.jvm.internal.m.a(oVar6.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar6, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar6), oVar6, 2058660585);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI2 = context.getString(R.string.consent_usage_ads);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str = (String) objI2;
                        if (str == null) {
                            str = "Allow Google Firebase to measure app usage, device/app information, crashes and performance? Outside the EEA, UK and Switzerland, this also lets Google use your advertising ID and in-app events (such as a running server) to measure which ad brought you to McHost — never for personalised ads.";
                        }
                    } else {
                        str = "Allow Google Firebase to measure app usage, device/app information, crashes and performance? Outside the EEA, UK and Switzerland, this also lets Google use your advertising ID and in-app events (such as a running server) to measure which ad brought you to McHost — never for personalised ads.";
                    }
                    a7.b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar6, 0, 0, 131070);
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_f9dd7c9d6a);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Optional. You can change your choice in Profile anytime.";
                        }
                    } else {
                        str2 = "Optional. You can change your choice in Profile anytime.";
                    }
                    a7.b(str2, null, d1.h0.d(4282664774L), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                    of.f0.o(aVar6, null, false, null, null, null, null, ff.g.f21767e, oVar6, 805306368, 510);
                    l.c.w(oVar6, false, true, false, false);
                    break;
                } else {
                    oVar6.Q();
                }
                return vf.r.f34459a;
            case 7:
                kg.a aVar7 = this.f940b;
                l0.o oVar7 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    x.u0 u0Var = j0.n0.f24398a;
                    of.f0.a(aVar7, null, false, null, j0.n0.a(of.k.A, of.k.f28724a, 0L, 0L, oVar7, 12), null, null, gf.c3.f22345d, oVar7, 805306368, 494);
                }
                return vf.r.f34459a;
            case 8:
                kg.a aVar8 = this.f940b;
                l0.o oVar8 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    of.f0.o(aVar8, null, false, null, null, null, null, gf.c3.f22346e, oVar8, 805306368, 510);
                }
                return vf.r.f34459a;
            case 9:
                kg.a aVar9 = this.f940b;
                l0.o oVar9 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    of.f0.j(aVar9, null, false, null, null, null, null, null, gf.c3.f22342a, oVar9, 805306368, 510);
                }
                return vf.r.f34459a;
            case 10:
                kg.a aVar10 = this.f940b;
                l0.o oVar10 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar10.E()) {
                    Context context3 = qf.c.f30553c;
                    if (context3 != null) {
                        try {
                            objI3 = context3.getString(R.string.c109t_ending_see);
                        } catch (Throwable th4) {
                            objI3 = n5.i(th4);
                        }
                        str3 = (String) (objI3 instanceof vf.h ? null : objI3);
                        if (str3 == null) {
                            str3 = "See options";
                        }
                    } else {
                        str3 = "See options";
                    }
                    of.l.b(str3, aVar10, null, of.a.Gold, null, false, 48, false, false, oVar10, 1575936, 436);
                    break;
                } else {
                    oVar10.Q();
                }
                return vf.r.f34459a;
            case 11:
                kg.a aVar11 = this.f940b;
                l0.o oVar11 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    of.f0.o(aVar11, androidx.compose.foundation.layout.c.i(x0.l.f35300a, 48, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), false, null, null, null, null, gf.c3.f22361u, oVar11, 805306416, 508);
                }
                return vf.r.f34459a;
            case 12:
                kg.a aVar12 = this.f940b;
                l0.o oVar12 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar12.E()) {
                    Context context4 = qf.c.f30553c;
                    if (context4 != null) {
                        try {
                            objI4 = context4.getString(R.string.c109t_taste_ok);
                        } catch (Throwable th5) {
                            objI4 = n5.i(th5);
                        }
                        str4 = (String) (objI4 instanceof vf.h ? null : objI4);
                        if (str4 == null) {
                            str4 = "Great";
                        }
                    } else {
                        str4 = "Great";
                    }
                    of.l.b(str4, aVar12, null, of.a.Gold, null, false, 48, false, false, oVar12, 1575936, 436);
                    break;
                } else {
                    oVar12.Q();
                }
                return vf.r.f34459a;
            case 13:
                ((Integer) obj2).getClass();
                hf.a.c(this.f940b, (l0.o) obj, l0.p.X(49));
                break;
            case 14:
                kg.a aVar13 = this.f940b;
                l0.o oVar13 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    x.u0 u0Var2 = j0.n0.f24398a;
                    of.f0.a(aVar13, null, false, null, j0.n0.a(of.k.f28729f, 0L, 0L, 0L, oVar13, 14), null, null, kf.i0.f25980i, oVar13, 805306368, 494);
                }
                return vf.r.f34459a;
            case 15:
                kg.a aVar14 = this.f940b;
                l0.o oVar14 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    of.f0.o(aVar14, null, false, null, null, null, null, lf.q.f27381k, oVar14, 805306368, 510);
                }
                return vf.r.f34459a;
            case 16:
                kg.a aVar15 = this.f940b;
                l0.o oVar15 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar15.E()) {
                    oVar15.Q();
                } else {
                    j0.t1.i(aVar15, null, false, null, null, lf.q.f27402q, oVar15, 196608, 30);
                }
                return vf.r.f34459a;
            case 17:
                kg.a aVar16 = this.f940b;
                l0.o oVar16 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar16.E()) {
                    oVar16.Q();
                } else {
                    of.f0.o(aVar16, null, false, null, null, null, null, lf.q.E, oVar16, 805306368, 510);
                }
                return vf.r.f34459a;
            case 18:
                kg.a aVar17 = this.f940b;
                l0.o oVar17 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar17.E()) {
                    oVar17.Q();
                } else {
                    x.u0 u0Var3 = j0.n0.f24398a;
                    of.f0.a(aVar17, null, false, of.h0.a(10), j0.n0.a(of.k.A, 0L, 0L, 0L, oVar17, 14), null, null, lf.q.K, oVar17, 805306368, 486);
                }
                return vf.r.f34459a;
            case 19:
                kg.a aVar18 = this.f940b;
                l0.o oVar18 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar18.E()) {
                    oVar18.Q();
                } else {
                    of.f0.o(aVar18, null, false, null, null, null, null, lf.q.L, oVar18, 805306368, 510);
                }
                return vf.r.f34459a;
            case 20:
                kg.a aVar19 = this.f940b;
                l0.o oVar19 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar19.E()) {
                    oVar19.Q();
                } else {
                    of.f0.o(aVar19, t1.f0.A(x0.l.f35300a, "modpack_try_confirm"), false, null, null, null, null, lf.q.f27349b0, oVar19, 805306416, 508);
                }
                return vf.r.f34459a;
            case 21:
                kg.a aVar20 = this.f940b;
                l0.o oVar20 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar20.E()) {
                    oVar20.Q();
                } else {
                    of.f0.o(aVar20, null, false, null, null, null, null, lf.q.f27353c0, oVar20, 805306368, 510);
                }
                return vf.r.f34459a;
            case 22:
                ((Integer) obj2).getClass();
                lf.x.c0(this.f940b, (l0.o) obj, l0.p.X(7));
                break;
            case 23:
                kg.a aVar21 = this.f940b;
                l0.o oVar21 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar21.E()) {
                    oVar21.Q();
                } else {
                    of.f0.o(aVar21, null, false, null, null, null, null, lf.q.U0, oVar21, 805306368, 510);
                }
                return vf.r.f34459a;
            case 24:
                kg.a aVar22 = this.f940b;
                l0.o oVar22 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar22.E()) {
                    oVar22.Q();
                } else {
                    of.f0.o(aVar22, null, false, null, null, null, null, lf.q.X0, oVar22, 805306368, 510);
                }
                return vf.r.f34459a;
            case 25:
                ((Integer) obj2).getClass();
                lf.x.n(this.f940b, (l0.o) obj, l0.p.X(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                x6.g(this.f940b, (l0.o) obj, l0.p.X(1));
                break;
            case 27:
                kg.a aVar23 = this.f940b;
                l0.o oVar23 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) != 2 || !oVar23.E()) {
                    x0.l lVar = x0.l.f35300a;
                    float f10 = 8;
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(lVar, 12, f10);
                    oVar23.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar23);
                    oVar23.W(-1323940314);
                    int i10 = oVar23.P;
                    l0.e1 e1VarO2 = oVar23.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarK);
                    oVar23.Z();
                    if (oVar23.O) {
                        oVar23.n(iVar2);
                    } else {
                        oVar23.l0();
                    }
                    s1.h hVar2 = s1.j.f31847f;
                    l0.p.V(h0VarA2, hVar2, oVar23);
                    s1.h hVar3 = s1.j.f31846e;
                    l0.p.V(e1VarO2, hVar3, oVar23);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar23.O || !kotlin.jvm.internal.m.a(oVar23.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar23, i10, hVar4);
                    }
                    l.c.v(oVar23, aVarH2, oVar23, 0, 2058660585);
                    x0.f fVar2 = x0.b.F;
                    x.f fVar3 = new x.f(f10);
                    oVar23.W(693286680);
                    q1.h0 h0VarA3 = x.a1.a(fVar3, fVar2, oVar23);
                    oVar23.W(-1323940314);
                    int i11 = oVar23.P;
                    l0.e1 e1VarO3 = oVar23.o();
                    t0.a aVarH3 = q1.v0.h(lVar);
                    oVar23.Z();
                    if (oVar23.O) {
                        oVar23.n(iVar2);
                    } else {
                        oVar23.l0();
                    }
                    l0.p.V(h0VarA3, hVar2, oVar23);
                    l0.p.V(e1VarO3, hVar3, oVar23);
                    if (oVar23.O || !kotlin.jvm.internal.m.a(oVar23.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar23, i11, hVar4);
                    }
                    aVarH3.invoke(new l0.r1(oVar23), oVar23, 0);
                    oVar23.W(2058660585);
                    of.f0.g(cf.l3.A(), null, androidx.compose.foundation.layout.c.l(lVar, 20), q6.f27456a, oVar23, 3504, 0);
                    Context context5 = qf.c.f30553c;
                    if (context5 != null) {
                        try {
                            objI5 = context5.getString(R.string.eula_saved_title);
                        } catch (Throwable th6) {
                            objI5 = n5.i(th6);
                        }
                        str5 = (String) (objI5 instanceof vf.h ? null : objI5);
                        if (str5 == null) {
                            str5 = "Minecraft EULA accepted";
                        }
                    } else {
                        str5 = "Minecraft EULA accepted";
                    }
                    String str6 = str5;
                    a2.b0 b0Var = ((c7) oVar23.l(d7.f24060a)).f24015i;
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    a7.b(str6, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar23, 0, 0, 65532);
                    l.c.w(oVar23, false, true, false, false);
                    x6.g(aVar23, oVar23, 0);
                    oVar23.s(false);
                    oVar23.s(true);
                    oVar23.s(false);
                    oVar23.s(false);
                    break;
                } else {
                    oVar23.Q();
                }
                return vf.r.f34459a;
            case 28:
                ((Integer) obj2).getClass();
                x6.m(this.f940b, (l0.o) obj, l0.p.X(1));
                break;
            default:
                kg.a aVar24 = this.f940b;
                l0.o oVar24 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar24.E()) {
                    oVar24.Q();
                } else {
                    of.f0.o(aVar24, null, false, null, null, null, null, lf.q.f27370g2, oVar24, 805306368, 510);
                }
                return vf.r.f34459a;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ y0(kg.a aVar, int i4, int i10) {
        this.f939a = i10;
        this.f940b = aVar;
    }
}

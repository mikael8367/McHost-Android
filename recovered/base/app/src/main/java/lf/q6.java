package lf;

import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.pj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class q6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f27456a = of.k.f28729f;

    public static final void a(final int i4, final int i10, l0.o oVar) throws Throwable {
        int i11;
        l0.o oVar2 = oVar;
        oVar2.X(-398605681);
        if ((i10 & 6) == 0) {
            i11 = i10 | (oVar2.e(i4) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && oVar2.E()) {
            oVar2.Q();
        } else {
            List listF = th.F(qf.c.f(R.string.t_a41c16ed7d, "Create your server"), qf.c.f(R.string.t_82be318f7b, "Choose your server"), qf.c.f(R.string.t_53a4ba99a3, "Shape your world"), qf.c.f(R.string.t_f786b2d168, "Tune performance"), qf.c.f(R.string.t_3b2b517c54, "Choose who can join"), qf.c.f(R.string.t_34ee0e206e, "Ready to create"));
            List listF2 = th.F(qf.c.f(R.string.t_66b034bfa6, "Choose a name and a few basics to get started."), qf.c.f(R.string.t_529e485a4e, "Pick how you want to play."), qf.c.f(R.string.t_48e79df955, "Choose the basic rules for your server."), qf.c.f(R.string.t_82c5793b9f, "McHost balances your server for this phone."), qf.c.f(R.string.t_882e3d34d9, "Set how players access your server."), qf.c.f(R.string.t_db45ce8f20, "Review your setup before creating the server."));
            x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.s.a(x8.b.e(6, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            String str = (String) listF.get(i4);
            long j = of.k.f28742t;
            l0.i2 i2Var = j0.d7.f24060a;
            j0.a7.b(str, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24011e, oVar, 384, 0, 65530);
            j0.a7.b((String) listF2.get(i4), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(i2Var)).f24016k, oVar, 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.p6
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    int iX = l0.p.X(i10 | 1);
                    q6.a(i4, iX, (l0.o) obj);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0278  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:106:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:116:0x0336  */
    /* JADX WARN: Code duplicated, block: B:122:0x031f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x031b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x0118  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x013a  */
    /* JADX WARN: Code duplicated, block: B:53:0x013e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    /* JADX WARN: Code duplicated, block: B:60:0x014e  */
    /* JADX WARN: Code duplicated, block: B:61:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:63:0x0156  */
    /* JADX WARN: Code duplicated, block: B:66:0x019c  */
    /* JADX WARN: Code duplicated, block: B:67:0x019f  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:91:0x0245  */
    /* JADX WARN: Code duplicated, block: B:92:0x0249  */
    /* JADX WARN: Code duplicated, block: B:99:0x026f  */
    public static final void b(ArrayList arrayList, final int i4, boolean z2, kg.c onSelect, l0.o oVar, int i10) throws Throwable {
        FillElement fillElement;
        int i11;
        float f10;
        int size;
        final int i12;
        int i13;
        x0.l lVar;
        Object obj;
        Object obj2;
        int i14;
        int i15;
        final String str;
        boolean z8;
        boolean z10;
        long j;
        long j10;
        long j11;
        boolean z11;
        boolean z12;
        boolean zE;
        Object objM;
        boolean z13;
        boolean z14;
        Object objM2;
        int i16;
        s1.i iVar;
        s1.h hVar;
        int i17;
        Integer num;
        boolean z15;
        boolean z16;
        l0.o oVar2 = oVar;
        Integer num2 = 0;
        kotlin.jvm.internal.m.f(onSelect, "onSelect");
        oVar2.X(-613403702);
        int i18 = i10 | (oVar2.i(arrayList) ? 4 : 2) | (oVar2.e(i4) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128) | (oVar2.i(onSelect) ? 2048 : 1024);
        if ((i18 & 1171) != 1170 || !oVar2.E()) {
            jf.i iVar2 = (jf.i) oVar2.l(jf.o.f25047a);
            FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
            float f11 = 6;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(fillElement2, 16, f11);
            oVar2.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i19 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar3 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            s1.h hVar2 = s1.j.f31847f;
            l0.p.V(h0VarA, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar3, oVar2);
            s1.h hVar4 = s1.j.f31848g;
            if (!oVar2.O) {
                fillElement = fillElement2;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i19))) {
                }
                l.c.v(oVar2, aVarH, oVar2, num2, 2058660585);
                x.c cVar = x.i.f35179f;
                oVar2.W(693286680);
                q1.h0 h0VarA2 = x.a1.a(cVar, x0.b.E, oVar2);
                oVar2.W(-1323940314);
                i11 = oVar2.P;
                l0.e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = q1.v0.h(fillElement);
                oVar2.Z();
                f10 = f11;
                if (oVar2.O) {
                    oVar2.n(iVar3);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar2, oVar2);
                l0.p.V(e1VarO2, hVar3, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar2, i11, hVar4);
                }
                l.c.v(oVar2, aVarH2, oVar2, num2, 2058660585);
                oVar2.W(1280905242);
                size = arrayList.size();
                i12 = 0;
                i13 = 0;
                while (true) {
                    lVar = x0.l.f35300a;
                    if (i13 < size) {
                        float f12 = f10;
                        l.c.w(oVar2, false, false, true, false);
                        oVar2.s(false);
                        if (i4 >= 0 || i4 >= arrayList.size()) {
                            obj = "";
                        } else {
                            obj = arrayList.get(i4);
                        }
                        j0.a7.b((String) obj, androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24018m, oVar, 432, 0, 65528);
                        oVar2 = oVar;
                        l.c.w(oVar2, false, true, false, false);
                        break;
                    }
                    obj2 = arrayList.get(i13);
                    i14 = i13 + 1;
                    i15 = i12 + 1;
                    if (i12 >= 0) {
                        th.N();
                        throw null;
                    }
                    str = (String) obj2;
                    if (i12 < i4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (i12 == i4) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    j = f27456a;
                    if (z10) {
                        j10 = j;
                    } else if (z8) {
                        j10 = of.k.f28742t;
                    } else {
                        j10 = of.k.f28727d;
                    }
                    int i20 = size;
                    jf.i iVar4 = iVar2;
                    float f13 = f10;
                    l0.h2 h2VarA = s.j0.a(j10, t.c.p(iVar2.a(220), 0, null, 6), "Step status", oVar, 384, 8);
                    oVar2 = oVar;
                    x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, 36);
                    long j12 = ((d1.u) h2VarA.getValue()).f19351a;
                    zb.d dVar = d1.h0.f19312a;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(oVarL, j12, dVar), 3);
                    if (z8) {
                        j11 = of.k.f28730g;
                    } else {
                        j11 = d1.u.f19344b;
                    }
                    x0.o oVarB = androidx.compose.foundation.a.b(oVarJ, j11, dVar);
                    if (z2 || i12 >= i4) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    oVar2.W(-1633490746);
                    if ((i18 & 7168) == 2048) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    zE = z12 | oVar2.e(i12);
                    objM = oVar2.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (zE || objM == o0Var) {
                        objM = new n(onSelect, i12, 6);
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    x0.o oVarF = androidx.compose.foundation.a.f(oVarB, z11, null, null, (kg.a) objM, 6);
                    oVar2.W(-1746271574);
                    boolean zE2 = oVar2.e(i12) | oVar2.g(str);
                    if ((i18 & 112) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    z14 = zE2 | z13;
                    objM2 = oVar2.M();
                    if (z14 || objM2 == o0Var) {
                        objM2 = new kg.c() { // from class: lf.o6
                            @Override // kg.c
                            public final Object invoke(Object obj3) {
                                int i21;
                                String str2;
                                y1.j semantics = (y1.j) obj3;
                                kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                                int i22 = i12;
                                y1.s.d(semantics, qf.c.b(new Object[]{Integer.valueOf(i22 + 1), str}, R.string.t_b46f9f0c67, "Step %1$s: %2$s"));
                                int i23 = i4;
                                y1.s.g(semantics, i22 == i23);
                                if (i22 < i23) {
                                    i21 = R.string.t_1798b3ba42;
                                    str2 = "Completed";
                                } else if (i22 == i23) {
                                    i21 = R.string.t_be1ac4e322;
                                    str2 = "Current step";
                                } else {
                                    i21 = R.string.t_523baab918;
                                    str2 = "Upcoming";
                                }
                                String strF = qf.c.f(i21, str2);
                                y1.t tVar = y1.q.f36441b;
                                qg.p pVar = y1.s.f36466a[0];
                                tVar.a(semantics, strF);
                                return vf.r.f34459a;
                            }
                        };
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    x0.o oVarA = y1.l.a(oVarF, true, (kg.c) objM2);
                    x0.g gVar = x0.b.f35287d;
                    oVar2.W(733328855);
                    q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
                    oVar2.W(-1323940314);
                    i16 = oVar2.P;
                    l0.e1 e1VarO3 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarA);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                    hVar = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                        l.c.r(i16, oVar2, i16, hVar);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, num2, 2058660585);
                    if (z8) {
                        oVar2.W(-363353177);
                        i17 = i18;
                        of.f0.g(cf.a5.m(), null, androidx.compose.foundation.layout.c.d(0.8f), d1.u.f19345c, oVar2, 3504, 0);
                        oVar2.s(false);
                        num = num2;
                        z15 = true;
                        z16 = false;
                    } else {
                        i17 = i18;
                        oVar2.W(-363209523);
                        String strValueOf = String.valueOf(i15);
                        a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                        if (!z10) {
                            j = of.k.f28743u;
                        }
                        num = num2;
                        z15 = true;
                        j0.a7.b(strValueOf, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 0, 0, 65530);
                        oVar2 = oVar;
                        z16 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z16, z15, z16, z16);
                    iVar2 = iVar4;
                    i18 = i17;
                    i13 = i14;
                    i12 = i15;
                    size = i20;
                    f10 = f13;
                    num2 = num;
                }
            } else {
                fillElement = fillElement2;
            }
            l.c.r(i19, oVar2, i19, hVar4);
            l.c.v(oVar2, aVarH, oVar2, num2, 2058660585);
            x.c cVar2 = x.i.f35179f;
            oVar2.W(693286680);
            q1.h0 h0VarA3 = x.a1.a(cVar2, x0.b.E, oVar2);
            oVar2.W(-1323940314);
            i11 = oVar2.P;
            l0.e1 e1VarO4 = oVar2.o();
            t0.a aVarH4 = q1.v0.h(fillElement);
            oVar2.Z();
            f10 = f11;
            if (oVar2.O) {
                oVar2.n(iVar3);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA3, hVar2, oVar2);
            l0.p.V(e1VarO4, hVar3, oVar2);
            if (oVar2.O) {
                l.c.r(i11, oVar2, i11, hVar4);
            } else {
                l.c.r(i11, oVar2, i11, hVar4);
            }
            l.c.v(oVar2, aVarH4, oVar2, num2, 2058660585);
            oVar2.W(1280905242);
            size = arrayList.size();
            i12 = 0;
            i13 = 0;
            while (true) {
                lVar = x0.l.f35300a;
                if (i13 < size) {
                    float f14 = f10;
                    l.c.w(oVar2, false, false, true, false);
                    oVar2.s(false);
                    if (i4 >= 0) {
                        obj = "";
                    } else {
                        obj = "";
                    }
                    j0.a7.b((String) obj, androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(j0.d7.f24060a)).f24018m, oVar, 432, 0, 65528);
                    oVar2 = oVar;
                    l.c.w(oVar2, false, true, false, false);
                    break;
                }
                obj2 = arrayList.get(i13);
                i14 = i13 + 1;
                i15 = i12 + 1;
                if (i12 >= 0) {
                    th.N();
                    throw null;
                }
                str = (String) obj2;
                if (i12 < i4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (i12 == i4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                j = f27456a;
                if (z10) {
                    j10 = j;
                } else if (z8) {
                    j10 = of.k.f28742t;
                } else {
                    j10 = of.k.f28727d;
                }
                int i21 = size;
                jf.i iVar5 = iVar2;
                float f15 = f10;
                l0.h2 h2VarA2 = s.j0.a(j10, t.c.p(iVar2.a(220), 0, null, 6), "Step status", oVar, 384, 8);
                oVar2 = oVar;
                x0.o oVarL2 = androidx.compose.foundation.layout.c.l(lVar, 36);
                long j13 = ((d1.u) h2VarA2.getValue()).f19351a;
                zb.d dVar2 = d1.h0.f19312a;
                x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(oVarL2, j13, dVar2), 3);
                if (z8) {
                    j11 = of.k.f28730g;
                } else {
                    j11 = d1.u.f19344b;
                }
                x0.o oVarB2 = androidx.compose.foundation.a.b(oVarJ2, j11, dVar2);
                if (z2) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                oVar2.W(-1633490746);
                if ((i18 & 7168) == 2048) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                zE = z12 | oVar2.e(i12);
                objM = oVar2.M();
                l0.o0 o0Var2 = l0.k.f26310a;
                if (zE) {
                    objM = new n(onSelect, i12, 6);
                    oVar2.i0(objM);
                } else {
                    objM = new n(onSelect, i12, 6);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                x0.o oVarF2 = androidx.compose.foundation.a.f(oVarB2, z11, null, null, (kg.a) objM, 6);
                oVar2.W(-1746271574);
                boolean zE3 = oVar2.e(i12) | oVar2.g(str);
                if ((i18 & 112) == 32) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                z14 = zE3 | z13;
                objM2 = oVar2.M();
                if (z14) {
                    objM2 = new kg.c() { // from class: lf.o6
                        @Override // kg.c
                        public final Object invoke(Object obj3) {
                            int i22;
                            String str2;
                            y1.j semantics = (y1.j) obj3;
                            kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                            int i23 = i12;
                            y1.s.d(semantics, qf.c.b(new Object[]{Integer.valueOf(i23 + 1), str}, R.string.t_b46f9f0c67, "Step %1$s: %2$s"));
                            int i24 = i4;
                            y1.s.g(semantics, i23 == i24);
                            if (i23 < i24) {
                                i22 = R.string.t_1798b3ba42;
                                str2 = "Completed";
                            } else if (i23 == i24) {
                                i22 = R.string.t_be1ac4e322;
                                str2 = "Current step";
                            } else {
                                i22 = R.string.t_523baab918;
                                str2 = "Upcoming";
                            }
                            String strF = qf.c.f(i22, str2);
                            y1.t tVar = y1.q.f36441b;
                            qg.p pVar = y1.s.f36466a[0];
                            tVar.a(semantics, strF);
                            return vf.r.f34459a;
                        }
                    };
                    oVar2.i0(objM2);
                } else {
                    objM2 = new kg.c() { // from class: lf.o6
                        @Override // kg.c
                        public final Object invoke(Object obj3) {
                            int i22;
                            String str2;
                            y1.j semantics = (y1.j) obj3;
                            kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                            int i23 = i12;
                            y1.s.d(semantics, qf.c.b(new Object[]{Integer.valueOf(i23 + 1), str}, R.string.t_b46f9f0c67, "Step %1$s: %2$s"));
                            int i24 = i4;
                            y1.s.g(semantics, i23 == i24);
                            if (i23 < i24) {
                                i22 = R.string.t_1798b3ba42;
                                str2 = "Completed";
                            } else if (i23 == i24) {
                                i22 = R.string.t_be1ac4e322;
                                str2 = "Current step";
                            } else {
                                i22 = R.string.t_523baab918;
                                str2 = "Upcoming";
                            }
                            String strF = qf.c.f(i22, str2);
                            y1.t tVar = y1.q.f36441b;
                            qg.p pVar = y1.s.f36466a[0];
                            tVar.a(semantics, strF);
                            return vf.r.f34459a;
                        }
                    };
                    oVar2.i0(objM2);
                }
                oVar2.s(false);
                x0.o oVarA2 = y1.l.a(oVarF2, true, (kg.c) objM2);
                x0.g gVar2 = x0.b.f35287d;
                oVar2.W(733328855);
                q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar2);
                oVar2.W(-1323940314);
                i16 = oVar2.P;
                l0.e1 e1VarO5 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH5 = q1.v0.h(oVarA2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarC2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO5, s1.j.f31846e, oVar2);
                hVar = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i16, oVar2, i16, hVar);
                } else {
                    l.c.r(i16, oVar2, i16, hVar);
                }
                l.c.v(oVar2, aVarH5, oVar2, num2, 2058660585);
                if (z8) {
                    oVar2.W(-363353177);
                    i17 = i18;
                    of.f0.g(cf.a5.m(), null, androidx.compose.foundation.layout.c.d(0.8f), d1.u.f19345c, oVar2, 3504, 0);
                    oVar2.s(false);
                    num = num2;
                    z15 = true;
                    z16 = false;
                } else {
                    i17 = i18;
                    oVar2.W(-363209523);
                    String strValueOf2 = String.valueOf(i15);
                    a2.b0 b0Var2 = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                    if (!z10) {
                        j = of.k.f28743u;
                    }
                    num = num2;
                    z15 = true;
                    j0.a7.b(strValueOf2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar, 0, 0, 65530);
                    oVar2 = oVar;
                    z16 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z16, z15, z16, z16);
                iVar2 = iVar5;
                i18 = i17;
                i13 = i14;
                i12 = i15;
                size = i21;
                f10 = f15;
                num2 = num;
            }
        } else {
            oVar2.Q();
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d5(arrayList, i4, z2, onSelect, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:109:0x020b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0215  */
    /* JADX WARN: Code duplicated, block: B:113:0x0219  */
    /* JADX WARN: Code duplicated, block: B:116:0x0237  */
    /* JADX WARN: Code duplicated, block: B:119:0x0252  */
    /* JADX WARN: Code duplicated, block: B:121:0x025b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0288  */
    /* JADX WARN: Code duplicated, block: B:125:0x028c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0299  */
    /* JADX WARN: Code duplicated, block: B:132:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:135:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:138:0x031a  */
    /* JADX WARN: Code duplicated, block: B:140:0x0329  */
    /* JADX WARN: Code duplicated, block: B:144:0x0389  */
    /* JADX WARN: Code duplicated, block: B:146:0x0399  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x009c  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    /* JADX WARN: Code duplicated, block: B:73:0x0127  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:78:0x0142  */
    /* JADX WARN: Code duplicated, block: B:79:0x0144  */
    /* JADX WARN: Code duplicated, block: B:82:0x016f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:86:0x0180  */
    /* JADX WARN: Code duplicated, block: B:90:0x0193  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e2  */
    public static final void c(String str, h1.f fVar, String str2, boolean z2, boolean z8, t0.a aVar, l0.o oVar, int i4, int i10) {
        String str3;
        int i11;
        boolean z10;
        int i12;
        int i13;
        boolean z11;
        int i14;
        int i15;
        String str4;
        boolean z12;
        boolean z13;
        d1.m0 m0VarA;
        long j;
        x0.l lVar;
        x0.o borderModifierNodeElement;
        int i16;
        s1.i iVar;
        s1.h hVar;
        s1.h hVar2;
        s1.h hVar3;
        float f10;
        x0.e eVar;
        int i17;
        int i18;
        int i19;
        s1.h hVar4;
        s1.h hVar5;
        boolean z14;
        int i20;
        l0.i2 i2Var;
        Object objM;
        l0.o oVar2;
        String str5;
        boolean z15;
        t0.a aVar2;
        String str6;
        boolean z16;
        boolean z17;
        int i21;
        l0.i1 i1VarW;
        oVar.X(1145255545);
        int i22 = (oVar.g(str) ? 4 : 2) | i4 | (oVar.g(fVar) ? 32 : 16);
        int i23 = i10 & 4;
        if (i23 == 0) {
            if ((i4 & 384) == 0) {
                str3 = str2;
                i22 |= oVar.g(str3) ? 256 : 128;
            }
            i11 = i10 & 8;
            if (i11 != 0) {
                if ((i4 & 3072) == 0) {
                    z10 = z2;
                    if (oVar.h(z10)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i22 |= i12;
                }
                i13 = i10 & 16;
                if (i13 != 0) {
                    if ((i4 & 24576) == 0) {
                        z11 = z8;
                        if (oVar.h(z11)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i22 |= i14;
                    }
                    i15 = i22;
                    if ((i15 & 74899) == 74898 || !oVar.E()) {
                        if (i23 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i11 != 0) {
                            z12 = false;
                        } else {
                            z12 = z10;
                        }
                        if (i13 != 0) {
                            z13 = false;
                        } else {
                            z13 = z11;
                        }
                        m0VarA = of.h0.a(20);
                        FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                        if (z12) {
                            j = of.k.D;
                        } else {
                            j = of.k.f28725b;
                        }
                        x0.o oVarB = androidx.compose.foundation.a.b(fillElement, j, m0VarA);
                        lVar = x0.l.f35300a;
                        if (z12) {
                            u.n nVarB = pj.b(1, d1.u.c(0.45f, of.k.A));
                            borderModifierNodeElement = new BorderModifierNodeElement(nVarB.f33131a, nVarB.f33132b, m0VarA);
                        } else {
                            borderModifierNodeElement = lVar;
                        }
                        x0.o oVarJ = oVarB.j(borderModifierNodeElement);
                        oVar.W(733328855);
                        q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
                        oVar.W(-1323940314);
                        i16 = oVar.P;
                        l0.e1 e1VarO = oVar.o();
                        s1.k.f31854y.getClass();
                        iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(oVarJ);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        hVar = s1.j.f31847f;
                        l0.p.V(h0VarC, hVar, oVar);
                        hVar2 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar2, oVar);
                        hVar3 = s1.j.f31848g;
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i16))) {
                            l.c.r(i16, oVar, i16, hVar3);
                        }
                        l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                        if (z13) {
                            f10 = 12;
                        } else {
                            f10 = 16;
                        }
                        x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(lVar, f10);
                        x.d dVar = x.i.f35174a;
                        x.f fVarE = x8.b.e(8, oVar, -483455358);
                        eVar = x0.b.H;
                        q1.h0 h0VarA = x.s.a(fVarE, eVar, oVar);
                        oVar.W(-1323940314);
                        i17 = oVar.P;
                        l0.e1 e1VarO2 = oVar.o();
                        t0.a aVarH2 = q1.v0.h(oVarJ2);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA, hVar, oVar);
                        l0.p.V(e1VarO2, hVar2, oVar);
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i17))) {
                            l.c.r(i17, oVar, i17, hVar3);
                        }
                        l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                        x0.f fVar2 = x0.b.F;
                        x.f fVar3 = new x.f(12);
                        if (z13) {
                            i18 = 0;
                        } else {
                            i18 = 4;
                        }
                        x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                        oVar.W(693286680);
                        q1.h0 h0VarA2 = x.a1.a(fVar3, fVar2, oVar);
                        oVar.W(-1323940314);
                        i19 = oVar.P;
                        l0.e1 e1VarO3 = oVar.o();
                        t0.a aVarH3 = q1.v0.h(oVarN);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar);
                        l0.p.V(e1VarO3, hVar2, oVar);
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i19))) {
                            l.c.r(i19, oVar, i19, hVar3);
                        }
                        l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
                        if (z12) {
                            oVar.W(795057580);
                            long j10 = of.k.A;
                            if (z13) {
                                i21 = 22;
                            } else {
                                i21 = 44;
                            }
                            hVar5 = hVar3;
                            hVar4 = hVar2;
                            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j10, oVar, ((i15 >> 3) & 14) | 3120, 0);
                            z14 = false;
                        } else {
                            hVar4 = hVar2;
                            hVar5 = hVar3;
                            z14 = false;
                            oVar.W(-667086551);
                            d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                        }
                        oVar.s(z14);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        x.f fVar4 = new x.f(4);
                        oVar.W(-483455358);
                        q1.h0 h0VarA3 = x.s.a(fVar4, eVar, oVar);
                        oVar.W(-1323940314);
                        i20 = oVar.P;
                        l0.e1 e1VarO4 = oVar.o();
                        t0.a aVarH4 = q1.v0.h(layoutWeightElement);
                        oVar.Z();
                        if (oVar.O) {
                            oVar.n(iVar);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA3, hVar, oVar);
                        l0.p.V(e1VarO4, hVar4, oVar);
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i20))) {
                            l.c.r(i20, oVar, i20, hVar5);
                        }
                        l.c.v(oVar, aVarH4, oVar, 0, 2058660585);
                        long j11 = d1.u.f19345c;
                        i2Var = j0.d7.f24060a;
                        a2.b0 b0Var = ((j0.c7) oVar.l(i2Var)).f24014h;
                        f2.s sVar = f2.s.D;
                        oVar.W(1849434622);
                        objM = oVar.M();
                        if (objM == l0.k.f26310a) {
                            objM = new e4(6);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j11, 0L, sVar, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, (i15 & 14) | 196992, 0, 65496);
                        oVar2 = oVar;
                        if (str4 == null) {
                            oVar2.W(1071311990);
                            oVar2.s(false);
                            z15 = false;
                            str5 = str4;
                        } else {
                            oVar2.W(1071311991);
                            str5 = str4;
                            j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                            oVar2 = oVar;
                            z15 = false;
                            oVar2.s(false);
                        }
                        l.c.w(oVar2, z15, true, z15, z15);
                        l.c.w(oVar2, z15, true, z15, z15);
                        aVar2 = aVar;
                        aVar2.invoke(x.t.f35249a, oVar2, 54);
                        oVar2.s(z15);
                        l.c.w(oVar2, true, z15, z15, z15);
                        com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                        str6 = str5;
                        z16 = z12;
                        z17 = z13;
                    } else {
                        oVar.Q();
                        str6 = str3;
                        z16 = z10;
                        z17 = z11;
                        aVar2 = aVar;
                    }
                    i1VarW = oVar.w();
                    if (i1VarW != null) {
                        i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
                    }
                }
                i22 |= 24576;
                z11 = z8;
                i15 = i22;
                if ((i15 & 74899) == 74898) {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB2 = androidx.compose.foundation.a.b(fillElement2, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB2 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB2.f33131a, nVarB2.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ3 = oVarB2.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO5 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH5 = q1.v0.h(oVarJ3);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC2, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO5, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH5, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ4 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVarE2 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA4 = x.s.a(fVarE2, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO6 = oVar.o();
                    t0.a aVarH6 = q1.v0.h(oVarJ4);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA4, hVar, oVar);
                    l0.p.V(e1VarO6, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH6, oVar, 0, 2058660585);
                    x0.f fVar5 = x0.b.F;
                    x.f fVar6 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN2 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA5 = x.a1.a(fVar6, fVar5, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO7 = oVar.o();
                    t0.a aVarH7 = q1.v0.h(oVarN2);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA5, hVar, oVar);
                    l0.p.V(e1VarO7, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH7, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j12 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j12, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar7 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA6 = x.s.a(fVar7, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO8 = oVar.o();
                    t0.a aVarH8 = q1.v0.h(layoutWeightElement2);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA6, hVar, oVar);
                    l0.p.V(e1VarO8, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH8, oVar, 0, 2058660585);
                    long j13 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var2 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar2 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j13, 0L, sVar2, null, 0L, null, 0L, 0, false, 0, 0, b0Var2, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                } else {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB3 = androidx.compose.foundation.a.b(fillElement3, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB3 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB3.f33131a, nVarB3.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ5 = oVarB3.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC3 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO9 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH9 = q1.v0.h(oVarJ5);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC3, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO9, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH9, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ6 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar3 = x.i.f35174a;
                    x.f fVarE3 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA7 = x.s.a(fVarE3, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO10 = oVar.o();
                    t0.a aVarH10 = q1.v0.h(oVarJ6);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA7, hVar, oVar);
                    l0.p.V(e1VarO10, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH10, oVar, 0, 2058660585);
                    x0.f fVar8 = x0.b.F;
                    x.f fVar9 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN3 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA8 = x.a1.a(fVar9, fVar8, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO11 = oVar.o();
                    t0.a aVarH11 = q1.v0.h(oVarN3);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA8, hVar, oVar);
                    l0.p.V(e1VarO11, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH11, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j14 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j14, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement3 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar10 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA9 = x.s.a(fVar10, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO12 = oVar.o();
                    t0.a aVarH12 = q1.v0.h(layoutWeightElement3);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA9, hVar, oVar);
                    l0.p.V(e1VarO12, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH12, oVar, 0, 2058660585);
                    long j15 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var3 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar3 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j15, 0L, sVar3, null, 0L, null, 0L, 0, false, 0, 0, b0Var3, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
                }
            }
            i22 |= 3072;
            z10 = z2;
            i13 = i10 & 16;
            if (i13 != 0) {
                if ((i4 & 24576) == 0) {
                    z11 = z8;
                    if (oVar.h(z11)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i22 |= i14;
                }
                i15 = i22;
                if ((i15 & 74899) == 74898) {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement4 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB4 = androidx.compose.foundation.a.b(fillElement4, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB4 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB4.f33131a, nVarB4.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ7 = oVarB4.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC4 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO13 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH13 = q1.v0.h(oVarJ7);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC4, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO13, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH13, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ8 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar4 = x.i.f35174a;
                    x.f fVarE4 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA10 = x.s.a(fVarE4, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO14 = oVar.o();
                    t0.a aVarH14 = q1.v0.h(oVarJ8);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA10, hVar, oVar);
                    l0.p.V(e1VarO14, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH14, oVar, 0, 2058660585);
                    x0.f fVar11 = x0.b.F;
                    x.f fVar12 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN4 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA11 = x.a1.a(fVar12, fVar11, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO15 = oVar.o();
                    t0.a aVarH15 = q1.v0.h(oVarN4);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA11, hVar, oVar);
                    l0.p.V(e1VarO15, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH15, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j16 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j16, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement4 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar13 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA12 = x.s.a(fVar13, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO16 = oVar.o();
                    t0.a aVarH16 = q1.v0.h(layoutWeightElement4);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA12, hVar, oVar);
                    l0.p.V(e1VarO16, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH16, oVar, 0, 2058660585);
                    long j17 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var4 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar4 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j17, 0L, sVar4, null, 0L, null, 0L, 0, false, 0, 0, b0Var4, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                } else {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement5 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB5 = androidx.compose.foundation.a.b(fillElement5, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB5 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB5.f33131a, nVarB5.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ9 = oVarB5.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC5 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO17 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH17 = q1.v0.h(oVarJ9);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC5, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO17, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH17, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ10 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar5 = x.i.f35174a;
                    x.f fVarE5 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA13 = x.s.a(fVarE5, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO18 = oVar.o();
                    t0.a aVarH18 = q1.v0.h(oVarJ10);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA13, hVar, oVar);
                    l0.p.V(e1VarO18, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH18, oVar, 0, 2058660585);
                    x0.f fVar14 = x0.b.F;
                    x.f fVar15 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN5 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA14 = x.a1.a(fVar15, fVar14, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO19 = oVar.o();
                    t0.a aVarH19 = q1.v0.h(oVarN5);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA14, hVar, oVar);
                    l0.p.V(e1VarO19, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH19, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j18 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j18, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement5 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar16 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA15 = x.s.a(fVar16, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO110 = oVar.o();
                    t0.a aVarH110 = q1.v0.h(layoutWeightElement5);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA15, hVar, oVar);
                    l0.p.V(e1VarO110, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH110, oVar, 0, 2058660585);
                    long j19 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var5 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar5 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j19, 0L, sVar5, null, 0L, null, 0L, 0, false, 0, 0, b0Var5, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
                }
            }
            i22 |= 24576;
            z11 = z8;
            i15 = i22;
            if ((i15 & 74899) == 74898) {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement6 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB6 = androidx.compose.foundation.a.b(fillElement6, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB6 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB6.f33131a, nVarB6.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ11 = oVarB6.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC6 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO111 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH111 = q1.v0.h(oVarJ11);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC6, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO111, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH111, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ12 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar6 = x.i.f35174a;
                x.f fVarE6 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA16 = x.s.a(fVarE6, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO112 = oVar.o();
                t0.a aVarH112 = q1.v0.h(oVarJ12);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA16, hVar, oVar);
                l0.p.V(e1VarO112, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH112, oVar, 0, 2058660585);
                x0.f fVar17 = x0.b.F;
                x.f fVar18 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN6 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA17 = x.a1.a(fVar18, fVar17, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO113 = oVar.o();
                t0.a aVarH113 = q1.v0.h(oVarN6);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA17, hVar, oVar);
                l0.p.V(e1VarO113, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH113, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j110 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j110, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement6 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar19 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA18 = x.s.a(fVar19, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO114 = oVar.o();
                t0.a aVarH114 = q1.v0.h(layoutWeightElement6);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA18, hVar, oVar);
                l0.p.V(e1VarO114, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH114, oVar, 0, 2058660585);
                long j111 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var6 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar6 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j111, 0L, sVar6, null, 0L, null, 0L, 0, false, 0, 0, b0Var6, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            } else {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement7 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB7 = androidx.compose.foundation.a.b(fillElement7, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB7 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB7.f33131a, nVarB7.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ13 = oVarB7.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC7 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO115 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH115 = q1.v0.h(oVarJ13);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC7, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO115, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH115, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ14 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar7 = x.i.f35174a;
                x.f fVarE7 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA19 = x.s.a(fVarE7, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO116 = oVar.o();
                t0.a aVarH116 = q1.v0.h(oVarJ14);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA19, hVar, oVar);
                l0.p.V(e1VarO116, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH116, oVar, 0, 2058660585);
                x0.f fVar110 = x0.b.F;
                x.f fVar111 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN7 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA110 = x.a1.a(fVar111, fVar110, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO117 = oVar.o();
                t0.a aVarH117 = q1.v0.h(oVarN7);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA110, hVar, oVar);
                l0.p.V(e1VarO117, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH117, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j112 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j112, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement7 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar112 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA111 = x.s.a(fVar112, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO118 = oVar.o();
                t0.a aVarH118 = q1.v0.h(layoutWeightElement7);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA111, hVar, oVar);
                l0.p.V(e1VarO118, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH118, oVar, 0, 2058660585);
                long j113 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var7 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar7 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j113, 0L, sVar7, null, 0L, null, 0L, 0, false, 0, 0, b0Var7, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
            }
        }
        i22 |= 384;
        str3 = str2;
        i11 = i10 & 8;
        if (i11 != 0) {
            if ((i4 & 3072) == 0) {
                z10 = z2;
                if (oVar.h(z10)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i22 |= i12;
            }
            i13 = i10 & 16;
            if (i13 != 0) {
                if ((i4 & 24576) == 0) {
                    z11 = z8;
                    if (oVar.h(z11)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i22 |= i14;
                }
                i15 = i22;
                if ((i15 & 74899) == 74898) {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement8 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB8 = androidx.compose.foundation.a.b(fillElement8, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB8 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB8.f33131a, nVarB8.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ15 = oVarB8.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC8 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO119 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH119 = q1.v0.h(oVarJ15);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC8, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO119, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH119, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ16 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar8 = x.i.f35174a;
                    x.f fVarE8 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA112 = x.s.a(fVarE8, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO1110 = oVar.o();
                    t0.a aVarH1110 = q1.v0.h(oVarJ16);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA112, hVar, oVar);
                    l0.p.V(e1VarO1110, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH1110, oVar, 0, 2058660585);
                    x0.f fVar113 = x0.b.F;
                    x.f fVar114 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN8 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA113 = x.a1.a(fVar114, fVar113, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO1111 = oVar.o();
                    t0.a aVarH1111 = q1.v0.h(oVarN8);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA113, hVar, oVar);
                    l0.p.V(e1VarO1111, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH1111, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j114 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j114, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement8 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar115 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA114 = x.s.a(fVar115, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO1112 = oVar.o();
                    t0.a aVarH1112 = q1.v0.h(layoutWeightElement8);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA114, hVar, oVar);
                    l0.p.V(e1VarO1112, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH1112, oVar, 0, 2058660585);
                    long j115 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var8 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar8 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j115, 0L, sVar8, null, 0L, null, 0L, 0, false, 0, 0, b0Var8, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                } else {
                    if (i23 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i11 != 0) {
                        z12 = false;
                    } else {
                        z12 = z10;
                    }
                    if (i13 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    m0VarA = of.h0.a(20);
                    FillElement fillElement9 = androidx.compose.foundation.layout.c.f1153a;
                    if (z12) {
                        j = of.k.D;
                    } else {
                        j = of.k.f28725b;
                    }
                    x0.o oVarB9 = androidx.compose.foundation.a.b(fillElement9, j, m0VarA);
                    lVar = x0.l.f35300a;
                    if (z12) {
                        u.n nVarB9 = pj.b(1, d1.u.c(0.45f, of.k.A));
                        borderModifierNodeElement = new BorderModifierNodeElement(nVarB9.f33131a, nVarB9.f33132b, m0VarA);
                    } else {
                        borderModifierNodeElement = lVar;
                    }
                    x0.o oVarJ17 = oVarB9.j(borderModifierNodeElement);
                    oVar.W(733328855);
                    q1.h0 h0VarC9 = x.n.c(x0.b.f35284a, false, oVar);
                    oVar.W(-1323940314);
                    i16 = oVar.P;
                    l0.e1 e1VarO1113 = oVar.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    t0.a aVarH1113 = q1.v0.h(oVarJ17);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    hVar = s1.j.f31847f;
                    l0.p.V(h0VarC9, hVar, oVar);
                    hVar2 = s1.j.f31846e;
                    l0.p.V(e1VarO1113, hVar2, oVar);
                    hVar3 = s1.j.f31848g;
                    if (oVar.O) {
                        l.c.r(i16, oVar, i16, hVar3);
                    } else {
                        l.c.r(i16, oVar, i16, hVar3);
                    }
                    l.c.v(oVar, aVarH1113, oVar, 0, 2058660585);
                    if (z13) {
                        f10 = 12;
                    } else {
                        f10 = 16;
                    }
                    x0.o oVarJ18 = androidx.compose.foundation.layout.a.j(lVar, f10);
                    x.d dVar9 = x.i.f35174a;
                    x.f fVarE9 = x8.b.e(8, oVar, -483455358);
                    eVar = x0.b.H;
                    q1.h0 h0VarA115 = x.s.a(fVarE9, eVar, oVar);
                    oVar.W(-1323940314);
                    i17 = oVar.P;
                    l0.e1 e1VarO1114 = oVar.o();
                    t0.a aVarH1114 = q1.v0.h(oVarJ18);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA115, hVar, oVar);
                    l0.p.V(e1VarO1114, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i17, oVar, i17, hVar3);
                    } else {
                        l.c.r(i17, oVar, i17, hVar3);
                    }
                    l.c.v(oVar, aVarH1114, oVar, 0, 2058660585);
                    x0.f fVar116 = x0.b.F;
                    x.f fVar117 = new x.f(12);
                    if (z13) {
                        i18 = 0;
                    } else {
                        i18 = 4;
                    }
                    x0.o oVarN9 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                    oVar.W(693286680);
                    q1.h0 h0VarA116 = x.a1.a(fVar117, fVar116, oVar);
                    oVar.W(-1323940314);
                    i19 = oVar.P;
                    l0.e1 e1VarO1115 = oVar.o();
                    t0.a aVarH1115 = q1.v0.h(oVarN9);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA116, hVar, oVar);
                    l0.p.V(e1VarO1115, hVar2, oVar);
                    if (oVar.O) {
                        l.c.r(i19, oVar, i19, hVar3);
                    } else {
                        l.c.r(i19, oVar, i19, hVar3);
                    }
                    l.c.v(oVar, aVarH1115, oVar, 0, 2058660585);
                    if (z12) {
                        oVar.W(795057580);
                        long j116 = of.k.A;
                        if (z13) {
                            i21 = 22;
                        } else {
                            i21 = 44;
                        }
                        hVar5 = hVar3;
                        hVar4 = hVar2;
                        of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j116, oVar, ((i15 >> 3) & 14) | 3120, 0);
                        z14 = false;
                    } else {
                        hVar4 = hVar2;
                        hVar5 = hVar3;
                        z14 = false;
                        oVar.W(-667086551);
                        d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                    }
                    oVar.s(z14);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement9 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    x.f fVar118 = new x.f(4);
                    oVar.W(-483455358);
                    q1.h0 h0VarA117 = x.s.a(fVar118, eVar, oVar);
                    oVar.W(-1323940314);
                    i20 = oVar.P;
                    l0.e1 e1VarO1116 = oVar.o();
                    t0.a aVarH1116 = q1.v0.h(layoutWeightElement9);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA117, hVar, oVar);
                    l0.p.V(e1VarO1116, hVar4, oVar);
                    if (oVar.O) {
                        l.c.r(i20, oVar, i20, hVar5);
                    } else {
                        l.c.r(i20, oVar, i20, hVar5);
                    }
                    l.c.v(oVar, aVarH1116, oVar, 0, 2058660585);
                    long j117 = d1.u.f19345c;
                    i2Var = j0.d7.f24060a;
                    a2.b0 b0Var9 = ((j0.c7) oVar.l(i2Var)).f24014h;
                    f2.s sVar9 = f2.s.D;
                    oVar.W(1849434622);
                    objM = oVar.M();
                    if (objM == l0.k.f26310a) {
                        objM = new e4(6);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j117, 0L, sVar9, null, 0L, null, 0L, 0, false, 0, 0, b0Var9, oVar, (i15 & 14) | 196992, 0, 65496);
                    oVar2 = oVar;
                    if (str4 == null) {
                        oVar2.W(1071311990);
                        oVar2.s(false);
                        z15 = false;
                        str5 = str4;
                    } else {
                        oVar2.W(1071311991);
                        str5 = str4;
                        j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                        oVar2 = oVar;
                        z15 = false;
                        oVar2.s(false);
                    }
                    l.c.w(oVar2, z15, true, z15, z15);
                    l.c.w(oVar2, z15, true, z15, z15);
                    aVar2 = aVar;
                    aVar2.invoke(x.t.f35249a, oVar2, 54);
                    oVar2.s(z15);
                    l.c.w(oVar2, true, z15, z15, z15);
                    com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                    str6 = str5;
                    z16 = z12;
                    z17 = z13;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
                }
            }
            i22 |= 24576;
            z11 = z8;
            i15 = i22;
            if ((i15 & 74899) == 74898) {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement10 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB10 = androidx.compose.foundation.a.b(fillElement10, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB10 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB10.f33131a, nVarB10.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ19 = oVarB10.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC10 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO1117 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH1117 = q1.v0.h(oVarJ19);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC10, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO1117, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH1117, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ110 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar10 = x.i.f35174a;
                x.f fVarE10 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA118 = x.s.a(fVarE10, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO1118 = oVar.o();
                t0.a aVarH1118 = q1.v0.h(oVarJ110);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA118, hVar, oVar);
                l0.p.V(e1VarO1118, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH1118, oVar, 0, 2058660585);
                x0.f fVar119 = x0.b.F;
                x.f fVar1110 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN10 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA119 = x.a1.a(fVar1110, fVar119, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO1119 = oVar.o();
                t0.a aVarH1119 = q1.v0.h(oVarN10);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA119, hVar, oVar);
                l0.p.V(e1VarO1119, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH1119, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j118 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j118, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement10 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar1111 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA1110 = x.s.a(fVar1111, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO11110 = oVar.o();
                t0.a aVarH11110 = q1.v0.h(layoutWeightElement10);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1110, hVar, oVar);
                l0.p.V(e1VarO11110, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH11110, oVar, 0, 2058660585);
                long j119 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var10 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar10 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j119, 0L, sVar10, null, 0L, null, 0L, 0, false, 0, 0, b0Var10, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            } else {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement11 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB11 = androidx.compose.foundation.a.b(fillElement11, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB11 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB11.f33131a, nVarB11.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ111 = oVarB11.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC11 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO11111 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH11111 = q1.v0.h(oVarJ111);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC11, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO11111, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH11111, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ112 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar11 = x.i.f35174a;
                x.f fVarE11 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA1111 = x.s.a(fVarE11, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO11112 = oVar.o();
                t0.a aVarH11112 = q1.v0.h(oVarJ112);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1111, hVar, oVar);
                l0.p.V(e1VarO11112, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH11112, oVar, 0, 2058660585);
                x0.f fVar1112 = x0.b.F;
                x.f fVar1113 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN11 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA1112 = x.a1.a(fVar1113, fVar1112, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO11113 = oVar.o();
                t0.a aVarH11113 = q1.v0.h(oVarN11);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1112, hVar, oVar);
                l0.p.V(e1VarO11113, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH11113, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j1110 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j1110, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement11 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar1114 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA1113 = x.s.a(fVar1114, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO11114 = oVar.o();
                t0.a aVarH11114 = q1.v0.h(layoutWeightElement11);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1113, hVar, oVar);
                l0.p.V(e1VarO11114, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH11114, oVar, 0, 2058660585);
                long j1111 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var11 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar11 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j1111, 0L, sVar11, null, 0L, null, 0L, 0, false, 0, 0, b0Var11, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
            }
        }
        i22 |= 3072;
        z10 = z2;
        i13 = i10 & 16;
        if (i13 != 0) {
            if ((i4 & 24576) == 0) {
                z11 = z8;
                if (oVar.h(z11)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i22 |= i14;
            }
            i15 = i22;
            if ((i15 & 74899) == 74898) {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement12 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB12 = androidx.compose.foundation.a.b(fillElement12, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB12 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB12.f33131a, nVarB12.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ113 = oVarB12.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC12 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO11115 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH11115 = q1.v0.h(oVarJ113);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC12, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO11115, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH11115, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ114 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar12 = x.i.f35174a;
                x.f fVarE12 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA1114 = x.s.a(fVarE12, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO11116 = oVar.o();
                t0.a aVarH11116 = q1.v0.h(oVarJ114);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1114, hVar, oVar);
                l0.p.V(e1VarO11116, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH11116, oVar, 0, 2058660585);
                x0.f fVar1115 = x0.b.F;
                x.f fVar1116 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN12 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA1115 = x.a1.a(fVar1116, fVar1115, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO11117 = oVar.o();
                t0.a aVarH11117 = q1.v0.h(oVarN12);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1115, hVar, oVar);
                l0.p.V(e1VarO11117, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH11117, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j1112 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j1112, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement12 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar1117 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA1116 = x.s.a(fVar1117, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO11118 = oVar.o();
                t0.a aVarH11118 = q1.v0.h(layoutWeightElement12);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1116, hVar, oVar);
                l0.p.V(e1VarO11118, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH11118, oVar, 0, 2058660585);
                long j1113 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var12 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar12 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j1113, 0L, sVar12, null, 0L, null, 0L, 0, false, 0, 0, b0Var12, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            } else {
                if (i23 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i11 != 0) {
                    z12 = false;
                } else {
                    z12 = z10;
                }
                if (i13 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                m0VarA = of.h0.a(20);
                FillElement fillElement13 = androidx.compose.foundation.layout.c.f1153a;
                if (z12) {
                    j = of.k.D;
                } else {
                    j = of.k.f28725b;
                }
                x0.o oVarB13 = androidx.compose.foundation.a.b(fillElement13, j, m0VarA);
                lVar = x0.l.f35300a;
                if (z12) {
                    u.n nVarB13 = pj.b(1, d1.u.c(0.45f, of.k.A));
                    borderModifierNodeElement = new BorderModifierNodeElement(nVarB13.f33131a, nVarB13.f33132b, m0VarA);
                } else {
                    borderModifierNodeElement = lVar;
                }
                x0.o oVarJ115 = oVarB13.j(borderModifierNodeElement);
                oVar.W(733328855);
                q1.h0 h0VarC13 = x.n.c(x0.b.f35284a, false, oVar);
                oVar.W(-1323940314);
                i16 = oVar.P;
                l0.e1 e1VarO11119 = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH11119 = q1.v0.h(oVarJ115);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                hVar = s1.j.f31847f;
                l0.p.V(h0VarC13, hVar, oVar);
                hVar2 = s1.j.f31846e;
                l0.p.V(e1VarO11119, hVar2, oVar);
                hVar3 = s1.j.f31848g;
                if (oVar.O) {
                    l.c.r(i16, oVar, i16, hVar3);
                } else {
                    l.c.r(i16, oVar, i16, hVar3);
                }
                l.c.v(oVar, aVarH11119, oVar, 0, 2058660585);
                if (z13) {
                    f10 = 12;
                } else {
                    f10 = 16;
                }
                x0.o oVarJ116 = androidx.compose.foundation.layout.a.j(lVar, f10);
                x.d dVar13 = x.i.f35174a;
                x.f fVarE13 = x8.b.e(8, oVar, -483455358);
                eVar = x0.b.H;
                q1.h0 h0VarA1117 = x.s.a(fVarE13, eVar, oVar);
                oVar.W(-1323940314);
                i17 = oVar.P;
                l0.e1 e1VarO111110 = oVar.o();
                t0.a aVarH111110 = q1.v0.h(oVarJ116);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1117, hVar, oVar);
                l0.p.V(e1VarO111110, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i17, oVar, i17, hVar3);
                } else {
                    l.c.r(i17, oVar, i17, hVar3);
                }
                l.c.v(oVar, aVarH111110, oVar, 0, 2058660585);
                x0.f fVar1118 = x0.b.F;
                x.f fVar1119 = new x.f(12);
                if (z13) {
                    i18 = 0;
                } else {
                    i18 = 4;
                }
                x0.o oVarN13 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
                oVar.W(693286680);
                q1.h0 h0VarA1118 = x.a1.a(fVar1119, fVar1118, oVar);
                oVar.W(-1323940314);
                i19 = oVar.P;
                l0.e1 e1VarO111111 = oVar.o();
                t0.a aVarH111111 = q1.v0.h(oVarN13);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1118, hVar, oVar);
                l0.p.V(e1VarO111111, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i19, oVar, i19, hVar3);
                } else {
                    l.c.r(i19, oVar, i19, hVar3);
                }
                l.c.v(oVar, aVarH111111, oVar, 0, 2058660585);
                if (z12) {
                    oVar.W(795057580);
                    long j1114 = of.k.A;
                    if (z13) {
                        i21 = 22;
                    } else {
                        i21 = 44;
                    }
                    hVar5 = hVar3;
                    hVar4 = hVar2;
                    of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j1114, oVar, ((i15 >> 3) & 14) | 3120, 0);
                    z14 = false;
                } else {
                    hVar4 = hVar2;
                    hVar5 = hVar3;
                    z14 = false;
                    oVar.W(-667086551);
                    d(fVar, false, oVar, (i15 >> 3) & 14, 2);
                }
                oVar.s(z14);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement13 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                x.f fVar11110 = new x.f(4);
                oVar.W(-483455358);
                q1.h0 h0VarA1119 = x.s.a(fVar11110, eVar, oVar);
                oVar.W(-1323940314);
                i20 = oVar.P;
                l0.e1 e1VarO111112 = oVar.o();
                t0.a aVarH111112 = q1.v0.h(layoutWeightElement13);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA1119, hVar, oVar);
                l0.p.V(e1VarO111112, hVar4, oVar);
                if (oVar.O) {
                    l.c.r(i20, oVar, i20, hVar5);
                } else {
                    l.c.r(i20, oVar, i20, hVar5);
                }
                l.c.v(oVar, aVarH111112, oVar, 0, 2058660585);
                long j1115 = d1.u.f19345c;
                i2Var = j0.d7.f24060a;
                a2.b0 b0Var13 = ((j0.c7) oVar.l(i2Var)).f24014h;
                f2.s sVar13 = f2.s.D;
                oVar.W(1849434622);
                objM = oVar.M();
                if (objM == l0.k.f26310a) {
                    objM = new e4(6);
                    oVar.i0(objM);
                }
                oVar.s(false);
                j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j1115, 0L, sVar13, null, 0L, null, 0L, 0, false, 0, 0, b0Var13, oVar, (i15 & 14) | 196992, 0, 65496);
                oVar2 = oVar;
                if (str4 == null) {
                    oVar2.W(1071311990);
                    oVar2.s(false);
                    z15 = false;
                    str5 = str4;
                } else {
                    oVar2.W(1071311991);
                    str5 = str4;
                    j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    oVar2 = oVar;
                    z15 = false;
                    oVar2.s(false);
                }
                l.c.w(oVar2, z15, true, z15, z15);
                l.c.w(oVar2, z15, true, z15, z15);
                aVar2 = aVar;
                aVar2.invoke(x.t.f35249a, oVar2, 54);
                oVar2.s(z15);
                l.c.w(oVar2, true, z15, z15, z15);
                com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
                str6 = str5;
                z16 = z12;
                z17 = z13;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
            }
        }
        i22 |= 24576;
        z11 = z8;
        i15 = i22;
        if ((i15 & 74899) == 74898) {
            if (i23 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i11 != 0) {
                z12 = false;
            } else {
                z12 = z10;
            }
            if (i13 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            m0VarA = of.h0.a(20);
            FillElement fillElement14 = androidx.compose.foundation.layout.c.f1153a;
            if (z12) {
                j = of.k.D;
            } else {
                j = of.k.f28725b;
            }
            x0.o oVarB14 = androidx.compose.foundation.a.b(fillElement14, j, m0VarA);
            lVar = x0.l.f35300a;
            if (z12) {
                u.n nVarB14 = pj.b(1, d1.u.c(0.45f, of.k.A));
                borderModifierNodeElement = new BorderModifierNodeElement(nVarB14.f33131a, nVarB14.f33132b, m0VarA);
            } else {
                borderModifierNodeElement = lVar;
            }
            x0.o oVarJ117 = oVarB14.j(borderModifierNodeElement);
            oVar.W(733328855);
            q1.h0 h0VarC14 = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            i16 = oVar.P;
            l0.e1 e1VarO111113 = oVar.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH111113 = q1.v0.h(oVarJ117);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarC14, hVar, oVar);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO111113, hVar2, oVar);
            hVar3 = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i16, oVar, i16, hVar3);
            } else {
                l.c.r(i16, oVar, i16, hVar3);
            }
            l.c.v(oVar, aVarH111113, oVar, 0, 2058660585);
            if (z13) {
                f10 = 12;
            } else {
                f10 = 16;
            }
            x0.o oVarJ118 = androidx.compose.foundation.layout.a.j(lVar, f10);
            x.d dVar14 = x.i.f35174a;
            x.f fVarE14 = x8.b.e(8, oVar, -483455358);
            eVar = x0.b.H;
            q1.h0 h0VarA11110 = x.s.a(fVarE14, eVar, oVar);
            oVar.W(-1323940314);
            i17 = oVar.P;
            l0.e1 e1VarO111114 = oVar.o();
            t0.a aVarH111114 = q1.v0.h(oVarJ118);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11110, hVar, oVar);
            l0.p.V(e1VarO111114, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i17, oVar, i17, hVar3);
            } else {
                l.c.r(i17, oVar, i17, hVar3);
            }
            l.c.v(oVar, aVarH111114, oVar, 0, 2058660585);
            x0.f fVar11111 = x0.b.F;
            x.f fVar11112 = new x.f(12);
            if (z13) {
                i18 = 0;
            } else {
                i18 = 4;
            }
            x0.o oVarN14 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
            oVar.W(693286680);
            q1.h0 h0VarA11111 = x.a1.a(fVar11112, fVar11111, oVar);
            oVar.W(-1323940314);
            i19 = oVar.P;
            l0.e1 e1VarO111115 = oVar.o();
            t0.a aVarH111115 = q1.v0.h(oVarN14);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11111, hVar, oVar);
            l0.p.V(e1VarO111115, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i19, oVar, i19, hVar3);
            } else {
                l.c.r(i19, oVar, i19, hVar3);
            }
            l.c.v(oVar, aVarH111115, oVar, 0, 2058660585);
            if (z12) {
                oVar.W(795057580);
                long j1116 = of.k.A;
                if (z13) {
                    i21 = 22;
                } else {
                    i21 = 44;
                }
                hVar5 = hVar3;
                hVar4 = hVar2;
                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j1116, oVar, ((i15 >> 3) & 14) | 3120, 0);
                z14 = false;
            } else {
                hVar4 = hVar2;
                hVar5 = hVar3;
                z14 = false;
                oVar.W(-667086551);
                d(fVar, false, oVar, (i15 >> 3) & 14, 2);
            }
            oVar.s(z14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement14 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            x.f fVar11113 = new x.f(4);
            oVar.W(-483455358);
            q1.h0 h0VarA11112 = x.s.a(fVar11113, eVar, oVar);
            oVar.W(-1323940314);
            i20 = oVar.P;
            l0.e1 e1VarO111116 = oVar.o();
            t0.a aVarH111116 = q1.v0.h(layoutWeightElement14);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11112, hVar, oVar);
            l0.p.V(e1VarO111116, hVar4, oVar);
            if (oVar.O) {
                l.c.r(i20, oVar, i20, hVar5);
            } else {
                l.c.r(i20, oVar, i20, hVar5);
            }
            l.c.v(oVar, aVarH111116, oVar, 0, 2058660585);
            long j1117 = d1.u.f19345c;
            i2Var = j0.d7.f24060a;
            a2.b0 b0Var14 = ((j0.c7) oVar.l(i2Var)).f24014h;
            f2.s sVar14 = f2.s.D;
            oVar.W(1849434622);
            objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new e4(6);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j1117, 0L, sVar14, null, 0L, null, 0L, 0, false, 0, 0, b0Var14, oVar, (i15 & 14) | 196992, 0, 65496);
            oVar2 = oVar;
            if (str4 == null) {
                oVar2.W(1071311990);
                oVar2.s(false);
                z15 = false;
                str5 = str4;
            } else {
                oVar2.W(1071311991);
                str5 = str4;
                j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                z15 = false;
                oVar2.s(false);
            }
            l.c.w(oVar2, z15, true, z15, z15);
            l.c.w(oVar2, z15, true, z15, z15);
            aVar2 = aVar;
            aVar2.invoke(x.t.f35249a, oVar2, 54);
            oVar2.s(z15);
            l.c.w(oVar2, true, z15, z15, z15);
            com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
            str6 = str5;
            z16 = z12;
            z17 = z13;
        } else {
            if (i23 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i11 != 0) {
                z12 = false;
            } else {
                z12 = z10;
            }
            if (i13 != 0) {
                z13 = false;
            } else {
                z13 = z11;
            }
            m0VarA = of.h0.a(20);
            FillElement fillElement15 = androidx.compose.foundation.layout.c.f1153a;
            if (z12) {
                j = of.k.D;
            } else {
                j = of.k.f28725b;
            }
            x0.o oVarB15 = androidx.compose.foundation.a.b(fillElement15, j, m0VarA);
            lVar = x0.l.f35300a;
            if (z12) {
                u.n nVarB15 = pj.b(1, d1.u.c(0.45f, of.k.A));
                borderModifierNodeElement = new BorderModifierNodeElement(nVarB15.f33131a, nVarB15.f33132b, m0VarA);
            } else {
                borderModifierNodeElement = lVar;
            }
            x0.o oVarJ119 = oVarB15.j(borderModifierNodeElement);
            oVar.W(733328855);
            q1.h0 h0VarC15 = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            i16 = oVar.P;
            l0.e1 e1VarO111117 = oVar.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH111117 = q1.v0.h(oVarJ119);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            hVar = s1.j.f31847f;
            l0.p.V(h0VarC15, hVar, oVar);
            hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO111117, hVar2, oVar);
            hVar3 = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i16, oVar, i16, hVar3);
            } else {
                l.c.r(i16, oVar, i16, hVar3);
            }
            l.c.v(oVar, aVarH111117, oVar, 0, 2058660585);
            if (z13) {
                f10 = 12;
            } else {
                f10 = 16;
            }
            x0.o oVarJ1110 = androidx.compose.foundation.layout.a.j(lVar, f10);
            x.d dVar15 = x.i.f35174a;
            x.f fVarE15 = x8.b.e(8, oVar, -483455358);
            eVar = x0.b.H;
            q1.h0 h0VarA11113 = x.s.a(fVarE15, eVar, oVar);
            oVar.W(-1323940314);
            i17 = oVar.P;
            l0.e1 e1VarO111118 = oVar.o();
            t0.a aVarH111118 = q1.v0.h(oVarJ1110);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11113, hVar, oVar);
            l0.p.V(e1VarO111118, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i17, oVar, i17, hVar3);
            } else {
                l.c.r(i17, oVar, i17, hVar3);
            }
            l.c.v(oVar, aVarH111118, oVar, 0, 2058660585);
            x0.f fVar11114 = x0.b.F;
            x.f fVar11115 = new x.f(12);
            if (z13) {
                i18 = 0;
            } else {
                i18 = 4;
            }
            x0.o oVarN15 = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i18, 7);
            oVar.W(693286680);
            q1.h0 h0VarA11114 = x.a1.a(fVar11115, fVar11114, oVar);
            oVar.W(-1323940314);
            i19 = oVar.P;
            l0.e1 e1VarO111119 = oVar.o();
            t0.a aVarH111119 = q1.v0.h(oVarN15);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11114, hVar, oVar);
            l0.p.V(e1VarO111119, hVar2, oVar);
            if (oVar.O) {
                l.c.r(i19, oVar, i19, hVar3);
            } else {
                l.c.r(i19, oVar, i19, hVar3);
            }
            l.c.v(oVar, aVarH111119, oVar, 0, 2058660585);
            if (z12) {
                oVar.W(795057580);
                long j1118 = of.k.A;
                if (z13) {
                    i21 = 22;
                } else {
                    i21 = 44;
                }
                hVar5 = hVar3;
                hVar4 = hVar2;
                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, i21), j1118, oVar, ((i15 >> 3) & 14) | 3120, 0);
                z14 = false;
            } else {
                hVar4 = hVar2;
                hVar5 = hVar3;
                z14 = false;
                oVar.W(-667086551);
                d(fVar, false, oVar, (i15 >> 3) & 14, 2);
            }
            oVar.s(z14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement15 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            x.f fVar11116 = new x.f(4);
            oVar.W(-483455358);
            q1.h0 h0VarA11115 = x.s.a(fVar11116, eVar, oVar);
            oVar.W(-1323940314);
            i20 = oVar.P;
            l0.e1 e1VarO1111110 = oVar.o();
            t0.a aVarH1111110 = q1.v0.h(layoutWeightElement15);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA11115, hVar, oVar);
            l0.p.V(e1VarO1111110, hVar4, oVar);
            if (oVar.O) {
                l.c.r(i20, oVar, i20, hVar5);
            } else {
                l.c.r(i20, oVar, i20, hVar5);
            }
            l.c.v(oVar, aVarH1111110, oVar, 0, 2058660585);
            long j1119 = d1.u.f19345c;
            i2Var = j0.d7.f24060a;
            a2.b0 b0Var15 = ((j0.c7) oVar.l(i2Var)).f24014h;
            f2.s sVar15 = f2.s.D;
            oVar.W(1849434622);
            objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new e4(6);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.a7.b(str, y1.l.a(lVar, false, (kg.c) objM), j1119, 0L, sVar15, null, 0L, null, 0L, 0, false, 0, 0, b0Var15, oVar, (i15 & 14) | 196992, 0, 65496);
            oVar2 = oVar;
            if (str4 == null) {
                oVar2.W(1071311990);
                oVar2.s(false);
                z15 = false;
                str5 = str4;
            } else {
                oVar2.W(1071311991);
                str5 = str4;
                j0.a7.b(str5, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar2.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                z15 = false;
                oVar2.s(false);
            }
            l.c.w(oVar2, z15, true, z15, z15);
            l.c.w(oVar2, z15, true, z15, z15);
            aVar2 = aVar;
            aVar2.invoke(x.t.f35249a, oVar2, 54);
            oVar2.s(z15);
            l.c.w(oVar2, true, z15, z15, z15);
            com.google.android.recaptcha.internal.a.t(oVar2, true, z15, z15);
            str6 = str5;
            z16 = z12;
            z17 = z13;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.o0(str, fVar, str6, z16, z17, aVar2, i4, i10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void d(h1.f fVar, boolean z2, l0.o oVar, int i4, int i10) throws Throwable {
        int i11;
        boolean z8;
        boolean z10;
        float f10;
        long j;
        int i12;
        s1.i iVar;
        s1.h hVar;
        l0.i1 i1VarW;
        oVar.X(989256072);
        if ((i4 & 6) == 0) {
            i11 = (oVar.g(fVar) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        int i13 = i10 & 2;
        if (i13 == 0) {
            if ((i4 & 48) == 0) {
                z8 = z2;
                i11 |= oVar.h(z8) ? 32 : 16;
            }
            if ((i11 & 19) == 18 || !oVar.E()) {
                if (i13 != 0) {
                    z10 = false;
                } else {
                    z10 = z8;
                }
                x0.l lVar = x0.l.f35300a;
                x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, 44);
                if (z10) {
                    f10 = 0.06f;
                } else {
                    f10 = 0.1f;
                }
                j = f27456a;
                x0.o oVarB = androidx.compose.foundation.a.b(oVarL, d1.u.c(f10, j), of.h0.a(12));
                x0.g gVar = x0.b.f35287d;
                oVar.W(733328855);
                q1.h0 h0VarC = x.n.c(gVar, false, oVar);
                oVar.W(-1323940314);
                i12 = oVar.P;
                l0.e1 e1VarO = oVar.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                t0.a aVarH = q1.v0.h(oVarB);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC, s1.j.f31847f, oVar);
                l0.p.V(e1VarO, s1.j.f31846e, oVar);
                hVar = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                    l.c.r(i12, oVar, i12, hVar);
                }
                l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                if (z10) {
                    j = of.k.f28743u;
                }
                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 25), j, oVar, (i11 & 14) | 432, 0);
                l.c.w(oVar, false, true, false, false);
            } else {
                oVar.Q();
                z10 = z8;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new b6(fVar, z10, i4, i10);
            }
        }
        i11 |= 48;
        z8 = z2;
        if ((i11 & 19) == 18) {
            if (i13 != 0) {
                z10 = false;
            } else {
                z10 = z8;
            }
            x0.l lVar2 = x0.l.f35300a;
            x0.o oVarL2 = androidx.compose.foundation.layout.c.l(lVar2, 44);
            if (z10) {
                f10 = 0.06f;
            } else {
                f10 = 0.1f;
            }
            j = f27456a;
            x0.o oVarB2 = androidx.compose.foundation.a.b(oVarL2, d1.u.c(f10, j), of.h0.a(12));
            x0.g gVar2 = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar2, false, oVar);
            oVar.W(-1323940314);
            i12 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH2 = q1.v0.h(oVarB2);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC2, s1.j.f31847f, oVar);
            l0.p.V(e1VarO2, s1.j.f31846e, oVar);
            hVar = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i12, oVar, i12, hVar);
            } else {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.s(0, aVarH2, new l0.r1(oVar), oVar, 2058660585);
            if (z10) {
                j = of.k.f28743u;
            }
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar2, 25), j, oVar, (i11 & 14) | 432, 0);
            l.c.w(oVar, false, true, false, false);
        } else {
            if (i13 != 0) {
                z10 = false;
            } else {
                z10 = z8;
            }
            x0.l lVar3 = x0.l.f35300a;
            x0.o oVarL3 = androidx.compose.foundation.layout.c.l(lVar3, 44);
            if (z10) {
                f10 = 0.06f;
            } else {
                f10 = 0.1f;
            }
            j = f27456a;
            x0.o oVarB3 = androidx.compose.foundation.a.b(oVarL3, d1.u.c(f10, j), of.h0.a(12));
            x0.g gVar3 = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC3 = x.n.c(gVar3, false, oVar);
            oVar.W(-1323940314);
            i12 = oVar.P;
            l0.e1 e1VarO3 = oVar.o();
            s1.k.f31854y.getClass();
            iVar = s1.j.f31843b;
            t0.a aVarH3 = q1.v0.h(oVarB3);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC3, s1.j.f31847f, oVar);
            l0.p.V(e1VarO3, s1.j.f31846e, oVar);
            hVar = s1.j.f31848g;
            if (oVar.O) {
                l.c.r(i12, oVar, i12, hVar);
            } else {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.s(0, aVarH3, new l0.r1(oVar), oVar, 2058660585);
            if (z10) {
                j = of.k.f28743u;
            }
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar3, 25), j, oVar, (i11 & 14) | 432, 0);
            l.c.w(oVar, false, true, false, false);
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b6(fVar, z10, i4, i10);
        }
    }

    public static final void e(String str, String value, h1.f fVar, boolean z2, kg.a onEdit, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(value, "value");
        kotlin.jvm.internal.m.f(onEdit, "onEdit");
        oVar.X(-10772187);
        int i10 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.g(value) ? 32 : 16) | (oVar.g(fVar) ? 256 : 128) | (oVar.h(z2) ? 2048 : 1024) | (oVar.i(onEdit) ? 16384 : 8192);
        if ((i10 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            long j = d1.u.f19348f;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(5004770);
            boolean z8 = (i10 & 14) == 4;
            Object objM = oVar.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new af.p2(str, 18);
                oVar.i0(objM);
            }
            oVar.s(false);
            j0.k6.b(onEdit, y1.l.a(fillElement, false, (kg.c) objM), z2, null, j, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, null, t0.f.b(oVar, -669383366, new af.x0(24, fVar, str, value)), oVar, ((i10 >> 12) & 14) | 24576 | ((i10 >> 3) & 896), 1000);
            j0.t1.h(null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, of.k.f28727d, oVar, 384, 3);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g3(str, value, fVar, z2, onEdit, i4);
        }
    }

    public static final long f() {
        return f27456a;
    }
}

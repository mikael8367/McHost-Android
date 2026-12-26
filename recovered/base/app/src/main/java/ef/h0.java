package ef;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import cf.a5;
import cf.j3;
import cf.n5;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import gf.l2;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;
import kb.a2;
import l0.h2;
import qf.o3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f20976a = 20;

    /* JADX WARN: Code duplicated, block: B:82:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:99:0x0241  */
    public static final void a(final long j, final long j10, final long j11, final boolean z2, final kg.a onAd, l0.o oVar, final int i4) throws Throwable {
        int i10;
        boolean z8;
        final boolean z10;
        int i11;
        String str;
        Object objI;
        String str2;
        Object objI2;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onAd, "onAd");
        oVar2.X(-1098737753);
        if ((i4 & 6) == 0) {
            i10 = (oVar2.f(j) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar2.f(j10) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar2.f(j11) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= oVar2.h(z2) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar2.i(onAd) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
        } else {
            boolean z11 = j > 0;
            boolean z12 = j <= j11;
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(6, oVar2, -483455358);
            x0.l lVar = x0.l.f35300a;
            q1.h0 h0VarA = x.s.a(fVarE, x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i12 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            int i13 = i10;
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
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
            if (z11) {
                oVar2.W(1955158472);
                z8 = false;
                z10 = z11;
                i11 = 2;
                a7.b(qf.c.b(new Object[]{j3.j(j)}, R.string.win_left, "Internet play: %1$s left"), null, d1.u.f19345c, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24016k, oVar, 196992, 0, 65498);
                oVar2 = oVar;
                oVar2.s(false);
            } else {
                z8 = false;
                z10 = z11;
                i11 = 2;
                oVar2.W(1955401605);
                oVar2.s(false);
            }
            x0.o oVarA = t1.f0.A(androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.f1153a, 54, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, i11), "play_window_ad");
            long j12 = of.k.f28729f;
            final boolean z13 = z12;
            of.f0.j(onAd, oVarA, z13, of.h0.a(16), j0.n0.e(0L, j12, oVar2, 13), pj.b(1, d1.u.c(0.35f, j12)), null, null, t0.f.b(oVar2, -750918257, new kg.f() { // from class: ef.t
                /* JADX WARN: Code duplicated, block: B:24:0x0072  */
                /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
                
                    if (r4 == null) goto L40;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:54:0x00b0, code lost:
                
                    if (r4 == null) goto L55;
                 */
                @Override // kg.f
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke(java.lang.Object r28, java.lang.Object r29, java.lang.Object r30) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instruction units count: 218
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ef.t.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
                }
            }), oVar, ((i13 >> 12) & 14) | 806879280, 416);
            if (z13) {
                oVar.W(2141322347);
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.win_full_ad_note);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                    }
                } else {
                    str = "A full ad = 2 h of play. Without ads: bought hours or Premium.";
                }
                a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(z8);
            } else {
                oVar.W(2141316051);
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.win_extend_later);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 == null) {
                        str2 = "You can extend in the last 30 minutes.";
                    }
                } else {
                    str2 = "You can extend in the last 30 minutes.";
                }
                a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(z8);
            }
            if (j10 > 0) {
                oVar2.W(2141329975);
                a7.b(qf.c.b(new Object[]{j3.i(j10)}, R.string.win_saved, "Bought time: %1$s (used only outside the 2 hours)"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                oVar2 = oVar;
                oVar2.s(z8);
            } else {
                oVar2.W(1956960037);
                oVar2.s(z8);
            }
            l.c.w(oVar2, z8, true, z8, z8);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.u
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).intValue();
                    h0.a(j, j10, j11, z2, onAd, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026c  */
    /* JADX WARN: Code duplicated, block: B:101:0x028e  */
    /* JADX WARN: Code duplicated, block: B:104:0x029b  */
    /* JADX WARN: Code duplicated, block: B:132:0x031c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0381  */
    /* JADX WARN: Code duplicated, block: B:138:0x039a  */
    /* JADX WARN: Code duplicated, block: B:140:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x03af  */
    /* JADX WARN: Code duplicated, block: B:146:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:149:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:151:0x03de  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:155:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:162:0x0409  */
    /* JADX WARN: Code duplicated, block: B:167:0x0412  */
    /* JADX WARN: Code duplicated, block: B:170:0x0440  */
    /* JADX WARN: Code duplicated, block: B:173:0x044c  */
    /* JADX WARN: Code duplicated, block: B:175:0x0456  */
    /* JADX WARN: Code duplicated, block: B:183:0x0468  */
    /* JADX WARN: Code duplicated, block: B:188:0x0471  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:194:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:196:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:199:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:200:0x051b  */
    /* JADX WARN: Code duplicated, block: B:209:0x053b  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:98:0x0262  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    public static final void b(q1 q1Var, final boolean z2, final boolean z8, final boolean z10, final kg.c onPremium, final kg.a onAd, kg.c onBuy, final kg.a onRefresh, final long j, final long j10, final long j11, final boolean z11, final boolean z12, final o3 sub, final boolean z13, final kg.a aVar, l0.o oVar, final int i4) throws Throwable {
        s1.h hVar;
        q1 q1Var2;
        kg.c cVar;
        Integer num;
        l0.o oVar2;
        boolean z14;
        int i10;
        boolean z15;
        l0.o oVar3;
        boolean z16;
        boolean z17;
        String str;
        l0.o oVar4;
        boolean z18;
        l0.o oVar5;
        Context context;
        String str2;
        Object objI;
        Context context2;
        String str3;
        Object objI2;
        l0.o oVar6;
        boolean z19;
        boolean z20;
        Object objM;
        String str4;
        Object objI3;
        l0.o oVar7;
        kotlin.jvm.internal.m.f(onPremium, "onPremium");
        kotlin.jvm.internal.m.f(onAd, "onAd");
        kotlin.jvm.internal.m.f(onBuy, "onBuy");
        kotlin.jvm.internal.m.f(onRefresh, "onRefresh");
        oVar.X(-982726655);
        int i11 = i4 | (oVar.i(q1Var) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.h(z8) ? 256 : 128) | (oVar.h(z10) ? 2048 : 1024) | (oVar.i(onPremium) ? 16384 : 8192) | (oVar.i(onAd) ? 131072 : 65536) | (oVar.i(onBuy) ? 1048576 : 524288) | (oVar.i(onRefresh) ? 8388608 : 4194304) | (oVar.f(j) ? 67108864 : 33554432) | (oVar.f(j10) ? 536870912 : 268435456);
        int i12 = (oVar.f(j11) ? 4 : 2) | (oVar.h(z11) ? 32 : 16) | (oVar.h(z12) ? 256 : 128) | (oVar.g(sub) ? 2048 : 1024) | (oVar.h(z13) ? 16384 : 8192) | (oVar.i(aVar) ? 131072 : 65536);
        if ((306783379 & i11) == 306783378 && (74899 & i12) == 74898 && oVar.E()) {
            oVar.Q();
            q1Var2 = q1Var;
            oVar7 = oVar;
            cVar = onBuy;
        } else {
            oVar.S();
            if ((i4 & 1) != 0 && !oVar.C()) {
                oVar.Q();
            }
            oVar.t();
            Set set = k.f21006a;
            l lVarB = k.b(q1Var.f21090c, q1Var.f21088a, z8, z12, q1Var.b(), z2);
            kotlin.jvm.internal.m.f(sub, "sub");
            boolean zContains = k.f21009d.contains(sub.f30871a);
            boolean z21 = !zContains;
            x.d dVar = x.i.f35174a;
            x.f fVarE = x8.b.e(12, oVar, -483455358);
            x0.l lVar = x0.l.f35300a;
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(fVarE, eVar, oVar);
            oVar.W(-1323940314);
            int i13 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            kg.a aVar2 = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(lVar);
            oVar.Z();
            if (oVar.O) {
                oVar.n(aVar2);
            } else {
                oVar.l0();
            }
            s1.h hVar2 = s1.j.f31847f;
            l0.p.V(h0VarA, hVar2, oVar);
            s1.h hVar3 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar3, oVar);
            s1.h hVar4 = s1.j.f31848g;
            if (oVar.O) {
                hVar = hVar2;
            } else {
                hVar = hVar2;
                if (!kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i13))) {
                }
                l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                boolean zIsEmpty = lVarB.f21016a.isEmpty();
                if (!z8 || (z2 && zContains && zIsEmpty)) {
                    l0.o oVar8 = oVar;
                    q1Var2 = q1Var;
                    cVar = onBuy;
                    num = 0;
                    oVar8.W(-1826354165);
                    oVar8.s(false);
                    oVar2 = oVar8;
                } else {
                    oVar.W(1603622800);
                    long j12 = of.k.A;
                    num = 0;
                    q1Var2 = q1Var;
                    t0.a aVarB = t0.f.b(oVar, -1032274590, new q(z2, q1Var, lVarB, onBuy, z21, onPremium));
                    l0.o oVar9 = oVar;
                    cVar = onBuy;
                    e(j12, aVarB, oVar9, 54, 0);
                    oVar9.s(false);
                    oVar2 = oVar9;
                }
                if (z8 && zContains) {
                    oVar2.W(1603658547);
                    p1.t(sub, z13, aVar, null, false, null, oVar2, (i12 >> 9) & 1022, 56);
                    z14 = 0;
                } else {
                    z14 = 0;
                    oVar2.W(-1826134933);
                }
                oVar2.s(z14);
                if (z2) {
                    oVar2.W(-1825970323);
                    e(0L, t0.f.b(oVar2, 2091199002, new r(q1Var2, z8, cVar, z14)), oVar2, 48, 1);
                    oVar2.s(z14);
                } else {
                    oVar2.W(-1825172693);
                    oVar2.s(z14);
                }
                if (z2) {
                    q1Var2 = q1Var2;
                    i10 = r11;
                    z15 = true;
                    oVar2.W(-1824119189);
                    oVar2.s(false);
                    oVar3 = oVar2;
                } else {
                    oVar2.W(-1825115746);
                    if (z8 && z11) {
                        oVar2.W(1603697466);
                        x.f fVar = new x.f(6);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA2 = x.s.a(fVar, eVar, oVar2);
                        oVar2.W(-1323940314);
                        int i14 = oVar2.P;
                        l0.e1 e1VarO2 = oVar2.o();
                        t0.a aVarH2 = q1.v0.h(lVar);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(aVar2);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA2, hVar, oVar2);
                        l0.p.V(e1VarO2, hVar3, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar2, i14, hVar4);
                        }
                        l.c.v(oVar2, aVarH2, oVar2, num, 2058660585);
                        Context context3 = qf.c.f30553c;
                        if (context3 != null) {
                            try {
                                objI3 = context3.getString(R.string.p109b_or_ad);
                            } catch (Throwable th2) {
                                objI3 = n5.i(th2);
                            }
                            if (objI3 instanceof vf.h) {
                                objI3 = null;
                            }
                            str4 = (String) objI3;
                            if (str4 == null) {
                                str4 = "Or keep playing with ads:";
                            }
                        } else {
                            str4 = "Or keep playing with ads:";
                        }
                        a7.b(str4, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24019n, oVar2, 384, 0, 65530);
                        i10 = i11;
                        z15 = true;
                        a(j, j10, j11, z10, onAd, oVar, ((r11 >> 24) & 126) | ((i12 << 6) & 896) | (i10 & 7168) | ((i10 >> 3) & 57344));
                        l0.o oVar10 = oVar;
                        l.c.w(oVar10, false, true, false, false);
                        oVar10.s(false);
                        oVar6 = oVar10;
                    } else {
                        i10 = r11;
                        z15 = true;
                        oVar2.W(-1824644949);
                        oVar2.s(false);
                        oVar6 = oVar2;
                    }
                    if (lVarB.f21017b.contains("premium_week")) {
                        oVar6.W(1603722445);
                        oVar6.W(5004770);
                        if ((3670016 & i10) == 1048576) {
                            z20 = z15;
                        } else {
                            z20 = false;
                        }
                        objM = oVar6.M();
                        if (z20 || objM == l0.k.f26310a) {
                            objM = new bf.b0(cVar, 3);
                            oVar6.i0(objM);
                        }
                        z19 = false;
                        oVar6.s(false);
                        f(q1Var2, (kg.a) objM, oVar6, i10 & 14);
                    } else {
                        z19 = false;
                        oVar6.W(-1824129109);
                    }
                    oVar6.s(z19);
                    oVar6.s(z19);
                    oVar3 = oVar6;
                }
                if (z8) {
                    oVar3.W(1603726243);
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_96e77bd663);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        if (objI2 instanceof vf.h) {
                            objI2 = null;
                        }
                        str3 = (String) objI2;
                        if (str3 == null) {
                            str3 = "Included with Premium";
                        }
                    } else {
                        str3 = "Included with Premium";
                    }
                    a7.b(str3, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                    z16 = false;
                } else {
                    z16 = false;
                    oVar3.W(-1823990229);
                }
                oVar3.s(z16);
                if (q1Var2.f21093f) {
                    z17 = false;
                    oVar3.W(-1823808693);
                } else {
                    oVar3.W(1603730704);
                    context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_e9b1e8eb25);
                        } catch (Throwable th4) {
                            objI = n5.i(th4);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Sign in in Profile to buy";
                        }
                    } else {
                        str2 = "Sign in in Profile to buy";
                    }
                    a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                    z17 = false;
                }
                oVar3.s(z17);
                str = q1Var2.f21096i;
                if (str == null) {
                    oVar3.W(-1823782096);
                } else {
                    oVar3.W(-1823782095);
                    a7.b(str, null, p1.M(str), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 0, 0, 65530);
                    z17 = false;
                }
                oVar3.s(z17);
                if (q1Var2.f21088a) {
                    oVar3.W(1603740059);
                    of.f0.h(androidx.compose.foundation.layout.c.f1153a, of.k.f28729f, 0L, 0, oVar, 54, 12);
                    l0.o oVar11 = oVar;
                    z18 = false;
                    oVar11.s(false);
                    oVar5 = oVar11;
                } else {
                    if (q1Var2.f21090c.isEmpty() && (z8 || zContains || !q1Var2.f21092e.isEmpty())) {
                        oVar3.W(-1823384117);
                        oVar4 = oVar3;
                    } else {
                        oVar3.W(1603745609);
                        of.f0.o(onRefresh, null, false, null, null, null, null, a.f20888i, oVar, ((i10 >> 21) & 14) | 805306368, 510);
                        oVar4 = oVar;
                    }
                    z18 = false;
                    oVar4.s(false);
                    oVar5 = oVar4;
                }
                l.c.w(oVar5, z18, z15, z18, z18);
                oVar7 = oVar5;
            }
            l.c.r(i13, oVar, i13, hVar4);
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            boolean zIsEmpty2 = lVarB.f21016a.isEmpty();
            if (z8) {
                l0.o oVar12 = oVar;
                q1Var2 = q1Var;
                cVar = onBuy;
                num = 0;
                oVar12.W(-1826354165);
                oVar12.s(false);
                oVar2 = oVar12;
            } else {
                l0.o oVar13 = oVar;
                q1Var2 = q1Var;
                cVar = onBuy;
                num = 0;
                oVar13.W(-1826354165);
                oVar13.s(false);
                oVar2 = oVar13;
            }
            if (z8) {
                z14 = 0;
                oVar2.W(-1826134933);
            } else {
                z14 = 0;
                oVar2.W(-1826134933);
            }
            oVar2.s(z14);
            if (z2) {
                oVar2.W(-1825970323);
                e(0L, t0.f.b(oVar2, 2091199002, new r(q1Var2, z8, cVar, z14)), oVar2, 48, 1);
                oVar2.s(z14);
            } else {
                oVar2.W(-1825172693);
                oVar2.s(z14);
            }
            if (z2) {
                oVar2.W(-1825115746);
                if (z8) {
                    i10 = r11;
                    z15 = true;
                    oVar2.W(-1824644949);
                    oVar2.s(false);
                    oVar6 = oVar2;
                } else {
                    i10 = r11;
                    z15 = true;
                    oVar2.W(-1824644949);
                    oVar2.s(false);
                    oVar6 = oVar2;
                }
                if (lVarB.f21017b.contains("premium_week")) {
                    oVar6.W(1603722445);
                    oVar6.W(5004770);
                    if ((3670016 & i10) == 1048576) {
                        z20 = z15;
                    } else {
                        z20 = false;
                    }
                    objM = oVar6.M();
                    if (z20) {
                        objM = new bf.b0(cVar, 3);
                        oVar6.i0(objM);
                    } else {
                        objM = new bf.b0(cVar, 3);
                        oVar6.i0(objM);
                    }
                    z19 = false;
                    oVar6.s(false);
                    f(q1Var2, (kg.a) objM, oVar6, i10 & 14);
                } else {
                    z19 = false;
                    oVar6.W(-1824129109);
                }
                oVar6.s(z19);
                oVar6.s(z19);
                oVar3 = oVar6;
            } else {
                q1Var2 = q1Var2;
                i10 = r11;
                z15 = true;
                oVar2.W(-1824119189);
                oVar2.s(false);
                oVar3 = oVar2;
            }
            if (z8) {
                oVar3.W(1603726243);
                context2 = qf.c.f30553c;
                if (context2 != null) {
                    objI2 = context2.getString(R.string.t_96e77bd663);
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str3 = (String) objI2;
                    if (str3 == null) {
                        str3 = "Included with Premium";
                    }
                } else {
                    str3 = "Included with Premium";
                }
                a7.b(str3, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 384, 0, 131066);
                z16 = false;
            } else {
                z16 = false;
                oVar3.W(-1823990229);
            }
            oVar3.s(z16);
            if (q1Var2.f21093f) {
                oVar3.W(1603730704);
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.t_e9b1e8eb25);
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "Sign in in Profile to buy";
                    }
                } else {
                    str2 = "Sign in in Profile to buy";
                }
                a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                z17 = false;
            } else {
                z17 = false;
                oVar3.W(-1823808693);
            }
            oVar3.s(z17);
            str = q1Var2.f21096i;
            if (str == null) {
                oVar3.W(-1823782096);
            } else {
                oVar3.W(-1823782095);
                a7.b(str, null, p1.M(str), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(d7.f24060a)).f24017l, oVar3, 0, 0, 65530);
                z17 = false;
            }
            oVar3.s(z17);
            if (q1Var2.f21088a) {
                oVar3.W(1603740059);
                of.f0.h(androidx.compose.foundation.layout.c.f1153a, of.k.f28729f, 0L, 0, oVar, 54, 12);
                l0.o oVar14 = oVar;
                z18 = false;
                oVar14.s(false);
                oVar5 = oVar14;
            } else {
                if (q1Var2.f21090c.isEmpty()) {
                    oVar3.W(1603745609);
                    of.f0.o(onRefresh, null, false, null, null, null, null, a.f20888i, oVar, ((i10 >> 21) & 14) | 805306368, 510);
                    oVar4 = oVar;
                } else {
                    oVar3.W(1603745609);
                    of.f0.o(onRefresh, null, false, null, null, null, null, a.f20888i, oVar, ((i10 >> 21) & 14) | 805306368, 510);
                    oVar4 = oVar;
                }
                z18 = false;
                oVar4.s(false);
                oVar5 = oVar4;
            }
            l.c.w(oVar5, z18, z15, z18, z18);
            oVar7 = oVar5;
        }
        l0.i1 i1VarW = oVar7.w();
        if (i1VarW != null) {
            final kg.c cVar2 = cVar;
            final q1 q1Var3 = q1Var2;
            i1VarW.f26296d = new kg.e(z2, z8, z10, onPremium, onAd, cVar2, onRefresh, j, j10, j11, z11, z12, sub, z13, aVar, i4) { // from class: ef.s
                public final /* synthetic */ kg.c C;
                public final /* synthetic */ kg.a D;
                public final /* synthetic */ long E;
                public final /* synthetic */ long F;
                public final /* synthetic */ long G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ boolean I;
                public final /* synthetic */ o3 J;
                public final /* synthetic */ boolean K;
                public final /* synthetic */ kg.a L;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f21117b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f21118c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ boolean f21119d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ kg.c f21120e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ kg.a f21121f;

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(1);
                    h0.b(this.f21116a, this.f21117b, this.f21118c, this.f21119d, this.f21120e, this.f21121f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (l0.o) obj, iX);
                    return vf.r.f34459a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017d  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:110:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:113:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x0224  */
    /* JADX WARN: Code duplicated, block: B:117:0x0229  */
    /* JADX WARN: Code duplicated, block: B:122:0x023d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0241  */
    /* JADX WARN: Code duplicated, block: B:127:0x0265  */
    /* JADX WARN: Code duplicated, block: B:128:0x0267  */
    /* JADX WARN: Code duplicated, block: B:131:0x0274  */
    /* JADX WARN: Code duplicated, block: B:132:0x0276  */
    /* JADX WARN: Code duplicated, block: B:135:0x0282  */
    /* JADX WARN: Code duplicated, block: B:136:0x0284  */
    /* JADX WARN: Code duplicated, block: B:139:0x028c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:142:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:151:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:154:0x0312  */
    /* JADX WARN: Code duplicated, block: B:157:0x0317  */
    /* JADX WARN: Code duplicated, block: B:158:0x031b  */
    /* JADX WARN: Code duplicated, block: B:162:0x0353 A[EDGE_INSN: B:162:0x0353->B:169:0x0372 BREAK  A[LOOP:0: B:164:0x035a->B:168:0x036e]] */
    /* JADX WARN: Code duplicated, block: B:163:0x0355  */
    /* JADX WARN: Code duplicated, block: B:165:0x035c  */
    /* JADX WARN: Code duplicated, block: B:168:0x036e A[LOOP:0: B:164:0x035a->B:168:0x036e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:171:0x038b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:172:0x038d  */
    /* JADX WARN: Code duplicated, block: B:175:0x03ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x0413  */
    /* JADX WARN: Code duplicated, block: B:185:0x0425  */
    /* JADX WARN: Code duplicated, block: B:187:0x0353 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x036c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:49:0x008d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:54:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x0107  */
    /* JADX WARN: Code duplicated, block: B:83:0x0109  */
    /* JADX WARN: Code duplicated, block: B:85:0x010d  */
    /* JADX WARN: Code duplicated, block: B:86:0x010f  */
    /* JADX WARN: Code duplicated, block: B:88:0x0112  */
    /* JADX WARN: Code duplicated, block: B:89:0x0115  */
    /* JADX WARN: Code duplicated, block: B:91:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:0x011c  */
    /* JADX WARN: Code duplicated, block: B:95:0x012a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0138  */
    /* JADX WARN: Code duplicated, block: B:99:0x0141  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7, types: [boolean, int] */
    public static final void c(final l2 server, final boolean z2, final kg.a onDismiss, Integer num, String str, boolean z8, boolean z10, z1 z1Var, l0.o oVar, final int i4, final int i10) {
        int i11;
        Integer num2;
        int i12;
        String str2;
        int i13;
        int i14;
        boolean z11;
        int i15;
        int i16;
        boolean z12;
        int i17;
        Integer num3;
        String str3;
        boolean z13;
        boolean z14;
        androidx.lifecycle.h1 h1VarA;
        l4.c defaultViewModelCreationExtras;
        int i18;
        final z1 z1Var2;
        boolean z15;
        Integer num4;
        l0.o oVar2;
        l0.t0 t0VarY;
        q1 q1VarA;
        final q1 q1Var;
        l0.t0 t0VarY2;
        boolean z16;
        boolean z17;
        final Context context;
        boolean zG;
        Object objM;
        l0.o0 o0Var;
        Context baseContext;
        boolean z18;
        int i19;
        boolean z19;
        boolean z20;
        boolean z21;
        Object f0Var;
        l0.o0 o0Var2;
        ?? r11;
        String str4;
        final boolean z22;
        final l0.t0 t0Var;
        l2 l2Var;
        boolean z23;
        boolean zH;
        Object objM2;
        l0.o0 o0Var3;
        ArrayList arrayListA0;
        int size;
        int i20;
        Object obj;
        boolean z24;
        boolean zH2;
        Object objM3;
        boolean z25;
        final String str5;
        final Integer num5;
        final boolean z26;
        final boolean z27;
        l0.i1 i1VarW;
        kotlin.jvm.internal.m.f(server, "server");
        ve.d0 d0Var = server.f22559b;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-732659938);
        if ((i4 & 6) == 0) {
            i11 = (oVar.i(server) ? 4 : 2) | i4;
        } else {
            i11 = i4;
        }
        if ((i4 & 48) == 0) {
            i11 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i11 |= oVar.i(onDismiss) ? 256 : 128;
        }
        int i21 = i10 & 8;
        if (i21 == 0) {
            if ((i4 & 3072) == 0) {
                num2 = num;
                i11 |= oVar.g(num2) ? 2048 : 1024;
            }
            i12 = i10 & 16;
            if (i12 != 0) {
                if ((i4 & 24576) == 0) {
                    str2 = str;
                    if (oVar.g(str2)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i11 |= i13;
                }
                i14 = i10 & 32;
                if (i14 != 0) {
                    i11 |= 196608;
                    z11 = z8;
                } else {
                    z11 = z8;
                    if ((i4 & 196608) == 0) {
                        if (oVar.h(z11)) {
                            i15 = 131072;
                        } else {
                            i15 = 65536;
                        }
                        i11 |= i15;
                    }
                }
                i16 = i10 & 64;
                if (i16 != 0) {
                    i11 |= 1572864;
                    z12 = z10;
                } else {
                    z12 = z10;
                    if ((i4 & 1572864) == 0) {
                        if (oVar.h(z12)) {
                            i17 = 1048576;
                        } else {
                            i17 = 524288;
                        }
                        i11 |= i17;
                    }
                }
                if ((i4 & 12582912) == 0) {
                    i11 |= 4194304;
                }
                if ((i11 & 4793491) == 4793490 || !oVar.E()) {
                    oVar.S();
                    if ((i4 & 1) != 0 || oVar.C()) {
                        if (i21 != 0) {
                            num3 = null;
                        } else {
                            num3 = num;
                        }
                        if (i12 != 0) {
                            str3 = null;
                        } else {
                            str3 = str2;
                        }
                        if (i14 != 0) {
                            z13 = false;
                        } else {
                            z13 = z11;
                        }
                        if (i16 != 0) {
                            z14 = false;
                        } else {
                            z14 = z12;
                        }
                        oVar.W(1890788296);
                        h1VarA = m4.b.a(oVar);
                        if (h1VarA == null) {
                            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        }
                        androidx.lifecycle.c1 c1VarH = cf.e1.h(h1VarA, oVar);
                        oVar.W(1729797275);
                        if (h1VarA instanceof androidx.lifecycle.j) {
                            defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                        } else {
                            defaultViewModelCreationExtras = l4.a.f26537b;
                        }
                        androidx.lifecycle.z0 z0VarA = a5.A(z1.class, h1VarA, null, c1VarH, defaultViewModelCreationExtras, oVar);
                        l0.o oVar3 = oVar;
                        oVar3.s(false);
                        oVar3.s(false);
                        i18 = i11 & (-29360129);
                        str2 = str3;
                        z1Var2 = (z1) z0VarA;
                        z12 = z14;
                        z15 = z13;
                        num4 = num3;
                        oVar2 = oVar3;
                    } else {
                        oVar.Q();
                        num4 = num;
                        z1Var2 = z1Var;
                        i18 = i11 & (-29360129);
                        z15 = z11;
                        oVar2 = oVar;
                    }
                    oVar2.t();
                    t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
                    if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                        q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
                    } else {
                        q1VarA = (q1) t0VarY.getValue();
                    }
                    q1Var = q1VarA;
                    t0VarY2 = l0.p.y(server.f22569e0, oVar2);
                    if (((Boolean) t0VarY2.getValue()).booleanValue() || z12) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    final l0.t0 t0VarY3 = l0.p.y(server.S0, oVar2);
                    Set set = k.f21006a;
                    final boolean zE = k.e((o3) t0VarY3.getValue());
                    final l0.t0 t0VarY4 = l0.p.y(server.K, oVar2);
                    z17 = z15;
                    final l0.t0 t0VarX = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
                    final l0.t0 t0VarX2 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
                    context = (Context) oVar2.l(t1.n0.f32617b);
                    oVar2.W(5004770);
                    zG = oVar2.g(context);
                    objM = oVar2.M();
                    o0Var = l0.k.f26310a;
                    if (zG || objM == o0Var) {
                        baseContext = context;
                        while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
                            baseContext = ((ContextWrapper) baseContext).getBaseContext();
                            kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                        }
                        if (baseContext instanceof Activity) {
                            objM = (Activity) baseContext;
                        } else {
                            objM = null;
                        }
                        oVar2.i0(objM);
                    }
                    final Activity activity = (Activity) objM;
                    oVar2.s(false);
                    oVar2.W(-1224400529);
                    boolean zI = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
                    if ((i18 & 458752) == 131072) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    boolean zI2 = z18 | zI | oVar2.i(server);
                    i19 = i18 & 112;
                    if (i19 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    boolean z28 = zI2 | z19;
                    if ((57344 & i18) == 16384) {
                        z20 = true;
                    } else {
                        z20 = false;
                    }
                    z21 = z20 | z28;
                    Object objM4 = oVar2.M();
                    if (!z21 || objM4 == o0Var) {
                        o0Var2 = o0Var;
                        String str6 = str2;
                        r11 = 0;
                        f0Var = new f0(z1Var2, z17, server, z2, str6, t0VarY2, null);
                        str4 = str6;
                        z22 = z17;
                        t0Var = t0VarY2;
                        l2Var = server;
                        oVar2.i0(f0Var);
                    } else {
                        f0Var = objM4;
                        l2Var = server;
                        o0Var2 = o0Var;
                        str4 = str2;
                        r11 = 0;
                        z22 = z17;
                        t0Var = t0VarY2;
                    }
                    oVar2.s(r11);
                    l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
                    q1Var.getClass();
                    Set set2 = k.f21006a;
                    if (k.a(q1Var.f21102p) || ((Boolean) t0Var.getValue()).booleanValue() || z22 || z2 || str4 != null) {
                        z23 = r11;
                    } else {
                        z23 = 1;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z23);
                    oVar2.W(-1633490746);
                    zH = oVar2.h(z23) | oVar2.i(l2Var);
                    objM2 = oVar2.M();
                    if (zH) {
                        o0Var3 = o0Var2;
                    } else {
                        o0Var3 = o0Var2;
                        if (objM2 == o0Var3) {
                        }
                        oVar2.s(r11);
                        l0.p.h(boolValueOf, (kg.e) objM2, oVar2);
                        l0.o0 o0Var4 = o0Var3;
                        l lVarB = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE, q1Var.b(), z2);
                        arrayListA0 = wf.m.A0(lVarB.f21017b, lVarB.f21016a);
                        if (arrayListA0.isEmpty()) {
                            size = arrayListA0.size();
                            i20 = 0;
                            while (true) {
                                if (i20 < size) {
                                    z24 = false;
                                    break;
                                }
                                obj = arrayListA0.get(i20);
                                i20++;
                                if (q1Var.f21090c.containsKey((String) obj)) {
                                    z24 = true;
                                    break;
                                }
                            }
                        } else {
                            z24 = false;
                            break;
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z24);
                        oVar2.W(-1633490746);
                        zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                        objM3 = oVar2.M();
                        if (zH2 || objM3 == o0Var4) {
                            objM3 = new g0(z24, l2Var, null, 1);
                            oVar2.i0(objM3);
                        }
                        oVar2.s(false);
                        l0.p.h(boolValueOf2, (kg.e) objM3, oVar2);
                        if (!((Boolean) t0Var.getValue()).booleanValue() || z2 || z22) {
                            z25 = false;
                            oVar2.W(354304388);
                        } else {
                            oVar2.W(288522071);
                            qf.t.a(l2Var.f22562c, "keep_playing", oVar2, 48);
                            z25 = false;
                        }
                        oVar2.s(z25);
                        final boolean z29 = z16;
                        final l2 l2Var2 = l2Var;
                        final boolean z30 = z12;
                        int i22 = i18;
                        final Integer num6 = num4;
                        String str7 = str4;
                        d(str7, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                            /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                            /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                            /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                            /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                            /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                            /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                            /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                            @Override // kg.f
                            public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                                boolean z31;
                                boolean z32;
                                boolean z33;
                                boolean zI3;
                                Object objM5;
                                boolean zI4;
                                Object objM6;
                                boolean zI5;
                                Object objM7;
                                boolean zI6;
                                Object objM8;
                                boolean z34;
                                boolean zI7;
                                Object objM9;
                                Object objI;
                                boolean z35 = z2;
                                Integer num7 = num6;
                                q1 q1Var2 = q1Var;
                                boolean z36 = z29;
                                l2 l2Var3 = l2Var2;
                                Activity activity2 = activity;
                                kg.a aVar = onDismiss;
                                z1 z1Var3 = z1Var2;
                                boolean z37 = z22;
                                boolean z38 = z30;
                                boolean z39 = zE;
                                Context context2 = context;
                                h2 h2Var = t0VarY4;
                                h2 h2Var2 = t0VarX;
                                h2 h2Var3 = t0VarX2;
                                l0.t0 t0Var2 = t0VarY3;
                                l0.t0 t0Var3 = t0Var;
                                x.t PurchaseOptionsShell = (x.t) obj2;
                                l0.o oVar4 = (l0.o) obj3;
                                int iIntValue = ((Integer) obj4).intValue();
                                l0.o0 o0Var5 = l0.k.f26310a;
                                kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                                if ((iIntValue & 17) == 16 && oVar4.E()) {
                                    oVar4.Q();
                                } else {
                                    if (!z35 || num7 == null) {
                                        z31 = z36;
                                        z32 = z37;
                                        z33 = z38;
                                        oVar4.W(1146539960);
                                        oVar4.s(false);
                                    } else {
                                        oVar4.W(-2041233905);
                                        int iIntValue2 = num7.intValue();
                                        Object[] objArr = {num7};
                                        try {
                                            Context context3 = qf.c.f30553c;
                                            kotlin.jvm.internal.m.c(context3);
                                            z31 = z36;
                                            try {
                                                Resources resources = context3.getResources();
                                                z32 = z37;
                                                z33 = z38;
                                                try {
                                                    objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    objI = n5.i(th);
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                z32 = z37;
                                                z33 = z38;
                                                objI = n5.i(th);
                                                if (vf.i.b(objI) != null) {
                                                    Object[] objArrCopyOf = Arrays.copyOf(objArr, 1);
                                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                                                }
                                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                                                oVar4.s(false);
                                                boolean zBooleanValue = ((Boolean) h2Var.getValue()).booleanValue();
                                                oVar4.W(-1633490746);
                                                zI3 = oVar4.i(l2Var3) | oVar4.i(activity2);
                                                objM5 = oVar4.M();
                                                if (zI3) {
                                                    objM5 = new c0(l2Var3, activity2, 0);
                                                    oVar4.i0(objM5);
                                                } else {
                                                    objM5 = new c0(l2Var3, activity2, 0);
                                                    oVar4.i0(objM5);
                                                }
                                                kg.c cVar = (kg.c) objM5;
                                                oVar4.s(false);
                                                oVar4.W(-1746271574);
                                                zI4 = oVar4.i(activity2) | oVar4.i(l2Var3) | oVar4.g(aVar);
                                                objM6 = oVar4.M();
                                                if (zI4) {
                                                    objM6 = new af.r0(11, activity2, aVar, l2Var3);
                                                    oVar4.i0(objM6);
                                                } else {
                                                    objM6 = new af.r0(11, activity2, aVar, l2Var3);
                                                    oVar4.i0(objM6);
                                                }
                                                kg.a aVar2 = (kg.a) objM6;
                                                oVar4.s(false);
                                                oVar4.W(-1633490746);
                                                zI5 = oVar4.i(z1Var3) | oVar4.i(activity2);
                                                objM7 = oVar4.M();
                                                if (zI5) {
                                                    objM7 = new d0(z1Var3, activity2, 0);
                                                    oVar4.i0(objM7);
                                                } else {
                                                    objM7 = new d0(z1Var3, activity2, 0);
                                                    oVar4.i0(objM7);
                                                }
                                                kg.c cVar2 = (kg.c) objM7;
                                                oVar4.s(false);
                                                oVar4.W(5004770);
                                                zI6 = oVar4.i(z1Var3);
                                                objM8 = oVar4.M();
                                                if (zI6) {
                                                    objM8 = new e0(z1Var3, 0);
                                                    oVar4.i0(objM8);
                                                } else {
                                                    objM8 = new e0(z1Var3, 0);
                                                    oVar4.i0(objM8);
                                                }
                                                kg.a aVar3 = (kg.a) objM8;
                                                oVar4.s(false);
                                                long jLongValue = ((Number) h2Var2.getValue()).longValue();
                                                long jLongValue2 = ((Number) h2Var3.getValue()).longValue();
                                                long j = l2Var3.f22559b.f34327i;
                                                if (z32) {
                                                    z34 = false;
                                                } else {
                                                    z34 = false;
                                                }
                                                o3 o3Var = (o3) t0Var2.getValue();
                                                boolean zBooleanValue2 = ((Boolean) t0Var3.getValue()).booleanValue();
                                                oVar4.W(-1746271574);
                                                zI7 = oVar4.i(l2Var3) | oVar4.i(activity2) | oVar4.i(context2);
                                                objM9 = oVar4.M();
                                                if (zI7) {
                                                    objM9 = new p(l2Var3, activity2, context2, 0);
                                                    oVar4.i0(objM9);
                                                } else {
                                                    objM9 = new p(l2Var3, activity2, context2, 0);
                                                    oVar4.i0(objM9);
                                                }
                                                oVar4.s(false);
                                                boolean z40 = z31;
                                                h0.b(q1Var2, z35, z40, zBooleanValue, cVar, aVar2, cVar2, aVar3, jLongValue, jLongValue2, j, z34, z39, o3Var, zBooleanValue2, (kg.a) objM9, oVar4, 0);
                                                return vf.r.f34459a;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            z31 = z36;
                                        }
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                                        oVar4.s(false);
                                    }
                                    boolean zBooleanValue3 = ((Boolean) h2Var.getValue()).booleanValue();
                                    oVar4.W(-1633490746);
                                    zI3 = oVar4.i(l2Var3) | oVar4.i(activity2);
                                    objM5 = oVar4.M();
                                    if (zI3 || objM5 == o0Var5) {
                                        objM5 = new c0(l2Var3, activity2, 0);
                                        oVar4.i0(objM5);
                                    }
                                    kg.c cVar3 = (kg.c) objM5;
                                    oVar4.s(false);
                                    oVar4.W(-1746271574);
                                    zI4 = oVar4.i(activity2) | oVar4.i(l2Var3) | oVar4.g(aVar);
                                    objM6 = oVar4.M();
                                    if (zI4 || objM6 == o0Var5) {
                                        objM6 = new af.r0(11, activity2, aVar, l2Var3);
                                        oVar4.i0(objM6);
                                    }
                                    kg.a aVar4 = (kg.a) objM6;
                                    oVar4.s(false);
                                    oVar4.W(-1633490746);
                                    zI5 = oVar4.i(z1Var3) | oVar4.i(activity2);
                                    objM7 = oVar4.M();
                                    if (zI5 || objM7 == o0Var5) {
                                        objM7 = new d0(z1Var3, activity2, 0);
                                        oVar4.i0(objM7);
                                    }
                                    kg.c cVar4 = (kg.c) objM7;
                                    oVar4.s(false);
                                    oVar4.W(5004770);
                                    zI6 = oVar4.i(z1Var3);
                                    objM8 = oVar4.M();
                                    if (zI6 || objM8 == o0Var5) {
                                        objM8 = new e0(z1Var3, 0);
                                        oVar4.i0(objM8);
                                    }
                                    kg.a aVar5 = (kg.a) objM8;
                                    oVar4.s(false);
                                    long jLongValue3 = ((Number) h2Var2.getValue()).longValue();
                                    long jLongValue4 = ((Number) h2Var3.getValue()).longValue();
                                    long j10 = l2Var3.f22559b.f34327i;
                                    if (z32 || z33) {
                                        z34 = false;
                                    } else {
                                        z34 = true;
                                    }
                                    o3 o3Var2 = (o3) t0Var2.getValue();
                                    boolean zBooleanValue4 = ((Boolean) t0Var3.getValue()).booleanValue();
                                    oVar4.W(-1746271574);
                                    zI7 = oVar4.i(l2Var3) | oVar4.i(activity2) | oVar4.i(context2);
                                    objM9 = oVar4.M();
                                    if (zI7 || objM9 == o0Var5) {
                                        objM9 = new p(l2Var3, activity2, context2, 0);
                                        oVar4.i0(objM9);
                                    }
                                    oVar4.s(false);
                                    boolean z41 = z31;
                                    h0.b(q1Var2, z35, z41, zBooleanValue3, cVar3, aVar4, cVar4, aVar5, jLongValue3, jLongValue4, j10, z34, z39, o3Var2, zBooleanValue4, (kg.a) objM9, oVar4, 0);
                                }
                                return vf.r.f34459a;
                            }
                        }), oVar, ((i22 >> 12) & 14) | 24576 | i19 | (i22 & 896));
                        str5 = str7;
                        num5 = num6;
                        z26 = z22;
                        z27 = z30;
                    }
                    objM2 = new g0(z23, l2Var, null, r11);
                    oVar2.i0(objM2);
                    oVar2.s(r11);
                    l0.p.h(boolValueOf, (kg.e) objM2, oVar2);
                    l0.o0 o0Var5 = o0Var3;
                    l lVarB2 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE, q1Var.b(), z2);
                    arrayListA0 = wf.m.A0(lVarB2.f21017b, lVarB2.f21016a);
                    if (arrayListA0.isEmpty()) {
                        size = arrayListA0.size();
                        i20 = 0;
                        while (true) {
                            if (i20 < size) {
                                z24 = false;
                                break;
                            }
                            obj = arrayListA0.get(i20);
                            i20++;
                            if (q1Var.f21090c.containsKey((String) obj)) {
                                z24 = true;
                                break;
                            }
                        }
                    } else {
                        z24 = false;
                        break;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z24);
                    oVar2.W(-1633490746);
                    zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                    objM3 = oVar2.M();
                    if (zH2) {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.p.h(boolValueOf3, (kg.e) objM3, oVar2);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        z25 = false;
                        oVar2.W(354304388);
                    } else {
                        z25 = false;
                        oVar2.W(354304388);
                    }
                    oVar2.s(z25);
                    final boolean z210 = z16;
                    final l2 l2Var3 = l2Var;
                    final boolean z31 = z12;
                    int i23 = i18;
                    final Integer num7 = num4;
                    String str8 = str4;
                    d(str8, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            boolean z32;
                            boolean z33;
                            boolean z34;
                            boolean zI3;
                            Object objM5;
                            boolean zI4;
                            Object objM6;
                            boolean zI5;
                            Object objM7;
                            boolean zI6;
                            Object objM8;
                            boolean z35;
                            boolean zI7;
                            Object objM9;
                            Object objI;
                            boolean z36 = z2;
                            Integer num8 = num7;
                            q1 q1Var2 = q1Var;
                            boolean z37 = z210;
                            l2 l2Var4 = l2Var3;
                            Activity activity2 = activity;
                            kg.a aVar = onDismiss;
                            z1 z1Var3 = z1Var2;
                            boolean z38 = z22;
                            boolean z39 = z31;
                            boolean z310 = zE;
                            Context context2 = context;
                            h2 h2Var = t0VarY4;
                            h2 h2Var2 = t0VarX;
                            h2 h2Var3 = t0VarX2;
                            l0.t0 t0Var2 = t0VarY3;
                            l0.t0 t0Var3 = t0Var;
                            x.t PurchaseOptionsShell = (x.t) obj2;
                            l0.o oVar4 = (l0.o) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            l0.o0 o0Var6 = l0.k.f26310a;
                            kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                            if ((iIntValue & 17) == 16 && oVar4.E()) {
                                oVar4.Q();
                            } else {
                                if (!z36 || num8 == null) {
                                    z32 = z37;
                                    z33 = z38;
                                    z34 = z39;
                                    oVar4.W(1146539960);
                                    oVar4.s(false);
                                } else {
                                    oVar4.W(-2041233905);
                                    int iIntValue2 = num8.intValue();
                                    Object[] objArr = {num8};
                                    try {
                                        Context context3 = qf.c.f30553c;
                                        kotlin.jvm.internal.m.c(context3);
                                        z32 = z37;
                                        try {
                                            Resources resources = context3.getResources();
                                            z33 = z38;
                                            z34 = z39;
                                            try {
                                                objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z33 = z38;
                                            z34 = z39;
                                            objI = n5.i(th);
                                            if (vf.i.b(objI) != null) {
                                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 1);
                                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
                                            }
                                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                                            oVar4.s(false);
                                            boolean zBooleanValue3 = ((Boolean) h2Var.getValue()).booleanValue();
                                            oVar4.W(-1633490746);
                                            zI3 = oVar4.i(l2Var4) | oVar4.i(activity2);
                                            objM5 = oVar4.M();
                                            if (zI3) {
                                                objM5 = new c0(l2Var4, activity2, 0);
                                                oVar4.i0(objM5);
                                            } else {
                                                objM5 = new c0(l2Var4, activity2, 0);
                                                oVar4.i0(objM5);
                                            }
                                            kg.c cVar3 = (kg.c) objM5;
                                            oVar4.s(false);
                                            oVar4.W(-1746271574);
                                            zI4 = oVar4.i(activity2) | oVar4.i(l2Var4) | oVar4.g(aVar);
                                            objM6 = oVar4.M();
                                            if (zI4) {
                                                objM6 = new af.r0(11, activity2, aVar, l2Var4);
                                                oVar4.i0(objM6);
                                            } else {
                                                objM6 = new af.r0(11, activity2, aVar, l2Var4);
                                                oVar4.i0(objM6);
                                            }
                                            kg.a aVar4 = (kg.a) objM6;
                                            oVar4.s(false);
                                            oVar4.W(-1633490746);
                                            zI5 = oVar4.i(z1Var3) | oVar4.i(activity2);
                                            objM7 = oVar4.M();
                                            if (zI5) {
                                                objM7 = new d0(z1Var3, activity2, 0);
                                                oVar4.i0(objM7);
                                            } else {
                                                objM7 = new d0(z1Var3, activity2, 0);
                                                oVar4.i0(objM7);
                                            }
                                            kg.c cVar4 = (kg.c) objM7;
                                            oVar4.s(false);
                                            oVar4.W(5004770);
                                            zI6 = oVar4.i(z1Var3);
                                            objM8 = oVar4.M();
                                            if (zI6) {
                                                objM8 = new e0(z1Var3, 0);
                                                oVar4.i0(objM8);
                                            } else {
                                                objM8 = new e0(z1Var3, 0);
                                                oVar4.i0(objM8);
                                            }
                                            kg.a aVar5 = (kg.a) objM8;
                                            oVar4.s(false);
                                            long jLongValue3 = ((Number) h2Var2.getValue()).longValue();
                                            long jLongValue4 = ((Number) h2Var3.getValue()).longValue();
                                            long j10 = l2Var4.f22559b.f34327i;
                                            if (z33) {
                                                z35 = false;
                                            } else {
                                                z35 = false;
                                            }
                                            o3 o3Var2 = (o3) t0Var2.getValue();
                                            boolean zBooleanValue4 = ((Boolean) t0Var3.getValue()).booleanValue();
                                            oVar4.W(-1746271574);
                                            zI7 = oVar4.i(l2Var4) | oVar4.i(activity2) | oVar4.i(context2);
                                            objM9 = oVar4.M();
                                            if (zI7) {
                                                objM9 = new p(l2Var4, activity2, context2, 0);
                                                oVar4.i0(objM9);
                                            } else {
                                                objM9 = new p(l2Var4, activity2, context2, 0);
                                                oVar4.i0(objM9);
                                            }
                                            oVar4.s(false);
                                            boolean z41 = z32;
                                            h0.b(q1Var2, z36, z41, zBooleanValue3, cVar3, aVar4, cVar4, aVar5, jLongValue3, jLongValue4, j10, z35, z310, o3Var2, zBooleanValue4, (kg.a) objM9, oVar4, 0);
                                            return vf.r.f34459a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z32 = z37;
                                    }
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf3 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24017l, oVar4, 384, 0, 65530);
                                    oVar4.s(false);
                                }
                                boolean zBooleanValue5 = ((Boolean) h2Var.getValue()).booleanValue();
                                oVar4.W(-1633490746);
                                zI3 = oVar4.i(l2Var4) | oVar4.i(activity2);
                                objM5 = oVar4.M();
                                if (zI3 || objM5 == o0Var6) {
                                    objM5 = new c0(l2Var4, activity2, 0);
                                    oVar4.i0(objM5);
                                }
                                kg.c cVar5 = (kg.c) objM5;
                                oVar4.s(false);
                                oVar4.W(-1746271574);
                                zI4 = oVar4.i(activity2) | oVar4.i(l2Var4) | oVar4.g(aVar);
                                objM6 = oVar4.M();
                                if (zI4 || objM6 == o0Var6) {
                                    objM6 = new af.r0(11, activity2, aVar, l2Var4);
                                    oVar4.i0(objM6);
                                }
                                kg.a aVar6 = (kg.a) objM6;
                                oVar4.s(false);
                                oVar4.W(-1633490746);
                                zI5 = oVar4.i(z1Var3) | oVar4.i(activity2);
                                objM7 = oVar4.M();
                                if (zI5 || objM7 == o0Var6) {
                                    objM7 = new d0(z1Var3, activity2, 0);
                                    oVar4.i0(objM7);
                                }
                                kg.c cVar6 = (kg.c) objM7;
                                oVar4.s(false);
                                oVar4.W(5004770);
                                zI6 = oVar4.i(z1Var3);
                                objM8 = oVar4.M();
                                if (zI6 || objM8 == o0Var6) {
                                    objM8 = new e0(z1Var3, 0);
                                    oVar4.i0(objM8);
                                }
                                kg.a aVar7 = (kg.a) objM8;
                                oVar4.s(false);
                                long jLongValue5 = ((Number) h2Var2.getValue()).longValue();
                                long jLongValue6 = ((Number) h2Var3.getValue()).longValue();
                                long j11 = l2Var4.f22559b.f34327i;
                                if (z33 || z34) {
                                    z35 = false;
                                } else {
                                    z35 = true;
                                }
                                o3 o3Var3 = (o3) t0Var2.getValue();
                                boolean zBooleanValue6 = ((Boolean) t0Var3.getValue()).booleanValue();
                                oVar4.W(-1746271574);
                                zI7 = oVar4.i(l2Var4) | oVar4.i(activity2) | oVar4.i(context2);
                                objM9 = oVar4.M();
                                if (zI7 || objM9 == o0Var6) {
                                    objM9 = new p(l2Var4, activity2, context2, 0);
                                    oVar4.i0(objM9);
                                }
                                oVar4.s(false);
                                boolean z42 = z32;
                                h0.b(q1Var2, z36, z42, zBooleanValue5, cVar5, aVar6, cVar6, aVar7, jLongValue5, jLongValue6, j11, z35, z310, o3Var3, zBooleanValue6, (kg.a) objM9, oVar4, 0);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, ((i23 >> 12) & 14) | 24576 | i19 | (i23 & 896));
                    str5 = str8;
                    num5 = num7;
                    z26 = z22;
                    z27 = z31;
                } else {
                    oVar.Q();
                    z1Var2 = z1Var;
                    num5 = num2;
                    z26 = z11;
                    str5 = str2;
                    z27 = z12;
                }
                i1VarW = oVar.w();
                if (i1VarW != null) {
                    i1VarW.f26296d = new kg.e() { // from class: ef.w
                        @Override // kg.e
                        public final Object invoke(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            h0.c(server, z2, onDismiss, num5, str5, z26, z27, z1Var2, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                            return vf.r.f34459a;
                        }
                    };
                }
            }
            i11 |= 24576;
            str2 = str;
            i14 = i10 & 32;
            if (i14 != 0) {
                i11 |= 196608;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i4 & 196608) == 0) {
                    if (oVar.h(z11)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i11 |= i15;
                }
            }
            i16 = i10 & 64;
            if (i16 != 0) {
                i11 |= 1572864;
                z12 = z10;
            } else {
                z12 = z10;
                if ((i4 & 1572864) == 0) {
                    if (oVar.h(z12)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i11 |= i17;
                }
            }
            if ((i4 & 12582912) == 0) {
                i11 |= 4194304;
            }
            if ((i11 & 4793491) == 4793490) {
                oVar.S();
                if ((i4 & 1) != 0) {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH2 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA2 = a5.A(z1.class, h1VarA, null, c1VarH2, defaultViewModelCreationExtras, oVar);
                    l0.o oVar4 = oVar;
                    oVar4.s(false);
                    oVar4.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA2;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar4;
                } else {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH3 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA3 = a5.A(z1.class, h1VarA, null, c1VarH3, defaultViewModelCreationExtras, oVar);
                    l0.o oVar5 = oVar;
                    oVar5.s(false);
                    oVar5.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA3;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar5;
                }
                oVar2.t();
                t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
                if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                    q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
                } else {
                    q1VarA = (q1) t0VarY.getValue();
                }
                q1Var = q1VarA;
                t0VarY2 = l0.p.y(server.f22569e0, oVar2);
                if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final l0.t0 t0VarY5 = l0.p.y(server.S0, oVar2);
                Set set3 = k.f21006a;
                final boolean zE2 = k.e((o3) t0VarY5.getValue());
                final l0.t0 t0VarY6 = l0.p.y(server.K, oVar2);
                z17 = z15;
                final l0.t0 t0VarX3 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
                final l0.t0 t0VarX4 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
                context = (Context) oVar2.l(t1.n0.f32617b);
                oVar2.W(5004770);
                zG = oVar2.g(context);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                } else {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                }
                final Activity activity2 = (Activity) objM;
                oVar2.s(false);
                oVar2.W(-1224400529);
                boolean zI3 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
                if ((i18 & 458752) == 131072) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zI4 = z18 | zI3 | oVar2.i(server);
                i19 = i18 & 112;
                if (i19 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z211 = zI4 | z19;
                if ((57344 & i18) == 16384) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z211;
                Object objM5 = oVar2.M();
                if (z21) {
                    o0Var2 = o0Var;
                    String str9 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str9, t0VarY2, null);
                    str4 = str9;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                } else {
                    o0Var2 = o0Var;
                    String str10 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str10, t0VarY2, null);
                    str4 = str10;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                }
                oVar2.s(r11);
                l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
                q1Var.getClass();
                Set set4 = k.f21006a;
                if (k.a(q1Var.f21102p)) {
                    z23 = r11;
                } else {
                    z23 = r11;
                }
                Boolean boolValueOf4 = Boolean.valueOf(z23);
                oVar2.W(-1633490746);
                zH = oVar2.h(z23) | oVar2.i(l2Var);
                objM2 = oVar2.M();
                if (zH) {
                    o0Var3 = o0Var2;
                    if (objM2 == o0Var3) {
                    }
                    oVar2.s(r11);
                    l0.p.h(boolValueOf4, (kg.e) objM2, oVar2);
                    l0.o0 o0Var6 = o0Var3;
                    l lVarB3 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE2, q1Var.b(), z2);
                    arrayListA0 = wf.m.A0(lVarB3.f21017b, lVarB3.f21016a);
                    if (arrayListA0.isEmpty()) {
                        size = arrayListA0.size();
                        i20 = 0;
                        while (true) {
                            if (i20 < size) {
                                z24 = false;
                                break;
                            }
                            obj = arrayListA0.get(i20);
                            i20++;
                            if (q1Var.f21090c.containsKey((String) obj)) {
                                z24 = true;
                                break;
                            }
                        }
                    } else {
                        z24 = false;
                        break;
                    }
                    Boolean boolValueOf5 = Boolean.valueOf(z24);
                    oVar2.W(-1633490746);
                    zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                    objM3 = oVar2.M();
                    if (zH2) {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.p.h(boolValueOf5, (kg.e) objM3, oVar2);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        z25 = false;
                        oVar2.W(354304388);
                    } else {
                        z25 = false;
                        oVar2.W(354304388);
                    }
                    oVar2.s(z25);
                    final boolean z212 = z16;
                    final l2 l2Var4 = l2Var;
                    final boolean z32 = z12;
                    int i24 = i18;
                    final Integer num8 = num4;
                    String str11 = str4;
                    d(str11, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            boolean z33;
                            boolean z34;
                            boolean z35;
                            boolean zI5;
                            Object objM6;
                            boolean zI6;
                            Object objM7;
                            boolean zI7;
                            Object objM8;
                            boolean zI8;
                            Object objM9;
                            boolean z36;
                            boolean zI9;
                            Object objM10;
                            Object objI;
                            boolean z37 = z2;
                            Integer num9 = num8;
                            q1 q1Var2 = q1Var;
                            boolean z38 = z212;
                            l2 l2Var5 = l2Var4;
                            Activity activity3 = activity2;
                            kg.a aVar = onDismiss;
                            z1 z1Var3 = z1Var2;
                            boolean z39 = z22;
                            boolean z310 = z32;
                            boolean z311 = zE2;
                            Context context2 = context;
                            h2 h2Var = t0VarY6;
                            h2 h2Var2 = t0VarX3;
                            h2 h2Var3 = t0VarX4;
                            l0.t0 t0Var2 = t0VarY5;
                            l0.t0 t0Var3 = t0Var;
                            x.t PurchaseOptionsShell = (x.t) obj2;
                            l0.o oVar6 = (l0.o) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            l0.o0 o0Var7 = l0.k.f26310a;
                            kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                            if ((iIntValue & 17) == 16 && oVar6.E()) {
                                oVar6.Q();
                            } else {
                                if (!z37 || num9 == null) {
                                    z33 = z38;
                                    z34 = z39;
                                    z35 = z310;
                                    oVar6.W(1146539960);
                                    oVar6.s(false);
                                } else {
                                    oVar6.W(-2041233905);
                                    int iIntValue2 = num9.intValue();
                                    Object[] objArr = {num9};
                                    try {
                                        Context context3 = qf.c.f30553c;
                                        kotlin.jvm.internal.m.c(context3);
                                        z33 = z38;
                                        try {
                                            Resources resources = context3.getResources();
                                            z34 = z39;
                                            z35 = z310;
                                            try {
                                                objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z34 = z39;
                                            z35 = z310;
                                            objI = n5.i(th);
                                            if (vf.i.b(objI) != null) {
                                                Object[] objArrCopyOf3 = Arrays.copyOf(objArr, 1);
                                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf3, objArrCopyOf3.length));
                                            }
                                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                                            oVar6.s(false);
                                            boolean zBooleanValue5 = ((Boolean) h2Var.getValue()).booleanValue();
                                            oVar6.W(-1633490746);
                                            zI5 = oVar6.i(l2Var5) | oVar6.i(activity3);
                                            objM6 = oVar6.M();
                                            if (zI5) {
                                                objM6 = new c0(l2Var5, activity3, 0);
                                                oVar6.i0(objM6);
                                            } else {
                                                objM6 = new c0(l2Var5, activity3, 0);
                                                oVar6.i0(objM6);
                                            }
                                            kg.c cVar5 = (kg.c) objM6;
                                            oVar6.s(false);
                                            oVar6.W(-1746271574);
                                            zI6 = oVar6.i(activity3) | oVar6.i(l2Var5) | oVar6.g(aVar);
                                            objM7 = oVar6.M();
                                            if (zI6) {
                                                objM7 = new af.r0(11, activity3, aVar, l2Var5);
                                                oVar6.i0(objM7);
                                            } else {
                                                objM7 = new af.r0(11, activity3, aVar, l2Var5);
                                                oVar6.i0(objM7);
                                            }
                                            kg.a aVar6 = (kg.a) objM7;
                                            oVar6.s(false);
                                            oVar6.W(-1633490746);
                                            zI7 = oVar6.i(z1Var3) | oVar6.i(activity3);
                                            objM8 = oVar6.M();
                                            if (zI7) {
                                                objM8 = new d0(z1Var3, activity3, 0);
                                                oVar6.i0(objM8);
                                            } else {
                                                objM8 = new d0(z1Var3, activity3, 0);
                                                oVar6.i0(objM8);
                                            }
                                            kg.c cVar6 = (kg.c) objM8;
                                            oVar6.s(false);
                                            oVar6.W(5004770);
                                            zI8 = oVar6.i(z1Var3);
                                            objM9 = oVar6.M();
                                            if (zI8) {
                                                objM9 = new e0(z1Var3, 0);
                                                oVar6.i0(objM9);
                                            } else {
                                                objM9 = new e0(z1Var3, 0);
                                                oVar6.i0(objM9);
                                            }
                                            kg.a aVar7 = (kg.a) objM9;
                                            oVar6.s(false);
                                            long jLongValue5 = ((Number) h2Var2.getValue()).longValue();
                                            long jLongValue6 = ((Number) h2Var3.getValue()).longValue();
                                            long j11 = l2Var5.f22559b.f34327i;
                                            if (z34) {
                                                z36 = false;
                                            } else {
                                                z36 = false;
                                            }
                                            o3 o3Var3 = (o3) t0Var2.getValue();
                                            boolean zBooleanValue6 = ((Boolean) t0Var3.getValue()).booleanValue();
                                            oVar6.W(-1746271574);
                                            zI9 = oVar6.i(l2Var5) | oVar6.i(activity3) | oVar6.i(context2);
                                            objM10 = oVar6.M();
                                            if (zI9) {
                                                objM10 = new p(l2Var5, activity3, context2, 0);
                                                oVar6.i0(objM10);
                                            } else {
                                                objM10 = new p(l2Var5, activity3, context2, 0);
                                                oVar6.i0(objM10);
                                            }
                                            oVar6.s(false);
                                            boolean z42 = z33;
                                            h0.b(q1Var2, z37, z42, zBooleanValue5, cVar5, aVar6, cVar6, aVar7, jLongValue5, jLongValue6, j11, z36, z311, o3Var3, zBooleanValue6, (kg.a) objM10, oVar6, 0);
                                            return vf.r.f34459a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z33 = z38;
                                    }
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf4 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                                    oVar6.s(false);
                                }
                                boolean zBooleanValue7 = ((Boolean) h2Var.getValue()).booleanValue();
                                oVar6.W(-1633490746);
                                zI5 = oVar6.i(l2Var5) | oVar6.i(activity3);
                                objM6 = oVar6.M();
                                if (zI5 || objM6 == o0Var7) {
                                    objM6 = new c0(l2Var5, activity3, 0);
                                    oVar6.i0(objM6);
                                }
                                kg.c cVar7 = (kg.c) objM6;
                                oVar6.s(false);
                                oVar6.W(-1746271574);
                                zI6 = oVar6.i(activity3) | oVar6.i(l2Var5) | oVar6.g(aVar);
                                objM7 = oVar6.M();
                                if (zI6 || objM7 == o0Var7) {
                                    objM7 = new af.r0(11, activity3, aVar, l2Var5);
                                    oVar6.i0(objM7);
                                }
                                kg.a aVar8 = (kg.a) objM7;
                                oVar6.s(false);
                                oVar6.W(-1633490746);
                                zI7 = oVar6.i(z1Var3) | oVar6.i(activity3);
                                objM8 = oVar6.M();
                                if (zI7 || objM8 == o0Var7) {
                                    objM8 = new d0(z1Var3, activity3, 0);
                                    oVar6.i0(objM8);
                                }
                                kg.c cVar8 = (kg.c) objM8;
                                oVar6.s(false);
                                oVar6.W(5004770);
                                zI8 = oVar6.i(z1Var3);
                                objM9 = oVar6.M();
                                if (zI8 || objM9 == o0Var7) {
                                    objM9 = new e0(z1Var3, 0);
                                    oVar6.i0(objM9);
                                }
                                kg.a aVar9 = (kg.a) objM9;
                                oVar6.s(false);
                                long jLongValue7 = ((Number) h2Var2.getValue()).longValue();
                                long jLongValue8 = ((Number) h2Var3.getValue()).longValue();
                                long j12 = l2Var5.f22559b.f34327i;
                                if (z34 || z35) {
                                    z36 = false;
                                } else {
                                    z36 = true;
                                }
                                o3 o3Var4 = (o3) t0Var2.getValue();
                                boolean zBooleanValue8 = ((Boolean) t0Var3.getValue()).booleanValue();
                                oVar6.W(-1746271574);
                                zI9 = oVar6.i(l2Var5) | oVar6.i(activity3) | oVar6.i(context2);
                                objM10 = oVar6.M();
                                if (zI9 || objM10 == o0Var7) {
                                    objM10 = new p(l2Var5, activity3, context2, 0);
                                    oVar6.i0(objM10);
                                }
                                oVar6.s(false);
                                boolean z43 = z33;
                                h0.b(q1Var2, z37, z43, zBooleanValue7, cVar7, aVar8, cVar8, aVar9, jLongValue7, jLongValue8, j12, z36, z311, o3Var4, zBooleanValue8, (kg.a) objM10, oVar6, 0);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, ((i24 >> 12) & 14) | 24576 | i19 | (i24 & 896));
                    str5 = str11;
                    num5 = num8;
                    z26 = z22;
                    z27 = z32;
                } else {
                    o0Var3 = o0Var2;
                }
                objM2 = new g0(z23, l2Var, null, r11);
                oVar2.i0(objM2);
                oVar2.s(r11);
                l0.p.h(boolValueOf4, (kg.e) objM2, oVar2);
                l0.o0 o0Var7 = o0Var3;
                l lVarB4 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE2, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB4.f21017b, lVarB4.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf6 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf6, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z213 = z16;
                final l2 l2Var5 = l2Var;
                final boolean z33 = z12;
                int i25 = i18;
                final Integer num9 = num4;
                String str12 = str4;
                d(str12, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z34;
                        boolean z35;
                        boolean z36;
                        boolean zI5;
                        Object objM6;
                        boolean zI6;
                        Object objM7;
                        boolean zI7;
                        Object objM8;
                        boolean zI8;
                        Object objM9;
                        boolean z37;
                        boolean zI9;
                        Object objM10;
                        Object objI;
                        boolean z38 = z2;
                        Integer num10 = num9;
                        q1 q1Var2 = q1Var;
                        boolean z39 = z213;
                        l2 l2Var6 = l2Var5;
                        Activity activity3 = activity2;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z310 = z22;
                        boolean z311 = z33;
                        boolean z312 = zE2;
                        Context context2 = context;
                        h2 h2Var = t0VarY6;
                        h2 h2Var2 = t0VarX3;
                        h2 h2Var3 = t0VarX4;
                        l0.t0 t0Var2 = t0VarY5;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar6 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var8 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar6.E()) {
                            oVar6.Q();
                        } else {
                            if (!z38 || num10 == null) {
                                z34 = z39;
                                z35 = z310;
                                z36 = z311;
                                oVar6.W(1146539960);
                                oVar6.s(false);
                            } else {
                                oVar6.W(-2041233905);
                                int iIntValue2 = num10.intValue();
                                Object[] objArr = {num10};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z34 = z39;
                                    try {
                                        Resources resources = context3.getResources();
                                        z35 = z310;
                                        z36 = z311;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z35 = z310;
                                        z36 = z311;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf4 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf4, objArrCopyOf4.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                                        oVar6.s(false);
                                        boolean zBooleanValue7 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar6.W(-1633490746);
                                        zI5 = oVar6.i(l2Var6) | oVar6.i(activity3);
                                        objM6 = oVar6.M();
                                        if (zI5) {
                                            objM6 = new c0(l2Var6, activity3, 0);
                                            oVar6.i0(objM6);
                                        } else {
                                            objM6 = new c0(l2Var6, activity3, 0);
                                            oVar6.i0(objM6);
                                        }
                                        kg.c cVar7 = (kg.c) objM6;
                                        oVar6.s(false);
                                        oVar6.W(-1746271574);
                                        zI6 = oVar6.i(activity3) | oVar6.i(l2Var6) | oVar6.g(aVar);
                                        objM7 = oVar6.M();
                                        if (zI6) {
                                            objM7 = new af.r0(11, activity3, aVar, l2Var6);
                                            oVar6.i0(objM7);
                                        } else {
                                            objM7 = new af.r0(11, activity3, aVar, l2Var6);
                                            oVar6.i0(objM7);
                                        }
                                        kg.a aVar8 = (kg.a) objM7;
                                        oVar6.s(false);
                                        oVar6.W(-1633490746);
                                        zI7 = oVar6.i(z1Var3) | oVar6.i(activity3);
                                        objM8 = oVar6.M();
                                        if (zI7) {
                                            objM8 = new d0(z1Var3, activity3, 0);
                                            oVar6.i0(objM8);
                                        } else {
                                            objM8 = new d0(z1Var3, activity3, 0);
                                            oVar6.i0(objM8);
                                        }
                                        kg.c cVar8 = (kg.c) objM8;
                                        oVar6.s(false);
                                        oVar6.W(5004770);
                                        zI8 = oVar6.i(z1Var3);
                                        objM9 = oVar6.M();
                                        if (zI8) {
                                            objM9 = new e0(z1Var3, 0);
                                            oVar6.i0(objM9);
                                        } else {
                                            objM9 = new e0(z1Var3, 0);
                                            oVar6.i0(objM9);
                                        }
                                        kg.a aVar9 = (kg.a) objM9;
                                        oVar6.s(false);
                                        long jLongValue7 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue8 = ((Number) h2Var3.getValue()).longValue();
                                        long j12 = l2Var6.f22559b.f34327i;
                                        if (z35) {
                                            z37 = false;
                                        } else {
                                            z37 = false;
                                        }
                                        o3 o3Var4 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue8 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar6.W(-1746271574);
                                        zI9 = oVar6.i(l2Var6) | oVar6.i(activity3) | oVar6.i(context2);
                                        objM10 = oVar6.M();
                                        if (zI9) {
                                            objM10 = new p(l2Var6, activity3, context2, 0);
                                            oVar6.i0(objM10);
                                        } else {
                                            objM10 = new p(l2Var6, activity3, context2, 0);
                                            oVar6.i0(objM10);
                                        }
                                        oVar6.s(false);
                                        boolean z43 = z34;
                                        h0.b(q1Var2, z38, z43, zBooleanValue7, cVar7, aVar8, cVar8, aVar9, jLongValue7, jLongValue8, j12, z37, z312, o3Var4, zBooleanValue8, (kg.a) objM10, oVar6, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z34 = z39;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf5 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar6.l(d7.f24060a)).f24017l, oVar6, 384, 0, 65530);
                                oVar6.s(false);
                            }
                            boolean zBooleanValue9 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar6.W(-1633490746);
                            zI5 = oVar6.i(l2Var6) | oVar6.i(activity3);
                            objM6 = oVar6.M();
                            if (zI5 || objM6 == o0Var8) {
                                objM6 = new c0(l2Var6, activity3, 0);
                                oVar6.i0(objM6);
                            }
                            kg.c cVar9 = (kg.c) objM6;
                            oVar6.s(false);
                            oVar6.W(-1746271574);
                            zI6 = oVar6.i(activity3) | oVar6.i(l2Var6) | oVar6.g(aVar);
                            objM7 = oVar6.M();
                            if (zI6 || objM7 == o0Var8) {
                                objM7 = new af.r0(11, activity3, aVar, l2Var6);
                                oVar6.i0(objM7);
                            }
                            kg.a aVar10 = (kg.a) objM7;
                            oVar6.s(false);
                            oVar6.W(-1633490746);
                            zI7 = oVar6.i(z1Var3) | oVar6.i(activity3);
                            objM8 = oVar6.M();
                            if (zI7 || objM8 == o0Var8) {
                                objM8 = new d0(z1Var3, activity3, 0);
                                oVar6.i0(objM8);
                            }
                            kg.c cVar10 = (kg.c) objM8;
                            oVar6.s(false);
                            oVar6.W(5004770);
                            zI8 = oVar6.i(z1Var3);
                            objM9 = oVar6.M();
                            if (zI8 || objM9 == o0Var8) {
                                objM9 = new e0(z1Var3, 0);
                                oVar6.i0(objM9);
                            }
                            kg.a aVar11 = (kg.a) objM9;
                            oVar6.s(false);
                            long jLongValue9 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue10 = ((Number) h2Var3.getValue()).longValue();
                            long j13 = l2Var6.f22559b.f34327i;
                            if (z35 || z36) {
                                z37 = false;
                            } else {
                                z37 = true;
                            }
                            o3 o3Var5 = (o3) t0Var2.getValue();
                            boolean zBooleanValue10 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar6.W(-1746271574);
                            zI9 = oVar6.i(l2Var6) | oVar6.i(activity3) | oVar6.i(context2);
                            objM10 = oVar6.M();
                            if (zI9 || objM10 == o0Var8) {
                                objM10 = new p(l2Var6, activity3, context2, 0);
                                oVar6.i0(objM10);
                            }
                            oVar6.s(false);
                            boolean z44 = z34;
                            h0.b(q1Var2, z38, z44, zBooleanValue9, cVar9, aVar10, cVar10, aVar11, jLongValue9, jLongValue10, j13, z37, z312, o3Var5, zBooleanValue10, (kg.a) objM10, oVar6, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i25 >> 12) & 14) | 24576 | i19 | (i25 & 896));
                str5 = str12;
                num5 = num9;
                z26 = z22;
                z27 = z33;
            } else {
                oVar.S();
                if ((i4 & 1) != 0) {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH4 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA4 = a5.A(z1.class, h1VarA, null, c1VarH4, defaultViewModelCreationExtras, oVar);
                    l0.o oVar6 = oVar;
                    oVar6.s(false);
                    oVar6.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA4;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar6;
                } else {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH5 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA5 = a5.A(z1.class, h1VarA, null, c1VarH5, defaultViewModelCreationExtras, oVar);
                    l0.o oVar7 = oVar;
                    oVar7.s(false);
                    oVar7.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA5;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar7;
                }
                oVar2.t();
                t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
                if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                    q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
                } else {
                    q1VarA = (q1) t0VarY.getValue();
                }
                q1Var = q1VarA;
                t0VarY2 = l0.p.y(server.f22569e0, oVar2);
                if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final l0.t0 t0VarY7 = l0.p.y(server.S0, oVar2);
                Set set5 = k.f21006a;
                final boolean zE3 = k.e((o3) t0VarY7.getValue());
                final l0.t0 t0VarY8 = l0.p.y(server.K, oVar2);
                z17 = z15;
                final l0.t0 t0VarX5 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
                final l0.t0 t0VarX6 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
                context = (Context) oVar2.l(t1.n0.f32617b);
                oVar2.W(5004770);
                zG = oVar2.g(context);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                } else {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                }
                final Activity activity3 = (Activity) objM;
                oVar2.s(false);
                oVar2.W(-1224400529);
                boolean zI5 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
                if ((i18 & 458752) == 131072) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zI6 = z18 | zI5 | oVar2.i(server);
                i19 = i18 & 112;
                if (i19 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z214 = zI6 | z19;
                if ((57344 & i18) == 16384) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z214;
                Object objM6 = oVar2.M();
                if (z21) {
                    o0Var2 = o0Var;
                    String str13 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str13, t0VarY2, null);
                    str4 = str13;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                } else {
                    o0Var2 = o0Var;
                    String str14 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str14, t0VarY2, null);
                    str4 = str14;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                }
                oVar2.s(r11);
                l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
                q1Var.getClass();
                Set set6 = k.f21006a;
                if (k.a(q1Var.f21102p)) {
                    z23 = r11;
                } else {
                    z23 = r11;
                }
                Boolean boolValueOf7 = Boolean.valueOf(z23);
                oVar2.W(-1633490746);
                zH = oVar2.h(z23) | oVar2.i(l2Var);
                objM2 = oVar2.M();
                if (zH) {
                    o0Var3 = o0Var2;
                    if (objM2 == o0Var3) {
                    }
                    oVar2.s(r11);
                    l0.p.h(boolValueOf7, (kg.e) objM2, oVar2);
                    l0.o0 o0Var8 = o0Var3;
                    l lVarB5 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE3, q1Var.b(), z2);
                    arrayListA0 = wf.m.A0(lVarB5.f21017b, lVarB5.f21016a);
                    if (arrayListA0.isEmpty()) {
                        size = arrayListA0.size();
                        i20 = 0;
                        while (true) {
                            if (i20 < size) {
                                z24 = false;
                                break;
                            }
                            obj = arrayListA0.get(i20);
                            i20++;
                            if (q1Var.f21090c.containsKey((String) obj)) {
                                z24 = true;
                                break;
                            }
                        }
                    } else {
                        z24 = false;
                        break;
                    }
                    Boolean boolValueOf8 = Boolean.valueOf(z24);
                    oVar2.W(-1633490746);
                    zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                    objM3 = oVar2.M();
                    if (zH2) {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.p.h(boolValueOf8, (kg.e) objM3, oVar2);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        z25 = false;
                        oVar2.W(354304388);
                    } else {
                        z25 = false;
                        oVar2.W(354304388);
                    }
                    oVar2.s(z25);
                    final boolean z215 = z16;
                    final l2 l2Var6 = l2Var;
                    final boolean z34 = z12;
                    int i26 = i18;
                    final Integer num10 = num4;
                    String str15 = str4;
                    d(str15, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            boolean z35;
                            boolean z36;
                            boolean z37;
                            boolean zI7;
                            Object objM7;
                            boolean zI8;
                            Object objM8;
                            boolean zI9;
                            Object objM9;
                            boolean zI10;
                            Object objM10;
                            boolean z38;
                            boolean zI11;
                            Object objM11;
                            Object objI;
                            boolean z39 = z2;
                            Integer num11 = num10;
                            q1 q1Var2 = q1Var;
                            boolean z310 = z215;
                            l2 l2Var7 = l2Var6;
                            Activity activity4 = activity3;
                            kg.a aVar = onDismiss;
                            z1 z1Var3 = z1Var2;
                            boolean z311 = z22;
                            boolean z312 = z34;
                            boolean z313 = zE3;
                            Context context2 = context;
                            h2 h2Var = t0VarY8;
                            h2 h2Var2 = t0VarX5;
                            h2 h2Var3 = t0VarX6;
                            l0.t0 t0Var2 = t0VarY7;
                            l0.t0 t0Var3 = t0Var;
                            x.t PurchaseOptionsShell = (x.t) obj2;
                            l0.o oVar8 = (l0.o) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            l0.o0 o0Var9 = l0.k.f26310a;
                            kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                            if ((iIntValue & 17) == 16 && oVar8.E()) {
                                oVar8.Q();
                            } else {
                                if (!z39 || num11 == null) {
                                    z35 = z310;
                                    z36 = z311;
                                    z37 = z312;
                                    oVar8.W(1146539960);
                                    oVar8.s(false);
                                } else {
                                    oVar8.W(-2041233905);
                                    int iIntValue2 = num11.intValue();
                                    Object[] objArr = {num11};
                                    try {
                                        Context context3 = qf.c.f30553c;
                                        kotlin.jvm.internal.m.c(context3);
                                        z35 = z310;
                                        try {
                                            Resources resources = context3.getResources();
                                            z36 = z311;
                                            z37 = z312;
                                            try {
                                                objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z36 = z311;
                                            z37 = z312;
                                            objI = n5.i(th);
                                            if (vf.i.b(objI) != null) {
                                                Object[] objArrCopyOf5 = Arrays.copyOf(objArr, 1);
                                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf5, objArrCopyOf5.length));
                                            }
                                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24017l, oVar8, 384, 0, 65530);
                                            oVar8.s(false);
                                            boolean zBooleanValue9 = ((Boolean) h2Var.getValue()).booleanValue();
                                            oVar8.W(-1633490746);
                                            zI7 = oVar8.i(l2Var7) | oVar8.i(activity4);
                                            objM7 = oVar8.M();
                                            if (zI7) {
                                                objM7 = new c0(l2Var7, activity4, 0);
                                                oVar8.i0(objM7);
                                            } else {
                                                objM7 = new c0(l2Var7, activity4, 0);
                                                oVar8.i0(objM7);
                                            }
                                            kg.c cVar9 = (kg.c) objM7;
                                            oVar8.s(false);
                                            oVar8.W(-1746271574);
                                            zI8 = oVar8.i(activity4) | oVar8.i(l2Var7) | oVar8.g(aVar);
                                            objM8 = oVar8.M();
                                            if (zI8) {
                                                objM8 = new af.r0(11, activity4, aVar, l2Var7);
                                                oVar8.i0(objM8);
                                            } else {
                                                objM8 = new af.r0(11, activity4, aVar, l2Var7);
                                                oVar8.i0(objM8);
                                            }
                                            kg.a aVar10 = (kg.a) objM8;
                                            oVar8.s(false);
                                            oVar8.W(-1633490746);
                                            zI9 = oVar8.i(z1Var3) | oVar8.i(activity4);
                                            objM9 = oVar8.M();
                                            if (zI9) {
                                                objM9 = new d0(z1Var3, activity4, 0);
                                                oVar8.i0(objM9);
                                            } else {
                                                objM9 = new d0(z1Var3, activity4, 0);
                                                oVar8.i0(objM9);
                                            }
                                            kg.c cVar10 = (kg.c) objM9;
                                            oVar8.s(false);
                                            oVar8.W(5004770);
                                            zI10 = oVar8.i(z1Var3);
                                            objM10 = oVar8.M();
                                            if (zI10) {
                                                objM10 = new e0(z1Var3, 0);
                                                oVar8.i0(objM10);
                                            } else {
                                                objM10 = new e0(z1Var3, 0);
                                                oVar8.i0(objM10);
                                            }
                                            kg.a aVar11 = (kg.a) objM10;
                                            oVar8.s(false);
                                            long jLongValue9 = ((Number) h2Var2.getValue()).longValue();
                                            long jLongValue10 = ((Number) h2Var3.getValue()).longValue();
                                            long j13 = l2Var7.f22559b.f34327i;
                                            if (z36) {
                                                z38 = false;
                                            } else {
                                                z38 = false;
                                            }
                                            o3 o3Var5 = (o3) t0Var2.getValue();
                                            boolean zBooleanValue10 = ((Boolean) t0Var3.getValue()).booleanValue();
                                            oVar8.W(-1746271574);
                                            zI11 = oVar8.i(l2Var7) | oVar8.i(activity4) | oVar8.i(context2);
                                            objM11 = oVar8.M();
                                            if (zI11) {
                                                objM11 = new p(l2Var7, activity4, context2, 0);
                                                oVar8.i0(objM11);
                                            } else {
                                                objM11 = new p(l2Var7, activity4, context2, 0);
                                                oVar8.i0(objM11);
                                            }
                                            oVar8.s(false);
                                            boolean z44 = z35;
                                            h0.b(q1Var2, z39, z44, zBooleanValue9, cVar9, aVar10, cVar10, aVar11, jLongValue9, jLongValue10, j13, z38, z313, o3Var5, zBooleanValue10, (kg.a) objM11, oVar8, 0);
                                            return vf.r.f34459a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z35 = z310;
                                    }
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf6 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24017l, oVar8, 384, 0, 65530);
                                    oVar8.s(false);
                                }
                                boolean zBooleanValue11 = ((Boolean) h2Var.getValue()).booleanValue();
                                oVar8.W(-1633490746);
                                zI7 = oVar8.i(l2Var7) | oVar8.i(activity4);
                                objM7 = oVar8.M();
                                if (zI7 || objM7 == o0Var9) {
                                    objM7 = new c0(l2Var7, activity4, 0);
                                    oVar8.i0(objM7);
                                }
                                kg.c cVar11 = (kg.c) objM7;
                                oVar8.s(false);
                                oVar8.W(-1746271574);
                                zI8 = oVar8.i(activity4) | oVar8.i(l2Var7) | oVar8.g(aVar);
                                objM8 = oVar8.M();
                                if (zI8 || objM8 == o0Var9) {
                                    objM8 = new af.r0(11, activity4, aVar, l2Var7);
                                    oVar8.i0(objM8);
                                }
                                kg.a aVar12 = (kg.a) objM8;
                                oVar8.s(false);
                                oVar8.W(-1633490746);
                                zI9 = oVar8.i(z1Var3) | oVar8.i(activity4);
                                objM9 = oVar8.M();
                                if (zI9 || objM9 == o0Var9) {
                                    objM9 = new d0(z1Var3, activity4, 0);
                                    oVar8.i0(objM9);
                                }
                                kg.c cVar12 = (kg.c) objM9;
                                oVar8.s(false);
                                oVar8.W(5004770);
                                zI10 = oVar8.i(z1Var3);
                                objM10 = oVar8.M();
                                if (zI10 || objM10 == o0Var9) {
                                    objM10 = new e0(z1Var3, 0);
                                    oVar8.i0(objM10);
                                }
                                kg.a aVar13 = (kg.a) objM10;
                                oVar8.s(false);
                                long jLongValue11 = ((Number) h2Var2.getValue()).longValue();
                                long jLongValue12 = ((Number) h2Var3.getValue()).longValue();
                                long j14 = l2Var7.f22559b.f34327i;
                                if (z36 || z37) {
                                    z38 = false;
                                } else {
                                    z38 = true;
                                }
                                o3 o3Var6 = (o3) t0Var2.getValue();
                                boolean zBooleanValue12 = ((Boolean) t0Var3.getValue()).booleanValue();
                                oVar8.W(-1746271574);
                                zI11 = oVar8.i(l2Var7) | oVar8.i(activity4) | oVar8.i(context2);
                                objM11 = oVar8.M();
                                if (zI11 || objM11 == o0Var9) {
                                    objM11 = new p(l2Var7, activity4, context2, 0);
                                    oVar8.i0(objM11);
                                }
                                oVar8.s(false);
                                boolean z45 = z35;
                                h0.b(q1Var2, z39, z45, zBooleanValue11, cVar11, aVar12, cVar12, aVar13, jLongValue11, jLongValue12, j14, z38, z313, o3Var6, zBooleanValue12, (kg.a) objM11, oVar8, 0);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, ((i26 >> 12) & 14) | 24576 | i19 | (i26 & 896));
                    str5 = str15;
                    num5 = num10;
                    z26 = z22;
                    z27 = z34;
                } else {
                    o0Var3 = o0Var2;
                }
                objM2 = new g0(z23, l2Var, null, r11);
                oVar2.i0(objM2);
                oVar2.s(r11);
                l0.p.h(boolValueOf7, (kg.e) objM2, oVar2);
                l0.o0 o0Var9 = o0Var3;
                l lVarB6 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE3, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB6.f21017b, lVarB6.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf9 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf9, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z216 = z16;
                final l2 l2Var7 = l2Var;
                final boolean z35 = z12;
                int i27 = i18;
                final Integer num11 = num4;
                String str16 = str4;
                d(str16, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z36;
                        boolean z37;
                        boolean z38;
                        boolean zI7;
                        Object objM7;
                        boolean zI8;
                        Object objM8;
                        boolean zI9;
                        Object objM9;
                        boolean zI10;
                        Object objM10;
                        boolean z39;
                        boolean zI11;
                        Object objM11;
                        Object objI;
                        boolean z310 = z2;
                        Integer num12 = num11;
                        q1 q1Var2 = q1Var;
                        boolean z311 = z216;
                        l2 l2Var8 = l2Var7;
                        Activity activity4 = activity3;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z312 = z22;
                        boolean z313 = z35;
                        boolean z314 = zE3;
                        Context context2 = context;
                        h2 h2Var = t0VarY8;
                        h2 h2Var2 = t0VarX5;
                        h2 h2Var3 = t0VarX6;
                        l0.t0 t0Var2 = t0VarY7;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar8 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var10 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar8.E()) {
                            oVar8.Q();
                        } else {
                            if (!z310 || num12 == null) {
                                z36 = z311;
                                z37 = z312;
                                z38 = z313;
                                oVar8.W(1146539960);
                                oVar8.s(false);
                            } else {
                                oVar8.W(-2041233905);
                                int iIntValue2 = num12.intValue();
                                Object[] objArr = {num12};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z36 = z311;
                                    try {
                                        Resources resources = context3.getResources();
                                        z37 = z312;
                                        z38 = z313;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z37 = z312;
                                        z38 = z313;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf6 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf6, objArrCopyOf6.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24017l, oVar8, 384, 0, 65530);
                                        oVar8.s(false);
                                        boolean zBooleanValue11 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar8.W(-1633490746);
                                        zI7 = oVar8.i(l2Var8) | oVar8.i(activity4);
                                        objM7 = oVar8.M();
                                        if (zI7) {
                                            objM7 = new c0(l2Var8, activity4, 0);
                                            oVar8.i0(objM7);
                                        } else {
                                            objM7 = new c0(l2Var8, activity4, 0);
                                            oVar8.i0(objM7);
                                        }
                                        kg.c cVar11 = (kg.c) objM7;
                                        oVar8.s(false);
                                        oVar8.W(-1746271574);
                                        zI8 = oVar8.i(activity4) | oVar8.i(l2Var8) | oVar8.g(aVar);
                                        objM8 = oVar8.M();
                                        if (zI8) {
                                            objM8 = new af.r0(11, activity4, aVar, l2Var8);
                                            oVar8.i0(objM8);
                                        } else {
                                            objM8 = new af.r0(11, activity4, aVar, l2Var8);
                                            oVar8.i0(objM8);
                                        }
                                        kg.a aVar12 = (kg.a) objM8;
                                        oVar8.s(false);
                                        oVar8.W(-1633490746);
                                        zI9 = oVar8.i(z1Var3) | oVar8.i(activity4);
                                        objM9 = oVar8.M();
                                        if (zI9) {
                                            objM9 = new d0(z1Var3, activity4, 0);
                                            oVar8.i0(objM9);
                                        } else {
                                            objM9 = new d0(z1Var3, activity4, 0);
                                            oVar8.i0(objM9);
                                        }
                                        kg.c cVar12 = (kg.c) objM9;
                                        oVar8.s(false);
                                        oVar8.W(5004770);
                                        zI10 = oVar8.i(z1Var3);
                                        objM10 = oVar8.M();
                                        if (zI10) {
                                            objM10 = new e0(z1Var3, 0);
                                            oVar8.i0(objM10);
                                        } else {
                                            objM10 = new e0(z1Var3, 0);
                                            oVar8.i0(objM10);
                                        }
                                        kg.a aVar13 = (kg.a) objM10;
                                        oVar8.s(false);
                                        long jLongValue11 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue12 = ((Number) h2Var3.getValue()).longValue();
                                        long j14 = l2Var8.f22559b.f34327i;
                                        if (z37) {
                                            z39 = false;
                                        } else {
                                            z39 = false;
                                        }
                                        o3 o3Var6 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue12 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar8.W(-1746271574);
                                        zI11 = oVar8.i(l2Var8) | oVar8.i(activity4) | oVar8.i(context2);
                                        objM11 = oVar8.M();
                                        if (zI11) {
                                            objM11 = new p(l2Var8, activity4, context2, 0);
                                            oVar8.i0(objM11);
                                        } else {
                                            objM11 = new p(l2Var8, activity4, context2, 0);
                                            oVar8.i0(objM11);
                                        }
                                        oVar8.s(false);
                                        boolean z45 = z36;
                                        h0.b(q1Var2, z310, z45, zBooleanValue11, cVar11, aVar12, cVar12, aVar13, jLongValue11, jLongValue12, j14, z39, z314, o3Var6, zBooleanValue12, (kg.a) objM11, oVar8, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z36 = z311;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf7 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf7, objArrCopyOf7.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar8.l(d7.f24060a)).f24017l, oVar8, 384, 0, 65530);
                                oVar8.s(false);
                            }
                            boolean zBooleanValue13 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar8.W(-1633490746);
                            zI7 = oVar8.i(l2Var8) | oVar8.i(activity4);
                            objM7 = oVar8.M();
                            if (zI7 || objM7 == o0Var10) {
                                objM7 = new c0(l2Var8, activity4, 0);
                                oVar8.i0(objM7);
                            }
                            kg.c cVar13 = (kg.c) objM7;
                            oVar8.s(false);
                            oVar8.W(-1746271574);
                            zI8 = oVar8.i(activity4) | oVar8.i(l2Var8) | oVar8.g(aVar);
                            objM8 = oVar8.M();
                            if (zI8 || objM8 == o0Var10) {
                                objM8 = new af.r0(11, activity4, aVar, l2Var8);
                                oVar8.i0(objM8);
                            }
                            kg.a aVar14 = (kg.a) objM8;
                            oVar8.s(false);
                            oVar8.W(-1633490746);
                            zI9 = oVar8.i(z1Var3) | oVar8.i(activity4);
                            objM9 = oVar8.M();
                            if (zI9 || objM9 == o0Var10) {
                                objM9 = new d0(z1Var3, activity4, 0);
                                oVar8.i0(objM9);
                            }
                            kg.c cVar14 = (kg.c) objM9;
                            oVar8.s(false);
                            oVar8.W(5004770);
                            zI10 = oVar8.i(z1Var3);
                            objM10 = oVar8.M();
                            if (zI10 || objM10 == o0Var10) {
                                objM10 = new e0(z1Var3, 0);
                                oVar8.i0(objM10);
                            }
                            kg.a aVar15 = (kg.a) objM10;
                            oVar8.s(false);
                            long jLongValue13 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue14 = ((Number) h2Var3.getValue()).longValue();
                            long j15 = l2Var8.f22559b.f34327i;
                            if (z37 || z38) {
                                z39 = false;
                            } else {
                                z39 = true;
                            }
                            o3 o3Var7 = (o3) t0Var2.getValue();
                            boolean zBooleanValue14 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar8.W(-1746271574);
                            zI11 = oVar8.i(l2Var8) | oVar8.i(activity4) | oVar8.i(context2);
                            objM11 = oVar8.M();
                            if (zI11 || objM11 == o0Var10) {
                                objM11 = new p(l2Var8, activity4, context2, 0);
                                oVar8.i0(objM11);
                            }
                            oVar8.s(false);
                            boolean z46 = z36;
                            h0.b(q1Var2, z310, z46, zBooleanValue13, cVar13, aVar14, cVar14, aVar15, jLongValue13, jLongValue14, j15, z39, z314, o3Var7, zBooleanValue14, (kg.a) objM11, oVar8, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i27 >> 12) & 14) | 24576 | i19 | (i27 & 896));
                str5 = str16;
                num5 = num11;
                z26 = z22;
                z27 = z35;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: ef.w
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        h0.c(server, z2, onDismiss, num5, str5, z26, z27, z1Var2, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 3072;
        num2 = num;
        i12 = i10 & 16;
        if (i12 != 0) {
            if ((i4 & 24576) == 0) {
                str2 = str;
                if (oVar.g(str2)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i11 |= i13;
            }
            i14 = i10 & 32;
            if (i14 != 0) {
                i11 |= 196608;
                z11 = z8;
            } else {
                z11 = z8;
                if ((i4 & 196608) == 0) {
                    if (oVar.h(z11)) {
                        i15 = 131072;
                    } else {
                        i15 = 65536;
                    }
                    i11 |= i15;
                }
            }
            i16 = i10 & 64;
            if (i16 != 0) {
                i11 |= 1572864;
                z12 = z10;
            } else {
                z12 = z10;
                if ((i4 & 1572864) == 0) {
                    if (oVar.h(z12)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i11 |= i17;
                }
            }
            if ((i4 & 12582912) == 0) {
                i11 |= 4194304;
            }
            if ((i11 & 4793491) == 4793490) {
                oVar.S();
                if ((i4 & 1) != 0) {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH6 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA6 = a5.A(z1.class, h1VarA, null, c1VarH6, defaultViewModelCreationExtras, oVar);
                    l0.o oVar8 = oVar;
                    oVar8.s(false);
                    oVar8.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA6;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar8;
                } else {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH7 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA7 = a5.A(z1.class, h1VarA, null, c1VarH7, defaultViewModelCreationExtras, oVar);
                    l0.o oVar9 = oVar;
                    oVar9.s(false);
                    oVar9.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA7;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar9;
                }
                oVar2.t();
                t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
                if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                    q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
                } else {
                    q1VarA = (q1) t0VarY.getValue();
                }
                q1Var = q1VarA;
                t0VarY2 = l0.p.y(server.f22569e0, oVar2);
                if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final l0.t0 t0VarY9 = l0.p.y(server.S0, oVar2);
                Set set7 = k.f21006a;
                final boolean zE4 = k.e((o3) t0VarY9.getValue());
                final l0.t0 t0VarY10 = l0.p.y(server.K, oVar2);
                z17 = z15;
                final l0.t0 t0VarX7 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
                final l0.t0 t0VarX8 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
                context = (Context) oVar2.l(t1.n0.f32617b);
                oVar2.W(5004770);
                zG = oVar2.g(context);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                } else {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                }
                final Activity activity4 = (Activity) objM;
                oVar2.s(false);
                oVar2.W(-1224400529);
                boolean zI7 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
                if ((i18 & 458752) == 131072) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zI8 = z18 | zI7 | oVar2.i(server);
                i19 = i18 & 112;
                if (i19 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z217 = zI8 | z19;
                if ((57344 & i18) == 16384) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z217;
                Object objM7 = oVar2.M();
                if (z21) {
                    o0Var2 = o0Var;
                    String str17 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str17, t0VarY2, null);
                    str4 = str17;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                } else {
                    o0Var2 = o0Var;
                    String str18 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str18, t0VarY2, null);
                    str4 = str18;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                }
                oVar2.s(r11);
                l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
                q1Var.getClass();
                Set set8 = k.f21006a;
                if (k.a(q1Var.f21102p)) {
                    z23 = r11;
                } else {
                    z23 = r11;
                }
                Boolean boolValueOf10 = Boolean.valueOf(z23);
                oVar2.W(-1633490746);
                zH = oVar2.h(z23) | oVar2.i(l2Var);
                objM2 = oVar2.M();
                if (zH) {
                    o0Var3 = o0Var2;
                    if (objM2 == o0Var3) {
                    }
                    oVar2.s(r11);
                    l0.p.h(boolValueOf10, (kg.e) objM2, oVar2);
                    l0.o0 o0Var10 = o0Var3;
                    l lVarB7 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE4, q1Var.b(), z2);
                    arrayListA0 = wf.m.A0(lVarB7.f21017b, lVarB7.f21016a);
                    if (arrayListA0.isEmpty()) {
                        size = arrayListA0.size();
                        i20 = 0;
                        while (true) {
                            if (i20 < size) {
                                z24 = false;
                                break;
                            }
                            obj = arrayListA0.get(i20);
                            i20++;
                            if (q1Var.f21090c.containsKey((String) obj)) {
                                z24 = true;
                                break;
                            }
                        }
                    } else {
                        z24 = false;
                        break;
                    }
                    Boolean boolValueOf11 = Boolean.valueOf(z24);
                    oVar2.W(-1633490746);
                    zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                    objM3 = oVar2.M();
                    if (zH2) {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.p.h(boolValueOf11, (kg.e) objM3, oVar2);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        z25 = false;
                        oVar2.W(354304388);
                    } else {
                        z25 = false;
                        oVar2.W(354304388);
                    }
                    oVar2.s(z25);
                    final boolean z218 = z16;
                    final l2 l2Var8 = l2Var;
                    final boolean z36 = z12;
                    int i28 = i18;
                    final Integer num12 = num4;
                    String str19 = str4;
                    d(str19, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            boolean z37;
                            boolean z38;
                            boolean z39;
                            boolean zI9;
                            Object objM8;
                            boolean zI10;
                            Object objM9;
                            boolean zI11;
                            Object objM10;
                            boolean zI12;
                            Object objM11;
                            boolean z310;
                            boolean zI13;
                            Object objM12;
                            Object objI;
                            boolean z311 = z2;
                            Integer num13 = num12;
                            q1 q1Var2 = q1Var;
                            boolean z312 = z218;
                            l2 l2Var9 = l2Var8;
                            Activity activity5 = activity4;
                            kg.a aVar = onDismiss;
                            z1 z1Var3 = z1Var2;
                            boolean z313 = z22;
                            boolean z314 = z36;
                            boolean z315 = zE4;
                            Context context2 = context;
                            h2 h2Var = t0VarY10;
                            h2 h2Var2 = t0VarX7;
                            h2 h2Var3 = t0VarX8;
                            l0.t0 t0Var2 = t0VarY9;
                            l0.t0 t0Var3 = t0Var;
                            x.t PurchaseOptionsShell = (x.t) obj2;
                            l0.o oVar10 = (l0.o) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            l0.o0 o0Var11 = l0.k.f26310a;
                            kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                            if ((iIntValue & 17) == 16 && oVar10.E()) {
                                oVar10.Q();
                            } else {
                                if (!z311 || num13 == null) {
                                    z37 = z312;
                                    z38 = z313;
                                    z39 = z314;
                                    oVar10.W(1146539960);
                                    oVar10.s(false);
                                } else {
                                    oVar10.W(-2041233905);
                                    int iIntValue2 = num13.intValue();
                                    Object[] objArr = {num13};
                                    try {
                                        Context context3 = qf.c.f30553c;
                                        kotlin.jvm.internal.m.c(context3);
                                        z37 = z312;
                                        try {
                                            Resources resources = context3.getResources();
                                            z38 = z313;
                                            z39 = z314;
                                            try {
                                                objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z38 = z313;
                                            z39 = z314;
                                            objI = n5.i(th);
                                            if (vf.i.b(objI) != null) {
                                                Object[] objArrCopyOf7 = Arrays.copyOf(objArr, 1);
                                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf7, objArrCopyOf7.length));
                                            }
                                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(d7.f24060a)).f24017l, oVar10, 384, 0, 65530);
                                            oVar10.s(false);
                                            boolean zBooleanValue13 = ((Boolean) h2Var.getValue()).booleanValue();
                                            oVar10.W(-1633490746);
                                            zI9 = oVar10.i(l2Var9) | oVar10.i(activity5);
                                            objM8 = oVar10.M();
                                            if (zI9) {
                                                objM8 = new c0(l2Var9, activity5, 0);
                                                oVar10.i0(objM8);
                                            } else {
                                                objM8 = new c0(l2Var9, activity5, 0);
                                                oVar10.i0(objM8);
                                            }
                                            kg.c cVar13 = (kg.c) objM8;
                                            oVar10.s(false);
                                            oVar10.W(-1746271574);
                                            zI10 = oVar10.i(activity5) | oVar10.i(l2Var9) | oVar10.g(aVar);
                                            objM9 = oVar10.M();
                                            if (zI10) {
                                                objM9 = new af.r0(11, activity5, aVar, l2Var9);
                                                oVar10.i0(objM9);
                                            } else {
                                                objM9 = new af.r0(11, activity5, aVar, l2Var9);
                                                oVar10.i0(objM9);
                                            }
                                            kg.a aVar14 = (kg.a) objM9;
                                            oVar10.s(false);
                                            oVar10.W(-1633490746);
                                            zI11 = oVar10.i(z1Var3) | oVar10.i(activity5);
                                            objM10 = oVar10.M();
                                            if (zI11) {
                                                objM10 = new d0(z1Var3, activity5, 0);
                                                oVar10.i0(objM10);
                                            } else {
                                                objM10 = new d0(z1Var3, activity5, 0);
                                                oVar10.i0(objM10);
                                            }
                                            kg.c cVar14 = (kg.c) objM10;
                                            oVar10.s(false);
                                            oVar10.W(5004770);
                                            zI12 = oVar10.i(z1Var3);
                                            objM11 = oVar10.M();
                                            if (zI12) {
                                                objM11 = new e0(z1Var3, 0);
                                                oVar10.i0(objM11);
                                            } else {
                                                objM11 = new e0(z1Var3, 0);
                                                oVar10.i0(objM11);
                                            }
                                            kg.a aVar15 = (kg.a) objM11;
                                            oVar10.s(false);
                                            long jLongValue13 = ((Number) h2Var2.getValue()).longValue();
                                            long jLongValue14 = ((Number) h2Var3.getValue()).longValue();
                                            long j15 = l2Var9.f22559b.f34327i;
                                            if (z38) {
                                                z310 = false;
                                            } else {
                                                z310 = false;
                                            }
                                            o3 o3Var7 = (o3) t0Var2.getValue();
                                            boolean zBooleanValue14 = ((Boolean) t0Var3.getValue()).booleanValue();
                                            oVar10.W(-1746271574);
                                            zI13 = oVar10.i(l2Var9) | oVar10.i(activity5) | oVar10.i(context2);
                                            objM12 = oVar10.M();
                                            if (zI13) {
                                                objM12 = new p(l2Var9, activity5, context2, 0);
                                                oVar10.i0(objM12);
                                            } else {
                                                objM12 = new p(l2Var9, activity5, context2, 0);
                                                oVar10.i0(objM12);
                                            }
                                            oVar10.s(false);
                                            boolean z46 = z37;
                                            h0.b(q1Var2, z311, z46, zBooleanValue13, cVar13, aVar14, cVar14, aVar15, jLongValue13, jLongValue14, j15, z310, z315, o3Var7, zBooleanValue14, (kg.a) objM12, oVar10, 0);
                                            return vf.r.f34459a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z37 = z312;
                                    }
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf8 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf8, objArrCopyOf8.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(d7.f24060a)).f24017l, oVar10, 384, 0, 65530);
                                    oVar10.s(false);
                                }
                                boolean zBooleanValue15 = ((Boolean) h2Var.getValue()).booleanValue();
                                oVar10.W(-1633490746);
                                zI9 = oVar10.i(l2Var9) | oVar10.i(activity5);
                                objM8 = oVar10.M();
                                if (zI9 || objM8 == o0Var11) {
                                    objM8 = new c0(l2Var9, activity5, 0);
                                    oVar10.i0(objM8);
                                }
                                kg.c cVar15 = (kg.c) objM8;
                                oVar10.s(false);
                                oVar10.W(-1746271574);
                                zI10 = oVar10.i(activity5) | oVar10.i(l2Var9) | oVar10.g(aVar);
                                objM9 = oVar10.M();
                                if (zI10 || objM9 == o0Var11) {
                                    objM9 = new af.r0(11, activity5, aVar, l2Var9);
                                    oVar10.i0(objM9);
                                }
                                kg.a aVar16 = (kg.a) objM9;
                                oVar10.s(false);
                                oVar10.W(-1633490746);
                                zI11 = oVar10.i(z1Var3) | oVar10.i(activity5);
                                objM10 = oVar10.M();
                                if (zI11 || objM10 == o0Var11) {
                                    objM10 = new d0(z1Var3, activity5, 0);
                                    oVar10.i0(objM10);
                                }
                                kg.c cVar16 = (kg.c) objM10;
                                oVar10.s(false);
                                oVar10.W(5004770);
                                zI12 = oVar10.i(z1Var3);
                                objM11 = oVar10.M();
                                if (zI12 || objM11 == o0Var11) {
                                    objM11 = new e0(z1Var3, 0);
                                    oVar10.i0(objM11);
                                }
                                kg.a aVar17 = (kg.a) objM11;
                                oVar10.s(false);
                                long jLongValue15 = ((Number) h2Var2.getValue()).longValue();
                                long jLongValue16 = ((Number) h2Var3.getValue()).longValue();
                                long j16 = l2Var9.f22559b.f34327i;
                                if (z38 || z39) {
                                    z310 = false;
                                } else {
                                    z310 = true;
                                }
                                o3 o3Var8 = (o3) t0Var2.getValue();
                                boolean zBooleanValue16 = ((Boolean) t0Var3.getValue()).booleanValue();
                                oVar10.W(-1746271574);
                                zI13 = oVar10.i(l2Var9) | oVar10.i(activity5) | oVar10.i(context2);
                                objM12 = oVar10.M();
                                if (zI13 || objM12 == o0Var11) {
                                    objM12 = new p(l2Var9, activity5, context2, 0);
                                    oVar10.i0(objM12);
                                }
                                oVar10.s(false);
                                boolean z47 = z37;
                                h0.b(q1Var2, z311, z47, zBooleanValue15, cVar15, aVar16, cVar16, aVar17, jLongValue15, jLongValue16, j16, z310, z315, o3Var8, zBooleanValue16, (kg.a) objM12, oVar10, 0);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, ((i28 >> 12) & 14) | 24576 | i19 | (i28 & 896));
                    str5 = str19;
                    num5 = num12;
                    z26 = z22;
                    z27 = z36;
                } else {
                    o0Var3 = o0Var2;
                }
                objM2 = new g0(z23, l2Var, null, r11);
                oVar2.i0(objM2);
                oVar2.s(r11);
                l0.p.h(boolValueOf10, (kg.e) objM2, oVar2);
                l0.o0 o0Var11 = o0Var3;
                l lVarB8 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE4, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB8.f21017b, lVarB8.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf12 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf12, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z219 = z16;
                final l2 l2Var9 = l2Var;
                final boolean z37 = z12;
                int i29 = i18;
                final Integer num13 = num4;
                String str110 = str4;
                d(str110, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z38;
                        boolean z39;
                        boolean z310;
                        boolean zI9;
                        Object objM8;
                        boolean zI10;
                        Object objM9;
                        boolean zI11;
                        Object objM10;
                        boolean zI12;
                        Object objM11;
                        boolean z311;
                        boolean zI13;
                        Object objM12;
                        Object objI;
                        boolean z312 = z2;
                        Integer num14 = num13;
                        q1 q1Var2 = q1Var;
                        boolean z313 = z219;
                        l2 l2Var10 = l2Var9;
                        Activity activity5 = activity4;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z314 = z22;
                        boolean z315 = z37;
                        boolean z316 = zE4;
                        Context context2 = context;
                        h2 h2Var = t0VarY10;
                        h2 h2Var2 = t0VarX7;
                        h2 h2Var3 = t0VarX8;
                        l0.t0 t0Var2 = t0VarY9;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar10 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var12 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar10.E()) {
                            oVar10.Q();
                        } else {
                            if (!z312 || num14 == null) {
                                z38 = z313;
                                z39 = z314;
                                z310 = z315;
                                oVar10.W(1146539960);
                                oVar10.s(false);
                            } else {
                                oVar10.W(-2041233905);
                                int iIntValue2 = num14.intValue();
                                Object[] objArr = {num14};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z38 = z313;
                                    try {
                                        Resources resources = context3.getResources();
                                        z39 = z314;
                                        z310 = z315;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z39 = z314;
                                        z310 = z315;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf8 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf8, objArrCopyOf8.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(d7.f24060a)).f24017l, oVar10, 384, 0, 65530);
                                        oVar10.s(false);
                                        boolean zBooleanValue15 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar10.W(-1633490746);
                                        zI9 = oVar10.i(l2Var10) | oVar10.i(activity5);
                                        objM8 = oVar10.M();
                                        if (zI9) {
                                            objM8 = new c0(l2Var10, activity5, 0);
                                            oVar10.i0(objM8);
                                        } else {
                                            objM8 = new c0(l2Var10, activity5, 0);
                                            oVar10.i0(objM8);
                                        }
                                        kg.c cVar15 = (kg.c) objM8;
                                        oVar10.s(false);
                                        oVar10.W(-1746271574);
                                        zI10 = oVar10.i(activity5) | oVar10.i(l2Var10) | oVar10.g(aVar);
                                        objM9 = oVar10.M();
                                        if (zI10) {
                                            objM9 = new af.r0(11, activity5, aVar, l2Var10);
                                            oVar10.i0(objM9);
                                        } else {
                                            objM9 = new af.r0(11, activity5, aVar, l2Var10);
                                            oVar10.i0(objM9);
                                        }
                                        kg.a aVar16 = (kg.a) objM9;
                                        oVar10.s(false);
                                        oVar10.W(-1633490746);
                                        zI11 = oVar10.i(z1Var3) | oVar10.i(activity5);
                                        objM10 = oVar10.M();
                                        if (zI11) {
                                            objM10 = new d0(z1Var3, activity5, 0);
                                            oVar10.i0(objM10);
                                        } else {
                                            objM10 = new d0(z1Var3, activity5, 0);
                                            oVar10.i0(objM10);
                                        }
                                        kg.c cVar16 = (kg.c) objM10;
                                        oVar10.s(false);
                                        oVar10.W(5004770);
                                        zI12 = oVar10.i(z1Var3);
                                        objM11 = oVar10.M();
                                        if (zI12) {
                                            objM11 = new e0(z1Var3, 0);
                                            oVar10.i0(objM11);
                                        } else {
                                            objM11 = new e0(z1Var3, 0);
                                            oVar10.i0(objM11);
                                        }
                                        kg.a aVar17 = (kg.a) objM11;
                                        oVar10.s(false);
                                        long jLongValue15 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue16 = ((Number) h2Var3.getValue()).longValue();
                                        long j16 = l2Var10.f22559b.f34327i;
                                        if (z39) {
                                            z311 = false;
                                        } else {
                                            z311 = false;
                                        }
                                        o3 o3Var8 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue16 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar10.W(-1746271574);
                                        zI13 = oVar10.i(l2Var10) | oVar10.i(activity5) | oVar10.i(context2);
                                        objM12 = oVar10.M();
                                        if (zI13) {
                                            objM12 = new p(l2Var10, activity5, context2, 0);
                                            oVar10.i0(objM12);
                                        } else {
                                            objM12 = new p(l2Var10, activity5, context2, 0);
                                            oVar10.i0(objM12);
                                        }
                                        oVar10.s(false);
                                        boolean z47 = z38;
                                        h0.b(q1Var2, z312, z47, zBooleanValue15, cVar15, aVar16, cVar16, aVar17, jLongValue15, jLongValue16, j16, z311, z316, o3Var8, zBooleanValue16, (kg.a) objM12, oVar10, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z38 = z313;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf9 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf9, objArrCopyOf9.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar10.l(d7.f24060a)).f24017l, oVar10, 384, 0, 65530);
                                oVar10.s(false);
                            }
                            boolean zBooleanValue17 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar10.W(-1633490746);
                            zI9 = oVar10.i(l2Var10) | oVar10.i(activity5);
                            objM8 = oVar10.M();
                            if (zI9 || objM8 == o0Var12) {
                                objM8 = new c0(l2Var10, activity5, 0);
                                oVar10.i0(objM8);
                            }
                            kg.c cVar17 = (kg.c) objM8;
                            oVar10.s(false);
                            oVar10.W(-1746271574);
                            zI10 = oVar10.i(activity5) | oVar10.i(l2Var10) | oVar10.g(aVar);
                            objM9 = oVar10.M();
                            if (zI10 || objM9 == o0Var12) {
                                objM9 = new af.r0(11, activity5, aVar, l2Var10);
                                oVar10.i0(objM9);
                            }
                            kg.a aVar18 = (kg.a) objM9;
                            oVar10.s(false);
                            oVar10.W(-1633490746);
                            zI11 = oVar10.i(z1Var3) | oVar10.i(activity5);
                            objM10 = oVar10.M();
                            if (zI11 || objM10 == o0Var12) {
                                objM10 = new d0(z1Var3, activity5, 0);
                                oVar10.i0(objM10);
                            }
                            kg.c cVar18 = (kg.c) objM10;
                            oVar10.s(false);
                            oVar10.W(5004770);
                            zI12 = oVar10.i(z1Var3);
                            objM11 = oVar10.M();
                            if (zI12 || objM11 == o0Var12) {
                                objM11 = new e0(z1Var3, 0);
                                oVar10.i0(objM11);
                            }
                            kg.a aVar19 = (kg.a) objM11;
                            oVar10.s(false);
                            long jLongValue17 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue18 = ((Number) h2Var3.getValue()).longValue();
                            long j17 = l2Var10.f22559b.f34327i;
                            if (z39 || z310) {
                                z311 = false;
                            } else {
                                z311 = true;
                            }
                            o3 o3Var9 = (o3) t0Var2.getValue();
                            boolean zBooleanValue18 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar10.W(-1746271574);
                            zI13 = oVar10.i(l2Var10) | oVar10.i(activity5) | oVar10.i(context2);
                            objM12 = oVar10.M();
                            if (zI13 || objM12 == o0Var12) {
                                objM12 = new p(l2Var10, activity5, context2, 0);
                                oVar10.i0(objM12);
                            }
                            oVar10.s(false);
                            boolean z48 = z38;
                            h0.b(q1Var2, z312, z48, zBooleanValue17, cVar17, aVar18, cVar18, aVar19, jLongValue17, jLongValue18, j17, z311, z316, o3Var9, zBooleanValue18, (kg.a) objM12, oVar10, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i29 >> 12) & 14) | 24576 | i19 | (i29 & 896));
                str5 = str110;
                num5 = num13;
                z26 = z22;
                z27 = z37;
            } else {
                oVar.S();
                if ((i4 & 1) != 0) {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH8 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA8 = a5.A(z1.class, h1VarA, null, c1VarH8, defaultViewModelCreationExtras, oVar);
                    l0.o oVar10 = oVar;
                    oVar10.s(false);
                    oVar10.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA8;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar10;
                } else {
                    if (i21 != 0) {
                        num3 = null;
                    } else {
                        num3 = num;
                    }
                    if (i12 != 0) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    if (i14 != 0) {
                        z13 = false;
                    } else {
                        z13 = z11;
                    }
                    if (i16 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    oVar.W(1890788296);
                    h1VarA = m4.b.a(oVar);
                    if (h1VarA == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    androidx.lifecycle.c1 c1VarH9 = cf.e1.h(h1VarA, oVar);
                    oVar.W(1729797275);
                    if (h1VarA instanceof androidx.lifecycle.j) {
                        defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                    } else {
                        defaultViewModelCreationExtras = l4.a.f26537b;
                    }
                    androidx.lifecycle.z0 z0VarA9 = a5.A(z1.class, h1VarA, null, c1VarH9, defaultViewModelCreationExtras, oVar);
                    l0.o oVar11 = oVar;
                    oVar11.s(false);
                    oVar11.s(false);
                    i18 = i11 & (-29360129);
                    str2 = str3;
                    z1Var2 = (z1) z0VarA9;
                    z12 = z14;
                    z15 = z13;
                    num4 = num3;
                    oVar2 = oVar11;
                }
                oVar2.t();
                t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
                if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                    q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
                } else {
                    q1VarA = (q1) t0VarY.getValue();
                }
                q1Var = q1VarA;
                t0VarY2 = l0.p.y(server.f22569e0, oVar2);
                if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                final l0.t0 t0VarY11 = l0.p.y(server.S0, oVar2);
                Set set9 = k.f21006a;
                final boolean zE5 = k.e((o3) t0VarY11.getValue());
                final l0.t0 t0VarY12 = l0.p.y(server.K, oVar2);
                z17 = z15;
                final l0.t0 t0VarX9 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
                final l0.t0 t0VarX10 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
                context = (Context) oVar2.l(t1.n0.f32617b);
                oVar2.W(5004770);
                zG = oVar2.g(context);
                objM = oVar2.M();
                o0Var = l0.k.f26310a;
                if (zG) {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                } else {
                    baseContext = context;
                    while (baseContext instanceof ContextWrapper) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                    }
                    if (baseContext instanceof Activity) {
                        objM = (Activity) baseContext;
                    } else {
                        objM = null;
                    }
                    oVar2.i0(objM);
                }
                final Activity activity5 = (Activity) objM;
                oVar2.s(false);
                oVar2.W(-1224400529);
                boolean zI9 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
                if ((i18 & 458752) == 131072) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean zI10 = z18 | zI9 | oVar2.i(server);
                i19 = i18 & 112;
                if (i19 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean z2110 = zI10 | z19;
                if ((57344 & i18) == 16384) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                z21 = z20 | z2110;
                Object objM8 = oVar2.M();
                if (z21) {
                    o0Var2 = o0Var;
                    String str111 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str111, t0VarY2, null);
                    str4 = str111;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                } else {
                    o0Var2 = o0Var;
                    String str112 = str2;
                    r11 = 0;
                    f0Var = new f0(z1Var2, z17, server, z2, str112, t0VarY2, null);
                    str4 = str112;
                    z22 = z17;
                    t0Var = t0VarY2;
                    l2Var = server;
                    oVar2.i0(f0Var);
                }
                oVar2.s(r11);
                l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
                q1Var.getClass();
                Set set10 = k.f21006a;
                if (k.a(q1Var.f21102p)) {
                    z23 = r11;
                } else {
                    z23 = r11;
                }
                Boolean boolValueOf13 = Boolean.valueOf(z23);
                oVar2.W(-1633490746);
                zH = oVar2.h(z23) | oVar2.i(l2Var);
                objM2 = oVar2.M();
                if (zH) {
                    o0Var3 = o0Var2;
                    if (objM2 == o0Var3) {
                    }
                    oVar2.s(r11);
                    l0.p.h(boolValueOf13, (kg.e) objM2, oVar2);
                    l0.o0 o0Var12 = o0Var3;
                    l lVarB9 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE5, q1Var.b(), z2);
                    arrayListA0 = wf.m.A0(lVarB9.f21017b, lVarB9.f21016a);
                    if (arrayListA0.isEmpty()) {
                        size = arrayListA0.size();
                        i20 = 0;
                        while (true) {
                            if (i20 < size) {
                                z24 = false;
                                break;
                            }
                            obj = arrayListA0.get(i20);
                            i20++;
                            if (q1Var.f21090c.containsKey((String) obj)) {
                                z24 = true;
                                break;
                            }
                        }
                    } else {
                        z24 = false;
                        break;
                    }
                    Boolean boolValueOf14 = Boolean.valueOf(z24);
                    oVar2.W(-1633490746);
                    zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                    objM3 = oVar2.M();
                    if (zH2) {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    } else {
                        objM3 = new g0(z24, l2Var, null, 1);
                        oVar2.i0(objM3);
                    }
                    oVar2.s(false);
                    l0.p.h(boolValueOf14, (kg.e) objM3, oVar2);
                    if (((Boolean) t0Var.getValue()).booleanValue()) {
                        z25 = false;
                        oVar2.W(354304388);
                    } else {
                        z25 = false;
                        oVar2.W(354304388);
                    }
                    oVar2.s(z25);
                    final boolean z2111 = z16;
                    final l2 l2Var10 = l2Var;
                    final boolean z38 = z12;
                    int i210 = i18;
                    final Integer num14 = num4;
                    String str113 = str4;
                    d(str113, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                        /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                        /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                        /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                        /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                        /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                        /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                        /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                        @Override // kg.f
                        public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                            boolean z39;
                            boolean z310;
                            boolean z311;
                            boolean zI11;
                            Object objM9;
                            boolean zI12;
                            Object objM10;
                            boolean zI13;
                            Object objM11;
                            boolean zI14;
                            Object objM12;
                            boolean z312;
                            boolean zI15;
                            Object objM13;
                            Object objI;
                            boolean z313 = z2;
                            Integer num15 = num14;
                            q1 q1Var2 = q1Var;
                            boolean z314 = z2111;
                            l2 l2Var11 = l2Var10;
                            Activity activity6 = activity5;
                            kg.a aVar = onDismiss;
                            z1 z1Var3 = z1Var2;
                            boolean z315 = z22;
                            boolean z316 = z38;
                            boolean z317 = zE5;
                            Context context2 = context;
                            h2 h2Var = t0VarY12;
                            h2 h2Var2 = t0VarX9;
                            h2 h2Var3 = t0VarX10;
                            l0.t0 t0Var2 = t0VarY11;
                            l0.t0 t0Var3 = t0Var;
                            x.t PurchaseOptionsShell = (x.t) obj2;
                            l0.o oVar12 = (l0.o) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            l0.o0 o0Var13 = l0.k.f26310a;
                            kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                            if ((iIntValue & 17) == 16 && oVar12.E()) {
                                oVar12.Q();
                            } else {
                                if (!z313 || num15 == null) {
                                    z39 = z314;
                                    z310 = z315;
                                    z311 = z316;
                                    oVar12.W(1146539960);
                                    oVar12.s(false);
                                } else {
                                    oVar12.W(-2041233905);
                                    int iIntValue2 = num15.intValue();
                                    Object[] objArr = {num15};
                                    try {
                                        Context context3 = qf.c.f30553c;
                                        kotlin.jvm.internal.m.c(context3);
                                        z39 = z314;
                                        try {
                                            Resources resources = context3.getResources();
                                            z310 = z315;
                                            z311 = z316;
                                            try {
                                                objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                            } catch (Throwable th2) {
                                                th = th2;
                                                objI = n5.i(th);
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            z310 = z315;
                                            z311 = z316;
                                            objI = n5.i(th);
                                            if (vf.i.b(objI) != null) {
                                                Object[] objArrCopyOf9 = Arrays.copyOf(objArr, 1);
                                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf9, objArrCopyOf9.length));
                                            }
                                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24017l, oVar12, 384, 0, 65530);
                                            oVar12.s(false);
                                            boolean zBooleanValue17 = ((Boolean) h2Var.getValue()).booleanValue();
                                            oVar12.W(-1633490746);
                                            zI11 = oVar12.i(l2Var11) | oVar12.i(activity6);
                                            objM9 = oVar12.M();
                                            if (zI11) {
                                                objM9 = new c0(l2Var11, activity6, 0);
                                                oVar12.i0(objM9);
                                            } else {
                                                objM9 = new c0(l2Var11, activity6, 0);
                                                oVar12.i0(objM9);
                                            }
                                            kg.c cVar17 = (kg.c) objM9;
                                            oVar12.s(false);
                                            oVar12.W(-1746271574);
                                            zI12 = oVar12.i(activity6) | oVar12.i(l2Var11) | oVar12.g(aVar);
                                            objM10 = oVar12.M();
                                            if (zI12) {
                                                objM10 = new af.r0(11, activity6, aVar, l2Var11);
                                                oVar12.i0(objM10);
                                            } else {
                                                objM10 = new af.r0(11, activity6, aVar, l2Var11);
                                                oVar12.i0(objM10);
                                            }
                                            kg.a aVar18 = (kg.a) objM10;
                                            oVar12.s(false);
                                            oVar12.W(-1633490746);
                                            zI13 = oVar12.i(z1Var3) | oVar12.i(activity6);
                                            objM11 = oVar12.M();
                                            if (zI13) {
                                                objM11 = new d0(z1Var3, activity6, 0);
                                                oVar12.i0(objM11);
                                            } else {
                                                objM11 = new d0(z1Var3, activity6, 0);
                                                oVar12.i0(objM11);
                                            }
                                            kg.c cVar18 = (kg.c) objM11;
                                            oVar12.s(false);
                                            oVar12.W(5004770);
                                            zI14 = oVar12.i(z1Var3);
                                            objM12 = oVar12.M();
                                            if (zI14) {
                                                objM12 = new e0(z1Var3, 0);
                                                oVar12.i0(objM12);
                                            } else {
                                                objM12 = new e0(z1Var3, 0);
                                                oVar12.i0(objM12);
                                            }
                                            kg.a aVar19 = (kg.a) objM12;
                                            oVar12.s(false);
                                            long jLongValue17 = ((Number) h2Var2.getValue()).longValue();
                                            long jLongValue18 = ((Number) h2Var3.getValue()).longValue();
                                            long j17 = l2Var11.f22559b.f34327i;
                                            if (z310) {
                                                z312 = false;
                                            } else {
                                                z312 = false;
                                            }
                                            o3 o3Var9 = (o3) t0Var2.getValue();
                                            boolean zBooleanValue18 = ((Boolean) t0Var3.getValue()).booleanValue();
                                            oVar12.W(-1746271574);
                                            zI15 = oVar12.i(l2Var11) | oVar12.i(activity6) | oVar12.i(context2);
                                            objM13 = oVar12.M();
                                            if (zI15) {
                                                objM13 = new p(l2Var11, activity6, context2, 0);
                                                oVar12.i0(objM13);
                                            } else {
                                                objM13 = new p(l2Var11, activity6, context2, 0);
                                                oVar12.i0(objM13);
                                            }
                                            oVar12.s(false);
                                            boolean z48 = z39;
                                            h0.b(q1Var2, z313, z48, zBooleanValue17, cVar17, aVar18, cVar18, aVar19, jLongValue17, jLongValue18, j17, z312, z317, o3Var9, zBooleanValue18, (kg.a) objM13, oVar12, 0);
                                            return vf.r.f34459a;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        z39 = z314;
                                    }
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf10 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf10, objArrCopyOf10.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24017l, oVar12, 384, 0, 65530);
                                    oVar12.s(false);
                                }
                                boolean zBooleanValue19 = ((Boolean) h2Var.getValue()).booleanValue();
                                oVar12.W(-1633490746);
                                zI11 = oVar12.i(l2Var11) | oVar12.i(activity6);
                                objM9 = oVar12.M();
                                if (zI11 || objM9 == o0Var13) {
                                    objM9 = new c0(l2Var11, activity6, 0);
                                    oVar12.i0(objM9);
                                }
                                kg.c cVar19 = (kg.c) objM9;
                                oVar12.s(false);
                                oVar12.W(-1746271574);
                                zI12 = oVar12.i(activity6) | oVar12.i(l2Var11) | oVar12.g(aVar);
                                objM10 = oVar12.M();
                                if (zI12 || objM10 == o0Var13) {
                                    objM10 = new af.r0(11, activity6, aVar, l2Var11);
                                    oVar12.i0(objM10);
                                }
                                kg.a aVar110 = (kg.a) objM10;
                                oVar12.s(false);
                                oVar12.W(-1633490746);
                                zI13 = oVar12.i(z1Var3) | oVar12.i(activity6);
                                objM11 = oVar12.M();
                                if (zI13 || objM11 == o0Var13) {
                                    objM11 = new d0(z1Var3, activity6, 0);
                                    oVar12.i0(objM11);
                                }
                                kg.c cVar110 = (kg.c) objM11;
                                oVar12.s(false);
                                oVar12.W(5004770);
                                zI14 = oVar12.i(z1Var3);
                                objM12 = oVar12.M();
                                if (zI14 || objM12 == o0Var13) {
                                    objM12 = new e0(z1Var3, 0);
                                    oVar12.i0(objM12);
                                }
                                kg.a aVar111 = (kg.a) objM12;
                                oVar12.s(false);
                                long jLongValue19 = ((Number) h2Var2.getValue()).longValue();
                                long jLongValue110 = ((Number) h2Var3.getValue()).longValue();
                                long j18 = l2Var11.f22559b.f34327i;
                                if (z310 || z311) {
                                    z312 = false;
                                } else {
                                    z312 = true;
                                }
                                o3 o3Var10 = (o3) t0Var2.getValue();
                                boolean zBooleanValue110 = ((Boolean) t0Var3.getValue()).booleanValue();
                                oVar12.W(-1746271574);
                                zI15 = oVar12.i(l2Var11) | oVar12.i(activity6) | oVar12.i(context2);
                                objM13 = oVar12.M();
                                if (zI15 || objM13 == o0Var13) {
                                    objM13 = new p(l2Var11, activity6, context2, 0);
                                    oVar12.i0(objM13);
                                }
                                oVar12.s(false);
                                boolean z49 = z39;
                                h0.b(q1Var2, z313, z49, zBooleanValue19, cVar19, aVar110, cVar110, aVar111, jLongValue19, jLongValue110, j18, z312, z317, o3Var10, zBooleanValue110, (kg.a) objM13, oVar12, 0);
                            }
                            return vf.r.f34459a;
                        }
                    }), oVar, ((i210 >> 12) & 14) | 24576 | i19 | (i210 & 896));
                    str5 = str113;
                    num5 = num14;
                    z26 = z22;
                    z27 = z38;
                } else {
                    o0Var3 = o0Var2;
                }
                objM2 = new g0(z23, l2Var, null, r11);
                oVar2.i0(objM2);
                oVar2.s(r11);
                l0.p.h(boolValueOf13, (kg.e) objM2, oVar2);
                l0.o0 o0Var13 = o0Var3;
                l lVarB10 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE5, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB10.f21017b, lVarB10.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf15 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf15, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z2112 = z16;
                final l2 l2Var11 = l2Var;
                final boolean z39 = z12;
                int i211 = i18;
                final Integer num15 = num4;
                String str114 = str4;
                d(str114, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z310;
                        boolean z311;
                        boolean z312;
                        boolean zI11;
                        Object objM9;
                        boolean zI12;
                        Object objM10;
                        boolean zI13;
                        Object objM11;
                        boolean zI14;
                        Object objM12;
                        boolean z313;
                        boolean zI15;
                        Object objM13;
                        Object objI;
                        boolean z314 = z2;
                        Integer num16 = num15;
                        q1 q1Var2 = q1Var;
                        boolean z315 = z2112;
                        l2 l2Var12 = l2Var11;
                        Activity activity6 = activity5;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z316 = z22;
                        boolean z317 = z39;
                        boolean z318 = zE5;
                        Context context2 = context;
                        h2 h2Var = t0VarY12;
                        h2 h2Var2 = t0VarX9;
                        h2 h2Var3 = t0VarX10;
                        l0.t0 t0Var2 = t0VarY11;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar12 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var14 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar12.E()) {
                            oVar12.Q();
                        } else {
                            if (!z314 || num16 == null) {
                                z310 = z315;
                                z311 = z316;
                                z312 = z317;
                                oVar12.W(1146539960);
                                oVar12.s(false);
                            } else {
                                oVar12.W(-2041233905);
                                int iIntValue2 = num16.intValue();
                                Object[] objArr = {num16};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z310 = z315;
                                    try {
                                        Resources resources = context3.getResources();
                                        z311 = z316;
                                        z312 = z317;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z311 = z316;
                                        z312 = z317;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf10 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf10, objArrCopyOf10.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24017l, oVar12, 384, 0, 65530);
                                        oVar12.s(false);
                                        boolean zBooleanValue19 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar12.W(-1633490746);
                                        zI11 = oVar12.i(l2Var12) | oVar12.i(activity6);
                                        objM9 = oVar12.M();
                                        if (zI11) {
                                            objM9 = new c0(l2Var12, activity6, 0);
                                            oVar12.i0(objM9);
                                        } else {
                                            objM9 = new c0(l2Var12, activity6, 0);
                                            oVar12.i0(objM9);
                                        }
                                        kg.c cVar19 = (kg.c) objM9;
                                        oVar12.s(false);
                                        oVar12.W(-1746271574);
                                        zI12 = oVar12.i(activity6) | oVar12.i(l2Var12) | oVar12.g(aVar);
                                        objM10 = oVar12.M();
                                        if (zI12) {
                                            objM10 = new af.r0(11, activity6, aVar, l2Var12);
                                            oVar12.i0(objM10);
                                        } else {
                                            objM10 = new af.r0(11, activity6, aVar, l2Var12);
                                            oVar12.i0(objM10);
                                        }
                                        kg.a aVar110 = (kg.a) objM10;
                                        oVar12.s(false);
                                        oVar12.W(-1633490746);
                                        zI13 = oVar12.i(z1Var3) | oVar12.i(activity6);
                                        objM11 = oVar12.M();
                                        if (zI13) {
                                            objM11 = new d0(z1Var3, activity6, 0);
                                            oVar12.i0(objM11);
                                        } else {
                                            objM11 = new d0(z1Var3, activity6, 0);
                                            oVar12.i0(objM11);
                                        }
                                        kg.c cVar110 = (kg.c) objM11;
                                        oVar12.s(false);
                                        oVar12.W(5004770);
                                        zI14 = oVar12.i(z1Var3);
                                        objM12 = oVar12.M();
                                        if (zI14) {
                                            objM12 = new e0(z1Var3, 0);
                                            oVar12.i0(objM12);
                                        } else {
                                            objM12 = new e0(z1Var3, 0);
                                            oVar12.i0(objM12);
                                        }
                                        kg.a aVar111 = (kg.a) objM12;
                                        oVar12.s(false);
                                        long jLongValue19 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue110 = ((Number) h2Var3.getValue()).longValue();
                                        long j18 = l2Var12.f22559b.f34327i;
                                        if (z311) {
                                            z313 = false;
                                        } else {
                                            z313 = false;
                                        }
                                        o3 o3Var10 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue110 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar12.W(-1746271574);
                                        zI15 = oVar12.i(l2Var12) | oVar12.i(activity6) | oVar12.i(context2);
                                        objM13 = oVar12.M();
                                        if (zI15) {
                                            objM13 = new p(l2Var12, activity6, context2, 0);
                                            oVar12.i0(objM13);
                                        } else {
                                            objM13 = new p(l2Var12, activity6, context2, 0);
                                            oVar12.i0(objM13);
                                        }
                                        oVar12.s(false);
                                        boolean z49 = z310;
                                        h0.b(q1Var2, z314, z49, zBooleanValue19, cVar19, aVar110, cVar110, aVar111, jLongValue19, jLongValue110, j18, z313, z318, o3Var10, zBooleanValue110, (kg.a) objM13, oVar12, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z310 = z315;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf11 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf11, objArrCopyOf11.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar12.l(d7.f24060a)).f24017l, oVar12, 384, 0, 65530);
                                oVar12.s(false);
                            }
                            boolean zBooleanValue111 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar12.W(-1633490746);
                            zI11 = oVar12.i(l2Var12) | oVar12.i(activity6);
                            objM9 = oVar12.M();
                            if (zI11 || objM9 == o0Var14) {
                                objM9 = new c0(l2Var12, activity6, 0);
                                oVar12.i0(objM9);
                            }
                            kg.c cVar111 = (kg.c) objM9;
                            oVar12.s(false);
                            oVar12.W(-1746271574);
                            zI12 = oVar12.i(activity6) | oVar12.i(l2Var12) | oVar12.g(aVar);
                            objM10 = oVar12.M();
                            if (zI12 || objM10 == o0Var14) {
                                objM10 = new af.r0(11, activity6, aVar, l2Var12);
                                oVar12.i0(objM10);
                            }
                            kg.a aVar112 = (kg.a) objM10;
                            oVar12.s(false);
                            oVar12.W(-1633490746);
                            zI13 = oVar12.i(z1Var3) | oVar12.i(activity6);
                            objM11 = oVar12.M();
                            if (zI13 || objM11 == o0Var14) {
                                objM11 = new d0(z1Var3, activity6, 0);
                                oVar12.i0(objM11);
                            }
                            kg.c cVar112 = (kg.c) objM11;
                            oVar12.s(false);
                            oVar12.W(5004770);
                            zI14 = oVar12.i(z1Var3);
                            objM12 = oVar12.M();
                            if (zI14 || objM12 == o0Var14) {
                                objM12 = new e0(z1Var3, 0);
                                oVar12.i0(objM12);
                            }
                            kg.a aVar113 = (kg.a) objM12;
                            oVar12.s(false);
                            long jLongValue111 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue112 = ((Number) h2Var3.getValue()).longValue();
                            long j19 = l2Var12.f22559b.f34327i;
                            if (z311 || z312) {
                                z313 = false;
                            } else {
                                z313 = true;
                            }
                            o3 o3Var11 = (o3) t0Var2.getValue();
                            boolean zBooleanValue112 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar12.W(-1746271574);
                            zI15 = oVar12.i(l2Var12) | oVar12.i(activity6) | oVar12.i(context2);
                            objM13 = oVar12.M();
                            if (zI15 || objM13 == o0Var14) {
                                objM13 = new p(l2Var12, activity6, context2, 0);
                                oVar12.i0(objM13);
                            }
                            oVar12.s(false);
                            boolean z410 = z310;
                            h0.b(q1Var2, z314, z410, zBooleanValue111, cVar111, aVar112, cVar112, aVar113, jLongValue111, jLongValue112, j19, z313, z318, o3Var11, zBooleanValue112, (kg.a) objM13, oVar12, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i211 >> 12) & 14) | 24576 | i19 | (i211 & 896));
                str5 = str114;
                num5 = num15;
                z26 = z22;
                z27 = z39;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: ef.w
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        h0.c(server, z2, onDismiss, num5, str5, z26, z27, z1Var2, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i11 |= 24576;
        str2 = str;
        i14 = i10 & 32;
        if (i14 != 0) {
            i11 |= 196608;
            z11 = z8;
        } else {
            z11 = z8;
            if ((i4 & 196608) == 0) {
                if (oVar.h(z11)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i11 |= i15;
            }
        }
        i16 = i10 & 64;
        if (i16 != 0) {
            i11 |= 1572864;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i4 & 1572864) == 0) {
                if (oVar.h(z12)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i11 |= i17;
            }
        }
        if ((i4 & 12582912) == 0) {
            i11 |= 4194304;
        }
        if ((i11 & 4793491) == 4793490) {
            oVar.S();
            if ((i4 & 1) != 0) {
                if (i21 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i16 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                oVar.W(1890788296);
                h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH10 = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                if (h1VarA instanceof androidx.lifecycle.j) {
                    defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = l4.a.f26537b;
                }
                androidx.lifecycle.z0 z0VarA10 = a5.A(z1.class, h1VarA, null, c1VarH10, defaultViewModelCreationExtras, oVar);
                l0.o oVar12 = oVar;
                oVar12.s(false);
                oVar12.s(false);
                i18 = i11 & (-29360129);
                str2 = str3;
                z1Var2 = (z1) z0VarA10;
                z12 = z14;
                z15 = z13;
                num4 = num3;
                oVar2 = oVar12;
            } else {
                if (i21 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i16 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                oVar.W(1890788296);
                h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH11 = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                if (h1VarA instanceof androidx.lifecycle.j) {
                    defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = l4.a.f26537b;
                }
                androidx.lifecycle.z0 z0VarA11 = a5.A(z1.class, h1VarA, null, c1VarH11, defaultViewModelCreationExtras, oVar);
                l0.o oVar13 = oVar;
                oVar13.s(false);
                oVar13.s(false);
                i18 = i11 & (-29360129);
                str2 = str3;
                z1Var2 = (z1) z0VarA11;
                z12 = z14;
                z15 = z13;
                num4 = num3;
                oVar2 = oVar13;
            }
            oVar2.t();
            t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
            if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
            } else {
                q1VarA = (q1) t0VarY.getValue();
            }
            q1Var = q1VarA;
            t0VarY2 = l0.p.y(server.f22569e0, oVar2);
            if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                z16 = false;
            } else {
                z16 = false;
            }
            final l0.t0 t0VarY13 = l0.p.y(server.S0, oVar2);
            Set set11 = k.f21006a;
            final boolean zE6 = k.e((o3) t0VarY13.getValue());
            final l0.t0 t0VarY14 = l0.p.y(server.K, oVar2);
            z17 = z15;
            final l0.t0 t0VarX11 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
            final l0.t0 t0VarX12 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
            context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(5004770);
            zG = oVar2.g(context);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (zG) {
                baseContext = context;
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                if (baseContext instanceof Activity) {
                    objM = (Activity) baseContext;
                } else {
                    objM = null;
                }
                oVar2.i0(objM);
            } else {
                baseContext = context;
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                if (baseContext instanceof Activity) {
                    objM = (Activity) baseContext;
                } else {
                    objM = null;
                }
                oVar2.i0(objM);
            }
            final Activity activity6 = (Activity) objM;
            oVar2.s(false);
            oVar2.W(-1224400529);
            boolean zI11 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
            if ((i18 & 458752) == 131072) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zI12 = z18 | zI11 | oVar2.i(server);
            i19 = i18 & 112;
            if (i19 == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z2113 = zI12 | z19;
            if ((57344 & i18) == 16384) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = z20 | z2113;
            Object objM9 = oVar2.M();
            if (z21) {
                o0Var2 = o0Var;
                String str115 = str2;
                r11 = 0;
                f0Var = new f0(z1Var2, z17, server, z2, str115, t0VarY2, null);
                str4 = str115;
                z22 = z17;
                t0Var = t0VarY2;
                l2Var = server;
                oVar2.i0(f0Var);
            } else {
                o0Var2 = o0Var;
                String str116 = str2;
                r11 = 0;
                f0Var = new f0(z1Var2, z17, server, z2, str116, t0VarY2, null);
                str4 = str116;
                z22 = z17;
                t0Var = t0VarY2;
                l2Var = server;
                oVar2.i0(f0Var);
            }
            oVar2.s(r11);
            l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
            q1Var.getClass();
            Set set12 = k.f21006a;
            if (k.a(q1Var.f21102p)) {
                z23 = r11;
            } else {
                z23 = r11;
            }
            Boolean boolValueOf16 = Boolean.valueOf(z23);
            oVar2.W(-1633490746);
            zH = oVar2.h(z23) | oVar2.i(l2Var);
            objM2 = oVar2.M();
            if (zH) {
                o0Var3 = o0Var2;
                if (objM2 == o0Var3) {
                }
                oVar2.s(r11);
                l0.p.h(boolValueOf16, (kg.e) objM2, oVar2);
                l0.o0 o0Var14 = o0Var3;
                l lVarB11 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE6, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB11.f21017b, lVarB11.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf17 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf17, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z2114 = z16;
                final l2 l2Var12 = l2Var;
                final boolean z310 = z12;
                int i212 = i18;
                final Integer num16 = num4;
                String str117 = str4;
                d(str117, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z311;
                        boolean z312;
                        boolean z313;
                        boolean zI13;
                        Object objM10;
                        boolean zI14;
                        Object objM11;
                        boolean zI15;
                        Object objM12;
                        boolean zI16;
                        Object objM13;
                        boolean z314;
                        boolean zI17;
                        Object objM14;
                        Object objI;
                        boolean z315 = z2;
                        Integer num17 = num16;
                        q1 q1Var2 = q1Var;
                        boolean z316 = z2114;
                        l2 l2Var13 = l2Var12;
                        Activity activity7 = activity6;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z317 = z22;
                        boolean z318 = z310;
                        boolean z319 = zE6;
                        Context context2 = context;
                        h2 h2Var = t0VarY14;
                        h2 h2Var2 = t0VarX11;
                        h2 h2Var3 = t0VarX12;
                        l0.t0 t0Var2 = t0VarY13;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar14 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var15 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar14.E()) {
                            oVar14.Q();
                        } else {
                            if (!z315 || num17 == null) {
                                z311 = z316;
                                z312 = z317;
                                z313 = z318;
                                oVar14.W(1146539960);
                                oVar14.s(false);
                            } else {
                                oVar14.W(-2041233905);
                                int iIntValue2 = num17.intValue();
                                Object[] objArr = {num17};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z311 = z316;
                                    try {
                                        Resources resources = context3.getResources();
                                        z312 = z317;
                                        z313 = z318;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z312 = z317;
                                        z313 = z318;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf11 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf11, objArrCopyOf11.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                                        oVar14.s(false);
                                        boolean zBooleanValue111 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar14.W(-1633490746);
                                        zI13 = oVar14.i(l2Var13) | oVar14.i(activity7);
                                        objM10 = oVar14.M();
                                        if (zI13) {
                                            objM10 = new c0(l2Var13, activity7, 0);
                                            oVar14.i0(objM10);
                                        } else {
                                            objM10 = new c0(l2Var13, activity7, 0);
                                            oVar14.i0(objM10);
                                        }
                                        kg.c cVar111 = (kg.c) objM10;
                                        oVar14.s(false);
                                        oVar14.W(-1746271574);
                                        zI14 = oVar14.i(activity7) | oVar14.i(l2Var13) | oVar14.g(aVar);
                                        objM11 = oVar14.M();
                                        if (zI14) {
                                            objM11 = new af.r0(11, activity7, aVar, l2Var13);
                                            oVar14.i0(objM11);
                                        } else {
                                            objM11 = new af.r0(11, activity7, aVar, l2Var13);
                                            oVar14.i0(objM11);
                                        }
                                        kg.a aVar112 = (kg.a) objM11;
                                        oVar14.s(false);
                                        oVar14.W(-1633490746);
                                        zI15 = oVar14.i(z1Var3) | oVar14.i(activity7);
                                        objM12 = oVar14.M();
                                        if (zI15) {
                                            objM12 = new d0(z1Var3, activity7, 0);
                                            oVar14.i0(objM12);
                                        } else {
                                            objM12 = new d0(z1Var3, activity7, 0);
                                            oVar14.i0(objM12);
                                        }
                                        kg.c cVar112 = (kg.c) objM12;
                                        oVar14.s(false);
                                        oVar14.W(5004770);
                                        zI16 = oVar14.i(z1Var3);
                                        objM13 = oVar14.M();
                                        if (zI16) {
                                            objM13 = new e0(z1Var3, 0);
                                            oVar14.i0(objM13);
                                        } else {
                                            objM13 = new e0(z1Var3, 0);
                                            oVar14.i0(objM13);
                                        }
                                        kg.a aVar113 = (kg.a) objM13;
                                        oVar14.s(false);
                                        long jLongValue111 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue112 = ((Number) h2Var3.getValue()).longValue();
                                        long j19 = l2Var13.f22559b.f34327i;
                                        if (z312) {
                                            z314 = false;
                                        } else {
                                            z314 = false;
                                        }
                                        o3 o3Var11 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue112 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar14.W(-1746271574);
                                        zI17 = oVar14.i(l2Var13) | oVar14.i(activity7) | oVar14.i(context2);
                                        objM14 = oVar14.M();
                                        if (zI17) {
                                            objM14 = new p(l2Var13, activity7, context2, 0);
                                            oVar14.i0(objM14);
                                        } else {
                                            objM14 = new p(l2Var13, activity7, context2, 0);
                                            oVar14.i0(objM14);
                                        }
                                        oVar14.s(false);
                                        boolean z410 = z311;
                                        h0.b(q1Var2, z315, z410, zBooleanValue111, cVar111, aVar112, cVar112, aVar113, jLongValue111, jLongValue112, j19, z314, z319, o3Var11, zBooleanValue112, (kg.a) objM14, oVar14, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z311 = z316;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf12 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf12, objArrCopyOf12.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                                oVar14.s(false);
                            }
                            boolean zBooleanValue113 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar14.W(-1633490746);
                            zI13 = oVar14.i(l2Var13) | oVar14.i(activity7);
                            objM10 = oVar14.M();
                            if (zI13 || objM10 == o0Var15) {
                                objM10 = new c0(l2Var13, activity7, 0);
                                oVar14.i0(objM10);
                            }
                            kg.c cVar113 = (kg.c) objM10;
                            oVar14.s(false);
                            oVar14.W(-1746271574);
                            zI14 = oVar14.i(activity7) | oVar14.i(l2Var13) | oVar14.g(aVar);
                            objM11 = oVar14.M();
                            if (zI14 || objM11 == o0Var15) {
                                objM11 = new af.r0(11, activity7, aVar, l2Var13);
                                oVar14.i0(objM11);
                            }
                            kg.a aVar114 = (kg.a) objM11;
                            oVar14.s(false);
                            oVar14.W(-1633490746);
                            zI15 = oVar14.i(z1Var3) | oVar14.i(activity7);
                            objM12 = oVar14.M();
                            if (zI15 || objM12 == o0Var15) {
                                objM12 = new d0(z1Var3, activity7, 0);
                                oVar14.i0(objM12);
                            }
                            kg.c cVar114 = (kg.c) objM12;
                            oVar14.s(false);
                            oVar14.W(5004770);
                            zI16 = oVar14.i(z1Var3);
                            objM13 = oVar14.M();
                            if (zI16 || objM13 == o0Var15) {
                                objM13 = new e0(z1Var3, 0);
                                oVar14.i0(objM13);
                            }
                            kg.a aVar115 = (kg.a) objM13;
                            oVar14.s(false);
                            long jLongValue113 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue114 = ((Number) h2Var3.getValue()).longValue();
                            long j110 = l2Var13.f22559b.f34327i;
                            if (z312 || z313) {
                                z314 = false;
                            } else {
                                z314 = true;
                            }
                            o3 o3Var12 = (o3) t0Var2.getValue();
                            boolean zBooleanValue114 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar14.W(-1746271574);
                            zI17 = oVar14.i(l2Var13) | oVar14.i(activity7) | oVar14.i(context2);
                            objM14 = oVar14.M();
                            if (zI17 || objM14 == o0Var15) {
                                objM14 = new p(l2Var13, activity7, context2, 0);
                                oVar14.i0(objM14);
                            }
                            oVar14.s(false);
                            boolean z411 = z311;
                            h0.b(q1Var2, z315, z411, zBooleanValue113, cVar113, aVar114, cVar114, aVar115, jLongValue113, jLongValue114, j110, z314, z319, o3Var12, zBooleanValue114, (kg.a) objM14, oVar14, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i212 >> 12) & 14) | 24576 | i19 | (i212 & 896));
                str5 = str117;
                num5 = num16;
                z26 = z22;
                z27 = z310;
            } else {
                o0Var3 = o0Var2;
            }
            objM2 = new g0(z23, l2Var, null, r11);
            oVar2.i0(objM2);
            oVar2.s(r11);
            l0.p.h(boolValueOf16, (kg.e) objM2, oVar2);
            l0.o0 o0Var15 = o0Var3;
            l lVarB12 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE6, q1Var.b(), z2);
            arrayListA0 = wf.m.A0(lVarB12.f21017b, lVarB12.f21016a);
            if (arrayListA0.isEmpty()) {
                size = arrayListA0.size();
                i20 = 0;
                while (true) {
                    if (i20 < size) {
                        z24 = false;
                        break;
                    }
                    obj = arrayListA0.get(i20);
                    i20++;
                    if (q1Var.f21090c.containsKey((String) obj)) {
                        z24 = true;
                        break;
                    }
                }
            } else {
                z24 = false;
                break;
            }
            Boolean boolValueOf18 = Boolean.valueOf(z24);
            oVar2.W(-1633490746);
            zH2 = oVar2.h(z24) | oVar2.i(l2Var);
            objM3 = oVar2.M();
            if (zH2) {
                objM3 = new g0(z24, l2Var, null, 1);
                oVar2.i0(objM3);
            } else {
                objM3 = new g0(z24, l2Var, null, 1);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            l0.p.h(boolValueOf18, (kg.e) objM3, oVar2);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                z25 = false;
                oVar2.W(354304388);
            } else {
                z25 = false;
                oVar2.W(354304388);
            }
            oVar2.s(z25);
            final boolean z2115 = z16;
            final l2 l2Var13 = l2Var;
            final boolean z311 = z12;
            int i213 = i18;
            final Integer num17 = num4;
            String str118 = str4;
            d(str118, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                @Override // kg.f
                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                    boolean z312;
                    boolean z313;
                    boolean z314;
                    boolean zI13;
                    Object objM10;
                    boolean zI14;
                    Object objM11;
                    boolean zI15;
                    Object objM12;
                    boolean zI16;
                    Object objM13;
                    boolean z315;
                    boolean zI17;
                    Object objM14;
                    Object objI;
                    boolean z316 = z2;
                    Integer num18 = num17;
                    q1 q1Var2 = q1Var;
                    boolean z317 = z2115;
                    l2 l2Var14 = l2Var13;
                    Activity activity7 = activity6;
                    kg.a aVar = onDismiss;
                    z1 z1Var3 = z1Var2;
                    boolean z318 = z22;
                    boolean z319 = z311;
                    boolean z3110 = zE6;
                    Context context2 = context;
                    h2 h2Var = t0VarY14;
                    h2 h2Var2 = t0VarX11;
                    h2 h2Var3 = t0VarX12;
                    l0.t0 t0Var2 = t0VarY13;
                    l0.t0 t0Var3 = t0Var;
                    x.t PurchaseOptionsShell = (x.t) obj2;
                    l0.o oVar14 = (l0.o) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    l0.o0 o0Var16 = l0.k.f26310a;
                    kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                    if ((iIntValue & 17) == 16 && oVar14.E()) {
                        oVar14.Q();
                    } else {
                        if (!z316 || num18 == null) {
                            z312 = z317;
                            z313 = z318;
                            z314 = z319;
                            oVar14.W(1146539960);
                            oVar14.s(false);
                        } else {
                            oVar14.W(-2041233905);
                            int iIntValue2 = num18.intValue();
                            Object[] objArr = {num18};
                            try {
                                Context context3 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context3);
                                z312 = z317;
                                try {
                                    Resources resources = context3.getResources();
                                    z313 = z318;
                                    z314 = z319;
                                    try {
                                        objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objI = n5.i(th);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z313 = z318;
                                    z314 = z319;
                                    objI = n5.i(th);
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf12 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf12, objArrCopyOf12.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                                    oVar14.s(false);
                                    boolean zBooleanValue113 = ((Boolean) h2Var.getValue()).booleanValue();
                                    oVar14.W(-1633490746);
                                    zI13 = oVar14.i(l2Var14) | oVar14.i(activity7);
                                    objM10 = oVar14.M();
                                    if (zI13) {
                                        objM10 = new c0(l2Var14, activity7, 0);
                                        oVar14.i0(objM10);
                                    } else {
                                        objM10 = new c0(l2Var14, activity7, 0);
                                        oVar14.i0(objM10);
                                    }
                                    kg.c cVar113 = (kg.c) objM10;
                                    oVar14.s(false);
                                    oVar14.W(-1746271574);
                                    zI14 = oVar14.i(activity7) | oVar14.i(l2Var14) | oVar14.g(aVar);
                                    objM11 = oVar14.M();
                                    if (zI14) {
                                        objM11 = new af.r0(11, activity7, aVar, l2Var14);
                                        oVar14.i0(objM11);
                                    } else {
                                        objM11 = new af.r0(11, activity7, aVar, l2Var14);
                                        oVar14.i0(objM11);
                                    }
                                    kg.a aVar114 = (kg.a) objM11;
                                    oVar14.s(false);
                                    oVar14.W(-1633490746);
                                    zI15 = oVar14.i(z1Var3) | oVar14.i(activity7);
                                    objM12 = oVar14.M();
                                    if (zI15) {
                                        objM12 = new d0(z1Var3, activity7, 0);
                                        oVar14.i0(objM12);
                                    } else {
                                        objM12 = new d0(z1Var3, activity7, 0);
                                        oVar14.i0(objM12);
                                    }
                                    kg.c cVar114 = (kg.c) objM12;
                                    oVar14.s(false);
                                    oVar14.W(5004770);
                                    zI16 = oVar14.i(z1Var3);
                                    objM13 = oVar14.M();
                                    if (zI16) {
                                        objM13 = new e0(z1Var3, 0);
                                        oVar14.i0(objM13);
                                    } else {
                                        objM13 = new e0(z1Var3, 0);
                                        oVar14.i0(objM13);
                                    }
                                    kg.a aVar115 = (kg.a) objM13;
                                    oVar14.s(false);
                                    long jLongValue113 = ((Number) h2Var2.getValue()).longValue();
                                    long jLongValue114 = ((Number) h2Var3.getValue()).longValue();
                                    long j110 = l2Var14.f22559b.f34327i;
                                    if (z313) {
                                        z315 = false;
                                    } else {
                                        z315 = false;
                                    }
                                    o3 o3Var12 = (o3) t0Var2.getValue();
                                    boolean zBooleanValue114 = ((Boolean) t0Var3.getValue()).booleanValue();
                                    oVar14.W(-1746271574);
                                    zI17 = oVar14.i(l2Var14) | oVar14.i(activity7) | oVar14.i(context2);
                                    objM14 = oVar14.M();
                                    if (zI17) {
                                        objM14 = new p(l2Var14, activity7, context2, 0);
                                        oVar14.i0(objM14);
                                    } else {
                                        objM14 = new p(l2Var14, activity7, context2, 0);
                                        oVar14.i0(objM14);
                                    }
                                    oVar14.s(false);
                                    boolean z411 = z312;
                                    h0.b(q1Var2, z316, z411, zBooleanValue113, cVar113, aVar114, cVar114, aVar115, jLongValue113, jLongValue114, j110, z315, z3110, o3Var12, zBooleanValue114, (kg.a) objM14, oVar14, 0);
                                    return vf.r.f34459a;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z312 = z317;
                            }
                            if (vf.i.b(objI) != null) {
                                Object[] objArrCopyOf13 = Arrays.copyOf(objArr, 1);
                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf13, objArrCopyOf13.length));
                            }
                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                            oVar14.s(false);
                        }
                        boolean zBooleanValue115 = ((Boolean) h2Var.getValue()).booleanValue();
                        oVar14.W(-1633490746);
                        zI13 = oVar14.i(l2Var14) | oVar14.i(activity7);
                        objM10 = oVar14.M();
                        if (zI13 || objM10 == o0Var16) {
                            objM10 = new c0(l2Var14, activity7, 0);
                            oVar14.i0(objM10);
                        }
                        kg.c cVar115 = (kg.c) objM10;
                        oVar14.s(false);
                        oVar14.W(-1746271574);
                        zI14 = oVar14.i(activity7) | oVar14.i(l2Var14) | oVar14.g(aVar);
                        objM11 = oVar14.M();
                        if (zI14 || objM11 == o0Var16) {
                            objM11 = new af.r0(11, activity7, aVar, l2Var14);
                            oVar14.i0(objM11);
                        }
                        kg.a aVar116 = (kg.a) objM11;
                        oVar14.s(false);
                        oVar14.W(-1633490746);
                        zI15 = oVar14.i(z1Var3) | oVar14.i(activity7);
                        objM12 = oVar14.M();
                        if (zI15 || objM12 == o0Var16) {
                            objM12 = new d0(z1Var3, activity7, 0);
                            oVar14.i0(objM12);
                        }
                        kg.c cVar116 = (kg.c) objM12;
                        oVar14.s(false);
                        oVar14.W(5004770);
                        zI16 = oVar14.i(z1Var3);
                        objM13 = oVar14.M();
                        if (zI16 || objM13 == o0Var16) {
                            objM13 = new e0(z1Var3, 0);
                            oVar14.i0(objM13);
                        }
                        kg.a aVar117 = (kg.a) objM13;
                        oVar14.s(false);
                        long jLongValue115 = ((Number) h2Var2.getValue()).longValue();
                        long jLongValue116 = ((Number) h2Var3.getValue()).longValue();
                        long j111 = l2Var14.f22559b.f34327i;
                        if (z313 || z314) {
                            z315 = false;
                        } else {
                            z315 = true;
                        }
                        o3 o3Var13 = (o3) t0Var2.getValue();
                        boolean zBooleanValue116 = ((Boolean) t0Var3.getValue()).booleanValue();
                        oVar14.W(-1746271574);
                        zI17 = oVar14.i(l2Var14) | oVar14.i(activity7) | oVar14.i(context2);
                        objM14 = oVar14.M();
                        if (zI17 || objM14 == o0Var16) {
                            objM14 = new p(l2Var14, activity7, context2, 0);
                            oVar14.i0(objM14);
                        }
                        oVar14.s(false);
                        boolean z412 = z312;
                        h0.b(q1Var2, z316, z412, zBooleanValue115, cVar115, aVar116, cVar116, aVar117, jLongValue115, jLongValue116, j111, z315, z3110, o3Var13, zBooleanValue116, (kg.a) objM14, oVar14, 0);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, ((i213 >> 12) & 14) | 24576 | i19 | (i213 & 896));
            str5 = str118;
            num5 = num17;
            z26 = z22;
            z27 = z311;
        } else {
            oVar.S();
            if ((i4 & 1) != 0) {
                if (i21 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i16 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                oVar.W(1890788296);
                h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH12 = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                if (h1VarA instanceof androidx.lifecycle.j) {
                    defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = l4.a.f26537b;
                }
                androidx.lifecycle.z0 z0VarA12 = a5.A(z1.class, h1VarA, null, c1VarH12, defaultViewModelCreationExtras, oVar);
                l0.o oVar14 = oVar;
                oVar14.s(false);
                oVar14.s(false);
                i18 = i11 & (-29360129);
                str2 = str3;
                z1Var2 = (z1) z0VarA12;
                z12 = z14;
                z15 = z13;
                num4 = num3;
                oVar2 = oVar14;
            } else {
                if (i21 != 0) {
                    num3 = null;
                } else {
                    num3 = num;
                }
                if (i12 != 0) {
                    str3 = null;
                } else {
                    str3 = str2;
                }
                if (i14 != 0) {
                    z13 = false;
                } else {
                    z13 = z11;
                }
                if (i16 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                oVar.W(1890788296);
                h1VarA = m4.b.a(oVar);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                androidx.lifecycle.c1 c1VarH13 = cf.e1.h(h1VarA, oVar);
                oVar.W(1729797275);
                if (h1VarA instanceof androidx.lifecycle.j) {
                    defaultViewModelCreationExtras = ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = l4.a.f26537b;
                }
                androidx.lifecycle.z0 z0VarA13 = a5.A(z1.class, h1VarA, null, c1VarH13, defaultViewModelCreationExtras, oVar);
                l0.o oVar15 = oVar;
                oVar15.s(false);
                oVar15.s(false);
                i18 = i11 & (-29360129);
                str2 = str3;
                z1Var2 = (z1) z0VarA13;
                z12 = z14;
                z15 = z13;
                num4 = num3;
                oVar2 = oVar15;
            }
            oVar2.t();
            t0VarY = l0.p.y(z1Var2.f21226f, oVar2);
            if (((Boolean) l0.p.y(server.P0, oVar2).getValue()).booleanValue()) {
                q1VarA = q1.a((q1) t0VarY.getValue(), false, true, null, null, null, false, false, 0, null, null, null, 0, null, null, null, false, null, 0L, 524285);
            } else {
                q1VarA = (q1) t0VarY.getValue();
            }
            q1Var = q1VarA;
            t0VarY2 = l0.p.y(server.f22569e0, oVar2);
            if (((Boolean) t0VarY2.getValue()).booleanValue()) {
                z16 = false;
            } else {
                z16 = false;
            }
            final l0.t0 t0VarY15 = l0.p.y(server.S0, oVar2);
            Set set13 = k.f21006a;
            final boolean zE7 = k.e((o3) t0VarY15.getValue());
            final l0.t0 t0VarY16 = l0.p.y(server.K, oVar2);
            z17 = z15;
            final l0.t0 t0VarX13 = l0.p.x(d0Var.f34336s, Long.valueOf(d0Var.u()), null, oVar2, 2);
            final l0.t0 t0VarX14 = l0.p.x(d0Var.f34335r, 0L, null, oVar2, 2);
            context = (Context) oVar2.l(t1.n0.f32617b);
            oVar2.W(5004770);
            zG = oVar2.g(context);
            objM = oVar2.M();
            o0Var = l0.k.f26310a;
            if (zG) {
                baseContext = context;
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                if (baseContext instanceof Activity) {
                    objM = (Activity) baseContext;
                } else {
                    objM = null;
                }
                oVar2.i0(objM);
            } else {
                baseContext = context;
                while (baseContext instanceof ContextWrapper) {
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    kotlin.jvm.internal.m.e(baseContext, "getBaseContext(...)");
                }
                if (baseContext instanceof Activity) {
                    objM = (Activity) baseContext;
                } else {
                    objM = null;
                }
                oVar2.i0(objM);
            }
            final Activity activity7 = (Activity) objM;
            oVar2.s(false);
            oVar2.W(-1224400529);
            boolean zI13 = oVar2.i(z1Var2) | oVar2.g(t0VarY2);
            if ((i18 & 458752) == 131072) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean zI14 = z18 | zI13 | oVar2.i(server);
            i19 = i18 & 112;
            if (i19 == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean z2116 = zI14 | z19;
            if ((57344 & i18) == 16384) {
                z20 = true;
            } else {
                z20 = false;
            }
            z21 = z20 | z2116;
            Object objM10 = oVar2.M();
            if (z21) {
                o0Var2 = o0Var;
                String str119 = str2;
                r11 = 0;
                f0Var = new f0(z1Var2, z17, server, z2, str119, t0VarY2, null);
                str4 = str119;
                z22 = z17;
                t0Var = t0VarY2;
                l2Var = server;
                oVar2.i0(f0Var);
            } else {
                o0Var2 = o0Var;
                String str1110 = str2;
                r11 = 0;
                f0Var = new f0(z1Var2, z17, server, z2, str1110, t0VarY2, null);
                str4 = str1110;
                z22 = z17;
                t0Var = t0VarY2;
                l2Var = server;
                oVar2.i0(f0Var);
            }
            oVar2.s(r11);
            l0.p.h(vf.r.f34459a, (kg.e) f0Var, oVar2);
            q1Var.getClass();
            Set set14 = k.f21006a;
            if (k.a(q1Var.f21102p)) {
                z23 = r11;
            } else {
                z23 = r11;
            }
            Boolean boolValueOf19 = Boolean.valueOf(z23);
            oVar2.W(-1633490746);
            zH = oVar2.h(z23) | oVar2.i(l2Var);
            objM2 = oVar2.M();
            if (zH) {
                o0Var3 = o0Var2;
                if (objM2 == o0Var3) {
                }
                oVar2.s(r11);
                l0.p.h(boolValueOf19, (kg.e) objM2, oVar2);
                l0.o0 o0Var16 = o0Var3;
                l lVarB13 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE7, q1Var.b(), z2);
                arrayListA0 = wf.m.A0(lVarB13.f21017b, lVarB13.f21016a);
                if (arrayListA0.isEmpty()) {
                    size = arrayListA0.size();
                    i20 = 0;
                    while (true) {
                        if (i20 < size) {
                            z24 = false;
                            break;
                        }
                        obj = arrayListA0.get(i20);
                        i20++;
                        if (q1Var.f21090c.containsKey((String) obj)) {
                            z24 = true;
                            break;
                        }
                    }
                } else {
                    z24 = false;
                    break;
                }
                Boolean boolValueOf110 = Boolean.valueOf(z24);
                oVar2.W(-1633490746);
                zH2 = oVar2.h(z24) | oVar2.i(l2Var);
                objM3 = oVar2.M();
                if (zH2) {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                } else {
                    objM3 = new g0(z24, l2Var, null, 1);
                    oVar2.i0(objM3);
                }
                oVar2.s(false);
                l0.p.h(boolValueOf110, (kg.e) objM3, oVar2);
                if (((Boolean) t0Var.getValue()).booleanValue()) {
                    z25 = false;
                    oVar2.W(354304388);
                } else {
                    z25 = false;
                    oVar2.W(354304388);
                }
                oVar2.s(z25);
                final boolean z2117 = z16;
                final l2 l2Var14 = l2Var;
                final boolean z312 = z12;
                int i214 = i18;
                final Integer num18 = num4;
                String str1111 = str4;
                d(str1111, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                    /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                    /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                    /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                    /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                    /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                    /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                    @Override // kg.f
                    public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                        boolean z313;
                        boolean z314;
                        boolean z315;
                        boolean zI15;
                        Object objM11;
                        boolean zI16;
                        Object objM12;
                        boolean zI17;
                        Object objM13;
                        boolean zI18;
                        Object objM14;
                        boolean z316;
                        boolean zI19;
                        Object objM15;
                        Object objI;
                        boolean z317 = z2;
                        Integer num19 = num18;
                        q1 q1Var2 = q1Var;
                        boolean z318 = z2117;
                        l2 l2Var15 = l2Var14;
                        Activity activity8 = activity7;
                        kg.a aVar = onDismiss;
                        z1 z1Var3 = z1Var2;
                        boolean z319 = z22;
                        boolean z3110 = z312;
                        boolean z3111 = zE7;
                        Context context2 = context;
                        h2 h2Var = t0VarY16;
                        h2 h2Var2 = t0VarX13;
                        h2 h2Var3 = t0VarX14;
                        l0.t0 t0Var2 = t0VarY15;
                        l0.t0 t0Var3 = t0Var;
                        x.t PurchaseOptionsShell = (x.t) obj2;
                        l0.o oVar16 = (l0.o) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        l0.o0 o0Var17 = l0.k.f26310a;
                        kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                        if ((iIntValue & 17) == 16 && oVar16.E()) {
                            oVar16.Q();
                        } else {
                            if (!z317 || num19 == null) {
                                z313 = z318;
                                z314 = z319;
                                z315 = z3110;
                                oVar16.W(1146539960);
                                oVar16.s(false);
                            } else {
                                oVar16.W(-2041233905);
                                int iIntValue2 = num19.intValue();
                                Object[] objArr = {num19};
                                try {
                                    Context context3 = qf.c.f30553c;
                                    kotlin.jvm.internal.m.c(context3);
                                    z313 = z318;
                                    try {
                                        Resources resources = context3.getResources();
                                        z314 = z319;
                                        z315 = z3110;
                                        try {
                                            objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                        } catch (Throwable th2) {
                                            th = th2;
                                            objI = n5.i(th);
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z314 = z319;
                                        z315 = z3110;
                                        objI = n5.i(th);
                                        if (vf.i.b(objI) != null) {
                                            Object[] objArrCopyOf13 = Arrays.copyOf(objArr, 1);
                                            objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf13, objArrCopyOf13.length));
                                        }
                                        a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar16.l(d7.f24060a)).f24017l, oVar16, 384, 0, 65530);
                                        oVar16.s(false);
                                        boolean zBooleanValue115 = ((Boolean) h2Var.getValue()).booleanValue();
                                        oVar16.W(-1633490746);
                                        zI15 = oVar16.i(l2Var15) | oVar16.i(activity8);
                                        objM11 = oVar16.M();
                                        if (zI15) {
                                            objM11 = new c0(l2Var15, activity8, 0);
                                            oVar16.i0(objM11);
                                        } else {
                                            objM11 = new c0(l2Var15, activity8, 0);
                                            oVar16.i0(objM11);
                                        }
                                        kg.c cVar115 = (kg.c) objM11;
                                        oVar16.s(false);
                                        oVar16.W(-1746271574);
                                        zI16 = oVar16.i(activity8) | oVar16.i(l2Var15) | oVar16.g(aVar);
                                        objM12 = oVar16.M();
                                        if (zI16) {
                                            objM12 = new af.r0(11, activity8, aVar, l2Var15);
                                            oVar16.i0(objM12);
                                        } else {
                                            objM12 = new af.r0(11, activity8, aVar, l2Var15);
                                            oVar16.i0(objM12);
                                        }
                                        kg.a aVar116 = (kg.a) objM12;
                                        oVar16.s(false);
                                        oVar16.W(-1633490746);
                                        zI17 = oVar16.i(z1Var3) | oVar16.i(activity8);
                                        objM13 = oVar16.M();
                                        if (zI17) {
                                            objM13 = new d0(z1Var3, activity8, 0);
                                            oVar16.i0(objM13);
                                        } else {
                                            objM13 = new d0(z1Var3, activity8, 0);
                                            oVar16.i0(objM13);
                                        }
                                        kg.c cVar116 = (kg.c) objM13;
                                        oVar16.s(false);
                                        oVar16.W(5004770);
                                        zI18 = oVar16.i(z1Var3);
                                        objM14 = oVar16.M();
                                        if (zI18) {
                                            objM14 = new e0(z1Var3, 0);
                                            oVar16.i0(objM14);
                                        } else {
                                            objM14 = new e0(z1Var3, 0);
                                            oVar16.i0(objM14);
                                        }
                                        kg.a aVar117 = (kg.a) objM14;
                                        oVar16.s(false);
                                        long jLongValue115 = ((Number) h2Var2.getValue()).longValue();
                                        long jLongValue116 = ((Number) h2Var3.getValue()).longValue();
                                        long j111 = l2Var15.f22559b.f34327i;
                                        if (z314) {
                                            z316 = false;
                                        } else {
                                            z316 = false;
                                        }
                                        o3 o3Var13 = (o3) t0Var2.getValue();
                                        boolean zBooleanValue116 = ((Boolean) t0Var3.getValue()).booleanValue();
                                        oVar16.W(-1746271574);
                                        zI19 = oVar16.i(l2Var15) | oVar16.i(activity8) | oVar16.i(context2);
                                        objM15 = oVar16.M();
                                        if (zI19) {
                                            objM15 = new p(l2Var15, activity8, context2, 0);
                                            oVar16.i0(objM15);
                                        } else {
                                            objM15 = new p(l2Var15, activity8, context2, 0);
                                            oVar16.i0(objM15);
                                        }
                                        oVar16.s(false);
                                        boolean z412 = z313;
                                        h0.b(q1Var2, z317, z412, zBooleanValue115, cVar115, aVar116, cVar116, aVar117, jLongValue115, jLongValue116, j111, z316, z3111, o3Var13, zBooleanValue116, (kg.a) objM15, oVar16, 0);
                                        return vf.r.f34459a;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    z313 = z318;
                                }
                                if (vf.i.b(objI) != null) {
                                    Object[] objArrCopyOf14 = Arrays.copyOf(objArr, 1);
                                    objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf14, objArrCopyOf14.length));
                                }
                                a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar16.l(d7.f24060a)).f24017l, oVar16, 384, 0, 65530);
                                oVar16.s(false);
                            }
                            boolean zBooleanValue117 = ((Boolean) h2Var.getValue()).booleanValue();
                            oVar16.W(-1633490746);
                            zI15 = oVar16.i(l2Var15) | oVar16.i(activity8);
                            objM11 = oVar16.M();
                            if (zI15 || objM11 == o0Var17) {
                                objM11 = new c0(l2Var15, activity8, 0);
                                oVar16.i0(objM11);
                            }
                            kg.c cVar117 = (kg.c) objM11;
                            oVar16.s(false);
                            oVar16.W(-1746271574);
                            zI16 = oVar16.i(activity8) | oVar16.i(l2Var15) | oVar16.g(aVar);
                            objM12 = oVar16.M();
                            if (zI16 || objM12 == o0Var17) {
                                objM12 = new af.r0(11, activity8, aVar, l2Var15);
                                oVar16.i0(objM12);
                            }
                            kg.a aVar118 = (kg.a) objM12;
                            oVar16.s(false);
                            oVar16.W(-1633490746);
                            zI17 = oVar16.i(z1Var3) | oVar16.i(activity8);
                            objM13 = oVar16.M();
                            if (zI17 || objM13 == o0Var17) {
                                objM13 = new d0(z1Var3, activity8, 0);
                                oVar16.i0(objM13);
                            }
                            kg.c cVar118 = (kg.c) objM13;
                            oVar16.s(false);
                            oVar16.W(5004770);
                            zI18 = oVar16.i(z1Var3);
                            objM14 = oVar16.M();
                            if (zI18 || objM14 == o0Var17) {
                                objM14 = new e0(z1Var3, 0);
                                oVar16.i0(objM14);
                            }
                            kg.a aVar119 = (kg.a) objM14;
                            oVar16.s(false);
                            long jLongValue117 = ((Number) h2Var2.getValue()).longValue();
                            long jLongValue118 = ((Number) h2Var3.getValue()).longValue();
                            long j112 = l2Var15.f22559b.f34327i;
                            if (z314 || z315) {
                                z316 = false;
                            } else {
                                z316 = true;
                            }
                            o3 o3Var14 = (o3) t0Var2.getValue();
                            boolean zBooleanValue118 = ((Boolean) t0Var3.getValue()).booleanValue();
                            oVar16.W(-1746271574);
                            zI19 = oVar16.i(l2Var15) | oVar16.i(activity8) | oVar16.i(context2);
                            objM15 = oVar16.M();
                            if (zI19 || objM15 == o0Var17) {
                                objM15 = new p(l2Var15, activity8, context2, 0);
                                oVar16.i0(objM15);
                            }
                            oVar16.s(false);
                            boolean z413 = z313;
                            h0.b(q1Var2, z317, z413, zBooleanValue117, cVar117, aVar118, cVar118, aVar119, jLongValue117, jLongValue118, j112, z316, z3111, o3Var14, zBooleanValue118, (kg.a) objM15, oVar16, 0);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, ((i214 >> 12) & 14) | 24576 | i19 | (i214 & 896));
                str5 = str1111;
                num5 = num18;
                z26 = z22;
                z27 = z312;
            } else {
                o0Var3 = o0Var2;
            }
            objM2 = new g0(z23, l2Var, null, r11);
            oVar2.i0(objM2);
            oVar2.s(r11);
            l0.p.h(boolValueOf19, (kg.e) objM2, oVar2);
            l0.o0 o0Var17 = o0Var3;
            l lVarB14 = k.b(q1Var.f21090c, q1Var.f21088a, z16, zE7, q1Var.b(), z2);
            arrayListA0 = wf.m.A0(lVarB14.f21017b, lVarB14.f21016a);
            if (arrayListA0.isEmpty()) {
                size = arrayListA0.size();
                i20 = 0;
                while (true) {
                    if (i20 < size) {
                        z24 = false;
                        break;
                    }
                    obj = arrayListA0.get(i20);
                    i20++;
                    if (q1Var.f21090c.containsKey((String) obj)) {
                        z24 = true;
                        break;
                    }
                }
            } else {
                z24 = false;
                break;
            }
            Boolean boolValueOf111 = Boolean.valueOf(z24);
            oVar2.W(-1633490746);
            zH2 = oVar2.h(z24) | oVar2.i(l2Var);
            objM3 = oVar2.M();
            if (zH2) {
                objM3 = new g0(z24, l2Var, null, 1);
                oVar2.i0(objM3);
            } else {
                objM3 = new g0(z24, l2Var, null, 1);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            l0.p.h(boolValueOf111, (kg.e) objM3, oVar2);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                z25 = false;
                oVar2.W(354304388);
            } else {
                z25 = false;
                oVar2.W(354304388);
            }
            oVar2.s(z25);
            final boolean z2118 = z16;
            final l2 l2Var15 = l2Var;
            final boolean z313 = z12;
            int i215 = i18;
            final Integer num19 = num4;
            String str1112 = str4;
            d(str1112, z2, onDismiss, null, t0.f.b(oVar, 1034746282, new kg.f() { // from class: ef.o
                /* JADX WARN: Code duplicated, block: B:27:0x009d  */
                /* JADX WARN: Code duplicated, block: B:33:0x0117  */
                /* JADX WARN: Code duplicated, block: B:37:0x0144  */
                /* JADX WARN: Code duplicated, block: B:41:0x0169  */
                /* JADX WARN: Code duplicated, block: B:45:0x018a  */
                /* JADX WARN: Code duplicated, block: B:50:0x01b8  */
                /* JADX WARN: Code duplicated, block: B:54:0x01ed  */
                @Override // kg.f
                public final Object invoke(Object obj2, Object obj3, Object obj4) throws Throwable {
                    boolean z314;
                    boolean z315;
                    boolean z316;
                    boolean zI15;
                    Object objM11;
                    boolean zI16;
                    Object objM12;
                    boolean zI17;
                    Object objM13;
                    boolean zI18;
                    Object objM14;
                    boolean z317;
                    boolean zI19;
                    Object objM15;
                    Object objI;
                    boolean z318 = z2;
                    Integer num110 = num19;
                    q1 q1Var2 = q1Var;
                    boolean z319 = z2118;
                    l2 l2Var16 = l2Var15;
                    Activity activity8 = activity7;
                    kg.a aVar = onDismiss;
                    z1 z1Var3 = z1Var2;
                    boolean z3110 = z22;
                    boolean z3111 = z313;
                    boolean z3112 = zE7;
                    Context context2 = context;
                    h2 h2Var = t0VarY16;
                    h2 h2Var2 = t0VarX13;
                    h2 h2Var3 = t0VarX14;
                    l0.t0 t0Var2 = t0VarY15;
                    l0.t0 t0Var3 = t0Var;
                    x.t PurchaseOptionsShell = (x.t) obj2;
                    l0.o oVar16 = (l0.o) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    l0.o0 o0Var18 = l0.k.f26310a;
                    kotlin.jvm.internal.m.f(PurchaseOptionsShell, "$this$PurchaseOptionsShell");
                    if ((iIntValue & 17) == 16 && oVar16.E()) {
                        oVar16.Q();
                    } else {
                        if (!z318 || num110 == null) {
                            z314 = z319;
                            z315 = z3110;
                            z316 = z3111;
                            oVar16.W(1146539960);
                            oVar16.s(false);
                        } else {
                            oVar16.W(-2041233905);
                            int iIntValue2 = num110.intValue();
                            Object[] objArr = {num110};
                            try {
                                Context context3 = qf.c.f30553c;
                                kotlin.jvm.internal.m.c(context3);
                                z314 = z319;
                                try {
                                    Resources resources = context3.getResources();
                                    z315 = z3110;
                                    z316 = z3111;
                                    try {
                                        objI = resources.getQuantityString(R.plurals.n_slot_limit, iIntValue2, Arrays.copyOf(objArr, 1));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        objI = n5.i(th);
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    z315 = z3110;
                                    z316 = z3111;
                                    objI = n5.i(th);
                                    if (vf.i.b(objI) != null) {
                                        Object[] objArrCopyOf14 = Arrays.copyOf(objArr, 1);
                                        objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf14, objArrCopyOf14.length));
                                    }
                                    a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar16.l(d7.f24060a)).f24017l, oVar16, 384, 0, 65530);
                                    oVar16.s(false);
                                    boolean zBooleanValue117 = ((Boolean) h2Var.getValue()).booleanValue();
                                    oVar16.W(-1633490746);
                                    zI15 = oVar16.i(l2Var16) | oVar16.i(activity8);
                                    objM11 = oVar16.M();
                                    if (zI15) {
                                        objM11 = new c0(l2Var16, activity8, 0);
                                        oVar16.i0(objM11);
                                    } else {
                                        objM11 = new c0(l2Var16, activity8, 0);
                                        oVar16.i0(objM11);
                                    }
                                    kg.c cVar117 = (kg.c) objM11;
                                    oVar16.s(false);
                                    oVar16.W(-1746271574);
                                    zI16 = oVar16.i(activity8) | oVar16.i(l2Var16) | oVar16.g(aVar);
                                    objM12 = oVar16.M();
                                    if (zI16) {
                                        objM12 = new af.r0(11, activity8, aVar, l2Var16);
                                        oVar16.i0(objM12);
                                    } else {
                                        objM12 = new af.r0(11, activity8, aVar, l2Var16);
                                        oVar16.i0(objM12);
                                    }
                                    kg.a aVar118 = (kg.a) objM12;
                                    oVar16.s(false);
                                    oVar16.W(-1633490746);
                                    zI17 = oVar16.i(z1Var3) | oVar16.i(activity8);
                                    objM13 = oVar16.M();
                                    if (zI17) {
                                        objM13 = new d0(z1Var3, activity8, 0);
                                        oVar16.i0(objM13);
                                    } else {
                                        objM13 = new d0(z1Var3, activity8, 0);
                                        oVar16.i0(objM13);
                                    }
                                    kg.c cVar118 = (kg.c) objM13;
                                    oVar16.s(false);
                                    oVar16.W(5004770);
                                    zI18 = oVar16.i(z1Var3);
                                    objM14 = oVar16.M();
                                    if (zI18) {
                                        objM14 = new e0(z1Var3, 0);
                                        oVar16.i0(objM14);
                                    } else {
                                        objM14 = new e0(z1Var3, 0);
                                        oVar16.i0(objM14);
                                    }
                                    kg.a aVar119 = (kg.a) objM14;
                                    oVar16.s(false);
                                    long jLongValue117 = ((Number) h2Var2.getValue()).longValue();
                                    long jLongValue118 = ((Number) h2Var3.getValue()).longValue();
                                    long j112 = l2Var16.f22559b.f34327i;
                                    if (z315) {
                                        z317 = false;
                                    } else {
                                        z317 = false;
                                    }
                                    o3 o3Var14 = (o3) t0Var2.getValue();
                                    boolean zBooleanValue118 = ((Boolean) t0Var3.getValue()).booleanValue();
                                    oVar16.W(-1746271574);
                                    zI19 = oVar16.i(l2Var16) | oVar16.i(activity8) | oVar16.i(context2);
                                    objM15 = oVar16.M();
                                    if (zI19) {
                                        objM15 = new p(l2Var16, activity8, context2, 0);
                                        oVar16.i0(objM15);
                                    } else {
                                        objM15 = new p(l2Var16, activity8, context2, 0);
                                        oVar16.i0(objM15);
                                    }
                                    oVar16.s(false);
                                    boolean z413 = z314;
                                    h0.b(q1Var2, z318, z413, zBooleanValue117, cVar117, aVar118, cVar118, aVar119, jLongValue117, jLongValue118, j112, z317, z3112, o3Var14, zBooleanValue118, (kg.a) objM15, oVar16, 0);
                                    return vf.r.f34459a;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                z314 = z319;
                            }
                            if (vf.i.b(objI) != null) {
                                Object[] objArrCopyOf15 = Arrays.copyOf(objArr, 1);
                                objI = String.format("Your plan allows %1$d servers. Add a permanent slot or activate Premium to unlock more. Your saved worlds stay safe.", Arrays.copyOf(objArrCopyOf15, objArrCopyOf15.length));
                            }
                            a7.b((String) objI, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar16.l(d7.f24060a)).f24017l, oVar16, 384, 0, 65530);
                            oVar16.s(false);
                        }
                        boolean zBooleanValue119 = ((Boolean) h2Var.getValue()).booleanValue();
                        oVar16.W(-1633490746);
                        zI15 = oVar16.i(l2Var16) | oVar16.i(activity8);
                        objM11 = oVar16.M();
                        if (zI15 || objM11 == o0Var18) {
                            objM11 = new c0(l2Var16, activity8, 0);
                            oVar16.i0(objM11);
                        }
                        kg.c cVar119 = (kg.c) objM11;
                        oVar16.s(false);
                        oVar16.W(-1746271574);
                        zI16 = oVar16.i(activity8) | oVar16.i(l2Var16) | oVar16.g(aVar);
                        objM12 = oVar16.M();
                        if (zI16 || objM12 == o0Var18) {
                            objM12 = new af.r0(11, activity8, aVar, l2Var16);
                            oVar16.i0(objM12);
                        }
                        kg.a aVar1110 = (kg.a) objM12;
                        oVar16.s(false);
                        oVar16.W(-1633490746);
                        zI17 = oVar16.i(z1Var3) | oVar16.i(activity8);
                        objM13 = oVar16.M();
                        if (zI17 || objM13 == o0Var18) {
                            objM13 = new d0(z1Var3, activity8, 0);
                            oVar16.i0(objM13);
                        }
                        kg.c cVar1110 = (kg.c) objM13;
                        oVar16.s(false);
                        oVar16.W(5004770);
                        zI18 = oVar16.i(z1Var3);
                        objM14 = oVar16.M();
                        if (zI18 || objM14 == o0Var18) {
                            objM14 = new e0(z1Var3, 0);
                            oVar16.i0(objM14);
                        }
                        kg.a aVar1111 = (kg.a) objM14;
                        oVar16.s(false);
                        long jLongValue119 = ((Number) h2Var2.getValue()).longValue();
                        long jLongValue1110 = ((Number) h2Var3.getValue()).longValue();
                        long j113 = l2Var16.f22559b.f34327i;
                        if (z315 || z316) {
                            z317 = false;
                        } else {
                            z317 = true;
                        }
                        o3 o3Var15 = (o3) t0Var2.getValue();
                        boolean zBooleanValue1110 = ((Boolean) t0Var3.getValue()).booleanValue();
                        oVar16.W(-1746271574);
                        zI19 = oVar16.i(l2Var16) | oVar16.i(activity8) | oVar16.i(context2);
                        objM15 = oVar16.M();
                        if (zI19 || objM15 == o0Var18) {
                            objM15 = new p(l2Var16, activity8, context2, 0);
                            oVar16.i0(objM15);
                        }
                        oVar16.s(false);
                        boolean z414 = z314;
                        h0.b(q1Var2, z318, z414, zBooleanValue119, cVar119, aVar1110, cVar1110, aVar1111, jLongValue119, jLongValue1110, j113, z317, z3112, o3Var15, zBooleanValue1110, (kg.a) objM15, oVar16, 0);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, ((i215 >> 12) & 14) | 24576 | i19 | (i215 & 896));
            str5 = str1112;
            num5 = num19;
            z26 = z22;
            z27 = z313;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.w
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    h0.c(server, z2, onDismiss, num5, str5, z26, z27, z1Var2, (l0.o) obj2, l0.p.X(i4 | 1), i10);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void d(final String str, final boolean z2, final kg.a onDismiss, u.n1 n1Var, final t0.a aVar, l0.o oVar, final int i4) throws Throwable {
        int i10;
        int i11;
        u.n1 n1VarL;
        final u.n1 n1Var2;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(-601419910);
        if ((i4 & 6) == 0) {
            i10 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.h(z2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i10 |= oVar.i(onDismiss) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i10 |= 1024;
        }
        if ((i4 & 24576) == 0) {
            i10 |= oVar.i(aVar) ? 16384 : 8192;
        }
        if ((i10 & 9363) == 9362 && oVar.E()) {
            oVar.Q();
            n1Var2 = n1Var;
        } else {
            oVar.S();
            if ((i4 & 1) == 0 || oVar.C()) {
                i11 = i10 & (-7169);
                n1VarL = a2.l(oVar);
            } else {
                oVar.Q();
                i11 = i10 & (-7169);
                n1VarL = n1Var;
            }
            oVar.t();
            j0.w.a(onDismiss, t0.f.b(oVar, 1192473650, new af.y0(5, onDismiss)), null, null, null, t0.f.b(oVar, -1140584018, new a0(str, z2)), t0.f.b(oVar, 1497377037, new af.a1(9, n1VarL, aVar)), of.h0.a(22), of.k.f28724a, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, ((i11 >> 6) & 14) | 102432816, 0, 15900);
            n1Var2 = n1VarL;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: ef.b0
                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    h0.d(str, z2, onDismiss, n1Var2, aVar, (l0.o) obj, l0.p.X(i4 | 1));
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void e(long j, t0.a aVar, l0.o oVar, int i4, int i10) {
        long j10;
        int i11;
        long j11;
        oVar.X(702413307);
        int i12 = i10 & 1;
        if (i12 != 0) {
            i11 = i4 | 6;
            j10 = j;
        } else if ((i4 & 6) == 0) {
            j10 = j;
            i11 = i4 | (oVar.f(j10) ? 4 : 2);
        } else {
            j10 = j;
            i11 = i4;
        }
        if ((i11 & 19) == 18 && oVar.E()) {
            oVar.Q();
            j11 = j10;
        } else {
            long j12 = i12 != 0 ? of.k.f28729f : j10;
            k6.a(androidx.compose.foundation.layout.c.f1153a, of.h0.a(20), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.18f, j12)), t0.f.b(oVar, 39973526, new v(aVar, 0, j12)), oVar, 12583302, 56);
            j11 = j12;
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new x(j11, aVar, i4, i10, 0);
        }
    }

    public static final void f(q1 q1Var, kg.a aVar, l0.o oVar, int i4) {
        int i10;
        l0.o oVar2;
        oVar.X(-662889878);
        if ((i4 & 6) == 0) {
            i10 = (oVar.i(q1Var) ? 4 : 2) | i4;
        } else {
            i10 = i4;
        }
        if ((i4 & 48) == 0) {
            i10 |= oVar.i(aVar) ? 32 : 16;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            oVar2 = oVar;
            e(of.k.A, t0.f.b(oVar, -1315133254, new y(q1Var, aVar, 0)), oVar2, 54, 0);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z(q1Var, i4, 0, aVar);
        }
    }
}

package lf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ii;
import cf.nj;
import cf.pj;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f27219a = d1.h0.d(4284790262L);

    /* JADX WARN: Code duplicated, block: B:100:0x012b  */
    /* JADX WARN: Code duplicated, block: B:102:0x012f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0132  */
    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:111:0x0159  */
    /* JADX WARN: Code duplicated, block: B:114:0x017d  */
    /* JADX WARN: Code duplicated, block: B:115:0x017f  */
    /* JADX WARN: Code duplicated, block: B:118:0x0190 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x0192  */
    /* JADX WARN: Code duplicated, block: B:122:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:124:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:132:0x020c  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0084  */
    /* JADX WARN: Code duplicated, block: B:46:0x008c  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00de  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x010a  */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x012b, please report this as an issue */
    public static final void a(final String str, final String str2, final h1.f fVar, final boolean z2, String str3, final String str4, Integer num, String str5, final boolean z8, final kg.a onInfo, final kg.a onClick, l0.o oVar, final int i4, final int i10, final int i11) {
        int i12;
        String str6;
        String str7;
        int i13;
        Integer num2;
        int i14;
        int i15;
        int i16;
        int i17;
        final Integer num3;
        final int iA;
        Object objM;
        Object obj;
        a0.f fVar2;
        boolean z10;
        boolean zE;
        Object objM2;
        long jC;
        long j;
        final String str8;
        final Integer num4;
        final String str9;
        l0.i1 i1VarW;
        int i18;
        int i19;
        int i20;
        int i21;
        kotlin.jvm.internal.m.f(onInfo, "onInfo");
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar.X(-1725684746);
        if ((i4 & 6) == 0) {
            i12 = (oVar.g(str) ? 4 : 2) | i4;
        } else {
            i12 = i4;
        }
        if ((i4 & 48) == 0) {
            i12 |= oVar.g(str2) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i12 |= oVar.g(fVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i12 |= oVar.h(z2) ? 2048 : 1024;
        }
        int i22 = i11 & 16;
        if (i22 == 0) {
            if ((i4 & 24576) == 0) {
                str6 = str3;
                i12 |= oVar.g(str6) ? 16384 : 8192;
            }
            if ((196608 & i4) == 0) {
                str7 = str4;
                if (oVar.g(str7)) {
                    i21 = 131072;
                } else {
                    i21 = 65536;
                }
                i12 |= i21;
            } else {
                str7 = str4;
            }
            i13 = i11 & 64;
            if (i13 != 0) {
                i12 |= 1572864;
                num2 = num;
            } else {
                num2 = num;
                if ((i4 & 1572864) == 0) {
                    if (oVar.g(num2)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i12 |= i14;
                }
            }
            i15 = i11 & 128;
            if (i15 != 0) {
                i12 |= 12582912;
            } else if ((i4 & 12582912) == 0) {
                if (oVar.g(str5)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i12 |= i16;
            }
            if ((i4 & 100663296) == 0) {
                if (oVar.h(z8)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i12 |= i20;
            }
            if ((i4 & 805306368) == 0) {
                if (oVar.i(onInfo)) {
                    i19 = 536870912;
                } else {
                    i19 = 268435456;
                }
                i12 |= i19;
            }
            if ((i10 & 6) == 0) {
                if (oVar.i(onClick)) {
                    i18 = 4;
                } else {
                    i18 = 2;
                }
                i17 = i10 | i18;
            } else {
                i17 = i10;
            }
            if ((i12 & 306783379) != 306783378 && (i17 & 3) == 2 && oVar.E()) {
                oVar.Q();
                str9 = str5;
                num4 = num2;
                str8 = str6;
            } else {
                if (i22 != 0) {
                    str6 = "";
                }
                if (i13 != 0) {
                    num3 = null;
                } else {
                    num3 = num2;
                }
                String str10 = i15 == 0 ? str5 : "";
                final jf.i iVar = (jf.i) oVar.l(jf.o.f25047a);
                iA = iVar.a(220);
                oVar.W(1849434622);
                objM = oVar.M();
                final String str11 = str10;
                obj = l0.k.f26310a;
                if (objM == obj) {
                    objM = new a0.f();
                    oVar.i0(objM);
                }
                fVar2 = (a0.f) objM;
                oVar.s(false);
                Boolean boolValueOf = Boolean.valueOf(z8);
                oVar.W(-1746271574);
                if ((i12 & 234881024) == 67108864) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zE = z10 | oVar.e(iA) | oVar.i(fVar2);
                objM2 = oVar.M();
                if (zE || objM2 == obj) {
                    objM2 = new m0(z8, iA, fVar2, (ag.c) null);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                l0.p.h(boolValueOf, (kg.e) objM2, oVar);
                d1.m0 m0VarA = of.h0.a(14);
                if (z2) {
                    jC = d1.u.c(0.07f, q6.f27456a);
                } else {
                    jC = of.k.f28724a;
                }
                long j10 = jC;
                long j11 = of.k.f28742t;
                float f10 = 1;
                if (z2) {
                    j = q6.f27456a;
                } else {
                    j = of.k.f28727d;
                }
                final String str12 = str7;
                final String str13 = str6;
                j0.k6.a(androidx.compose.foundation.relocation.a.a(androidx.compose.foundation.layout.c.f1153a, fVar2), m0VarA, j10, j11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(f10, j), t0.f.b(oVar, -905069999, new kg.e() { // from class: lf.j0
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v1 */
                    /* JADX WARN: Type inference failed for: r0v10 */
                    /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) throws Throwable {
                        x0.e eVar;
                        s1.h hVar;
                        s1.h hVar2;
                        String str14;
                        s1.h hVar3;
                        Integer num5;
                        x.b bVar;
                        boolean z11;
                        ?? r7;
                        x0.l lVar;
                        j0 j0Var;
                        l0.o oVar2;
                        x0.l lVar2;
                        int i23;
                        l0.o oVar3;
                        String str15;
                        String strConcat;
                        boolean z12;
                        l0.o oVar4;
                        l0.o oVar5 = (l0.o) obj2;
                        if ((((Integer) obj3).intValue() & 3) == 2 && oVar5.E()) {
                            oVar5.Q();
                        } else {
                            oVar5.W(-483455358);
                            x.b bVar2 = x.i.f35176c;
                            x0.e eVar2 = x0.b.H;
                            q1.h0 h0VarA = x.s.a(bVar2, eVar2, oVar5);
                            oVar5.W(-1323940314);
                            int i24 = oVar5.P;
                            l0.e1 e1VarO = oVar5.o();
                            s1.k.f31854y.getClass();
                            s1.i iVar2 = s1.j.f31843b;
                            x0.l lVar3 = x0.l.f35300a;
                            t0.a aVarH = q1.v0.h(lVar3);
                            oVar5.Z();
                            if (oVar5.O) {
                                oVar5.n(iVar2);
                            } else {
                                oVar5.l0();
                            }
                            s1.h hVar4 = s1.j.f31847f;
                            l0.p.V(h0VarA, hVar4, oVar5);
                            s1.h hVar5 = s1.j.f31846e;
                            l0.p.V(e1VarO, hVar5, oVar5);
                            s1.h hVar6 = s1.j.f31848g;
                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i24))) {
                                l.c.r(i24, oVar5, i24, hVar6);
                            }
                            l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                            x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, new y1.g(0), onClick, 3);
                            oVar5.W(-1633490746);
                            boolean z13 = z2;
                            boolean zH = oVar5.h(z13);
                            String str16 = str12;
                            boolean zG = zH | oVar5.g(str16);
                            Object objM3 = oVar5.M();
                            if (zG || objM3 == l0.k.f26310a) {
                                objM3 = new af.w2(str16, z13, 1);
                                oVar5.i0(objM3);
                            }
                            oVar5.s(false);
                            x0.o oVarI = androidx.compose.foundation.layout.c.i(y1.l.a(oVarF, false, (kg.c) objM3), 56.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                            float f11 = 6;
                            x0.o oVarN = androidx.compose.foundation.layout.a.n(oVarI, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                            x0.f fVar3 = x0.b.F;
                            oVar5.W(693286680);
                            q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar3, oVar5);
                            oVar5.W(-1323940314);
                            int i25 = oVar5.P;
                            l0.e1 e1VarO2 = oVar5.o();
                            t0.a aVarH2 = q1.v0.h(oVarN);
                            oVar5.Z();
                            if (oVar5.O) {
                                oVar5.n(iVar2);
                            } else {
                                oVar5.l0();
                            }
                            l0.p.V(h0VarA2, hVar4, oVar5);
                            l0.p.V(e1VarO2, hVar5, oVar5);
                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i25))) {
                                l.c.r(i25, oVar5, i25, hVar6);
                            }
                            l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                            x0.o oVarO = androidx.compose.foundation.layout.c.o(lVar3, 46);
                            x0.g gVar = x0.b.f35287d;
                            oVar5.W(733328855);
                            q1.h0 h0VarC = x.n.c(gVar, false, oVar5);
                            oVar5.W(-1323940314);
                            int i26 = oVar5.P;
                            l0.e1 e1VarO3 = oVar5.o();
                            t0.a aVarH3 = q1.v0.h(oVarO);
                            oVar5.Z();
                            if (oVar5.O) {
                                oVar5.n(iVar2);
                            } else {
                                oVar5.l0();
                            }
                            l0.p.V(h0VarC, hVar4, oVar5);
                            l0.p.V(e1VarO3, hVar5, oVar5);
                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i26))) {
                                l.c.r(i26, oVar5, i26, hVar6);
                            }
                            l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                            Integer num6 = num3;
                            if (num6 != null) {
                                oVar5.W(307366671);
                                x0.e eVar3 = x0.b.I;
                                oVar5.W(-483455358);
                                q1.h0 h0VarA3 = x.s.a(bVar2, eVar3, oVar5);
                                oVar5.W(-1323940314);
                                int i27 = oVar5.P;
                                l0.e1 e1VarO4 = oVar5.o();
                                t0.a aVarH4 = q1.v0.h(lVar3);
                                oVar5.Z();
                                if (oVar5.O) {
                                    oVar5.n(iVar2);
                                } else {
                                    oVar5.l0();
                                }
                                l0.p.V(h0VarA3, hVar4, oVar5);
                                l0.p.V(e1VarO4, hVar5, oVar5);
                                if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i27))) {
                                    l.c.r(i27, oVar5, i27, hVar6);
                                }
                                l.c.v(oVar5, aVarH4, oVar5, 0, 2058660585);
                                g1.b bVarJ = a.a.j(num6.intValue(), oVar5);
                                String str17 = str11;
                                l0.o oVar6 = oVar5;
                                hVar = hVar5;
                                str14 = str16;
                                hVar2 = hVar6;
                                z11 = z13;
                                f9.f.b(bVarJ, null, androidx.compose.foundation.layout.c.l(lVar3, sg.k.s0(str17) ? 36 : 28), null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar6, 24624, 104);
                                if (sg.k.s0(str17)) {
                                    num5 = 0;
                                    hVar3 = hVar4;
                                    bVar = bVar2;
                                    eVar = eVar2;
                                    z12 = false;
                                    oVar6.W(-1643316510);
                                    oVar6.s(false);
                                    oVar4 = oVar6;
                                } else {
                                    oVar6.W(-1643498139);
                                    num5 = 0;
                                    hVar3 = hVar4;
                                    bVar = bVar2;
                                    eVar = eVar2;
                                    z12 = false;
                                    j0.a7.b(str17, null, d1.h0.d(4294085662L), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, a2.b0.a(of.j0.f28722d, 0L, cf.g1.j(10), null, null, 0L, cf.g1.j(12), null, 16646141), oVar6, 384, 3456, 53242);
                                    l0.o oVar7 = oVar6;
                                    oVar7.s(false);
                                    oVar4 = oVar7;
                                }
                                l.c.w(oVar4, z12, true, z12, z12);
                                oVar4.s(z12);
                                j0Var = this;
                                lVar = lVar3;
                                r7 = z12;
                                oVar2 = oVar4;
                            } else {
                                eVar = eVar2;
                                hVar = hVar5;
                                hVar2 = hVar6;
                                str14 = str16;
                                hVar3 = hVar4;
                                num5 = 0;
                                bVar = bVar2;
                                z11 = z13;
                                r7 = 0;
                                oVar5.W(939292368);
                                lVar = lVar3;
                                j0Var = this;
                                of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 32), z11 ? q6.f27456a : of.k.f28743u, oVar5, 432, 0);
                                l0.o oVar8 = oVar5;
                                oVar8.s(false);
                                oVar2 = oVar8;
                            }
                            l.c.w(oVar2, r7, true, r7, r7);
                            if (1.0f <= 0.0d) {
                                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                            }
                            float f12 = 8;
                            x0.o oVarN2 = androidx.compose.foundation.layout.a.n(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f12, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, 4);
                            oVar2.W(-483455358);
                            q1.h0 h0VarA4 = x.s.a(bVar, eVar, oVar2);
                            oVar2.W(-1323940314);
                            int i28 = oVar2.P;
                            l0.e1 e1VarO5 = oVar2.o();
                            t0.a aVarH5 = q1.v0.h(oVarN2);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(iVar2);
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(h0VarA4, hVar3, oVar2);
                            l0.p.V(e1VarO5, hVar, oVar2);
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i28))) {
                                l.c.r(i28, oVar2, i28, hVar2);
                            }
                            l.c.v(oVar2, aVarH5, oVar2, num5, 2058660585);
                            a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                            long j12 = of.k.f28742t;
                            l0.o oVar9 = oVar2;
                            String str18 = str;
                            n0.c(str18, b0Var, j12, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar9, 384, 24);
                            l0.o oVar10 = oVar9;
                            String str19 = str13;
                            if (sg.k.s0(str19)) {
                                lVar2 = lVar;
                                i23 = 2;
                                oVar10.W(-932368383);
                                oVar10.s(r7);
                                oVar3 = oVar10;
                            } else {
                                oVar10.W(-932821975);
                                d1.m0 m0VarA2 = of.h0.a(f11);
                                long j13 = q6.f27456a;
                                lVar2 = lVar;
                                i23 = 2;
                                j0.k6.a(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), m0VarA2, d1.u.c(0.12f, j13), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.45f, j13)), t0.f.b(oVar10, 1246990603, new af.g0(str19, 16)), oVar10, 14156166, 56);
                                l0.o oVar11 = oVar10;
                                oVar11.s(r7);
                                oVar3 = oVar11;
                            }
                            l.c.w(oVar3, r7, true, r7, r7);
                            String strB = qf.c.b(new Object[]{str18}, R.string.kinds_info, "More information: %1$s");
                            if (str14.length() > 0) {
                                str15 = str14;
                                strConcat = str15.concat("_info");
                            } else {
                                str15 = str14;
                                strConcat = "";
                            }
                            String str20 = strConcat;
                            boolean z14 = z8;
                            n0.b(strB, z14, str20, onInfo, oVar3, 0);
                            l0.o oVar12 = oVar3;
                            of.f0.g(cf.n5.l(), null, androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11), 20), z11 ? q6.f27456a : of.k.f28743u, oVar12, 432, 0);
                            l.c.w(oVar12, r7, true, r7, r7);
                            int i29 = iA;
                            androidx.compose.animation.a.b(x.t.f35249a, z14, null, s.x.b(t.c.p(i29, r7, null, 6), i23).a(s.x.a(t.c.p(i29, r7, null, 6), 14)), s.x.c(t.c.p(iVar.a(140), r7, null, 6), i23).a(s.x.d(t.c.p(i29, r7, null, 6), 14)), null, t0.f.b(oVar12, -1405297853, new af.t0(3, str15, str2)), oVar12, 1572870, 18);
                            l.c.w(oVar12, r7, true, r7, r7);
                        }
                        return vf.r.f34459a;
                    }
                }), oVar, 12585984, 48);
                str8 = str13;
                num4 = num3;
                str9 = str11;
            }
            i1VarW = oVar.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new kg.e() { // from class: lf.k0
                    @Override // kg.e
                    public final Object invoke(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        int iX = l0.p.X(i4 | 1);
                        int iX2 = l0.p.X(i10);
                        n0.a(str, str2, fVar, z2, str8, str4, num4, str9, z8, onInfo, onClick, (l0.o) obj2, iX, iX2, i11);
                        return vf.r.f34459a;
                    }
                };
            }
        }
        i12 |= 24576;
        str6 = str3;
        if ((196608 & i4) == 0) {
            str7 = str4;
            if (oVar.g(str7)) {
                i21 = 131072;
            } else {
                i21 = 65536;
            }
            i12 |= i21;
        } else {
            str7 = str4;
        }
        i13 = i11 & 64;
        if (i13 != 0) {
            i12 |= 1572864;
            num2 = num;
        } else {
            num2 = num;
            if ((i4 & 1572864) == 0) {
                if (oVar.g(num2)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i12 |= i14;
            }
        }
        i15 = i11 & 128;
        if (i15 != 0) {
            i12 |= 12582912;
        } else if ((i4 & 12582912) == 0) {
            if (oVar.g(str5)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i12 |= i16;
        }
        if ((i4 & 100663296) == 0) {
            if (oVar.h(z8)) {
                i20 = 67108864;
            } else {
                i20 = 33554432;
            }
            i12 |= i20;
        }
        if ((i4 & 805306368) == 0) {
            if (oVar.i(onInfo)) {
                i19 = 536870912;
            } else {
                i19 = 268435456;
            }
            i12 |= i19;
        }
        if ((i10 & 6) == 0) {
            if (oVar.i(onClick)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i17 = i10 | i18;
        } else {
            i17 = i10;
        }
        if ((i12 & 306783379) != 306783378) {
            if (i22 != 0) {
                str6 = "";
            }
            if (i13 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i15 == 0) {
            }
            final jf.i iVar2 = (jf.i) oVar.l(jf.o.f25047a);
            iA = iVar2.a(220);
            oVar.W(1849434622);
            objM = oVar.M();
            final String str14 = str10;
            obj = l0.k.f26310a;
            if (objM == obj) {
                objM = new a0.f();
                oVar.i0(objM);
            }
            fVar2 = (a0.f) objM;
            oVar.s(false);
            Boolean boolValueOf2 = Boolean.valueOf(z8);
            oVar.W(-1746271574);
            if ((i12 & 234881024) == 67108864) {
                z10 = true;
            } else {
                z10 = false;
            }
            zE = z10 | oVar.e(iA) | oVar.i(fVar2);
            objM2 = oVar.M();
            if (zE) {
                objM2 = new m0(z8, iA, fVar2, (ag.c) null);
                oVar.i0(objM2);
            } else {
                objM2 = new m0(z8, iA, fVar2, (ag.c) null);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.h(boolValueOf2, (kg.e) objM2, oVar);
            d1.m0 m0VarA2 = of.h0.a(14);
            if (z2) {
                jC = d1.u.c(0.07f, q6.f27456a);
            } else {
                jC = of.k.f28724a;
            }
            long j12 = jC;
            long j13 = of.k.f28742t;
            float f11 = 1;
            if (z2) {
                j = q6.f27456a;
            } else {
                j = of.k.f28727d;
            }
            final String str15 = str7;
            final String str16 = str6;
            j0.k6.a(androidx.compose.foundation.relocation.a.a(androidx.compose.foundation.layout.c.f1153a, fVar2), m0VarA2, j12, j13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(f11, j), t0.f.b(oVar, -905069999, new kg.e() { // from class: lf.j0
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1 */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    x0.e eVar;
                    s1.h hVar;
                    s1.h hVar2;
                    String str17;
                    s1.h hVar3;
                    Integer num5;
                    x.b bVar;
                    boolean z11;
                    ?? r7;
                    x0.l lVar;
                    j0 j0Var;
                    l0.o oVar2;
                    x0.l lVar2;
                    int i23;
                    l0.o oVar3;
                    String str18;
                    String strConcat;
                    boolean z12;
                    l0.o oVar4;
                    l0.o oVar5 = (l0.o) obj2;
                    if ((((Integer) obj3).intValue() & 3) == 2 && oVar5.E()) {
                        oVar5.Q();
                    } else {
                        oVar5.W(-483455358);
                        x.b bVar2 = x.i.f35176c;
                        x0.e eVar2 = x0.b.H;
                        q1.h0 h0VarA = x.s.a(bVar2, eVar2, oVar5);
                        oVar5.W(-1323940314);
                        int i24 = oVar5.P;
                        l0.e1 e1VarO = oVar5.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar3 = s1.j.f31843b;
                        x0.l lVar3 = x0.l.f35300a;
                        t0.a aVarH = q1.v0.h(lVar3);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar3);
                        } else {
                            oVar5.l0();
                        }
                        s1.h hVar4 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar4, oVar5);
                        s1.h hVar5 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar5, oVar5);
                        s1.h hVar6 = s1.j.f31848g;
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i24))) {
                            l.c.r(i24, oVar5, i24, hVar6);
                        }
                        l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                        x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, new y1.g(0), onClick, 3);
                        oVar5.W(-1633490746);
                        boolean z13 = z2;
                        boolean zH = oVar5.h(z13);
                        String str19 = str15;
                        boolean zG = zH | oVar5.g(str19);
                        Object objM3 = oVar5.M();
                        if (zG || objM3 == l0.k.f26310a) {
                            objM3 = new af.w2(str19, z13, 1);
                            oVar5.i0(objM3);
                        }
                        oVar5.s(false);
                        x0.o oVarI = androidx.compose.foundation.layout.c.i(y1.l.a(oVarF, false, (kg.c) objM3), 56.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                        float f12 = 6;
                        x0.o oVarN = androidx.compose.foundation.layout.a.n(oVarI, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                        x0.f fVar3 = x0.b.F;
                        oVar5.W(693286680);
                        q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar3, oVar5);
                        oVar5.W(-1323940314);
                        int i25 = oVar5.P;
                        l0.e1 e1VarO2 = oVar5.o();
                        t0.a aVarH2 = q1.v0.h(oVarN);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar3);
                        } else {
                            oVar5.l0();
                        }
                        l0.p.V(h0VarA2, hVar4, oVar5);
                        l0.p.V(e1VarO2, hVar5, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i25))) {
                            l.c.r(i25, oVar5, i25, hVar6);
                        }
                        l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                        x0.o oVarO = androidx.compose.foundation.layout.c.o(lVar3, 46);
                        x0.g gVar = x0.b.f35287d;
                        oVar5.W(733328855);
                        q1.h0 h0VarC = x.n.c(gVar, false, oVar5);
                        oVar5.W(-1323940314);
                        int i26 = oVar5.P;
                        l0.e1 e1VarO3 = oVar5.o();
                        t0.a aVarH3 = q1.v0.h(oVarO);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar3);
                        } else {
                            oVar5.l0();
                        }
                        l0.p.V(h0VarC, hVar4, oVar5);
                        l0.p.V(e1VarO3, hVar5, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i26))) {
                            l.c.r(i26, oVar5, i26, hVar6);
                        }
                        l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                        Integer num6 = num3;
                        if (num6 != null) {
                            oVar5.W(307366671);
                            x0.e eVar3 = x0.b.I;
                            oVar5.W(-483455358);
                            q1.h0 h0VarA3 = x.s.a(bVar2, eVar3, oVar5);
                            oVar5.W(-1323940314);
                            int i27 = oVar5.P;
                            l0.e1 e1VarO4 = oVar5.o();
                            t0.a aVarH4 = q1.v0.h(lVar3);
                            oVar5.Z();
                            if (oVar5.O) {
                                oVar5.n(iVar3);
                            } else {
                                oVar5.l0();
                            }
                            l0.p.V(h0VarA3, hVar4, oVar5);
                            l0.p.V(e1VarO4, hVar5, oVar5);
                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i27))) {
                                l.c.r(i27, oVar5, i27, hVar6);
                            }
                            l.c.v(oVar5, aVarH4, oVar5, 0, 2058660585);
                            g1.b bVarJ = a.a.j(num6.intValue(), oVar5);
                            String str110 = str14;
                            l0.o oVar6 = oVar5;
                            hVar = hVar5;
                            str17 = str19;
                            hVar2 = hVar6;
                            z11 = z13;
                            f9.f.b(bVarJ, null, androidx.compose.foundation.layout.c.l(lVar3, sg.k.s0(str110) ? 36 : 28), null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar6, 24624, 104);
                            if (sg.k.s0(str110)) {
                                num5 = 0;
                                hVar3 = hVar4;
                                bVar = bVar2;
                                eVar = eVar2;
                                z12 = false;
                                oVar6.W(-1643316510);
                                oVar6.s(false);
                                oVar4 = oVar6;
                            } else {
                                oVar6.W(-1643498139);
                                num5 = 0;
                                hVar3 = hVar4;
                                bVar = bVar2;
                                eVar = eVar2;
                                z12 = false;
                                j0.a7.b(str110, null, d1.h0.d(4294085662L), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, a2.b0.a(of.j0.f28722d, 0L, cf.g1.j(10), null, null, 0L, cf.g1.j(12), null, 16646141), oVar6, 384, 3456, 53242);
                                l0.o oVar7 = oVar6;
                                oVar7.s(false);
                                oVar4 = oVar7;
                            }
                            l.c.w(oVar4, z12, true, z12, z12);
                            oVar4.s(z12);
                            j0Var = this;
                            lVar = lVar3;
                            r7 = z12;
                            oVar2 = oVar4;
                        } else {
                            eVar = eVar2;
                            hVar = hVar5;
                            hVar2 = hVar6;
                            str17 = str19;
                            hVar3 = hVar4;
                            num5 = 0;
                            bVar = bVar2;
                            z11 = z13;
                            r7 = 0;
                            oVar5.W(939292368);
                            lVar = lVar3;
                            j0Var = this;
                            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 32), z11 ? q6.f27456a : of.k.f28743u, oVar5, 432, 0);
                            l0.o oVar8 = oVar5;
                            oVar8.s(false);
                            oVar2 = oVar8;
                        }
                        l.c.w(oVar2, r7, true, r7, r7);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        float f13 = 8;
                        x0.o oVarN2 = androidx.compose.foundation.layout.a.n(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f13, f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f12, 4);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA4 = x.s.a(bVar, eVar, oVar2);
                        oVar2.W(-1323940314);
                        int i28 = oVar2.P;
                        l0.e1 e1VarO5 = oVar2.o();
                        t0.a aVarH5 = q1.v0.h(oVarN2);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar3);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA4, hVar3, oVar2);
                        l0.p.V(e1VarO5, hVar, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i28))) {
                            l.c.r(i28, oVar2, i28, hVar2);
                        }
                        l.c.v(oVar2, aVarH5, oVar2, num5, 2058660585);
                        a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                        long j14 = of.k.f28742t;
                        l0.o oVar9 = oVar2;
                        String str111 = str;
                        n0.c(str111, b0Var, j14, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar9, 384, 24);
                        l0.o oVar10 = oVar9;
                        String str112 = str16;
                        if (sg.k.s0(str112)) {
                            lVar2 = lVar;
                            i23 = 2;
                            oVar10.W(-932368383);
                            oVar10.s(r7);
                            oVar3 = oVar10;
                        } else {
                            oVar10.W(-932821975);
                            d1.m0 m0VarA3 = of.h0.a(f12);
                            long j15 = q6.f27456a;
                            lVar2 = lVar;
                            i23 = 2;
                            j0.k6.a(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), m0VarA3, d1.u.c(0.12f, j15), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.45f, j15)), t0.f.b(oVar10, 1246990603, new af.g0(str112, 16)), oVar10, 14156166, 56);
                            l0.o oVar11 = oVar10;
                            oVar11.s(r7);
                            oVar3 = oVar11;
                        }
                        l.c.w(oVar3, r7, true, r7, r7);
                        String strB = qf.c.b(new Object[]{str111}, R.string.kinds_info, "More information: %1$s");
                        if (str17.length() > 0) {
                            str18 = str17;
                            strConcat = str18.concat("_info");
                        } else {
                            str18 = str17;
                            strConcat = "";
                        }
                        String str20 = strConcat;
                        boolean z14 = z8;
                        n0.b(strB, z14, str20, onInfo, oVar3, 0);
                        l0.o oVar12 = oVar3;
                        of.f0.g(cf.n5.l(), null, androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11), 20), z11 ? q6.f27456a : of.k.f28743u, oVar12, 432, 0);
                        l.c.w(oVar12, r7, true, r7, r7);
                        int i29 = iA;
                        androidx.compose.animation.a.b(x.t.f35249a, z14, null, s.x.b(t.c.p(i29, r7, null, 6), i23).a(s.x.a(t.c.p(i29, r7, null, 6), 14)), s.x.c(t.c.p(iVar2.a(140), r7, null, 6), i23).a(s.x.d(t.c.p(i29, r7, null, 6), 14)), null, t0.f.b(oVar12, -1405297853, new af.t0(3, str18, str2)), oVar12, 1572870, 18);
                        l.c.w(oVar12, r7, true, r7, r7);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 12585984, 48);
            str8 = str16;
            num4 = num3;
            str9 = str14;
        } else {
            if (i22 != 0) {
                str6 = "";
            }
            if (i13 != 0) {
                num3 = null;
            } else {
                num3 = num2;
            }
            if (i15 == 0) {
            }
            final jf.i iVar3 = (jf.i) oVar.l(jf.o.f25047a);
            iA = iVar3.a(220);
            oVar.W(1849434622);
            objM = oVar.M();
            final String str17 = str10;
            obj = l0.k.f26310a;
            if (objM == obj) {
                objM = new a0.f();
                oVar.i0(objM);
            }
            fVar2 = (a0.f) objM;
            oVar.s(false);
            Boolean boolValueOf3 = Boolean.valueOf(z8);
            oVar.W(-1746271574);
            if ((i12 & 234881024) == 67108864) {
                z10 = true;
            } else {
                z10 = false;
            }
            zE = z10 | oVar.e(iA) | oVar.i(fVar2);
            objM2 = oVar.M();
            if (zE) {
                objM2 = new m0(z8, iA, fVar2, (ag.c) null);
                oVar.i0(objM2);
            } else {
                objM2 = new m0(z8, iA, fVar2, (ag.c) null);
                oVar.i0(objM2);
            }
            oVar.s(false);
            l0.p.h(boolValueOf3, (kg.e) objM2, oVar);
            d1.m0 m0VarA3 = of.h0.a(14);
            if (z2) {
                jC = d1.u.c(0.07f, q6.f27456a);
            } else {
                jC = of.k.f28724a;
            }
            long j14 = jC;
            long j15 = of.k.f28742t;
            float f12 = 1;
            if (z2) {
                j = q6.f27456a;
            } else {
                j = of.k.f28727d;
            }
            final String str18 = str7;
            final String str19 = str6;
            j0.k6.a(androidx.compose.foundation.relocation.a.a(androidx.compose.foundation.layout.c.f1153a, fVar2), m0VarA3, j14, j15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(f12, j), t0.f.b(oVar, -905069999, new kg.e() { // from class: lf.j0
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v1 */
                /* JADX WARN: Type inference failed for: r0v10 */
                /* JADX WARN: Type inference failed for: r0v2, types: [boolean, int] */
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) throws Throwable {
                    x0.e eVar;
                    s1.h hVar;
                    s1.h hVar2;
                    String str110;
                    s1.h hVar3;
                    Integer num5;
                    x.b bVar;
                    boolean z11;
                    ?? r7;
                    x0.l lVar;
                    j0 j0Var;
                    l0.o oVar2;
                    x0.l lVar2;
                    int i23;
                    l0.o oVar3;
                    String str111;
                    String strConcat;
                    boolean z12;
                    l0.o oVar4;
                    l0.o oVar5 = (l0.o) obj2;
                    if ((((Integer) obj3).intValue() & 3) == 2 && oVar5.E()) {
                        oVar5.Q();
                    } else {
                        oVar5.W(-483455358);
                        x.b bVar2 = x.i.f35176c;
                        x0.e eVar2 = x0.b.H;
                        q1.h0 h0VarA = x.s.a(bVar2, eVar2, oVar5);
                        oVar5.W(-1323940314);
                        int i24 = oVar5.P;
                        l0.e1 e1VarO = oVar5.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar4 = s1.j.f31843b;
                        x0.l lVar3 = x0.l.f35300a;
                        t0.a aVarH = q1.v0.h(lVar3);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar4);
                        } else {
                            oVar5.l0();
                        }
                        s1.h hVar4 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar4, oVar5);
                        s1.h hVar5 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar5, oVar5);
                        s1.h hVar6 = s1.j.f31848g;
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i24))) {
                            l.c.r(i24, oVar5, i24, hVar6);
                        }
                        l.c.v(oVar5, aVarH, oVar5, 0, 2058660585);
                        x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.f1153a, false, null, new y1.g(0), onClick, 3);
                        oVar5.W(-1633490746);
                        boolean z13 = z2;
                        boolean zH = oVar5.h(z13);
                        String str112 = str18;
                        boolean zG = zH | oVar5.g(str112);
                        Object objM3 = oVar5.M();
                        if (zG || objM3 == l0.k.f26310a) {
                            objM3 = new af.w2(str112, z13, 1);
                            oVar5.i0(objM3);
                        }
                        oVar5.s(false);
                        x0.o oVarI = androidx.compose.foundation.layout.c.i(y1.l.a(oVarF, false, (kg.c) objM3), 56.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                        float f13 = 6;
                        x0.o oVarN = androidx.compose.foundation.layout.a.n(oVarI, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 14);
                        x0.f fVar3 = x0.b.F;
                        oVar5.W(693286680);
                        q1.h0 h0VarA2 = x.a1.a(x.i.f35174a, fVar3, oVar5);
                        oVar5.W(-1323940314);
                        int i25 = oVar5.P;
                        l0.e1 e1VarO2 = oVar5.o();
                        t0.a aVarH2 = q1.v0.h(oVarN);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar4);
                        } else {
                            oVar5.l0();
                        }
                        l0.p.V(h0VarA2, hVar4, oVar5);
                        l0.p.V(e1VarO2, hVar5, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i25))) {
                            l.c.r(i25, oVar5, i25, hVar6);
                        }
                        l.c.v(oVar5, aVarH2, oVar5, 0, 2058660585);
                        x0.o oVarO = androidx.compose.foundation.layout.c.o(lVar3, 46);
                        x0.g gVar = x0.b.f35287d;
                        oVar5.W(733328855);
                        q1.h0 h0VarC = x.n.c(gVar, false, oVar5);
                        oVar5.W(-1323940314);
                        int i26 = oVar5.P;
                        l0.e1 e1VarO3 = oVar5.o();
                        t0.a aVarH3 = q1.v0.h(oVarO);
                        oVar5.Z();
                        if (oVar5.O) {
                            oVar5.n(iVar4);
                        } else {
                            oVar5.l0();
                        }
                        l0.p.V(h0VarC, hVar4, oVar5);
                        l0.p.V(e1VarO3, hVar5, oVar5);
                        if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i26))) {
                            l.c.r(i26, oVar5, i26, hVar6);
                        }
                        l.c.v(oVar5, aVarH3, oVar5, 0, 2058660585);
                        Integer num6 = num3;
                        if (num6 != null) {
                            oVar5.W(307366671);
                            x0.e eVar3 = x0.b.I;
                            oVar5.W(-483455358);
                            q1.h0 h0VarA3 = x.s.a(bVar2, eVar3, oVar5);
                            oVar5.W(-1323940314);
                            int i27 = oVar5.P;
                            l0.e1 e1VarO4 = oVar5.o();
                            t0.a aVarH4 = q1.v0.h(lVar3);
                            oVar5.Z();
                            if (oVar5.O) {
                                oVar5.n(iVar4);
                            } else {
                                oVar5.l0();
                            }
                            l0.p.V(h0VarA3, hVar4, oVar5);
                            l0.p.V(e1VarO4, hVar5, oVar5);
                            if (oVar5.O || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(i27))) {
                                l.c.r(i27, oVar5, i27, hVar6);
                            }
                            l.c.v(oVar5, aVarH4, oVar5, 0, 2058660585);
                            g1.b bVarJ = a.a.j(num6.intValue(), oVar5);
                            String str113 = str17;
                            l0.o oVar6 = oVar5;
                            hVar = hVar5;
                            str110 = str112;
                            hVar2 = hVar6;
                            z11 = z13;
                            f9.f.b(bVarJ, null, androidx.compose.foundation.layout.c.l(lVar3, sg.k.s0(str113) ? 36 : 28), null, q1.i.f30187b, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar6, 24624, 104);
                            if (sg.k.s0(str113)) {
                                num5 = 0;
                                hVar3 = hVar4;
                                bVar = bVar2;
                                eVar = eVar2;
                                z12 = false;
                                oVar6.W(-1643316510);
                                oVar6.s(false);
                                oVar4 = oVar6;
                            } else {
                                oVar6.W(-1643498139);
                                num5 = 0;
                                hVar3 = hVar4;
                                bVar = bVar2;
                                eVar = eVar2;
                                z12 = false;
                                j0.a7.b(str113, null, d1.h0.d(4294085662L), 0L, null, null, 0L, null, 0L, 0, false, 1, 0, a2.b0.a(of.j0.f28722d, 0L, cf.g1.j(10), null, null, 0L, cf.g1.j(12), null, 16646141), oVar6, 384, 3456, 53242);
                                l0.o oVar7 = oVar6;
                                oVar7.s(false);
                                oVar4 = oVar7;
                            }
                            l.c.w(oVar4, z12, true, z12, z12);
                            oVar4.s(z12);
                            j0Var = this;
                            lVar = lVar3;
                            r7 = z12;
                            oVar2 = oVar4;
                        } else {
                            eVar = eVar2;
                            hVar = hVar5;
                            hVar2 = hVar6;
                            str110 = str112;
                            hVar3 = hVar4;
                            num5 = 0;
                            bVar = bVar2;
                            z11 = z13;
                            r7 = 0;
                            oVar5.W(939292368);
                            lVar = lVar3;
                            j0Var = this;
                            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 32), z11 ? q6.f27456a : of.k.f28743u, oVar5, 432, 0);
                            l0.o oVar8 = oVar5;
                            oVar8.s(false);
                            oVar2 = oVar8;
                        }
                        l.c.w(oVar2, r7, true, r7, r7);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        float f14 = 8;
                        x0.o oVarN2 = androidx.compose.foundation.layout.a.n(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), f14, f13, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f13, 4);
                        oVar2.W(-483455358);
                        q1.h0 h0VarA4 = x.s.a(bVar, eVar, oVar2);
                        oVar2.W(-1323940314);
                        int i28 = oVar2.P;
                        l0.e1 e1VarO5 = oVar2.o();
                        t0.a aVarH5 = q1.v0.h(oVarN2);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar4);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA4, hVar3, oVar2);
                        l0.p.V(e1VarO5, hVar, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i28))) {
                            l.c.r(i28, oVar2, i28, hVar2);
                        }
                        l.c.v(oVar2, aVarH5, oVar2, num5, 2058660585);
                        a2.b0 b0Var = ((j0.c7) oVar2.l(j0.d7.f24060a)).f24015i;
                        long j16 = of.k.f28742t;
                        l0.o oVar9 = oVar2;
                        String str114 = str;
                        n0.c(str114, b0Var, j16, null, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, oVar9, 384, 24);
                        l0.o oVar10 = oVar9;
                        String str115 = str19;
                        if (sg.k.s0(str115)) {
                            lVar2 = lVar;
                            i23 = 2;
                            oVar10.W(-932368383);
                            oVar10.s(r7);
                            oVar3 = oVar10;
                        } else {
                            oVar10.W(-932821975);
                            d1.m0 m0VarA4 = of.h0.a(f13);
                            long j17 = q6.f27456a;
                            lVar2 = lVar;
                            i23 = 2;
                            j0.k6.a(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), m0VarA4, d1.u.c(0.12f, j17), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.45f, j17)), t0.f.b(oVar10, 1246990603, new af.g0(str115, 16)), oVar10, 14156166, 56);
                            l0.o oVar11 = oVar10;
                            oVar11.s(r7);
                            oVar3 = oVar11;
                        }
                        l.c.w(oVar3, r7, true, r7, r7);
                        String strB = qf.c.b(new Object[]{str114}, R.string.kinds_info, "More information: %1$s");
                        if (str110.length() > 0) {
                            str111 = str110;
                            strConcat = str111.concat("_info");
                        } else {
                            str111 = str110;
                            strConcat = "";
                        }
                        String str20 = strConcat;
                        boolean z14 = z8;
                        n0.b(strB, z14, str20, onInfo, oVar3, 0);
                        l0.o oVar12 = oVar3;
                        of.f0.g(cf.n5.l(), null, androidx.compose.foundation.layout.c.l(androidx.compose.foundation.layout.a.n(lVar2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 11), 20), z11 ? q6.f27456a : of.k.f28743u, oVar12, 432, 0);
                        l.c.w(oVar12, r7, true, r7, r7);
                        int i29 = iA;
                        androidx.compose.animation.a.b(x.t.f35249a, z14, null, s.x.b(t.c.p(i29, r7, null, 6), i23).a(s.x.a(t.c.p(i29, r7, null, 6), 14)), s.x.c(t.c.p(iVar3.a(140), r7, null, 6), i23).a(s.x.d(t.c.p(i29, r7, null, 6), 14)), null, t0.f.b(oVar12, -1405297853, new af.t0(3, str111, str2)), oVar12, 1572870, 18);
                        l.c.w(oVar12, r7, true, r7, r7);
                    }
                    return vf.r.f34459a;
                }
            }), oVar, 12585984, 48);
            str8 = str19;
            num4 = num3;
            str9 = str17;
        }
        i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e() { // from class: lf.k0
                @Override // kg.e
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iX = l0.p.X(i4 | 1);
                    int iX2 = l0.p.X(i10);
                    n0.a(str, str2, fVar, z2, str8, str4, num4, str9, z8, onInfo, onClick, (l0.o) obj2, iX, iX2, i11);
                    return vf.r.f34459a;
                }
            };
        }
    }

    public static final void b(final String str, final boolean z2, final String str2, final kg.a aVar, l0.o oVar, int i4) {
        oVar.X(-1697949851);
        int i10 = i4 | (oVar.g(str) ? 4 : 2) | (oVar.h(z2) ? 32 : 16) | (oVar.g(str2) ? 256 : 128) | (oVar.i(aVar) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
        } else {
            x0.l lVar = x0.l.f35300a;
            x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.foundation.layout.c.l(lVar, 48.0f), false, null, new y1.g(0), aVar, 3);
            oVar.W(-1224400529);
            boolean z8 = ((i10 & 14) == 4) | ((i10 & 112) == 32) | ((i10 & 7168) == 2048) | ((i10 & 896) == 256);
            Object objM = oVar.M();
            if (z8 || objM == l0.k.f26310a) {
                objM = new kg.c() { // from class: lf.l0
                    @Override // kg.c
                    public final Object invoke(Object obj) {
                        y1.j semantics = (y1.j) obj;
                        kotlin.jvm.internal.m.f(semantics, "$this$semantics");
                        y1.s.d(semantics, str);
                        boolean z10 = z2;
                        kg.a aVar2 = aVar;
                        if (z10) {
                            semantics.d(y1.i.f36414r, new y1.a(null, new kf.t(2, aVar2)));
                        } else {
                            semantics.d(y1.i.f36413q, new y1.a(null, new kf.t(3, aVar2)));
                        }
                        String str3 = str2;
                        if (str3.length() > 0) {
                            y1.s.h(semantics, str3);
                        }
                        return vf.r.f34459a;
                    }
                };
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA = y1.l.a(oVarF, false, (kg.c) objM);
            x0.g gVar = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarA);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            d1.m0 m0VarA = of.h0.a(8);
            x0.o oVarL = androidx.compose.foundation.layout.c.l(lVar, 30.0f);
            long j = f27219a;
            x0.o oVarB = androidx.compose.foundation.a.b(oVarL, z2 ? d1.u.c(0.22f, j) : of.k.f28726c, m0VarA);
            float f10 = 1;
            if (!z2) {
                j = of.k.f28727d;
            }
            x0.o oVarD = nj.d(oVarB, f10, j, m0VarA);
            oVar.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar, false, oVar);
            oVar.W(-1323940314);
            int i12 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(oVarD);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC2, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar3);
            }
            aVarH2.invoke(new l0.r1(oVar), oVar, 0);
            oVar.W(2058660585);
            of.f0.g(ii.m(), null, androidx.compose.foundation.layout.c.l(lVar, 24), of.k.f28743u, oVar, 3504, 0);
            l.c.w(oVar, false, true, false, false);
            l.c.w(oVar, false, true, false, false);
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new bf.o2(str, z2, str2, aVar, i4, 4);
        }
    }

    public static final void c(final String str, final a2.b0 style, final long j, x0.o oVar, float f10, l0.o oVar2, final int i4, final int i10) throws Throwable {
        int i11;
        final x0.o oVar3;
        final float f11;
        kotlin.jvm.internal.m.f(style, "style");
        oVar2.X(-116687049);
        int i12 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(style) ? 32 : 16);
        int i13 = i10 & 8;
        if (i13 != 0) {
            i11 = i12 | 3072;
        } else {
            i11 = i12 | (oVar2.g(oVar) ? 2048 : 1024);
        }
        int i14 = i11 | 24576;
        if ((i14 & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
            f11 = f10;
        } else {
            x0.o oVar4 = i13 != 0 ? x0.l.f35300a : oVar;
            final float f12 = 0.8f;
            x0.o oVar5 = oVar4;
            ea.z.a(oVar5, null, t0.f.b(oVar2, -1226188511, new kg.f() { // from class: lf.h0
                @Override // kg.f
                public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
                    a2.b0 b0Var;
                    a2.b0 b0VarA;
                    x.r BoxWithConstraints = (x.r) obj;
                    l0.o oVar6 = (l0.o) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= oVar6.g(BoxWithConstraints) ? 4 : 2;
                    }
                    if ((iIntValue & 19) == 18 && oVar6.E()) {
                        oVar6.Q();
                    } else {
                        a2.z zVarO = cf.c1.o(oVar6);
                        m2.b bVar = (m2.b) oVar6.l(t1.c1.f32534e);
                        int iH = m2.a.h(BoxWithConstraints.f35247b);
                        oVar6.W(-1224400529);
                        String str2 = str;
                        boolean zG = oVar6.g(str2);
                        a2.b0 b0Var2 = style;
                        boolean zG2 = oVar6.g(bVar) | zG | oVar6.g(b0Var2) | oVar6.e(iH) | oVar6.g(zVarO);
                        float f13 = f12;
                        boolean zD = zG2 | oVar6.d(f13);
                        Object objM = oVar6.M();
                        if (zD || objM == l0.k.f26310a) {
                            if (iH == Integer.MAX_VALUE) {
                                b0Var = b0Var2;
                            } else {
                                b0Var = b0Var2;
                                int i15 = (int) (a2.z.a(zVarO, str2, b0Var, 0L, 996).f157c >> 32);
                                if (i15 > iH) {
                                    long j10 = b0Var.f61a.f127b;
                                    float fM = cf.l3.m((iH * 0.98f) / i15, f13, 1.0f);
                                    if (cf.g1.l(j10)) {
                                        throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
                                    }
                                    b0VarA = a2.b0.a(b0Var, 0L, cf.g1.m(m2.n.c(j10) * fM, 1095216660480L & j10), null, null, 0L, 0L, null, 16777213);
                                }
                                oVar6.i0(b0VarA);
                                objM = b0VarA;
                            }
                            b0VarA = b0Var;
                            oVar6.i0(b0VarA);
                            objM = b0VarA;
                        }
                        oVar6.s(false);
                        j0.a7.b(str2, null, j, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, (a2.b0) objM, oVar6, 0, 3504, 51194);
                    }
                    return vf.r.f34459a;
                }
            }), oVar2, ((i14 >> 9) & 14) | 3072, 6);
            oVar3 = oVar5;
            f11 = 0.8f;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new kg.e(str, style, j, oVar3, f11, i4, i10) { // from class: lf.i0

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ String f27022a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ a2.b0 f27023b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ long f27024c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ x0.o f27025d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ float f27026e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ int f27027f;

                {
                    this.f27027f = i10;
                }

                @Override // kg.e
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((Integer) obj2).getClass();
                    int iX = l0.p.X(385);
                    n0.c(this.f27022a, this.f27023b, this.f27024c, this.f27025d, this.f27026e, (l0.o) obj, iX, this.f27027f);
                    return vf.r.f34459a;
                }
            };
        }
    }
}

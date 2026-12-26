package d0;

import af.x2;
import android.graphics.Rect;
import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.foundation.text.modifiers.TextStringSimpleElement;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import cf.l3;
import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import t1.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0 f19266a = new w0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1.a f19267b = new n1.a(1008);

    /* JADX WARN: Code duplicated, block: B:100:0x0192  */
    /* JADX WARN: Code duplicated, block: B:102:0x019e  */
    /* JADX WARN: Code duplicated, block: B:106:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x0208  */
    /* JADX WARN: Code duplicated, block: B:123:0x0245 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:126:0x024a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0283 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:130:0x0285  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:137:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:139:0x02da  */
    /* JADX WARN: Code duplicated, block: B:141:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x0301  */
    /* JADX WARN: Code duplicated, block: B:145:0x030b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0324 A[PHI: r9 r10 r11
      0x0324: PHI (r9v5 java.util.Map) = (r9v4 java.util.Map), (r9v8 java.util.Map) binds: [B:95:0x017d, B:162:0x0324] A[DONT_GENERATE, DONT_INLINE]
      0x0324: PHI (r10v5 int) = (r10v4 int), (r10v8 int) binds: [B:95:0x017d, B:162:0x0324] A[DONT_GENERATE, DONT_INLINE]
      0x0324: PHI (r11v10 e0.h) = (r11v9 e0.h), (r11v13 e0.h) binds: [B:95:0x017d, B:162:0x0324] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:149:0x0380  */
    /* JADX WARN: Code duplicated, block: B:150:0x0389  */
    /* JADX WARN: Code duplicated, block: B:153:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:155:0x03af  */
    /* JADX WARN: Code duplicated, block: B:160:0x03be  */
    /* JADX WARN: Code duplicated, block: B:162:0x0324 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:88:0x0153  */
    /* JADX WARN: Code duplicated, block: B:93:0x016d  */
    /* JADX WARN: Code duplicated, block: B:96:0x017f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0186  */
    public static final void a(a2.g gVar, x0.o oVar, a2.b0 b0Var, kg.c cVar, int i4, boolean z2, int i10, int i11, Map map, l0.o oVar2, int i12, int i13) throws Throwable {
        int i14;
        boolean z8;
        int i15;
        int i16;
        int i17;
        Map map2;
        f0.b1 b1Var;
        l0.o0 o0Var;
        boolean z10;
        e0.h hVar;
        int length;
        List list;
        Map map3;
        int i18;
        int i19;
        s1.i iVar;
        s1.h hVar2;
        Map map4;
        int i20;
        int size;
        int i21;
        a2.e eVar;
        List list2;
        vf.g gVar2;
        Object objM;
        Object obj;
        l0.t0 t0Var;
        boolean zG;
        boolean z11;
        Object obj2;
        boolean z12;
        boolean zG2;
        Object obj3;
        int i22;
        kg.a aVar;
        s1.h hVar3;
        long j;
        long jLongValue;
        boolean zG3;
        Object objM2;
        l0.i1 i1VarW;
        oVar2.X(-1064305212);
        int i23 = (i12 & 14) == 0 ? (oVar2.g(gVar) ? 4 : 2) | i12 : i12;
        if ((i12 & 112) == 0) {
            i23 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i12 & 896) == 0) {
            i23 |= oVar2.g(b0Var) ? 256 : 128;
        }
        if ((i12 & 7168) == 0) {
            i23 |= oVar2.i(cVar) ? 2048 : 1024;
        }
        if ((57344 & i12) == 0) {
            i14 = i4;
            i23 |= oVar2.e(i14) ? 16384 : 8192;
        } else {
            i14 = i4;
        }
        if ((458752 & i12) == 0) {
            z8 = z2;
            i23 |= oVar2.h(z8) ? 131072 : 65536;
        } else {
            z8 = z2;
        }
        if ((3670016 & i12) == 0) {
            i23 |= oVar2.e(i10) ? 1048576 : 524288;
        }
        int i24 = i13 & 128;
        if (i24 == 0) {
            if ((29360128 & i12) == 0) {
                i15 = i11;
                i23 |= oVar2.e(i15) ? 8388608 : 4194304;
            }
            i16 = i13 & 256;
            if (i16 != 0) {
                i23 |= 33554432;
            }
            i17 = i23 | 268435456;
            if ((i13 & 768) != 768 && (i17 & 1533916891) == 306783378 && oVar2.E()) {
                oVar2.Q();
                map4 = map;
                i20 = i15;
            } else {
                if (i24 != 0) {
                    i15 = 1;
                }
                if (i16 != 0) {
                    map2 = wf.u.f35061a;
                } else {
                    map2 = map;
                }
                v(i15, i10);
                b1Var = (f0.b1) oVar2.l(f0.e1.f21297a);
                oVar2.W(959242739);
                o0Var = l0.k.f26310a;
                if (b1Var != null) {
                    j = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21416b;
                    s sVar = new s(b1Var, 0);
                    k kVar = k.f19099c;
                    u0.m mVar = u0.n.f33227a;
                    jLongValue = ((Number) we.c.k(new Object[]{b1Var}, new u0.m(sVar, kVar), new q(b1Var, 1), oVar2, 4)).longValue();
                    Object objValueOf = Long.valueOf(jLongValue);
                    Object uVar = new d1.u(j);
                    oVar2.W(1618982084);
                    zG3 = oVar2.g(objValueOf) | oVar2.g(b1Var) | oVar2.g(uVar);
                    objM2 = oVar2.M();
                    if (zG3 || objM2 == o0Var) {
                        Object hVar4 = new e0.h(jLongValue, b1Var, j);
                        oVar2.i0(hVar4);
                        objM2 = hVar4;
                    }
                    z10 = false;
                    oVar2.s(false);
                    hVar = (e0.h) objM2;
                } else {
                    o0Var = o0Var;
                    z10 = false;
                    hVar = null;
                }
                oVar2.s(z10);
                vf.g gVar3 = j.f19087a;
                length = gVar.f79a.length();
                list = gVar.f82d;
                if (list != null) {
                    size = list.size();
                    i21 = 0;
                    while (true) {
                        if (i21 < size) {
                            eVar = (a2.e) list.get(i21);
                            if (eVar.f72a instanceof String) {
                                list2 = list;
                                if ("androidx.compose.foundation.text.inlineContent".equals(eVar.f75d)) {
                                    if (a2.h.c(0, length, eVar.f73b, eVar.f74c)) {
                                        oVar2.W(959244221);
                                        if (map2 != null || map2.isEmpty()) {
                                            gVar2 = j.f19087a;
                                        } else {
                                            List listA = gVar.a(0, gVar.f79a.length(), "androidx.compose.foundation.text.inlineContent");
                                            ArrayList arrayList = new ArrayList();
                                            ArrayList arrayList2 = new ArrayList();
                                            int size2 = listA.size();
                                            for (int i25 = 0; i25 < size2; i25++) {
                                                if (map2.get(((a2.e) listA.get(i25)).f72a) != null) {
                                                    throw new ClassCastException();
                                                }
                                            }
                                            gVar2 = new vf.g(arrayList, arrayList2);
                                        }
                                        List list3 = (List) gVar2.f34445a;
                                        List list4 = (List) gVar2.f34446b;
                                        oVar2.W(-492369756);
                                        objM = oVar2.M();
                                        obj = objM;
                                        if (objM == o0Var) {
                                            Object objM3 = l0.p.M(null, l0.o0.f26392e);
                                            oVar2.i0(objM3);
                                            obj = objM3;
                                        }
                                        oVar2.s(false);
                                        t0Var = (l0.t0) obj;
                                        x0.o oVarB = androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071);
                                        f2.h hVar5 = (f2.h) oVar2.l(t1.c1.f32537h);
                                        oVar2.W(572128197);
                                        zG = oVar2.g(t0Var);
                                        Object objM4 = oVar2.M();
                                        if (!zG || objM4 == o0Var) {
                                            z11 = false;
                                            Object nVar = new n(t0Var, false ? 1 : 0);
                                            oVar2.i0(nVar);
                                            obj2 = nVar;
                                        } else {
                                            z11 = false;
                                            obj2 = objM4;
                                        }
                                        oVar2.s(z11);
                                        int i26 = i14;
                                        map3 = map2;
                                        int i27 = i15;
                                        z12 = z11;
                                        Object obj4 = o0Var;
                                        x0.o oVarU = u(oVarB, gVar, b0Var, cVar, i26, z8, i10, i27, hVar5, list3, (kg.c) obj2, hVar);
                                        oVar2.W(572128392);
                                        zG2 = oVar2.g(t0Var);
                                        Object objM5 = oVar2.M();
                                        obj3 = objM5;
                                        if (zG2 || objM5 == obj4) {
                                            Object oVar3 = new o(t0Var, z12 ? 1 : 0);
                                            oVar2.i0(oVar3);
                                            obj3 = oVar3;
                                        }
                                        oVar2.s(z12);
                                        b2 b2Var = new b2((kg.a) obj3, z12 ? 1 : 0);
                                        oVar2.W(-1323940314);
                                        i22 = oVar2.P;
                                        l0.e1 e1VarO = oVar2.o();
                                        s1.k.f31854y.getClass();
                                        aVar = s1.j.f31843b;
                                        t0.a aVarH = q1.v0.h(oVarU);
                                        oVar2.Z();
                                        if (oVar2.O) {
                                            oVar2.n(aVar);
                                        } else {
                                            oVar2.l0();
                                        }
                                        l0.p.V(b2Var, s1.j.f31847f, oVar2);
                                        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
                                        hVar3 = s1.j.f31848g;
                                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i22))) {
                                            l.c.r(i22, oVar2, i22, hVar3);
                                        }
                                        l.c.s(z12 ? 1 : 0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
                                        j.a(gVar, list4, oVar2, (i17 & 14) | 64);
                                        l.c.w(oVar2, z12, true, z12, z12);
                                        i18 = i27;
                                    } else {
                                        o0Var = o0Var;
                                    }
                                }
                                i21++;
                                i14 = i4;
                                z8 = z2;
                                map2 = map2;
                                hVar = hVar;
                                i15 = i15;
                                o0Var = o0Var;
                                list = list2;
                                size = size;
                            } else {
                                list2 = list;
                            }
                            i21++;
                            i14 = i4;
                            z8 = z2;
                            map2 = map2;
                            hVar = hVar;
                            i15 = i15;
                            o0Var = o0Var;
                            list = list2;
                            size = size;
                        } else {
                            map3 = map2;
                            oVar2.W(959243362);
                            i18 = i15;
                            x0.o oVarU2 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                            h hVar6 = h.f19073c;
                            oVar2.W(544976794);
                            i19 = oVar2.P;
                            x0.o oVarC = x0.a.c(oVar2, oVarU2);
                            l0.e1 e1VarO2 = oVar2.o();
                            s1.k.f31854y.getClass();
                            iVar = s1.j.f31843b;
                            oVar2.W(1405779621);
                            oVar2.Z();
                            if (oVar2.O) {
                                oVar2.n(new r(0, iVar));
                            } else {
                                oVar2.l0();
                            }
                            l0.p.V(hVar6, s1.j.f31847f, oVar2);
                            l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                            l0.p.V(oVarC, s1.j.f31845d, oVar2);
                            hVar2 = s1.j.f31848g;
                            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i19))) {
                                l.c.r(i19, oVar2, i19, hVar2);
                            }
                            l.c.w(oVar2, true, false, false, false);
                        }
                    }
                } else {
                    map3 = map2;
                    oVar2.W(959243362);
                    i18 = i15;
                    x0.o oVarU3 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                    h hVar7 = h.f19073c;
                    oVar2.W(544976794);
                    i19 = oVar2.P;
                    x0.o oVarC2 = x0.a.c(oVar2, oVarU3);
                    l0.e1 e1VarO3 = oVar2.o();
                    s1.k.f31854y.getClass();
                    iVar = s1.j.f31843b;
                    oVar2.W(1405779621);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(new r(0, iVar));
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(hVar7, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                    l0.p.V(oVarC2, s1.j.f31845d, oVar2);
                    hVar2 = s1.j.f31848g;
                    if (oVar2.O) {
                        l.c.r(i19, oVar2, i19, hVar2);
                    } else {
                        l.c.r(i19, oVar2, i19, hVar2);
                    }
                    l.c.w(oVar2, true, false, false, false);
                }
                map4 = map3;
                i20 = i18;
            }
            i1VarW = oVar2.w();
            if (i1VarW != null) {
                i1VarW.f26296d = new p(gVar, oVar, b0Var, cVar, i4, z2, i10, i20, map4, i12, i13);
            }
        }
        i23 |= 12582912;
        i15 = i11;
        i16 = i13 & 256;
        if (i16 != 0) {
            i23 |= 33554432;
        }
        i17 = i23 | 268435456;
        if ((i13 & 768) != 768) {
            if (i24 != 0) {
                i15 = 1;
            }
            if (i16 != 0) {
                map2 = wf.u.f35061a;
            } else {
                map2 = map;
            }
            v(i15, i10);
            b1Var = (f0.b1) oVar2.l(f0.e1.f21297a);
            oVar2.W(959242739);
            o0Var = l0.k.f26310a;
            if (b1Var != null) {
                j = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21416b;
                s sVar2 = new s(b1Var, 0);
                k kVar2 = k.f19099c;
                u0.m mVar2 = u0.n.f33227a;
                jLongValue = ((Number) we.c.k(new Object[]{b1Var}, new u0.m(sVar2, kVar2), new q(b1Var, 1), oVar2, 4)).longValue();
                Object objValueOf2 = Long.valueOf(jLongValue);
                Object uVar2 = new d1.u(j);
                oVar2.W(1618982084);
                zG3 = oVar2.g(objValueOf2) | oVar2.g(b1Var) | oVar2.g(uVar2);
                objM2 = oVar2.M();
                if (zG3) {
                    Object hVar8 = new e0.h(jLongValue, b1Var, j);
                    oVar2.i0(hVar8);
                    objM2 = hVar8;
                } else {
                    Object hVar9 = new e0.h(jLongValue, b1Var, j);
                    oVar2.i0(hVar9);
                    objM2 = hVar9;
                }
                z10 = false;
                oVar2.s(false);
                hVar = (e0.h) objM2;
            } else {
                o0Var = o0Var;
                z10 = false;
                hVar = null;
            }
            oVar2.s(z10);
            vf.g gVar4 = j.f19087a;
            length = gVar.f79a.length();
            list = gVar.f82d;
            if (list != null) {
                size = list.size();
                i21 = 0;
                while (true) {
                    if (i21 < size) {
                        eVar = (a2.e) list.get(i21);
                        if (eVar.f72a instanceof String) {
                            list2 = list;
                            if ("androidx.compose.foundation.text.inlineContent".equals(eVar.f75d)) {
                                if (a2.h.c(0, length, eVar.f73b, eVar.f74c)) {
                                    oVar2.W(959244221);
                                    if (map2 != null) {
                                        gVar2 = j.f19087a;
                                    } else {
                                        gVar2 = j.f19087a;
                                    }
                                    List list5 = (List) gVar2.f34445a;
                                    List list6 = (List) gVar2.f34446b;
                                    oVar2.W(-492369756);
                                    objM = oVar2.M();
                                    obj = objM;
                                    if (objM == o0Var) {
                                        Object objM6 = l0.p.M(null, l0.o0.f26392e);
                                        oVar2.i0(objM6);
                                        obj = objM6;
                                    }
                                    oVar2.s(false);
                                    t0Var = (l0.t0) obj;
                                    x0.o oVarB2 = androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071);
                                    f2.h hVar10 = (f2.h) oVar2.l(t1.c1.f32537h);
                                    oVar2.W(572128197);
                                    zG = oVar2.g(t0Var);
                                    Object objM7 = oVar2.M();
                                    if (zG) {
                                        z11 = false;
                                        Object nVar2 = new n(t0Var, false ? 1 : 0);
                                        oVar2.i0(nVar2);
                                        obj2 = nVar2;
                                    } else {
                                        z11 = false;
                                        Object nVar3 = new n(t0Var, false ? 1 : 0);
                                        oVar2.i0(nVar3);
                                        obj2 = nVar3;
                                    }
                                    oVar2.s(z11);
                                    int i28 = i14;
                                    map3 = map2;
                                    int i29 = i15;
                                    z12 = z11;
                                    Object obj5 = o0Var;
                                    x0.o oVarU4 = u(oVarB2, gVar, b0Var, cVar, i28, z8, i10, i29, hVar10, list5, (kg.c) obj2, hVar);
                                    oVar2.W(572128392);
                                    zG2 = oVar2.g(t0Var);
                                    Object objM8 = oVar2.M();
                                    obj3 = objM8;
                                    if (zG2) {
                                        Object oVar4 = new o(t0Var, z12 ? 1 : 0);
                                        oVar2.i0(oVar4);
                                        obj3 = oVar4;
                                    } else {
                                        Object oVar5 = new o(t0Var, z12 ? 1 : 0);
                                        oVar2.i0(oVar5);
                                        obj3 = oVar5;
                                    }
                                    oVar2.s(z12);
                                    b2 b2Var2 = new b2((kg.a) obj3, z12 ? 1 : 0);
                                    oVar2.W(-1323940314);
                                    i22 = oVar2.P;
                                    l0.e1 e1VarO4 = oVar2.o();
                                    s1.k.f31854y.getClass();
                                    aVar = s1.j.f31843b;
                                    t0.a aVarH2 = q1.v0.h(oVarU4);
                                    oVar2.Z();
                                    if (oVar2.O) {
                                        oVar2.n(aVar);
                                    } else {
                                        oVar2.l0();
                                    }
                                    l0.p.V(b2Var2, s1.j.f31847f, oVar2);
                                    l0.p.V(e1VarO4, s1.j.f31846e, oVar2);
                                    hVar3 = s1.j.f31848g;
                                    if (oVar2.O) {
                                        l.c.r(i22, oVar2, i22, hVar3);
                                    } else {
                                        l.c.r(i22, oVar2, i22, hVar3);
                                    }
                                    l.c.s(z12 ? 1 : 0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
                                    j.a(gVar, list6, oVar2, (i17 & 14) | 64);
                                    l.c.w(oVar2, z12, true, z12, z12);
                                    i18 = i29;
                                } else {
                                    o0Var = o0Var;
                                }
                            }
                            i21++;
                            i14 = i4;
                            z8 = z2;
                            map2 = map2;
                            hVar = hVar;
                            i15 = i15;
                            o0Var = o0Var;
                            list = list2;
                            size = size;
                        } else {
                            list2 = list;
                        }
                        i21++;
                        i14 = i4;
                        z8 = z2;
                        map2 = map2;
                        hVar = hVar;
                        i15 = i15;
                        o0Var = o0Var;
                        list = list2;
                        size = size;
                    } else {
                        map3 = map2;
                        oVar2.W(959243362);
                        i18 = i15;
                        x0.o oVarU5 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                        h hVar11 = h.f19073c;
                        oVar2.W(544976794);
                        i19 = oVar2.P;
                        x0.o oVarC3 = x0.a.c(oVar2, oVarU5);
                        l0.e1 e1VarO5 = oVar2.o();
                        s1.k.f31854y.getClass();
                        iVar = s1.j.f31843b;
                        oVar2.W(1405779621);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(new r(0, iVar));
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(hVar11, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO5, s1.j.f31846e, oVar2);
                        l0.p.V(oVarC3, s1.j.f31845d, oVar2);
                        hVar2 = s1.j.f31848g;
                        if (oVar2.O) {
                            l.c.r(i19, oVar2, i19, hVar2);
                        } else {
                            l.c.r(i19, oVar2, i19, hVar2);
                        }
                        l.c.w(oVar2, true, false, false, false);
                    }
                }
            } else {
                map3 = map2;
                oVar2.W(959243362);
                i18 = i15;
                x0.o oVarU6 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                h hVar12 = h.f19073c;
                oVar2.W(544976794);
                i19 = oVar2.P;
                x0.o oVarC4 = x0.a.c(oVar2, oVarU6);
                l0.e1 e1VarO6 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                oVar2.W(1405779621);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(new r(0, iVar));
                } else {
                    oVar2.l0();
                }
                l0.p.V(hVar12, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO6, s1.j.f31846e, oVar2);
                l0.p.V(oVarC4, s1.j.f31845d, oVar2);
                hVar2 = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i19, oVar2, i19, hVar2);
                } else {
                    l.c.r(i19, oVar2, i19, hVar2);
                }
                l.c.w(oVar2, true, false, false, false);
            }
            map4 = map3;
            i20 = i18;
        } else {
            if (i24 != 0) {
                i15 = 1;
            }
            if (i16 != 0) {
                map2 = wf.u.f35061a;
            } else {
                map2 = map;
            }
            v(i15, i10);
            b1Var = (f0.b1) oVar2.l(f0.e1.f21297a);
            oVar2.W(959242739);
            o0Var = l0.k.f26310a;
            if (b1Var != null) {
                j = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21416b;
                s sVar3 = new s(b1Var, 0);
                k kVar3 = k.f19099c;
                u0.m mVar3 = u0.n.f33227a;
                jLongValue = ((Number) we.c.k(new Object[]{b1Var}, new u0.m(sVar3, kVar3), new q(b1Var, 1), oVar2, 4)).longValue();
                Object objValueOf3 = Long.valueOf(jLongValue);
                Object uVar3 = new d1.u(j);
                oVar2.W(1618982084);
                zG3 = oVar2.g(objValueOf3) | oVar2.g(b1Var) | oVar2.g(uVar3);
                objM2 = oVar2.M();
                if (zG3) {
                    Object hVar13 = new e0.h(jLongValue, b1Var, j);
                    oVar2.i0(hVar13);
                    objM2 = hVar13;
                } else {
                    Object hVar14 = new e0.h(jLongValue, b1Var, j);
                    oVar2.i0(hVar14);
                    objM2 = hVar14;
                }
                z10 = false;
                oVar2.s(false);
                hVar = (e0.h) objM2;
            } else {
                o0Var = o0Var;
                z10 = false;
                hVar = null;
            }
            oVar2.s(z10);
            vf.g gVar5 = j.f19087a;
            length = gVar.f79a.length();
            list = gVar.f82d;
            if (list != null) {
                size = list.size();
                i21 = 0;
                while (true) {
                    if (i21 < size) {
                        eVar = (a2.e) list.get(i21);
                        if (eVar.f72a instanceof String) {
                            list2 = list;
                            if ("androidx.compose.foundation.text.inlineContent".equals(eVar.f75d)) {
                                if (a2.h.c(0, length, eVar.f73b, eVar.f74c)) {
                                    oVar2.W(959244221);
                                    if (map2 != null) {
                                        gVar2 = j.f19087a;
                                    } else {
                                        gVar2 = j.f19087a;
                                    }
                                    List list7 = (List) gVar2.f34445a;
                                    List list8 = (List) gVar2.f34446b;
                                    oVar2.W(-492369756);
                                    objM = oVar2.M();
                                    obj = objM;
                                    if (objM == o0Var) {
                                        Object objM9 = l0.p.M(null, l0.o0.f26392e);
                                        oVar2.i0(objM9);
                                        obj = objM9;
                                    }
                                    oVar2.s(false);
                                    t0Var = (l0.t0) obj;
                                    x0.o oVarB3 = androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071);
                                    f2.h hVar15 = (f2.h) oVar2.l(t1.c1.f32537h);
                                    oVar2.W(572128197);
                                    zG = oVar2.g(t0Var);
                                    Object objM10 = oVar2.M();
                                    if (zG) {
                                        z11 = false;
                                        Object nVar4 = new n(t0Var, false ? 1 : 0);
                                        oVar2.i0(nVar4);
                                        obj2 = nVar4;
                                    } else {
                                        z11 = false;
                                        Object nVar5 = new n(t0Var, false ? 1 : 0);
                                        oVar2.i0(nVar5);
                                        obj2 = nVar5;
                                    }
                                    oVar2.s(z11);
                                    int i210 = i14;
                                    map3 = map2;
                                    int i211 = i15;
                                    z12 = z11;
                                    Object obj6 = o0Var;
                                    x0.o oVarU7 = u(oVarB3, gVar, b0Var, cVar, i210, z8, i10, i211, hVar15, list7, (kg.c) obj2, hVar);
                                    oVar2.W(572128392);
                                    zG2 = oVar2.g(t0Var);
                                    Object objM11 = oVar2.M();
                                    obj3 = objM11;
                                    if (zG2) {
                                        Object oVar6 = new o(t0Var, z12 ? 1 : 0);
                                        oVar2.i0(oVar6);
                                        obj3 = oVar6;
                                    } else {
                                        Object oVar7 = new o(t0Var, z12 ? 1 : 0);
                                        oVar2.i0(oVar7);
                                        obj3 = oVar7;
                                    }
                                    oVar2.s(z12);
                                    b2 b2Var3 = new b2((kg.a) obj3, z12 ? 1 : 0);
                                    oVar2.W(-1323940314);
                                    i22 = oVar2.P;
                                    l0.e1 e1VarO7 = oVar2.o();
                                    s1.k.f31854y.getClass();
                                    aVar = s1.j.f31843b;
                                    t0.a aVarH3 = q1.v0.h(oVarU7);
                                    oVar2.Z();
                                    if (oVar2.O) {
                                        oVar2.n(aVar);
                                    } else {
                                        oVar2.l0();
                                    }
                                    l0.p.V(b2Var3, s1.j.f31847f, oVar2);
                                    l0.p.V(e1VarO7, s1.j.f31846e, oVar2);
                                    hVar3 = s1.j.f31848g;
                                    if (oVar2.O) {
                                        l.c.r(i22, oVar2, i22, hVar3);
                                    } else {
                                        l.c.r(i22, oVar2, i22, hVar3);
                                    }
                                    l.c.s(z12 ? 1 : 0, aVarH3, new l0.r1(oVar2), oVar2, 2058660585);
                                    j.a(gVar, list8, oVar2, (i17 & 14) | 64);
                                    l.c.w(oVar2, z12, true, z12, z12);
                                    i18 = i211;
                                } else {
                                    o0Var = o0Var;
                                }
                            }
                            i21++;
                            i14 = i4;
                            z8 = z2;
                            map2 = map2;
                            hVar = hVar;
                            i15 = i15;
                            o0Var = o0Var;
                            list = list2;
                            size = size;
                        } else {
                            list2 = list;
                        }
                        i21++;
                        i14 = i4;
                        z8 = z2;
                        map2 = map2;
                        hVar = hVar;
                        i15 = i15;
                        o0Var = o0Var;
                        list = list2;
                        size = size;
                    } else {
                        map3 = map2;
                        oVar2.W(959243362);
                        i18 = i15;
                        x0.o oVarU8 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                        h hVar16 = h.f19073c;
                        oVar2.W(544976794);
                        i19 = oVar2.P;
                        x0.o oVarC5 = x0.a.c(oVar2, oVarU8);
                        l0.e1 e1VarO8 = oVar2.o();
                        s1.k.f31854y.getClass();
                        iVar = s1.j.f31843b;
                        oVar2.W(1405779621);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(new r(0, iVar));
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(hVar16, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO8, s1.j.f31846e, oVar2);
                        l0.p.V(oVarC5, s1.j.f31845d, oVar2);
                        hVar2 = s1.j.f31848g;
                        if (oVar2.O) {
                            l.c.r(i19, oVar2, i19, hVar2);
                        } else {
                            l.c.r(i19, oVar2, i19, hVar2);
                        }
                        l.c.w(oVar2, true, false, false, false);
                    }
                }
            } else {
                map3 = map2;
                oVar2.W(959243362);
                i18 = i15;
                x0.o oVarU9 = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), gVar, b0Var, cVar, i4, z2, i10, i18, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                h hVar17 = h.f19073c;
                oVar2.W(544976794);
                i19 = oVar2.P;
                x0.o oVarC6 = x0.a.c(oVar2, oVarU9);
                l0.e1 e1VarO9 = oVar2.o();
                s1.k.f31854y.getClass();
                iVar = s1.j.f31843b;
                oVar2.W(1405779621);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(new r(0, iVar));
                } else {
                    oVar2.l0();
                }
                l0.p.V(hVar17, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO9, s1.j.f31846e, oVar2);
                l0.p.V(oVarC6, s1.j.f31845d, oVar2);
                hVar2 = s1.j.f31848g;
                if (oVar2.O) {
                    l.c.r(i19, oVar2, i19, hVar2);
                } else {
                    l.c.r(i19, oVar2, i19, hVar2);
                }
                l.c.w(oVar2, true, false, false, false);
            }
            map4 = map3;
            i20 = i18;
        }
        i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new p(gVar, oVar, b0Var, cVar, i4, z2, i10, i20, map4, i12, i13);
        }
    }

    public static final void b(String str, x0.o oVar, a2.b0 b0Var, int i4, boolean z2, int i10, int i11, l0.o oVar2, int i12) throws Throwable {
        int i13;
        a2.b0 b0Var2;
        int i14;
        boolean z8;
        boolean z10;
        e0.h hVar;
        String str2;
        boolean z11;
        x0.o oVarU;
        oVar2.X(-1186827822);
        if ((i12 & 14) == 0) {
            i13 = (oVar2.g(str) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 112) == 0) {
            i13 |= oVar2.g(oVar) ? 32 : 16;
        }
        if ((i12 & 896) == 0) {
            b0Var2 = b0Var;
            i13 |= oVar2.g(b0Var2) ? 256 : 128;
        } else {
            b0Var2 = b0Var;
        }
        if ((i12 & 7168) == 0) {
            i13 |= oVar2.i(null) ? 2048 : 1024;
        }
        if ((57344 & i12) == 0) {
            i14 = i4;
            i13 |= oVar2.e(i14) ? 16384 : 8192;
        } else {
            i14 = i4;
        }
        if ((458752 & i12) == 0) {
            z8 = z2;
            i13 |= oVar2.h(z8) ? 131072 : 65536;
        } else {
            z8 = z2;
        }
        if ((3670016 & i12) == 0) {
            i13 |= oVar2.e(i10) ? 1048576 : 524288;
        }
        if ((29360128 & i12) == 0) {
            i13 |= oVar2.e(i11) ? 8388608 : 4194304;
        }
        if (((i13 | 33554432) & 191739611) == 38347922 && oVar2.E()) {
            oVar2.Q();
            str2 = str;
        } else {
            v(i11, i10);
            f0.b1 b1Var = (f0.b1) oVar2.l(f0.e1.f21297a);
            oVar2.W(959238528);
            int i15 = 0;
            if (b1Var != null) {
                long j = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21416b;
                s sVar = new s(b1Var, i15);
                k kVar = k.f19099c;
                u0.m mVar = u0.n.f33227a;
                long jLongValue = ((Number) we.c.k(new Object[]{b1Var}, new u0.m(sVar, kVar), new q(b1Var, 0), oVar2, 4)).longValue();
                Object objValueOf = Long.valueOf(jLongValue);
                Object uVar = new d1.u(j);
                oVar2.W(1618982084);
                boolean zG = oVar2.g(objValueOf) | oVar2.g(b1Var) | oVar2.g(uVar);
                Object objM = oVar2.M();
                if (zG || objM == l0.k.f26310a) {
                    objM = new e0.h(jLongValue, b1Var, j);
                    oVar2.i0(objM);
                }
                z10 = false;
                oVar2.s(false);
                hVar = (e0.h) objM;
            } else {
                z10 = false;
                hVar = null;
            }
            oVar2.s(z10);
            if (hVar == null) {
                oVar2.W(959239868);
                str2 = str;
                oVarU = androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071).j(new TextStringSimpleElement(str, b0Var2, (f2.h) oVar2.l(t1.c1.f32537h), i14, z8, i10, i11));
                z11 = false;
                oVar2.s(false);
            } else {
                str2 = str;
                z11 = false;
                oVar2.W(959239198);
                oVarU = u(androidx.compose.ui.graphics.a.b(oVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131071), new a2.g(6, str2, null), b0Var, null, i4, z2, i10, i11, (f2.h) oVar2.l(t1.c1.f32537h), null, null, hVar);
                oVar2.s(false);
            }
            h hVar2 = h.f19073c;
            oVar2.W(544976794);
            int i16 = oVar2.P;
            x0.o oVarC = x0.a.c(oVar2, oVarU);
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            oVar2.W(1405779621);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(new r(1, iVar));
            } else {
                oVar2.l0();
            }
            l0.p.V(hVar2, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            l0.p.V(oVarC, s1.j.f31845d, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i16))) {
                l.c.r(i16, oVar2, i16, hVar3);
            }
            com.google.android.recaptcha.internal.a.t(oVar2, true, z11, z11);
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new m(str2, oVar, b0Var, i4, z2, i10, i11, i12);
        }
    }

    public static final void c(String str, kg.c cVar, x0.o oVar, boolean z2, a2.b0 b0Var, b1 b1Var, a1 a1Var, boolean z8, int i4, int i10, g2.d0 d0Var, kg.c cVar2, w.k kVar, d1.o0 o0Var, kg.f fVar, l0.o oVar2, int i11, int i12, int i13) throws Throwable {
        boolean z10;
        int i14;
        int i15;
        b1 b1Var2;
        int i16;
        a1 a1Var2;
        int i17;
        boolean z11;
        int i18;
        int i19;
        int i20;
        int i21;
        g2.d0 d0Var2;
        w.k kVar2;
        w.k kVar3;
        b1 b1Var3;
        int i22;
        int i23;
        int i24;
        kg.c cVar3;
        kg.f fVar2;
        b1 b1Var4;
        g2.d0 d0Var3;
        kg.c cVar4;
        w.k kVar4;
        a1 a1Var3;
        boolean z12;
        kg.f fVar3;
        int i25;
        int i26;
        boolean z13;
        l0.o0 o0Var2 = l0.o0.f26392e;
        oVar2.X(945255183);
        int i27 = (oVar2.g(str) ? 4 : 2) | i11;
        if ((i11 & 112) == 0) {
            i27 |= oVar2.i(cVar) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i27 |= oVar2.g(oVar) ? 256 : 128;
        }
        int i28 = i13 & 8;
        if (i28 != 0) {
            i14 = i27 | 3072;
            z10 = z2;
        } else {
            z10 = z2;
            i14 = i27 | (oVar2.h(z10) ? 2048 : 1024);
        }
        if ((i13 & 16) != 0) {
            i15 = i14 | 24576;
        } else {
            i15 = i14 | (oVar2.h(false) ? 16384 : 8192);
        }
        int i29 = i15 | (oVar2.g(b0Var) ? 131072 : 65536);
        int i30 = i13 & 64;
        if (i30 != 0) {
            i16 = i29 | 1572864;
            b1Var2 = b1Var;
        } else {
            b1Var2 = b1Var;
            i16 = i29 | (oVar2.g(b1Var2) ? 1048576 : 524288);
        }
        int i31 = i13 & 128;
        if (i31 != 0) {
            i17 = i16 | 12582912;
            a1Var2 = a1Var;
        } else {
            a1Var2 = a1Var;
            i17 = i16 | (oVar2.g(a1Var2) ? 8388608 : 4194304);
        }
        int i32 = i13 & 256;
        if (i32 != 0) {
            i17 |= 100663296;
            z11 = z8;
        } else {
            z11 = z8;
            if ((i11 & 234881024) == 0) {
                i17 |= oVar2.h(z11) ? 67108864 : 33554432;
            }
        }
        int i33 = i17 | (((i13 & 512) == 0 && oVar2.e(i4)) ? 536870912 : 268435456);
        int i34 = i13 & 1024;
        if (i34 != 0) {
            i18 = i12 | 6;
        } else {
            i18 = i12 | (oVar2.e(i10) ? 4 : 2);
        }
        int i35 = i13 & 2048;
        if (i35 != 0) {
            i19 = i18 | 48;
        } else {
            i19 = i18 | (oVar2.g(d0Var) ? 32 : 16);
        }
        int i36 = i19;
        int i37 = i33;
        int i38 = i36 | 384;
        int i39 = i13 & 8192;
        if (i39 != 0) {
            i20 = i36 | 3456;
        } else {
            i20 = i38 | (oVar2.g(kVar) ? 2048 : 1024);
        }
        if ((i12 & 57344) == 0) {
            i20 |= oVar2.g(o0Var) ? 16384 : 8192;
        }
        int i40 = i13 & 32768;
        if (i40 != 0) {
            i20 |= 196608;
        } else if ((i12 & 458752) == 0) {
            i20 |= oVar2.i(fVar) ? 131072 : 65536;
        }
        if ((i37 & 1533916891) == 306783378 && (i20 & 374491) == 74898 && oVar2.E()) {
            oVar2.Q();
            i25 = i4;
            d0Var3 = d0Var;
            cVar4 = cVar2;
            z13 = z11;
            b1Var4 = b1Var2;
            a1Var3 = a1Var2;
            z12 = z10;
            i26 = i10;
            kVar4 = kVar;
            fVar3 = fVar;
        } else {
            oVar2.S();
            int i41 = i11 & 1;
            Object obj = l0.k.f26310a;
            if (i41 == 0 || oVar2.C()) {
                if (i28 != 0) {
                    z10 = true;
                }
                if (i30 != 0) {
                    b1Var2 = b1.f18978b;
                }
                if (i31 != 0) {
                    a1Var2 = a1.f18966a;
                }
                if (i32 != 0) {
                    z11 = false;
                }
                if ((i13 & 512) != 0) {
                    i21 = z11 ? 1 : Integer.MAX_VALUE;
                    i37 &= -1879048193;
                } else {
                    i21 = i4;
                }
                int i42 = i34 != 0 ? 1 : i10;
                d0Var2 = i35 != 0 ? g2.c0.f21826a : d0Var;
                k kVar5 = k.f19098b;
                if (i39 != 0) {
                    oVar2.W(-492369756);
                    Object objM = oVar2.M();
                    if (objM == obj) {
                        objM = s.f0.v(oVar2);
                    }
                    oVar2.s(false);
                    kVar2 = (w.k) objM;
                } else {
                    kVar2 = kVar;
                }
                if (i40 != 0) {
                    kVar3 = kVar2;
                    b1Var3 = b1Var2;
                    i22 = i21;
                    i23 = i42;
                    i24 = i37;
                    cVar3 = kVar5;
                    fVar2 = u.f19216a;
                } else {
                    kVar3 = kVar2;
                    b1Var3 = b1Var2;
                    i22 = i21;
                    i23 = i42;
                    i24 = i37;
                    cVar3 = kVar5;
                    fVar2 = fVar;
                }
            } else {
                oVar2.Q();
                if ((i13 & 512) != 0) {
                    i24 = i37 & (-1879048193);
                    i22 = i4;
                    i23 = i10;
                    d0Var2 = d0Var;
                    cVar3 = cVar2;
                    kVar3 = kVar;
                    fVar2 = fVar;
                    b1Var3 = b1Var2;
                } else {
                    i22 = i4;
                    i23 = i10;
                    d0Var2 = d0Var;
                    cVar3 = cVar2;
                    kVar3 = kVar;
                    fVar2 = fVar;
                    b1Var3 = b1Var2;
                    i24 = i37;
                }
            }
            boolean z14 = z10;
            a1 a1Var4 = a1Var2;
            oVar2.t();
            oVar2.W(-492369756);
            Object objM2 = oVar2.M();
            if (objM2 == obj) {
                objM2 = l0.p.M(new g2.u(str, 0L, 6), o0Var2);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            l0.t0 t0Var = (l0.t0) objM2;
            g2.u uVar = (g2.u) t0Var.getValue();
            g2.d0 d0Var4 = d0Var2;
            g2.u uVar2 = new g2.u(new a2.g(6, str, null), uVar.f21873b, uVar.f21874c);
            oVar2.W(623728715);
            boolean zG = oVar2.g(uVar2) | oVar2.g(t0Var);
            Object objM3 = oVar2.M();
            if (zG || objM3 == obj) {
                objM3 = new a0.g(6, uVar2, t0Var);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            l0.p.j((kg.a) objM3, oVar2);
            oVar2.W(1157296644);
            boolean zG2 = oVar2.g(str);
            Object objM4 = oVar2.M();
            if (zG2 || objM4 == obj) {
                objM4 = l0.p.M(str, o0Var2);
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            Object obj2 = (l0.t0) objM4;
            b1Var3.getClass();
            g2.m mVar = new g2.m(b1Var3.f18979a, z11);
            boolean z15 = !z11;
            int i43 = z11 ? 1 : i23;
            int i44 = z11 ? 1 : i22;
            oVar2.W(623729370);
            boolean zG3 = oVar2.g(t0Var) | oVar2.g(obj2) | oVar2.i(cVar);
            Object objM5 = oVar2.M();
            if (zG3 || objM5 == obj) {
                objM5 = new b1.e(1, cVar, t0Var, obj2);
                oVar2.i0(objM5);
            }
            oVar2.s(false);
            int i45 = i20 << 9;
            int i46 = ((i24 >> 15) & 896) | (i24 & 7168) | (i24 & 57344) | (i20 & 458752);
            kg.c cVar5 = cVar3;
            boolean z16 = z11;
            w.k kVar6 = kVar3;
            e(uVar2, (kg.c) objM5, oVar, b0Var, d0Var4, cVar5, kVar6, o0Var, z15, i44, i43, mVar, a1Var4, z14, fVar2, oVar2, (i24 & 896) | ((i24 >> 6) & 7168) | (i45 & 57344) | 196608 | (3670016 & i45) | (i45 & 29360128), i46);
            b1Var4 = b1Var3;
            d0Var3 = d0Var4;
            cVar4 = cVar5;
            kVar4 = kVar6;
            a1Var3 = a1Var4;
            z12 = z14;
            fVar3 = fVar2;
            i25 = i22;
            i26 = i23;
            z13 = z16;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new l(str, cVar, oVar, z12, b0Var, b1Var4, a1Var3, z13, i25, i26, d0Var3, cVar4, kVar4, o0Var, fVar3, i11, i12, i13);
        }
    }

    public static final void d(a2.g gVar, x0.o oVar, a2.b0 b0Var, boolean z2, int i4, int i10, kg.c cVar, kg.c cVar2, l0.o oVar2, int i11) throws Throwable {
        kg.c cVar3;
        x0.o oVar3;
        int i12;
        boolean z8;
        int i13;
        oVar2.X(-246609449);
        int i14 = i11 | (oVar2.g(gVar) ? 4 : 2) | 48 | (oVar2.g(b0Var) ? 256 : 128) | 1797120 | (oVar2.i(cVar2) ? 8388608 : 4194304);
        if ((23967451 & i14) == 4793490 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar;
            z8 = z2;
            i12 = i4;
            i13 = i10;
            cVar3 = cVar;
        } else {
            k kVar = k.f19100d;
            oVar2.W(-492369756);
            Object objM = oVar2.M();
            ag.c cVar4 = null;
            Object obj = l0.k.f26310a;
            if (objM == obj) {
                objM = l0.p.M(null, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            l0.t0 t0Var = (l0.t0) objM;
            oVar2.W(-797094589);
            boolean zG = oVar2.g(t0Var) | oVar2.i(cVar2);
            Object objM2 = oVar2.M();
            if (zG || objM2 == obj) {
                objM2 = new a0.j(t0Var, cVar2, cVar4, 14);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            x0.l lVar = x0.l.f35300a;
            x0.o oVarA = n1.x.a(lVar, cVar2, (kg.e) objM2);
            oVar2.W(-797094184);
            boolean zG2 = oVar2.g(t0Var) | oVar2.i(kVar);
            Object objM3 = oVar2.M();
            if (zG2 || objM3 == obj) {
                objM3 = new n(t0Var, 1);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            a(gVar, oVarA, b0Var, (kg.c) objM3, 1, true, Integer.MAX_VALUE, 0, null, oVar2, (i14 & 58254) | 1769472, 896);
            cVar3 = kVar;
            oVar3 = lVar;
            i12 = 1;
            z8 = true;
            i13 = Integer.MAX_VALUE;
        }
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new t(gVar, oVar3, b0Var, z8, i12, i13, cVar3, cVar2, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x0221  */
    /* JADX WARN: Code duplicated, block: B:147:0x0258  */
    /* JADX WARN: Code duplicated, block: B:149:0x0260  */
    /* JADX WARN: Code duplicated, block: B:150:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:154:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x0315  */
    /* JADX WARN: Code duplicated, block: B:175:0x0394  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:182:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:184:0x03db  */
    /* JADX WARN: Code duplicated, block: B:186:0x03e7  */
    /* JADX WARN: Code duplicated, block: B:187:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:190:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:191:0x0407  */
    /* JADX WARN: Code duplicated, block: B:193:0x040f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0424 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:200:0x042b  */
    /* JADX WARN: Code duplicated, block: B:203:0x043f  */
    /* JADX WARN: Code duplicated, block: B:206:0x0450  */
    /* JADX WARN: Code duplicated, block: B:209:0x0467  */
    /* JADX WARN: Code duplicated, block: B:211:0x046b  */
    /* JADX WARN: Code duplicated, block: B:216:0x047f  */
    /* JADX WARN: Code duplicated, block: B:219:0x0492  */
    /* JADX WARN: Code duplicated, block: B:222:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:225:0x0508  */
    /* JADX WARN: Code duplicated, block: B:228:0x0553  */
    /* JADX WARN: Code duplicated, block: B:230:0x057b  */
    /* JADX WARN: Code duplicated, block: B:233:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:236:0x060f  */
    /* JADX WARN: Code duplicated, block: B:237:0x0623  */
    /* JADX WARN: Code duplicated, block: B:240:0x0649  */
    /* JADX WARN: Code duplicated, block: B:241:0x064b  */
    /* JADX WARN: Code duplicated, block: B:244:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:249:0x06b5  */
    /* JADX WARN: Code duplicated, block: B:251:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:253:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:254:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:257:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:263:0x073c  */
    public static final void e(g2.u uVar, kg.c cVar, x0.o oVar, a2.b0 b0Var, g2.d0 d0Var, kg.c cVar2, w.k kVar, d1.o0 o0Var, boolean z2, int i4, int i10, g2.m mVar, a1 a1Var, boolean z8, kg.f fVar, l0.o oVar2, int i11, int i12) throws Throwable {
        int i13;
        int i14;
        boolean z10;
        v.r0 r0Var;
        boolean zG;
        Object objM;
        w1 w1Var;
        boolean zG2;
        Object objM2;
        g2.b0 b0VarA;
        g2.o oVar3;
        a2.a0 a0Var;
        g2.b0 b0Var2;
        a2.g gVar;
        g2.o oVar4;
        l0.i1 i1VarB;
        t1.a2 a2Var;
        boolean zG3;
        Object objM3;
        wf.t tVar;
        f2.h hVar;
        boolean z11;
        a2.b0 b0Var3;
        a2.a0 a0Var2;
        m2.b bVar;
        z1 z1Var;
        g1 g1Var;
        f2.h hVar2;
        m2.b bVar2;
        com.google.android.gms.internal.p000firebaseauthapi.f fVar2;
        g2.a0 a0Var3;
        long j;
        a2.a0 a0Var4;
        boolean z12;
        boolean z13;
        long j10;
        g2.u uVarA;
        g2.u uVar2;
        Object objM4;
        c2 c2Var;
        long jCurrentTimeMillis;
        Object objM5;
        f0.k1 k1Var;
        Object objM6;
        Object objH;
        x0.l lVar;
        x0.o oVarA;
        g2.v vVar;
        z1 z1Var2;
        x0.o oVar5;
        x0.o oVarA2;
        x xVar;
        z1 z1Var3;
        x0.o oVarB;
        boolean z14;
        boolean z15;
        x0.o oVar6;
        l0.o oVar7;
        x0.o oVarB2;
        Long l10;
        a2.a0 a0Var5 = uVar.f21874c;
        a2.g gVar2 = uVar.f21872a;
        oVar2.X(-958708118);
        if ((i11 & 14) == 0) {
            i13 = i11 | (oVar2.g(uVar) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 112) == 0) {
            i13 |= oVar2.i(cVar) ? 32 : 16;
        }
        if ((i11 & 896) == 0) {
            i13 |= oVar2.g(oVar) ? 256 : 128;
        }
        if ((i11 & 7168) == 0) {
            i13 |= oVar2.g(b0Var) ? 2048 : 1024;
        }
        if ((i11 & 57344) == 0) {
            i13 |= oVar2.g(d0Var) ? 16384 : 8192;
        }
        if ((i11 & 458752) == 0) {
            i13 |= oVar2.i(cVar2) ? 131072 : 65536;
        }
        if ((i11 & 3670016) == 0) {
            i13 |= oVar2.g(kVar) ? 1048576 : 524288;
        }
        if ((i11 & 29360128) == 0) {
            i13 |= oVar2.g(o0Var) ? 8388608 : 4194304;
        }
        if ((i11 & 234881024) == 0) {
            i13 |= oVar2.h(z2) ? 67108864 : 33554432;
        }
        if ((i11 & 1879048192) == 0) {
            i13 |= oVar2.e(i4) ? 536870912 : 268435456;
        }
        if ((i12 & 14) == 0) {
            i14 = i12 | (oVar2.e(i10) ? 4 : 2);
        } else {
            i14 = i12;
        }
        if ((i12 & 112) == 0) {
            i14 |= oVar2.g(mVar) ? 32 : 16;
        }
        if ((i12 & 896) == 0) {
            i14 |= oVar2.g(a1Var) ? 256 : 128;
        }
        if ((i12 & 7168) == 0) {
            i14 |= oVar2.h(z8) ? 2048 : 1024;
        }
        if ((i12 & 57344) == 0) {
            i14 |= oVar2.h(false) ? 16384 : 8192;
        }
        if ((i12 & 458752) == 0) {
            i14 |= oVar2.i(fVar) ? 131072 : 65536;
        }
        if ((i13 & 1533916891) == 306783378 && (i14 & 374491) == 74898 && oVar2.E()) {
            oVar2.Q();
            oVar7 = oVar2;
        } else {
            oVar2.S();
            if ((i11 & 1) != 0 && !oVar2.C()) {
                oVar2.Q();
            }
            oVar2.t();
            oVar2.W(-492369756);
            Object objM7 = oVar2.M();
            l0.o0 o0Var2 = l0.k.f26310a;
            if (objM7 == o0Var2) {
                objM7 = new b1.k();
                oVar2.i0(objM7);
            }
            oVar2.s(false);
            b1.k kVar2 = (b1.k) objM7;
            g2.v vVar2 = (g2.v) oVar2.l(t1.c1.f32540l);
            m2.b bVar3 = (m2.b) oVar2.l(t1.c1.f32534e);
            f2.h hVar3 = (f2.h) oVar2.l(t1.c1.f32537h);
            long j11 = ((f0.o1) oVar2.l(f0.p1.f21422a)).f21416b;
            b1.d dVar = (b1.d) oVar2.l(t1.c1.f32535f);
            l2 l2Var = (l2) oVar2.l(t1.c1.f32545q);
            t1.a2 a2Var2 = (t1.a2) oVar2.l(t1.c1.f32541m);
            if (i4 != 1 || z2) {
                z10 = true;
            } else {
                z10 = true;
                if (mVar.f21856a) {
                    r0Var = v.r0.f33812b;
                }
                Object[] objArr = {r0Var};
                u0.m mVar2 = w1.f19233f;
                oVar2.W(294183095);
                zG = oVar2.g(r0Var);
                objM = oVar2.M();
                if (zG || objM == o0Var2) {
                    objM = new a2.a(r0Var, 7);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                w1Var = (w1) we.c.k(objArr, mVar2, (kg.a) objM, oVar2, 4);
                oVar2.W(511388516);
                zG2 = oVar2.g(uVar) | oVar2.g(d0Var);
                objM2 = oVar2.M();
                if (!zG2 || objM2 == o0Var2) {
                    b0VarA = d2.a(d0Var, gVar2);
                    oVar3 = b0VarA.f21825b;
                    if (a0Var5 != null) {
                        a0Var = a0Var5;
                        long j12 = a0Var.f52a;
                        int i15 = a2.a0.f51c;
                        int iE = oVar3.e((int) (j12 >> 32));
                        int iE2 = oVar3.e((int) (j12 & 4294967295L));
                        int iMin = Math.min(iE, iE2);
                        int iMax = Math.max(iE, iE2);
                        a2.d dVar2 = new a2.d(b0VarA.f21824a);
                        dVar2.a(new a2.v(0L, 0L, (f2.s) null, (f2.o) null, (f2.p) null, (f2.i) null, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, l2.j.f26517c, (d1.l0) null, 61439), iMin, iMax);
                        objM2 = new g2.b0(dVar2.c(), oVar3);
                    } else {
                        a0Var = a0Var5;
                        objM2 = b0VarA;
                    }
                    oVar2.i0(objM2);
                } else {
                    gVar2 = gVar2;
                    a0Var = a0Var5;
                    a2Var2 = a2Var2;
                }
                oVar2.s(false);
                b0Var2 = (g2.b0) objM2;
                gVar = b0Var2.f21824a;
                oVar4 = b0Var2.f21825b;
                i1VarB = oVar2.B();
                if (i1VarB != null) {
                    throw new IllegalStateException("no recompose scope found");
                }
                i1VarB.f26293a |= 1;
                oVar2.W(1157296644);
                a2Var = a2Var2;
                zG3 = oVar2.g(a2Var);
                objM3 = oVar2.M();
                tVar = wf.t.f35060a;
                if (!zG3 || objM3 == o0Var2) {
                    hVar = hVar3;
                    a2.a0 a0Var6 = a0Var;
                    z11 = z2;
                    b0Var3 = b0Var;
                    a0Var2 = a0Var6;
                    bVar = bVar3;
                    objM3 = new z1(new g1(gVar, b0Var3, z11, bVar3, hVar, tVar), i1VarB, a2Var);
                    oVar2.i0(objM3);
                } else {
                    b0Var3 = b0Var;
                    a0Var2 = a0Var;
                    bVar = bVar3;
                    hVar = hVar3;
                    z11 = z2;
                }
                oVar2.s(false);
                z1Var = (z1) objM3;
                z1Var.f19285s = cVar;
                z1Var.f19288v.s(j11);
                k9.e eVar = z1Var.f19284r;
                eVar.f25507c = a1Var;
                eVar.f25508d = dVar;
                z1Var.j = gVar2;
                g1Var = z1Var.f19268a;
                if (!kotlin.jvm.internal.m.a((a2.g) g1Var.f19065b, gVar) && kotlin.jvm.internal.m.a((a2.b0) g1Var.f19066c, b0Var3) && g1Var.f19064a == z11 && kotlin.jvm.internal.m.a((m2.b) g1Var.f19067d, bVar) && kotlin.jvm.internal.m.a((List) g1Var.f19069f, tVar)) {
                    hVar2 = hVar;
                    if (((f2.h) g1Var.f19068e) == hVar2) {
                        bVar2 = bVar;
                    }
                    if (z1Var.f19268a != g1Var) {
                        z1Var.f19282p = z10;
                    }
                    z1Var.f19268a = g1Var;
                    fVar2 = z1Var.f19271d;
                    a0Var3 = z1Var.f19272e;
                    fVar2.getClass();
                    j = uVar.f21873b;
                    a0Var4 = a0Var2;
                    boolean zA = kotlin.jvm.internal.m.a(a0Var4, ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).c());
                    if (kotlin.jvm.internal.m.a(((g2.u) fVar2.f16406b).f21872a, gVar2)) {
                        if (a2.a0.a(((g2.u) fVar2.f16406b).f21873b, j)) {
                            z12 = false;
                        } else {
                            ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).f(a2.a0.e(j), a2.a0.d(j));
                            z12 = false;
                            z13 = true;
                        }
                        if (a0Var4 == null) {
                            com.google.android.gms.internal.ads.b2 b2Var = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                            b2Var.f6414d = -1;
                            b2Var.f6415e = -1;
                        } else {
                            j10 = a0Var4.f52a;
                            if (!a2.a0.b(j10)) {
                                ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                            }
                        }
                        if (z12 && (z13 || zA)) {
                            uVarA = uVar;
                        } else {
                            com.google.android.gms.internal.ads.b2 b2Var2 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                            b2Var2.f6414d = -1;
                            b2Var2.f6415e = -1;
                            uVarA = g2.u.a(uVar, null, 0L, 3);
                        }
                        uVar2 = (g2.u) fVar2.f16406b;
                        fVar2.f16406b = uVarA;
                        if (a0Var3 != null) {
                            a0Var3.a(uVar2, uVarA);
                        }
                        oVar2.W(-492369756);
                        objM4 = oVar2.M();
                        if (objM4 == o0Var2) {
                            objM4 = new c2();
                            oVar2.i0(objM4);
                        }
                        oVar2.s(false);
                        c2Var = (c2) objM4;
                        jCurrentTimeMillis = System.currentTimeMillis();
                        if (c2Var.f18997e) {
                            c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                            c2Var.a(uVar);
                        } else {
                            l10 = c2Var.f18996d;
                            if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                                c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                                c2Var.a(uVar);
                            }
                        }
                        oVar2.W(-492369756);
                        objM5 = oVar2.M();
                        if (objM5 == o0Var2) {
                            objM5 = new f0.k1(c2Var);
                            oVar2.i0(objM5);
                        }
                        oVar2.s(false);
                        k1Var = (f0.k1) objM5;
                        k1Var.f21362b = oVar4;
                        k1Var.f21366f = d0Var;
                        k1Var.f21363c = z1Var.f19286t;
                        k1Var.f21364d = z1Var;
                        k1Var.f21365e.setValue(uVar);
                        k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
                        k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
                        k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
                        k1Var.j = kVar2;
                        k1Var.f21370k.setValue(true);
                        oVar2.W(773894976);
                        oVar2.W(-492369756);
                        objM6 = oVar2.M();
                        if (objM6 == o0Var2) {
                            objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
                        }
                        oVar2.s(false);
                        zg.d dVar3 = ((l0.w) objM6).f26446a;
                        objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
                        if (objH == o0Var2) {
                            objH = new a0.f();
                            oVar2.i0(objH);
                        }
                        oVar2.s(false);
                        a0.f fVar3 = (a0.f) objH;
                        f0 f0Var = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar3, fVar3);
                        lVar = x0.l.f35300a;
                        oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var), z8, kVar);
                        oVar2.W(-55007276);
                        if (vVar2 != null) {
                            oVar5 = oVarA;
                            z1Var2 = z1Var;
                            vVar = vVar2;
                            l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
                        } else {
                            vVar = vVar2;
                            z1Var2 = z1Var;
                            oVar5 = oVarA;
                        }
                        oVar2.s(false);
                        oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
                        xVar = new x(z1Var2, kVar2, k1Var, oVar4);
                        if (z8) {
                            oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
                        }
                        q5.j jVar = k1Var.f21380u;
                        f0.j1 j1Var = k1Var.f21379t;
                        x0.o oVarJ = oVarA2.j(new SuspendPointerInputElement(jVar, j1Var, new a0.j(jVar, j1Var, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
                        x0.o oVarA3 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
                        x0.o oVarD = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
                        z1 z1Var4 = z1Var2;
                        z1Var3 = z1Var4;
                        x0.o oVarA4 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var4, oVar4, k1Var, kVar2));
                        t.a0 a0Var7 = l1.f19126a;
                        if (z8) {
                            k1 k1Var2 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                            z1Var3 = z1Var3;
                            oVarB = x0.a.b(lVar, k1Var2);
                        } else {
                            oVarB = lVar;
                        }
                        l0.p.e(k1Var, new v(k1Var, 0), oVar2);
                        z1 z1Var5 = z1Var3;
                        l0.p.e(mVar, new x(vVar, z1Var5, uVar, mVar, 0), oVar2);
                        e0 e0Var = z1Var5.f19286t;
                        if (i4 == 1) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        z15 = true;
                        x0.o oVarD2 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var5)), new af.x1(8, z1Var5, k1Var)).j(x0.a.b(lVar, new p1(z1Var5, k1Var, uVar, true, z14, oVar4, c2Var, e0Var))), new b0.a(w1Var, z8, kVar)).j(oVarJ).j(oVarA4), new e0(z1Var5, 0));
                        if (z8 || !z1Var5.b() || !((Boolean) z1Var5.f19283q.getValue()).booleanValue()) {
                            z15 = false;
                        }
                        if (z15) {
                            if (u.w0.a()) {
                                oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                            } else {
                                oVarB2 = lVar;
                            }
                            oVar6 = oVarB2;
                        } else {
                            oVar6 = lVar;
                        }
                        oVar7 = oVar2;
                        f(oVarD2, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var5, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA3, oVarD, oVar6, fVar3, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
                    } else {
                        fVar2.f16407c = new com.google.android.gms.internal.ads.b2(gVar2, j);
                        z12 = true;
                    }
                    z13 = false;
                    if (a0Var4 == null) {
                        com.google.android.gms.internal.ads.b2 b2Var3 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var3.f6414d = -1;
                        b2Var3.f6415e = -1;
                    } else {
                        j10 = a0Var4.f52a;
                        if (!a2.a0.b(j10)) {
                            ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                        }
                    }
                    if (z12) {
                        com.google.android.gms.internal.ads.b2 b2Var4 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var4.f6414d = -1;
                        b2Var4.f6415e = -1;
                        uVarA = g2.u.a(uVar, null, 0L, 3);
                    } else {
                        com.google.android.gms.internal.ads.b2 b2Var5 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var5.f6414d = -1;
                        b2Var5.f6415e = -1;
                        uVarA = g2.u.a(uVar, null, 0L, 3);
                    }
                    uVar2 = (g2.u) fVar2.f16406b;
                    fVar2.f16406b = uVarA;
                    if (a0Var3 != null) {
                        a0Var3.a(uVar2, uVarA);
                    }
                    oVar2.W(-492369756);
                    objM4 = oVar2.M();
                    if (objM4 == o0Var2) {
                        objM4 = new c2();
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    c2Var = (c2) objM4;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (c2Var.f18997e) {
                        c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                        c2Var.a(uVar);
                    } else {
                        l10 = c2Var.f18996d;
                        if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                            c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                            c2Var.a(uVar);
                        }
                    }
                    oVar2.W(-492369756);
                    objM5 = oVar2.M();
                    if (objM5 == o0Var2) {
                        objM5 = new f0.k1(c2Var);
                        oVar2.i0(objM5);
                    }
                    oVar2.s(false);
                    k1Var = (f0.k1) objM5;
                    k1Var.f21362b = oVar4;
                    k1Var.f21366f = d0Var;
                    k1Var.f21363c = z1Var.f19286t;
                    k1Var.f21364d = z1Var;
                    k1Var.f21365e.setValue(uVar);
                    k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
                    k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
                    k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
                    k1Var.j = kVar2;
                    k1Var.f21370k.setValue(true);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM6 = oVar2.M();
                    if (objM6 == o0Var2) {
                        objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    zg.d dVar4 = ((l0.w) objM6).f26446a;
                    objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
                    if (objH == o0Var2) {
                        objH = new a0.f();
                        oVar2.i0(objH);
                    }
                    oVar2.s(false);
                    a0.f fVar4 = (a0.f) objH;
                    f0 f0Var2 = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar4, fVar4);
                    lVar = x0.l.f35300a;
                    oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var2), z8, kVar);
                    oVar2.W(-55007276);
                    if (vVar2 != null) {
                        oVar5 = oVarA;
                        z1Var2 = z1Var;
                        vVar = vVar2;
                        l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
                    } else {
                        vVar = vVar2;
                        z1Var2 = z1Var;
                        oVar5 = oVarA;
                    }
                    oVar2.s(false);
                    oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
                    xVar = new x(z1Var2, kVar2, k1Var, oVar4);
                    if (z8) {
                        oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
                    }
                    q5.j jVar2 = k1Var.f21380u;
                    f0.j1 j1Var2 = k1Var.f21379t;
                    x0.o oVarJ2 = oVarA2.j(new SuspendPointerInputElement(jVar2, j1Var2, new a0.j(jVar2, j1Var2, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
                    x0.o oVarA5 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
                    x0.o oVarD3 = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
                    z1 z1Var6 = z1Var2;
                    z1Var3 = z1Var6;
                    x0.o oVarA6 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var6, oVar4, k1Var, kVar2));
                    t.a0 a0Var8 = l1.f19126a;
                    if (z8) {
                        k1 k1Var3 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                        z1Var3 = z1Var3;
                        oVarB = x0.a.b(lVar, k1Var3);
                    } else {
                        oVarB = lVar;
                    }
                    l0.p.e(k1Var, new v(k1Var, 0), oVar2);
                    z1 z1Var7 = z1Var3;
                    l0.p.e(mVar, new x(vVar, z1Var7, uVar, mVar, 0), oVar2);
                    e0 e0Var2 = z1Var7.f19286t;
                    if (i4 == 1) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = true;
                    x0.o oVarD4 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var7)), new af.x1(8, z1Var7, k1Var)).j(x0.a.b(lVar, new p1(z1Var7, k1Var, uVar, true, z14, oVar4, c2Var, e0Var2))), new b0.a(w1Var, z8, kVar)).j(oVarJ2).j(oVarA6), new e0(z1Var7, 0));
                    if (z8) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        if (u.w0.a()) {
                            oVarB2 = lVar;
                        } else {
                            oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                        }
                        oVar6 = oVarB2;
                    } else {
                        oVar6 = lVar;
                    }
                    oVar7 = oVar2;
                    f(oVarD4, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var7, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA5, oVarD3, oVar6, fVar4, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
                } else {
                    hVar2 = hVar;
                }
                bVar2 = bVar;
                g1Var = new g1(gVar, b0Var3, z11, bVar2, hVar2, tVar);
                if (z1Var.f19268a != g1Var) {
                    z1Var.f19282p = z10;
                }
                z1Var.f19268a = g1Var;
                fVar2 = z1Var.f19271d;
                a0Var3 = z1Var.f19272e;
                fVar2.getClass();
                j = uVar.f21873b;
                a0Var4 = a0Var2;
                boolean zA2 = kotlin.jvm.internal.m.a(a0Var4, ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).c());
                if (kotlin.jvm.internal.m.a(((g2.u) fVar2.f16406b).f21872a, gVar2)) {
                    fVar2.f16407c = new com.google.android.gms.internal.ads.b2(gVar2, j);
                    z12 = true;
                } else {
                    if (a2.a0.a(((g2.u) fVar2.f16406b).f21873b, j)) {
                        ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).f(a2.a0.e(j), a2.a0.d(j));
                        z12 = false;
                        z13 = true;
                    } else {
                        z12 = false;
                    }
                    if (a0Var4 == null) {
                        com.google.android.gms.internal.ads.b2 b2Var6 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var6.f6414d = -1;
                        b2Var6.f6415e = -1;
                    } else {
                        j10 = a0Var4.f52a;
                        if (!a2.a0.b(j10)) {
                            ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                        }
                    }
                    if (z12) {
                        com.google.android.gms.internal.ads.b2 b2Var7 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var7.f6414d = -1;
                        b2Var7.f6415e = -1;
                        uVarA = g2.u.a(uVar, null, 0L, 3);
                    } else {
                        com.google.android.gms.internal.ads.b2 b2Var8 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                        b2Var8.f6414d = -1;
                        b2Var8.f6415e = -1;
                        uVarA = g2.u.a(uVar, null, 0L, 3);
                    }
                    uVar2 = (g2.u) fVar2.f16406b;
                    fVar2.f16406b = uVarA;
                    if (a0Var3 != null) {
                        a0Var3.a(uVar2, uVarA);
                    }
                    oVar2.W(-492369756);
                    objM4 = oVar2.M();
                    if (objM4 == o0Var2) {
                        objM4 = new c2();
                        oVar2.i0(objM4);
                    }
                    oVar2.s(false);
                    c2Var = (c2) objM4;
                    jCurrentTimeMillis = System.currentTimeMillis();
                    if (c2Var.f18997e) {
                        c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                        c2Var.a(uVar);
                    } else {
                        l10 = c2Var.f18996d;
                        if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                            c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                            c2Var.a(uVar);
                        }
                    }
                    oVar2.W(-492369756);
                    objM5 = oVar2.M();
                    if (objM5 == o0Var2) {
                        objM5 = new f0.k1(c2Var);
                        oVar2.i0(objM5);
                    }
                    oVar2.s(false);
                    k1Var = (f0.k1) objM5;
                    k1Var.f21362b = oVar4;
                    k1Var.f21366f = d0Var;
                    k1Var.f21363c = z1Var.f19286t;
                    k1Var.f21364d = z1Var;
                    k1Var.f21365e.setValue(uVar);
                    k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
                    k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
                    k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
                    k1Var.j = kVar2;
                    k1Var.f21370k.setValue(true);
                    oVar2.W(773894976);
                    oVar2.W(-492369756);
                    objM6 = oVar2.M();
                    if (objM6 == o0Var2) {
                        objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
                    }
                    oVar2.s(false);
                    zg.d dVar5 = ((l0.w) objM6).f26446a;
                    objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
                    if (objH == o0Var2) {
                        objH = new a0.f();
                        oVar2.i0(objH);
                    }
                    oVar2.s(false);
                    a0.f fVar5 = (a0.f) objH;
                    f0 f0Var3 = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar5, fVar5);
                    lVar = x0.l.f35300a;
                    oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var3), z8, kVar);
                    oVar2.W(-55007276);
                    if (vVar2 != null) {
                        oVar5 = oVarA;
                        z1Var2 = z1Var;
                        vVar = vVar2;
                        l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
                    } else {
                        vVar = vVar2;
                        z1Var2 = z1Var;
                        oVar5 = oVarA;
                    }
                    oVar2.s(false);
                    oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
                    xVar = new x(z1Var2, kVar2, k1Var, oVar4);
                    if (z8) {
                        oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
                    }
                    q5.j jVar3 = k1Var.f21380u;
                    f0.j1 j1Var3 = k1Var.f21379t;
                    x0.o oVarJ3 = oVarA2.j(new SuspendPointerInputElement(jVar3, j1Var3, new a0.j(jVar3, j1Var3, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
                    x0.o oVarA7 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
                    x0.o oVarD5 = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
                    z1 z1Var8 = z1Var2;
                    z1Var3 = z1Var8;
                    x0.o oVarA8 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var8, oVar4, k1Var, kVar2));
                    t.a0 a0Var9 = l1.f19126a;
                    if (z8) {
                        k1 k1Var4 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                        z1Var3 = z1Var3;
                        oVarB = x0.a.b(lVar, k1Var4);
                    } else {
                        oVarB = lVar;
                    }
                    l0.p.e(k1Var, new v(k1Var, 0), oVar2);
                    z1 z1Var9 = z1Var3;
                    l0.p.e(mVar, new x(vVar, z1Var9, uVar, mVar, 0), oVar2);
                    e0 e0Var3 = z1Var9.f19286t;
                    if (i4 == 1) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    z15 = true;
                    x0.o oVarD6 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var9)), new af.x1(8, z1Var9, k1Var)).j(x0.a.b(lVar, new p1(z1Var9, k1Var, uVar, true, z14, oVar4, c2Var, e0Var3))), new b0.a(w1Var, z8, kVar)).j(oVarJ3).j(oVarA8), new e0(z1Var9, 0));
                    if (z8) {
                        z15 = false;
                    } else {
                        z15 = false;
                    }
                    if (z15) {
                        if (u.w0.a()) {
                            oVarB2 = lVar;
                        } else {
                            oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                        }
                        oVar6 = oVarB2;
                    } else {
                        oVar6 = lVar;
                    }
                    oVar7 = oVar2;
                    f(oVarD6, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var9, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA7, oVarD5, oVar6, fVar5, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
                }
                z13 = false;
                if (a0Var4 == null) {
                    com.google.android.gms.internal.ads.b2 b2Var9 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var9.f6414d = -1;
                    b2Var9.f6415e = -1;
                } else {
                    j10 = a0Var4.f52a;
                    if (!a2.a0.b(j10)) {
                        ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                    }
                }
                if (z12) {
                    com.google.android.gms.internal.ads.b2 b2Var10 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var10.f6414d = -1;
                    b2Var10.f6415e = -1;
                    uVarA = g2.u.a(uVar, null, 0L, 3);
                } else {
                    com.google.android.gms.internal.ads.b2 b2Var11 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var11.f6414d = -1;
                    b2Var11.f6415e = -1;
                    uVarA = g2.u.a(uVar, null, 0L, 3);
                }
                uVar2 = (g2.u) fVar2.f16406b;
                fVar2.f16406b = uVarA;
                if (a0Var3 != null) {
                    a0Var3.a(uVar2, uVarA);
                }
                oVar2.W(-492369756);
                objM4 = oVar2.M();
                if (objM4 == o0Var2) {
                    objM4 = new c2();
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                c2Var = (c2) objM4;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (c2Var.f18997e) {
                    c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                    c2Var.a(uVar);
                } else {
                    l10 = c2Var.f18996d;
                    if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                        c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                        c2Var.a(uVar);
                    }
                }
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var2) {
                    objM5 = new f0.k1(c2Var);
                    oVar2.i0(objM5);
                }
                oVar2.s(false);
                k1Var = (f0.k1) objM5;
                k1Var.f21362b = oVar4;
                k1Var.f21366f = d0Var;
                k1Var.f21363c = z1Var.f19286t;
                k1Var.f21364d = z1Var;
                k1Var.f21365e.setValue(uVar);
                k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
                k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
                k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
                k1Var.j = kVar2;
                k1Var.f21370k.setValue(true);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM6 = oVar2.M();
                if (objM6 == o0Var2) {
                    objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar6 = ((l0.w) objM6).f26446a;
                objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
                if (objH == o0Var2) {
                    objH = new a0.f();
                    oVar2.i0(objH);
                }
                oVar2.s(false);
                a0.f fVar6 = (a0.f) objH;
                f0 f0Var4 = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar6, fVar6);
                lVar = x0.l.f35300a;
                oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var4), z8, kVar);
                oVar2.W(-55007276);
                if (vVar2 != null) {
                    oVar5 = oVarA;
                    z1Var2 = z1Var;
                    vVar = vVar2;
                    l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
                } else {
                    vVar = vVar2;
                    z1Var2 = z1Var;
                    oVar5 = oVarA;
                }
                oVar2.s(false);
                oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
                xVar = new x(z1Var2, kVar2, k1Var, oVar4);
                if (z8) {
                    oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
                }
                q5.j jVar4 = k1Var.f21380u;
                f0.j1 j1Var4 = k1Var.f21379t;
                x0.o oVarJ4 = oVarA2.j(new SuspendPointerInputElement(jVar4, j1Var4, new a0.j(jVar4, j1Var4, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
                x0.o oVarA9 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
                x0.o oVarD7 = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
                z1 z1Var10 = z1Var2;
                z1Var3 = z1Var10;
                x0.o oVarA10 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var10, oVar4, k1Var, kVar2));
                t.a0 a0Var10 = l1.f19126a;
                if (z8) {
                    k1 k1Var5 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                    z1Var3 = z1Var3;
                    oVarB = x0.a.b(lVar, k1Var5);
                } else {
                    oVarB = lVar;
                }
                l0.p.e(k1Var, new v(k1Var, 0), oVar2);
                z1 z1Var11 = z1Var3;
                l0.p.e(mVar, new x(vVar, z1Var11, uVar, mVar, 0), oVar2);
                e0 e0Var4 = z1Var11.f19286t;
                if (i4 == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = true;
                x0.o oVarD8 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var11)), new af.x1(8, z1Var11, k1Var)).j(x0.a.b(lVar, new p1(z1Var11, k1Var, uVar, true, z14, oVar4, c2Var, e0Var4))), new b0.a(w1Var, z8, kVar)).j(oVarJ4).j(oVarA10), new e0(z1Var11, 0));
                if (z8) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (z15) {
                    if (u.w0.a()) {
                        oVarB2 = lVar;
                    } else {
                        oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                    }
                    oVar6 = oVarB2;
                } else {
                    oVar6 = lVar;
                }
                oVar7 = oVar2;
                f(oVarD8, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var11, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA9, oVarD7, oVar6, fVar6, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
            }
            r0Var = v.r0.f33811a;
            Object[] objArr2 = {r0Var};
            u0.m mVar3 = w1.f19233f;
            oVar2.W(294183095);
            zG = oVar2.g(r0Var);
            objM = oVar2.M();
            if (zG) {
                objM = new a2.a(r0Var, 7);
                oVar2.i0(objM);
            } else {
                objM = new a2.a(r0Var, 7);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            w1Var = (w1) we.c.k(objArr2, mVar3, (kg.a) objM, oVar2, 4);
            oVar2.W(511388516);
            zG2 = oVar2.g(uVar) | oVar2.g(d0Var);
            objM2 = oVar2.M();
            if (zG2) {
                b0VarA = d2.a(d0Var, gVar2);
                oVar3 = b0VarA.f21825b;
                if (a0Var5 != null) {
                    a0Var = a0Var5;
                    long j13 = a0Var.f52a;
                    int i16 = a2.a0.f51c;
                    int iE3 = oVar3.e((int) (j13 >> 32));
                    int iE4 = oVar3.e((int) (j13 & 4294967295L));
                    int iMin2 = Math.min(iE3, iE4);
                    int iMax2 = Math.max(iE3, iE4);
                    a2.d dVar7 = new a2.d(b0VarA.f21824a);
                    dVar7.a(new a2.v(0L, 0L, (f2.s) null, (f2.o) null, (f2.p) null, (f2.i) null, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, l2.j.f26517c, (d1.l0) null, 61439), iMin2, iMax2);
                    objM2 = new g2.b0(dVar7.c(), oVar3);
                } else {
                    a0Var = a0Var5;
                    objM2 = b0VarA;
                }
                oVar2.i0(objM2);
            } else {
                b0VarA = d2.a(d0Var, gVar2);
                oVar3 = b0VarA.f21825b;
                if (a0Var5 != null) {
                    a0Var = a0Var5;
                    long j14 = a0Var.f52a;
                    int i17 = a2.a0.f51c;
                    int iE5 = oVar3.e((int) (j14 >> 32));
                    int iE6 = oVar3.e((int) (j14 & 4294967295L));
                    int iMin3 = Math.min(iE5, iE6);
                    int iMax3 = Math.max(iE5, iE6);
                    a2.d dVar8 = new a2.d(b0VarA.f21824a);
                    dVar8.a(new a2.v(0L, 0L, (f2.s) null, (f2.o) null, (f2.p) null, (f2.i) null, (String) null, 0L, (l2.a) null, (l2.p) null, (h2.b) null, 0L, l2.j.f26517c, (d1.l0) null, 61439), iMin3, iMax3);
                    objM2 = new g2.b0(dVar8.c(), oVar3);
                } else {
                    a0Var = a0Var5;
                    objM2 = b0VarA;
                }
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            b0Var2 = (g2.b0) objM2;
            gVar = b0Var2.f21824a;
            oVar4 = b0Var2.f21825b;
            i1VarB = oVar2.B();
            if (i1VarB != null) {
                throw new IllegalStateException("no recompose scope found");
            }
            i1VarB.f26293a |= 1;
            oVar2.W(1157296644);
            a2Var = a2Var2;
            zG3 = oVar2.g(a2Var);
            objM3 = oVar2.M();
            tVar = wf.t.f35060a;
            if (zG3) {
                hVar = hVar3;
                a2.a0 a0Var11 = a0Var;
                z11 = z2;
                b0Var3 = b0Var;
                a0Var2 = a0Var11;
                bVar = bVar3;
                objM3 = new z1(new g1(gVar, b0Var3, z11, bVar3, hVar, tVar), i1VarB, a2Var);
                oVar2.i0(objM3);
            } else {
                hVar = hVar3;
                a2.a0 a0Var12 = a0Var;
                z11 = z2;
                b0Var3 = b0Var;
                a0Var2 = a0Var12;
                bVar = bVar3;
                objM3 = new z1(new g1(gVar, b0Var3, z11, bVar3, hVar, tVar), i1VarB, a2Var);
                oVar2.i0(objM3);
            }
            oVar2.s(false);
            z1Var = (z1) objM3;
            z1Var.f19285s = cVar;
            z1Var.f19288v.s(j11);
            k9.e eVar2 = z1Var.f19284r;
            eVar2.f25507c = a1Var;
            eVar2.f25508d = dVar;
            z1Var.j = gVar2;
            g1Var = z1Var.f19268a;
            if (!kotlin.jvm.internal.m.a((a2.g) g1Var.f19065b, gVar)) {
                hVar2 = hVar;
                bVar2 = bVar;
                g1Var = new g1(gVar, b0Var3, z11, bVar2, hVar2, tVar);
            } else {
                hVar2 = hVar;
                bVar2 = bVar;
                g1Var = new g1(gVar, b0Var3, z11, bVar2, hVar2, tVar);
            }
            if (z1Var.f19268a != g1Var) {
                z1Var.f19282p = z10;
            }
            z1Var.f19268a = g1Var;
            fVar2 = z1Var.f19271d;
            a0Var3 = z1Var.f19272e;
            fVar2.getClass();
            j = uVar.f21873b;
            a0Var4 = a0Var2;
            boolean zA3 = kotlin.jvm.internal.m.a(a0Var4, ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).c());
            if (kotlin.jvm.internal.m.a(((g2.u) fVar2.f16406b).f21872a, gVar2)) {
                fVar2.f16407c = new com.google.android.gms.internal.ads.b2(gVar2, j);
                z12 = true;
            } else {
                if (a2.a0.a(((g2.u) fVar2.f16406b).f21873b, j)) {
                    ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).f(a2.a0.e(j), a2.a0.d(j));
                    z12 = false;
                    z13 = true;
                } else {
                    z12 = false;
                }
                if (a0Var4 == null) {
                    com.google.android.gms.internal.ads.b2 b2Var12 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var12.f6414d = -1;
                    b2Var12.f6415e = -1;
                } else {
                    j10 = a0Var4.f52a;
                    if (!a2.a0.b(j10)) {
                        ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                    }
                }
                if (z12) {
                    com.google.android.gms.internal.ads.b2 b2Var13 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var13.f6414d = -1;
                    b2Var13.f6415e = -1;
                    uVarA = g2.u.a(uVar, null, 0L, 3);
                } else {
                    com.google.android.gms.internal.ads.b2 b2Var14 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                    b2Var14.f6414d = -1;
                    b2Var14.f6415e = -1;
                    uVarA = g2.u.a(uVar, null, 0L, 3);
                }
                uVar2 = (g2.u) fVar2.f16406b;
                fVar2.f16406b = uVarA;
                if (a0Var3 != null) {
                    a0Var3.a(uVar2, uVarA);
                }
                oVar2.W(-492369756);
                objM4 = oVar2.M();
                if (objM4 == o0Var2) {
                    objM4 = new c2();
                    oVar2.i0(objM4);
                }
                oVar2.s(false);
                c2Var = (c2) objM4;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (c2Var.f18997e) {
                    c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                    c2Var.a(uVar);
                } else {
                    l10 = c2Var.f18996d;
                    if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                        c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                        c2Var.a(uVar);
                    }
                }
                oVar2.W(-492369756);
                objM5 = oVar2.M();
                if (objM5 == o0Var2) {
                    objM5 = new f0.k1(c2Var);
                    oVar2.i0(objM5);
                }
                oVar2.s(false);
                k1Var = (f0.k1) objM5;
                k1Var.f21362b = oVar4;
                k1Var.f21366f = d0Var;
                k1Var.f21363c = z1Var.f19286t;
                k1Var.f21364d = z1Var;
                k1Var.f21365e.setValue(uVar);
                k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
                k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
                k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
                k1Var.j = kVar2;
                k1Var.f21370k.setValue(true);
                oVar2.W(773894976);
                oVar2.W(-492369756);
                objM6 = oVar2.M();
                if (objM6 == o0Var2) {
                    objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
                }
                oVar2.s(false);
                zg.d dVar9 = ((l0.w) objM6).f26446a;
                objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
                if (objH == o0Var2) {
                    objH = new a0.f();
                    oVar2.i0(objH);
                }
                oVar2.s(false);
                a0.f fVar7 = (a0.f) objH;
                f0 f0Var5 = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar9, fVar7);
                lVar = x0.l.f35300a;
                oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var5), z8, kVar);
                oVar2.W(-55007276);
                if (vVar2 != null) {
                    oVar5 = oVarA;
                    z1Var2 = z1Var;
                    vVar = vVar2;
                    l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
                } else {
                    vVar = vVar2;
                    z1Var2 = z1Var;
                    oVar5 = oVarA;
                }
                oVar2.s(false);
                oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
                xVar = new x(z1Var2, kVar2, k1Var, oVar4);
                if (z8) {
                    oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
                }
                q5.j jVar5 = k1Var.f21380u;
                f0.j1 j1Var5 = k1Var.f21379t;
                x0.o oVarJ5 = oVarA2.j(new SuspendPointerInputElement(jVar5, j1Var5, new a0.j(jVar5, j1Var5, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
                x0.o oVarA11 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
                x0.o oVarD9 = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
                z1 z1Var12 = z1Var2;
                z1Var3 = z1Var12;
                x0.o oVarA12 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var12, oVar4, k1Var, kVar2));
                t.a0 a0Var13 = l1.f19126a;
                if (z8) {
                    k1 k1Var6 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                    z1Var3 = z1Var3;
                    oVarB = x0.a.b(lVar, k1Var6);
                } else {
                    oVarB = lVar;
                }
                l0.p.e(k1Var, new v(k1Var, 0), oVar2);
                z1 z1Var13 = z1Var3;
                l0.p.e(mVar, new x(vVar, z1Var13, uVar, mVar, 0), oVar2);
                e0 e0Var5 = z1Var13.f19286t;
                if (i4 == 1) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                z15 = true;
                x0.o oVarD10 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var13)), new af.x1(8, z1Var13, k1Var)).j(x0.a.b(lVar, new p1(z1Var13, k1Var, uVar, true, z14, oVar4, c2Var, e0Var5))), new b0.a(w1Var, z8, kVar)).j(oVarJ5).j(oVarA12), new e0(z1Var13, 0));
                if (z8) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                if (z15) {
                    if (u.w0.a()) {
                        oVarB2 = lVar;
                    } else {
                        oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                    }
                    oVar6 = oVarB2;
                } else {
                    oVar6 = lVar;
                }
                oVar7 = oVar2;
                f(oVarD10, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var13, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA11, oVarD9, oVar6, fVar7, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
            }
            z13 = false;
            if (a0Var4 == null) {
                com.google.android.gms.internal.ads.b2 b2Var15 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                b2Var15.f6414d = -1;
                b2Var15.f6415e = -1;
            } else {
                j10 = a0Var4.f52a;
                if (!a2.a0.b(j10)) {
                    ((com.google.android.gms.internal.ads.b2) fVar2.f16407c).e(a2.a0.e(j10), a2.a0.d(j10));
                }
            }
            if (z12) {
                com.google.android.gms.internal.ads.b2 b2Var16 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                b2Var16.f6414d = -1;
                b2Var16.f6415e = -1;
                uVarA = g2.u.a(uVar, null, 0L, 3);
            } else {
                com.google.android.gms.internal.ads.b2 b2Var17 = (com.google.android.gms.internal.ads.b2) fVar2.f16407c;
                b2Var17.f6414d = -1;
                b2Var17.f6415e = -1;
                uVarA = g2.u.a(uVar, null, 0L, 3);
            }
            uVar2 = (g2.u) fVar2.f16406b;
            fVar2.f16406b = uVarA;
            if (a0Var3 != null) {
                a0Var3.a(uVar2, uVarA);
            }
            oVar2.W(-492369756);
            objM4 = oVar2.M();
            if (objM4 == o0Var2) {
                objM4 = new c2();
                oVar2.i0(objM4);
            }
            oVar2.s(false);
            c2Var = (c2) objM4;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (c2Var.f18997e) {
                c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                c2Var.a(uVar);
            } else {
                l10 = c2Var.f18996d;
                if (jCurrentTimeMillis > (l10 != null ? l10.longValue() : 0L) + ((long) UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_DURATION)) {
                    c2Var.f18996d = Long.valueOf(jCurrentTimeMillis);
                    c2Var.a(uVar);
                }
            }
            oVar2.W(-492369756);
            objM5 = oVar2.M();
            if (objM5 == o0Var2) {
                objM5 = new f0.k1(c2Var);
                oVar2.i0(objM5);
            }
            oVar2.s(false);
            k1Var = (f0.k1) objM5;
            k1Var.f21362b = oVar4;
            k1Var.f21366f = d0Var;
            k1Var.f21363c = z1Var.f19286t;
            k1Var.f21364d = z1Var;
            k1Var.f21365e.setValue(uVar);
            k1Var.f21367g = (t1.y0) oVar2.l(t1.c1.f32533d);
            k1Var.f21368h = (t1.b2) oVar2.l(t1.c1.f32542n);
            k1Var.f21369i = (j1.a) oVar2.l(t1.c1.f32538i);
            k1Var.j = kVar2;
            k1Var.f21370k.setValue(true);
            oVar2.W(773894976);
            oVar2.W(-492369756);
            objM6 = oVar2.M();
            if (objM6 == o0Var2) {
                objM6 = s.f0.s(l0.p.A(oVar2), oVar2);
            }
            oVar2.s(false);
            zg.d dVar10 = ((l0.w) objM6).f26446a;
            objH = com.google.android.recaptcha.internal.a.h(-492369756, oVar2, false);
            if (objH == o0Var2) {
                objH = new a0.f();
                oVar2.i0(objH);
            }
            oVar2.s(false);
            a0.f fVar8 = (a0.f) objH;
            f0 f0Var6 = new f0(z1Var, vVar2, z8, uVar, mVar, oVar4, k1Var, dVar10, fVar8);
            lVar = x0.l.f35300a;
            oVarA = androidx.compose.foundation.b.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(lVar, kVar2), f0Var6), z8, kVar);
            oVar2.W(-55007276);
            if (vVar2 != null) {
                oVar5 = oVarA;
                z1Var2 = z1Var;
                vVar = vVar2;
                l0.p.h(vf.r.f34459a, new af.u1(z1Var2, l0.p.R(Boolean.valueOf(z8), oVar2), vVar2, k1Var, mVar, (ag.c) null), oVar2);
            } else {
                vVar = vVar2;
                z1Var2 = z1Var;
                oVar5 = oVarA;
            }
            oVar2.s(false);
            oVarA2 = n1.x.a(lVar, 8675309, new e5.a(new e0(z1Var2, 1), null));
            xVar = new x(z1Var2, kVar2, k1Var, oVar4);
            if (z8) {
                oVarA2 = x0.a.b(oVarA2, new s1(0, xVar, kVar));
            }
            q5.j jVar6 = k1Var.f21380u;
            f0.j1 j1Var6 = k1Var.f21379t;
            x0.o oVarJ6 = oVarA2.j(new SuspendPointerInputElement(jVar6, j1Var6, new a0.j(jVar6, j1Var6, (ag.c) null, 22), 4)).j(new PointerHoverIconModifierElement());
            x0.o oVarA13 = androidx.compose.ui.draw.a.a(lVar, new b1.e(2, z1Var2, uVar, oVar4));
            x0.o oVarD11 = androidx.compose.ui.layout.a.d(lVar, new g0(z1Var2, z8, l2Var, k1Var, uVar, oVar4));
            z1 z1Var14 = z1Var2;
            z1Var3 = z1Var14;
            x0.o oVarA14 = y1.l.a(lVar, true, new l0(b0Var2, uVar, z8, d0Var instanceof g2.p, mVar, z1Var14, oVar4, k1Var, kVar2));
            t.a0 a0Var14 = l1.f19126a;
            if (z8) {
                k1 k1Var7 = new k1(o0Var, z1Var3, uVar, oVar4, 0);
                z1Var3 = z1Var3;
                oVarB = x0.a.b(lVar, k1Var7);
            } else {
                oVarB = lVar;
            }
            l0.p.e(k1Var, new v(k1Var, 0), oVar2);
            z1 z1Var15 = z1Var3;
            l0.p.e(mVar, new x(vVar, z1Var15, uVar, mVar, 0), oVar2);
            e0 e0Var6 = z1Var15.f19286t;
            if (i4 == 1) {
                z14 = true;
            } else {
                z14 = false;
            }
            z15 = true;
            x0.o oVarD12 = androidx.compose.ui.layout.a.d(x0.a.b(androidx.compose.ui.input.key.a.b(androidx.compose.ui.input.key.a.b(oVar.j(oVar5), new af.x1(9, dVar, z1Var15)), new af.x1(8, z1Var15, k1Var)).j(x0.a.b(lVar, new p1(z1Var15, k1Var, uVar, true, z14, oVar4, c2Var, e0Var6))), new b0.a(w1Var, z8, kVar)).j(oVarJ6).j(oVarA14), new e0(z1Var15, 0));
            if (z8) {
                z15 = false;
            } else {
                z15 = false;
            }
            if (z15) {
                if (u.w0.a()) {
                    oVarB2 = lVar;
                } else {
                    oVarB2 = x0.a.b(lVar, new y1(k1Var, 3));
                }
                oVar6 = oVarB2;
            } else {
                oVar6 = lVar;
            }
            oVar7 = oVar2;
            f(oVarD12, k1Var, t0.f.b(oVar7, -374338080, new c0(fVar, z1Var15, b0Var, i10, i4, w1Var, uVar, d0Var, oVarB, oVarA13, oVarD11, oVar6, fVar8, k1Var, z15, cVar2, oVar4, bVar2)), oVar7, 448);
        }
        l0.i1 i1VarW = oVar7.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new d0(uVar, cVar, oVar, b0Var, d0Var, cVar2, kVar, o0Var, z2, i4, i10, mVar, a1Var, z8, fVar, i11, i12);
        }
    }

    public static final void f(x0.o oVar, f0.k1 k1Var, t0.a aVar, l0.o oVar2, int i4) throws Throwable {
        oVar2.X(-20551815);
        oVar2.W(733328855);
        q1.h0 h0VarC = x.n.c(x0.b.f35284a, true, oVar2);
        oVar2.W(-1323940314);
        int i10 = oVar2.P;
        l0.e1 e1VarO = oVar2.o();
        s1.k.f31854y.getClass();
        s1.i iVar = s1.j.f31843b;
        t0.a aVarH = q1.v0.h(oVar);
        oVar2.Z();
        if (oVar2.O) {
            oVar2.n(iVar);
        } else {
            oVar2.l0();
        }
        l0.p.V(h0VarC, s1.j.f31847f, oVar2);
        l0.p.V(e1VarO, s1.j.f31846e, oVar2);
        s1.h hVar = s1.j.f31848g;
        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
            l.c.r(i10, oVar2, i10, hVar);
        }
        l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
        oVar2.W(-1985516685);
        aVar.invoke(oVar2, 6);
        l.c.w(oVar2, false, false, true, false);
        oVar2.s(false);
        l0.i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new m0(oVar, k1Var, aVar, i4, 0);
        }
    }

    public static final void g(f0.k1 k1Var, l0.o oVar, int i4) throws Throwable {
        oVar.X(-1436003720);
        z1 z1Var = k1Var.f21364d;
        int i10 = 1;
        if (z1Var != null && ((Boolean) z1Var.f19281o.getValue()).booleanValue()) {
            z1 z1Var2 = k1Var.f21364d;
            ag.c cVar = null;
            a2.g gVar = z1Var2 != null ? (a2.g) z1Var2.f19268a.f19065b : null;
            if (gVar != null && gVar.f79a.length() > 0) {
                oVar.W(1157296644);
                boolean zG = oVar.g(k1Var);
                Object objM = oVar.M();
                l0.o0 o0Var = l0.k.f26310a;
                int i11 = 0;
                if (zG || objM == o0Var) {
                    objM = new f0.j1(k1Var, i11);
                    oVar.i0(objM);
                }
                oVar.s(false);
                h1 h1Var = (h1) objM;
                m2.b bVar = (m2.b) oVar.l(t1.c1.f32534e);
                g2.o oVar2 = k1Var.f21362b;
                long j = k1Var.i().f21873b;
                int i12 = a2.a0.f51c;
                int iE = oVar2.e((int) (j >> 32));
                z1 z1Var3 = k1Var.f21364d;
                a2 a2VarD = z1Var3 != null ? z1Var3.d() : null;
                kotlin.jvm.internal.m.c(a2VarD);
                a2.y yVar = a2VarD.f18967a;
                c1.d dVarC = yVar.c(l3.n(iE, 0, yVar.f155a.f146a.f79a.length()));
                long jA = d9.a.a((bVar.W(l1.f19127b) / 2) + dVarC.f2942a, dVarC.f2945d);
                x0.o oVarA = n1.x.a(x0.l.f35300a, h1Var, new a0.j(h1Var, k1Var, cVar, 15));
                oVar.W(294220498);
                boolean zF = oVar.f(jA);
                Object objM2 = oVar.M();
                if (zF || objM2 == o0Var) {
                    objM2 = new e(i10, jA);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                g.a(jA, y1.l.a(oVarA, false, (kg.c) objM2), oVar, 384);
            }
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new s(k1Var, i4, i10);
        }
    }

    public static final void h(f0.k1 k1Var, boolean z2, l0.o oVar, int i4) throws Throwable {
        a2 a2VarD;
        oVar.X(626339208);
        if (z2) {
            z1 z1Var = k1Var.f21364d;
            a2.y yVar = null;
            if (z1Var != null && (a2VarD = z1Var.d()) != null) {
                a2.y yVar2 = a2VarD.f18967a;
                z1 z1Var2 = k1Var.f21364d;
                if (!(z1Var2 != null ? z1Var2.f19282p : true)) {
                    yVar = yVar2;
                }
            }
            if (yVar != null) {
                if (!a2.a0.b(k1Var.i().f21873b)) {
                    int iE = k1Var.f21362b.e((int) (k1Var.i().f21873b >> 32));
                    int iE2 = k1Var.f21362b.e((int) (k1Var.i().f21873b & 4294967295L));
                    l2.h hVarA = yVar.a(iE);
                    l2.h hVarA2 = yVar.a(Math.max(iE2 - 1, 0));
                    oVar.W(-498386756);
                    z1 z1Var3 = k1Var.f21364d;
                    if (z1Var3 != null && ((Boolean) z1Var3.f19279m.getValue()).booleanValue()) {
                        f0.y0.g(true, hVarA, k1Var, oVar, 518);
                    }
                    oVar.s(false);
                    z1 z1Var4 = k1Var.f21364d;
                    if (z1Var4 != null && ((Boolean) z1Var4.f19280n.getValue()).booleanValue()) {
                        f0.y0.g(false, hVarA2, k1Var, oVar, 518);
                    }
                }
                z1 z1Var5 = k1Var.f21364d;
                if (z1Var5 != null) {
                    l0.a1 a1Var = z1Var5.f19278l;
                    if (!kotlin.jvm.internal.m.a(k1Var.f21377r.f21872a.f79a, k1Var.i().f21872a.f79a)) {
                        a1Var.setValue(Boolean.FALSE);
                    }
                    if (z1Var5.b()) {
                        if (((Boolean) a1Var.getValue()).booleanValue()) {
                            k1Var.m();
                        } else {
                            k1Var.j();
                        }
                    }
                }
            }
        } else {
            k1Var.j();
        }
        l0.i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new n0(k1Var, z2, i4);
        }
    }

    public static final void i(z1 z1Var) {
        g2.a0 a0Var = z1Var.f19272e;
        if (a0Var != null) {
            z1Var.f19286t.invoke(g2.u.a((g2.u) z1Var.f19271d.f16406b, null, 0L, 3));
            g2.v vVar = a0Var.f21822a;
            AtomicReference atomicReference = vVar.f21876b;
            while (!atomicReference.compareAndSet(a0Var, null)) {
                if (atomicReference.get() != a0Var) {
                }
            }
            g2.x xVar = vVar.f21875a;
            xVar.f21885d = false;
            xVar.f21886e = g2.e.f21831f;
            xVar.f21887f = g2.e.C;
            xVar.f21891k = null;
            xVar.a(g2.w.f21878b);
        }
        z1Var.f19272e = null;
    }

    public static final c1.d j(m2.b bVar, int i4, g2.b0 b0Var, a2.y yVar, boolean z2, int i10) {
        c1.d dVarC = yVar != null ? yVar.c(b0Var.f21825b.e(i4)) : c1.d.f2941e;
        float f10 = dVarC.f2942a;
        int iD0 = bVar.d0(l1.f19127b);
        return c1.d.a(dVarC, z2 ? (i10 - f10) - iD0 : f10, z2 ? i10 - f10 : iD0 + f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 10);
    }

    public static final boolean k(int i4, KeyEvent keyEvent) {
        return ((int) (pj.e(keyEvent.getKeyCode()) >> 32)) == i4;
    }

    public static final void l(g2.v vVar, z1 z1Var, g2.u uVar, g2.m mVar, g2.o oVar) {
        com.google.android.gms.internal.p000firebaseauthapi.f fVar = z1Var.f19271d;
        e0 e0Var = z1Var.f19286t;
        e0 e0Var2 = z1Var.f19287u;
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        b1.e eVar = new b1.e(3, fVar, e0Var, c0Var);
        g2.x xVar = vVar.f21875a;
        xVar.f21885d = true;
        xVar.f21888g = uVar;
        xVar.f21889h = mVar;
        xVar.f21886e = eVar;
        xVar.f21887f = e0Var2;
        xVar.a(g2.w.f21877a);
        g2.a0 a0Var = new g2.a0(vVar, xVar);
        vVar.f21876b.set(a0Var);
        c0Var.f26126a = a0Var;
        z1Var.f19272e = a0Var;
        s(z1Var, uVar, oVar);
    }

    public static final int m(float f10) {
        return x2.q((float) Math.ceil(f10));
    }

    public static final Object n(n1.a0 a0Var, h1 h1Var, cg.i iVar) {
        Object objM = ug.e0.m(new af.s(a0Var, h1Var, null, 5), iVar);
        return objM == bg.a.f2840a ? objM : vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, k9.e] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.CharSequence] */
    public static final int o(int i4, String str) {
        b4.j jVarA;
        ?? r7;
        ?? r10;
        int spanEnd;
        Integer num = null;
        if (b4.j.c()) {
            jVarA = b4.j.a();
            if (jVarA.b() != 1) {
                jVarA = null;
            }
        } else {
            jVarA = null;
        }
        if (jVarA != null) {
            ?? r11 = (k9.e) jVarA.f1964e.f1956a;
            r11.getClass();
            if (i4 < 0 || i4 >= str.length()) {
                r10 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                b4.a0[] a0VarArr = (b4.a0[]) spanned.getSpans(i4, i4 + 1, b4.a0.class);
                if (a0VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(a0VarArr[0]);
                    r10 = str;
                } else {
                    ?? r12 = str;
                    spanEnd = ((b4.r) r11.p(r12, Math.max(0, i4 - 16), Math.min(str.length(), i4 + 16), Integer.MAX_VALUE, true, new b4.r(i4))).f1981c;
                    r10 = r12;
                }
            } else {
                ?? r13 = str;
                spanEnd = ((b4.r) r11.p(r13, Math.max(0, i4 - 16), Math.min(str.length(), i4 + 16), Integer.MAX_VALUE, true, new b4.r(i4))).f1981c;
                r10 = r13;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r7 = r10;
            if (spanEnd != -1) {
                num = numValueOf;
                r7 = r10;
            }
        } else {
            r7 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r7);
        return characterInstance.following(i4);
    }

    public static final int p(CharSequence charSequence, int i4) {
        int length = charSequence.length();
        while (i4 < length) {
            if (charSequence.charAt(i4) == '\n') {
                return i4;
            }
            i4++;
        }
        return charSequence.length();
    }

    public static final int q(CharSequence charSequence, int i4) {
        while (i4 > 0) {
            if (charSequence.charAt(i4 - 1) == '\n') {
                return i4;
            }
            i4--;
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, k9.e] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.CharSequence] */
    public static final int r(int i4, String str) {
        b4.j jVarA;
        ?? r7;
        ?? r10;
        int spanStart;
        Integer num = null;
        if (b4.j.c()) {
            jVarA = b4.j.a();
            if (jVarA.b() != 1) {
                jVarA = null;
            }
        } else {
            jVarA = null;
        }
        if (jVarA != null) {
            int iMax = Math.max(0, i4 - 1);
            ?? r11 = (k9.e) jVarA.f1964e.f1956a;
            r11.getClass();
            if (iMax < 0 || iMax >= str.length()) {
                r10 = str;
                spanStart = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                b4.a0[] a0VarArr = (b4.a0[]) spanned.getSpans(iMax, iMax + 1, b4.a0.class);
                if (a0VarArr.length > 0) {
                    spanStart = spanned.getSpanStart(a0VarArr[0]);
                    r10 = str;
                } else {
                    ?? r12 = str;
                    spanStart = ((b4.r) r11.p(r12, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Integer.MAX_VALUE, true, new b4.r(iMax))).f1980b;
                    r10 = r12;
                }
            } else {
                ?? r13 = str;
                spanStart = ((b4.r) r11.p(r13, Math.max(0, iMax - 16), Math.min(str.length(), iMax + 16), Integer.MAX_VALUE, true, new b4.r(iMax))).f1980b;
                r10 = r13;
            }
            Integer numValueOf = Integer.valueOf(spanStart);
            r7 = r10;
            if (spanStart != -1) {
                num = numValueOf;
                r7 = r10;
            }
        } else {
            r7 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r7);
        return characterInstance.preceding(i4);
    }

    public static final void s(z1 z1Var, g2.u uVar, g2.o oVar) {
        v0.g gVarH = v0.m.h((v0.g) v0.m.f33946a.l(), null, false);
        try {
            v0.g gVarJ = gVarH.j();
            try {
                a2 a2VarD = z1Var.d();
                if (a2VarD == null) {
                    v0.g.p(gVarJ);
                    gVarH.c();
                    return;
                }
                g2.a0 a0Var = z1Var.f19272e;
                if (a0Var == null) {
                    v0.g.p(gVarJ);
                    gVarH.c();
                    return;
                }
                q1.r rVarC = z1Var.c();
                if (rVarC == null) {
                    v0.g.p(gVarJ);
                    gVarH.c();
                } else {
                    t(uVar, z1Var.f19268a, a2VarD.f18967a, rVarC, a0Var, z1Var.b(), oVar);
                    v0.g.p(gVarJ);
                    gVarH.c();
                }
            } catch (Throwable th2) {
                v0.g.p(gVarJ);
                throw th2;
            }
        } catch (Throwable th3) {
            gVarH.c();
            throw th3;
        }
    }

    public static void t(g2.u uVar, g1 g1Var, a2.y yVar, q1.r rVar, g2.a0 a0Var, boolean z2, g2.o oVar) {
        c1.d dVarB;
        Rect rect;
        if (z2) {
            int iE = oVar.e(a2.a0.d(uVar.f21873b));
            if (iE < yVar.f155a.f146a.f79a.length()) {
                dVarB = yVar.b(iE);
            } else {
                dVarB = iE != 0 ? yVar.b(iE - 1) : new c1.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, (int) (m1.a((a2.b0) g1Var.f19066c, (m2.b) g1Var.f19067d, (f2.h) g1Var.f19068e, m1.f19138a, 1) & 4294967295L));
            }
            long jQ = rVar.Q(d9.a.a(dVarB.f2942a, dVarB.f2943b));
            c1.d dVarB2 = ea.z.b(d9.a.a(c1.c.d(jQ), c1.c.e(jQ)), kb.a2.a(dVarB.d(), dVarB.c()));
            if (kotlin.jvm.internal.m.a((g2.a0) a0Var.f21822a.f21876b.get(), a0Var)) {
                g2.x xVar = a0Var.f21823b;
                xVar.f21891k = new Rect(x2.q(dVarB2.f2942a), x2.q(dVarB2.f2943b), x2.q(dVarB2.f2944c), x2.q(dVarB2.f2945d));
                if (!xVar.f21890i.isEmpty() || (rect = xVar.f21891k) == null) {
                    return;
                }
                xVar.f21882a.requestRectangleOnScreen(new Rect(rect));
            }
        }
    }

    public static final x0.o u(x0.o oVar, a2.g gVar, a2.b0 b0Var, kg.c cVar, int i4, boolean z2, int i10, int i11, f2.h hVar, List list, kg.c cVar2, e0.h hVar2) {
        if (hVar2 == null) {
            return oVar.j(x0.l.f35300a).j(new TextAnnotatedStringElement(gVar, b0Var, hVar, cVar, i4, z2, i10, i11, list, cVar2));
        }
        return oVar.j(hVar2.f20410f).j(new SelectableTextAnnotatedStringElement(gVar, b0Var, hVar, cVar, i4, z2, i10, i11, list, cVar2, hVar2));
    }

    public static final void v(int i4, int i10) {
        if (i4 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "both minLines ", " and maxLines ", " must be greater than zero").toString());
        }
        if (i4 > i10) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.k("minLines ", i4, i10, " must be less than or equal to maxLines ").toString());
        }
    }
}

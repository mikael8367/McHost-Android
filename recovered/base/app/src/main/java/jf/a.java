package jf;

import af.a1;
import af.t2;
import af.y;
import android.content.Context;
import android.view.View;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.room.p0;
import cf.l3;
import cf.n5;
import cf.sj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import d1.u;
import df.n1;
import ef.b1;
import gf.v2;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l0.e1;
import l0.h2;
import l0.i1;
import l0.i2;
import l0.o0;
import l0.r1;
import l0.t0;
import lf.o1;
import of.f0;
import of.h0;
import q1.v0;
import t1.n0;
import x.s;
import x.t;
import x.u0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t0.a f25012a = new t0.a(-1214138289, new gf.c(13), false);

    public static final void a(Object obj, x0.o oVar, l0.o oVar2, int i4) {
        l0.o oVar3;
        oVar2.X(1315643111);
        if ((((oVar2.i(obj) ? 4 : 2) | i4) & 19) == 18 && oVar2.E()) {
            oVar2.Q();
            oVar3 = oVar2;
        } else {
            Context context = (Context) oVar2.l(n0.f32617b);
            int iA = ((i) oVar2.l(o.f25047a)).a(140);
            oVar2.W(-1746271574);
            boolean zG = oVar2.g(obj) | oVar2.e(iA) | oVar2.g(context);
            Object objM = oVar2.M();
            if (zG || objM == l0.k.f26310a) {
                p6.h hVar = new p6.h(context);
                hVar.f29663c = obj;
                hVar.f29667g = iA > 0 ? new s6.a(iA) : s6.e.f32062a;
                objM = hVar.a();
                oVar2.i0(objM);
            }
            p6.i iVar = (p6.i) objM;
            oVar2.s(false);
            x0.o oVarB = androidx.compose.foundation.a.b(p0.d(oVar, h0.a(10)), of.k.f28727d, d1.h0.f19312a);
            x0.g gVar = x0.b.f35287d;
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar2 = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarB);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar2);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar2 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar2, i10, hVar2);
            }
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            if (obj == null) {
                oVar2.W(489864768);
                oVar3 = oVar2;
                f0.g(a.a.e(), null, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 24), of.k.f28743u, oVar3, 3504, 0);
                oVar3.s(false);
            } else {
                oVar3 = oVar2;
                oVar3.W(847089662);
                f6.n.b(iVar, null, androidx.compose.foundation.layout.c.d(1.0f), oVar3, 432, 4088);
                oVar3.s(false);
            }
            l.c.w(oVar3, false, true, false, false);
        }
        i1 i1VarW = oVar3.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new a1(obj, i4, 13, oVar);
        }
    }

    public static final void b(x0.o oVar, Float f10, l0.o oVar2, int i4, int i10) {
        x0.o oVar3;
        int i11;
        Float f11;
        int i12;
        x0.o oVar4;
        Float f12;
        l0.o oVar5 = oVar2;
        oVar5.X(234805366);
        int i13 = i10 & 1;
        if (i13 != 0) {
            i11 = i4 | 6;
            oVar3 = oVar;
        } else if ((i4 & 6) == 0) {
            oVar3 = oVar;
            i11 = (oVar5.g(oVar3) ? 4 : 2) | i4;
        } else {
            oVar3 = oVar;
            i11 = i4;
        }
        int i14 = i10 & 2;
        if (i14 != 0) {
            i12 = i11 | 48;
            f11 = f10;
        } else {
            f11 = f10;
            i12 = i11 | (oVar5.g(f11) ? 32 : 16);
        }
        if ((i12 & 19) == 18 && oVar5.E()) {
            oVar5.Q();
            oVar4 = oVar3;
            f12 = f11;
        } else {
            oVar4 = i13 != 0 ? x0.l.f35300a : oVar3;
            f12 = i14 != 0 ? null : f11;
            i iVar = (i) oVar5.l(o.f25047a);
            x0.o oVarD = p0.d(androidx.compose.foundation.layout.c.g(oVar4.j(androidx.compose.foundation.layout.c.f1153a), 3), h0.a(2));
            o0 o0Var = l0.k.f26310a;
            if (f12 != null) {
                oVar5.W(-1414834176);
                h2 h2VarA = t.d.a(l3.m(f12.floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f), t.c.p(iVar.a(220), 0, null, 6), "Verified progress", oVar5, 3072, 20);
                oVar5.W(5004770);
                boolean zG = oVar5.g(h2VarA);
                Object objM = oVar5.M();
                if (zG || objM == o0Var) {
                    objM = new y(h2VarA, 26);
                    oVar5.i0(objM);
                }
                oVar5.s(false);
                f0.i((kg.a) objM, oVarD, of.k.f28729f, of.k.f28727d, 0, oVar2, 3456, 16);
                oVar5 = oVar2;
                oVar5.s(false);
            } else if (iVar.f25034a == d.f25020c) {
                oVar5.W(-1414522688);
                x0.o oVarB = androidx.compose.foundation.a.b(oVarD, u.c(0.4f, of.k.f28729f), d1.h0.f19312a);
                oVar5.W(1849434622);
                Object objM2 = oVar5.M();
                if (objM2 == o0Var) {
                    objM2 = new n1(24);
                    oVar5.i0(objM2);
                }
                oVar5.s(false);
                x.n.a(y1.l.a(oVarB, false, (kg.c) objM2), oVar5, 0);
                oVar5.s(false);
            } else {
                oVar5.W(-1985286804);
                f0.h(oVarD, of.k.f28729f, of.k.f28727d, 0, oVar2, 432, 8);
                oVar5 = oVar2;
                oVar5.s(false);
            }
        }
        i1 i1VarW = oVar5.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new h(oVar4, f12, i4, i10);
        }
    }

    public static final void c(int i4, l0.o oVar) throws Throwable {
        oVar.X(909491108);
        if (i4 == 0 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(1849434622);
            Object objM = oVar.M();
            if (objM == l0.k.f26310a) {
                objM = new n1(25);
                oVar.i0(objM);
            }
            oVar.s(false);
            x0.o oVarA = y1.l.a(fillElement, false, (kg.c) objM);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = s.a(x8.b.e(10, oVar, -483455358), x0.b.H, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarA);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar);
            }
            l.c.s(0, aVarH, new r1(oVar), oVar, 2058660585);
            oVar.W(-446097791);
            for (int i11 = 0; i11 < 3; i11++) {
                k6.a(null, h0.a(16), of.k.f28725b, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, f25012a, oVar, 12583296, 121);
            }
            l.c.w(oVar, false, false, true, false);
            oVar.s(false);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new gf.c(i4, 14);
        }
    }

    /* JADX WARN: Code duplicated, block: B:133:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x0200  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v2, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r2v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v36, types: [int] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    public static final void d(xe.j jVar, l0.o oVar, int i4) throws Throwable {
        o0 o0Var;
        Integer num;
        int i10;
        l0.o oVar2;
        o0 o0Var2;
        boolean zI;
        Object objM;
        String str;
        Object objI;
        boolean z2;
        boolean z8;
        ?? r10;
        ?? r7;
        l0.o oVar3 = oVar;
        o0 o0Var3 = l0.k.f26310a;
        oVar3.X(1685717436);
        int i11 = 2;
        if (((i4 | (oVar3.i(jVar) ? 4 : 2)) & 3) == 2 && oVar3.E()) {
            oVar3.Q();
            r7 = 0;
            r10 = oVar3;
        } else {
            oVar3.W(1849434622);
            Object objM2 = oVar3.M();
            if (objM2 == o0Var3) {
                objM2 = l0.p.M(Boolean.FALSE, o0.f26392e);
                oVar3.i0(objM2);
            }
            t0 t0Var = (t0) objM2;
            oVar3.s(false);
            List listJ0 = ((Boolean) t0Var.getValue()).booleanValue() ? jVar.f35994k : wf.m.J0(6, jVar.f35994k);
            ArrayList arrayList = new ArrayList(wf.n.T(listJ0, 10));
            Iterator it = listJ0.iterator();
            while (it.hasNext()) {
                arrayList.add(((xe.e) it.next()).f35944b);
            }
            ArrayList arrayList2 = new ArrayList(wf.n.T(listJ0, 10));
            Iterator it2 = listJ0.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((xe.e) it2.next()).f35945c);
            }
            ArrayList arrayList3 = new ArrayList(wf.n.T(listJ0, 10));
            Iterator it3 = listJ0.iterator();
            while (it3.hasNext()) {
                arrayList3.add(((xe.e) it3.next()).f35946d);
            }
            ArrayList arrayList4 = new ArrayList(wf.n.T(listJ0, 10));
            Iterator it4 = listJ0.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((xe.e) it4.next()).f35947e);
            }
            List listF = th.F(arrayList, arrayList2, arrayList3, arrayList4);
            oVar3.W(5004770);
            Object objM3 = oVar3.M();
            if (objM3 == o0Var3) {
                objM3 = new v2(t0Var, 8);
                oVar3.i0(objM3);
            }
            oVar3.s(false);
            float f10 = 0;
            List list = listF;
            f0.o((kg.a) objM3, null, false, null, null, new u0(f10, f10, f10, f10), null, t0.f.b(oVar3, -591937351, new b1(t0Var, i11)), oVar3, 817889286, 382);
            if (((Boolean) t0Var.getValue()).booleanValue()) {
                oVar3.W(-1843804723);
                Integer num2 = jVar.f35993i;
                if (num2 == null || (str = (String) wf.m.n0(num2.intValue(), th.F(qf.c.f(R.string.t_45e118d056, "Normal"), qf.c.f(R.string.t_a36ef8aba2, "Light"), qf.c.f(R.string.t_ea8b09c235, "Moderate"), qf.c.f(R.string.t_b7c15350a7, "Severe"), qf.c.f(R.string.t_04b7b26c8c, "Critical"), qf.c.f(R.string.t_3efeb7f28e, "Emergency"), qf.c.f(R.string.t_7fddb7d8d1, "Shutdown")))) == null) {
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_2c9c1f7914);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "Unavailable";
                        }
                    } else {
                        str = "Unavailable";
                    }
                }
                List listJ1 = wf.m.J0(4, jVar.f35994k);
                if (listJ1.size() != 4) {
                    z2 = false;
                } else {
                    if (!listJ1.isEmpty()) {
                        Iterator it5 = listJ1.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                z8 = true;
                                break;
                            }
                            Integer num3 = ((xe.e) it5.next()).f35948f;
                            if (!((num3 != null ? num3.intValue() : -1) >= 3)) {
                                z8 = false;
                                break;
                            }
                        }
                    } else {
                        z8 = true;
                        break;
                    }
                    if (z8) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                String strB = qf.c.b(new Object[]{str}, R.string.t_bef1aeb555, "Phone temperature: %1$s");
                i2 i2Var = d7.f24060a;
                i10 = 0;
                num = 0;
                o0Var = o0Var3;
                a7.b(strB, null, z2 ? of.k.f28748z : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var)).f24020o, oVar, 0, 0, 65530);
                a7.b(qf.c.f(R.string.t_1310177232, "Measured on this phone since the server started"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24020o, oVar, 384, 0, 65530);
                l0.o oVar4 = oVar;
                oVar4.s(false);
                oVar2 = oVar4;
            } else {
                o0Var = o0Var3;
                num = 0;
                i10 = 0;
                oVar3.W(-1842735130);
                oVar3.s(false);
                oVar2 = oVar3;
            }
            x0.o oVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
            x.d dVar = x.i.f35174a;
            q1.h0 h0VarA = x.a1.a(x8.b.e(12, oVar2, 693286680), x0.b.E, oVar2);
            int i12 = -1323940314;
            oVar2.W(-1323940314);
            int i13 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarF);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                l.c.r(i13, oVar2, i13, hVar);
            }
            int i14 = 2058660585;
            Integer num4 = num;
            l.c.v(oVar2, aVarH, oVar2, num4, 2058660585);
            oVar2.W(1913354246);
            Iterator it6 = (((Boolean) t0Var.getValue()).booleanValue() ? th.F(qf.c.f(R.string.t_71aab4216c, "Phone load"), qf.c.f(R.string.t_89c8a2851d, "Memory"), qf.c.f(R.string.t_6e8fae6a7d, "Smoothness"), qf.c.f(R.string.t_448f608c78, "Tick time")) : th.F(qf.c.f(R.string.t_71aab4216c, "Phone load"), qf.c.f(R.string.t_89c8a2851d, "Memory"), qf.c.f(R.string.t_6e8fae6a7d, "Smoothness"))).iterator();
            int i15 = i10;
            ?? r11 = oVar2;
            while (it6.hasNext()) {
                Object next = it6.next();
                int i16 = i15 + 1;
                if (i15 < 0) {
                    th.N();
                    throw null;
                }
                String str2 = (String) next;
                x0.l lVar = x0.l.f35300a;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                x0.o oVarC = androidx.compose.foundation.layout.c.c(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f);
                r11.W(-483455358);
                q1.h0 h0VarA2 = s.a(x.i.f35176c, x0.b.H, r11);
                r11.W(i12);
                int i17 = r11.P;
                e1 e1VarO2 = r11.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = v0.h(oVarC);
                r11.Z();
                if (r11.O) {
                    r11.n(iVar2);
                } else {
                    r11.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, r11);
                l0.p.V(e1VarO2, s1.j.f31846e, r11);
                s1.h hVar2 = s1.j.f31848g;
                if (r11.O || !kotlin.jvm.internal.m.a(r11.M(), Integer.valueOf(i17))) {
                    l.c.r(i17, r11, i17, hVar2);
                }
                l.c.v(r11, aVarH2, r11, num4, i14);
                i2 i2Var2 = d7.f24060a;
                int i18 = i14;
                Integer num5 = num4;
                int i19 = i15;
                Iterator it7 = it6;
                a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) r11.l(i2Var2)).f24020o, oVar, 384, 0, 65530);
                a7.b(((Boolean) t0Var.getValue()).booleanValue() ? "30 min" : "1 min", null, of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var2)).f24020o, oVar, 384, 0, 65530);
                l0.o oVar5 = oVar;
                we.c.c(oVar5, t.a(lVar, 1.0f));
                List list2 = list;
                List list3 = (List) list2.get(i19);
                x0.o oVarG = androidx.compose.foundation.layout.c.g(androidx.compose.foundation.layout.c.f1153a, 24);
                oVar5.W(-1633490746);
                boolean zG = oVar5.g(str2) | oVar5.i(list3);
                Object objM4 = oVar5.M();
                if (zG) {
                    o0Var2 = o0Var;
                } else {
                    o0Var2 = o0Var;
                    if (objM4 == o0Var2) {
                    }
                    oVar5.s(false);
                    x0.o oVarA = y1.l.a(oVarG, false, (kg.c) objM4);
                    oVar5.W(-1633490746);
                    zI = oVar5.i(list3) | oVar5.e(i19);
                    objM = oVar5.M();
                    if (zI || objM == o0Var2) {
                        objM = new o1(list3, i19, 2);
                        oVar5.i0(objM);
                    }
                    oVar5.s(false);
                    sj.a(oVarA, (kg.c) objM, oVar5, 0);
                    l.c.w(oVar5, false, true, false, false);
                    i10 = 0;
                    o0Var = o0Var2;
                    list = list2;
                    i15 = i16;
                    it6 = it7;
                    i12 = -1323940314;
                    i14 = i18;
                    num4 = num5;
                    r11 = oVar5;
                }
                objM4 = new t2(15, str2, list3);
                oVar5.i0(objM4);
                oVar5.s(false);
                x0.o oVarA2 = y1.l.a(oVarG, false, (kg.c) objM4);
                oVar5.W(-1633490746);
                zI = oVar5.i(list3) | oVar5.e(i19);
                objM = oVar5.M();
                if (zI) {
                    objM = new o1(list3, i19, 2);
                    oVar5.i0(objM);
                } else {
                    objM = new o1(list3, i19, 2);
                    oVar5.i0(objM);
                }
                oVar5.s(false);
                sj.a(oVarA2, (kg.c) objM, oVar5, 0);
                l.c.w(oVar5, false, true, false, false);
                i10 = 0;
                o0Var = o0Var2;
                list = list2;
                i15 = i16;
                it6 = it7;
                i12 = -1323940314;
                i14 = i18;
                num4 = num5;
                r11 = oVar5;
            }
            ?? r12 = i10;
            l.c.w(r11, r12, r12, true, r12);
            r11.s(r12);
            r7 = r12;
            r10 = r11;
        }
        i1 i1VarW = r10.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new f(jVar, i4, r7);
        }
    }

    public static final long e(f1.d dVar, List list, double d10, double d11, int i4, double d12) {
        return d9.a.a((c1.f.d(dVar.f()) * i4) / (list.size() - 1), c1.f.b(dVar.f()) * ((float) (((double) 1) - ((d12 - d10) / (d11 - d10)))));
    }

    public static final kg.a f(l0.o oVar) {
        oVar.W(-989266403);
        View view = (View) oVar.l(n0.f32621f);
        oVar.W(5004770);
        boolean zG = oVar.g(view);
        Object objM = oVar.M();
        if (zG || objM == l0.k.f26310a) {
            objM = new g(view, 0);
            oVar.i0(objM);
        }
        kg.a aVar = (kg.a) objM;
        oVar.s(false);
        oVar.s(false);
        return aVar;
    }
}

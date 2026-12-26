package kf;

import af.t2;
import af.x0;
import af.x2;
import af.z0;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.lifecycle.c1;
import androidx.lifecycle.h1;
import bf.e2;
import bf.o2;
import cf.a5;
import cf.ii;
import cf.j5;
import cf.l3;
import cf.n5;
import cf.nh;
import cf.nj;
import cf.pj;
import cf.sj;
import cf.t5;
import cf.th;
import cf.uj;
import cf.x5;
import cf.y9;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.fy0;
import com.unity3d.services.UnityAdsConstants;
import df.n1;
import ef.o1;
import ef.p1;
import ef.q1;
import ef.z1;
import gf.c3;
import gf.f1;
import gf.g1;
import gf.j2;
import gf.l2;
import gf.s2;
import gf.v2;
import gf.y0;
import gf.y2;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.k6;
import j0.t1;
import j0.v4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import kb.a2;
import l0.e1;
import l0.h2;
import l0.i1;
import l0.i2;
import l0.r1;
import l0.t0;
import lf.x6;
import q1.v0;
import qf.a3;
import qf.b3;
import qf.c6;
import qf.d3;
import qf.f3;
import qf.g3;
import qf.h3;
import qf.i3;
import qf.j3;
import qf.o3;
import qf.q4;
import qf.w5;
import t.b1;
import x.a1;
import x.d1;
import x.l1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i2 f25966a = new i2(new com.unity3d.services.core.di.k(28));

    /* JADX WARN: Code duplicated, block: B:14:0x001a  */
    public static final void A(Context context, String str) {
        String str2;
        Object objI;
        Context context2 = qf.c.f30553c;
        if (context2 != null) {
            try {
                objI = context2.getString(R.string.t_c017d06950);
            } catch (Throwable th2) {
                objI = n5.i(th2);
            }
            if (objI instanceof vf.h) {
                objI = null;
            }
            str2 = (String) objI;
            if (str2 == null) {
                str2 = "Account email: \nServer ID if relevant: \nDescribe the request: ";
            }
        } else {
            str2 = "Account email: \nServer ID if relevant: \nDescribe the request: ";
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:mchostappsupport@gmail.com"));
        intent.putExtra("android.intent.extra.SUBJECT", str);
        intent.putExtra("android.intent.extra.TEXT", str2);
        intent.addFlags(268435456);
        try {
            context.startActivity(intent);
        } catch (Throwable th3) {
            n5.i(th3);
        }
    }

    public static String B(String str) {
        Locale locale = Locale.getDefault();
        kotlin.jvm.internal.m.e(locale, "getDefault(...)");
        if (kotlin.jvm.internal.m.a(locale.getLanguage(), "de")) {
            return str;
        }
        String upperCase = str.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
        if (!str.equals(upperCase)) {
            return str;
        }
        String lowerCase = str.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
        if (str.equals(lowerCase)) {
            return str;
        }
        String lowerCase2 = str.toLowerCase(locale);
        kotlin.jvm.internal.m.e(lowerCase2, "toLowerCase(...)");
        if (lowerCase2.length() <= 0) {
            return lowerCase2;
        }
        StringBuilder sb2 = new StringBuilder();
        char cCharAt = lowerCase2.charAt(0);
        String strValueOf = String.valueOf(cCharAt);
        kotlin.jvm.internal.m.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
        String upperCase2 = strValueOf.toUpperCase(locale);
        kotlin.jvm.internal.m.e(upperCase2, "toUpperCase(...)");
        if (upperCase2.length() <= 1) {
            String strValueOf2 = String.valueOf(cCharAt);
            kotlin.jvm.internal.m.d(strValueOf2, "null cannot be cast to non-null type java.lang.String");
            String upperCase3 = strValueOf2.toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(upperCase3, "toUpperCase(...)");
            if (upperCase2.equals(upperCase3)) {
                upperCase2 = String.valueOf(Character.toTitleCase(cCharAt));
            }
        } else if (cCharAt != 329) {
            char cCharAt2 = upperCase2.charAt(0);
            String strSubstring = upperCase2.substring(1);
            kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            String lowerCase3 = strSubstring.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase3, "toLowerCase(...)");
            upperCase2 = cCharAt2 + lowerCase3;
        }
        sb2.append((Object) upperCase2);
        String strSubstring2 = lowerCase2.substring(1);
        kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
        sb2.append(strSubstring2);
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:69:0x01be  */
    public static final void a(l2 serverViewModel, l0.o oVar, int i4) {
        String str;
        Object objI;
        r4.v vVar;
        r4.v vVar2;
        r4.v vVar3;
        r4.v vVar4;
        Object obj = l0.k.f26310a;
        kotlin.jvm.internal.m.f(serverViewModel, "serverViewModel");
        oVar.X(-661071814);
        int i10 = (oVar.i(serverViewModel) ? 4 : 2) | i4;
        if ((i10 & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            int i11 = 0;
            oVar.W(-312215566);
            Context context = (Context) oVar.l(t1.n0.f32617b);
            Object[] objArrCopyOf = Arrays.copyOf(new r4.j0[0], 0);
            s4.m mVar = s4.m.f31947a;
            s4.n nVar = new s4.n(context, i11);
            u0.m mVar2 = u0.n.f33227a;
            r4.a0 a0Var = (r4.a0) we.c.k(objArrCopyOf, new u0.m(mVar, nVar), new s1.f0(context, 5), oVar, 4);
            oVar.s(false);
            oVar.W(-120375203);
            boolean z2 = false;
            boolean z8 = false;
            boolean z10 = false;
            t0 t0VarX = l0.p.x(a0Var.D, null, null, oVar, 2);
            oVar.s(false);
            r4.k kVar = (r4.k) t0VarX.getValue();
            String str2 = (kVar == null || (vVar4 = kVar.f31339b) == null) ? null : vVar4.C;
            oVar.W(5004770);
            boolean zG = oVar.g(t0VarX);
            Object objM = oVar.M();
            Object obj2 = objM;
            if (zG || objM == obj) {
                Object d0Var = new d0(t0VarX, z2 ? 1 : 0, i11);
                oVar.i0(d0Var);
                obj2 = d0Var;
            }
            oVar.s(false);
            l0.p.h(str2, (kg.e) obj2, oVar);
            t0 t0VarY = l0.p.y(e2.f2422a, oVar);
            String str3 = (String) t0VarY.getValue();
            r4.k kVar2 = (r4.k) t0VarX.getValue();
            String str4 = (kVar2 == null || (vVar3 = kVar2.f31339b) == null) ? null : vVar3.C;
            oVar.W(-1746271574);
            boolean zG2 = oVar.g(t0VarY) | oVar.g(t0VarX) | oVar.i(a0Var);
            Object objM2 = oVar.M();
            Object obj3 = objM2;
            if (zG2 || objM2 == obj) {
                Object f0Var = new f0(a0Var, t0VarY, t0VarX, z8 ? 1 : 0, 0);
                t0VarX = t0VarX;
                oVar.i0(f0Var);
                obj3 = f0Var;
            }
            oVar.s(false);
            l0.p.g(str3, str4, (kg.e) obj3, oVar);
            t0 t0VarY2 = l0.p.y(c6.f30573a, oVar);
            Boolean bool = (Boolean) t0VarY2.getValue();
            bool.booleanValue();
            r4.k kVar3 = (r4.k) t0VarX.getValue();
            String str5 = (kVar3 == null || (vVar2 = kVar3.f31339b) == null) ? null : vVar2.C;
            oVar.W(-1746271574);
            boolean zG3 = oVar.g(t0VarX) | oVar.g(t0VarY2) | oVar.i(a0Var);
            Object objM3 = oVar.M();
            if (zG3 || objM3 == obj) {
                Object f0Var2 = new f0(a0Var, t0VarX, t0VarY2, z10 ? 1 : 0, 1);
                oVar.i0(f0Var2);
                objM3 = f0Var2;
            }
            oVar.s(false);
            l0.p.g(bool, str5, (kg.e) objM3, oVar);
            oVar.W(1849434622);
            Object objM4 = oVar.M();
            Object obj4 = objM4;
            if (objM4 == obj) {
                Object objM5 = l0.p.M("", l0.o0.f26392e);
                oVar.i0(objM5);
                obj4 = objM5;
            }
            t0 t0Var = (t0) obj4;
            oVar.s(false);
            jf.i iVar = (jf.i) oVar.l(jf.o.f25047a);
            List listF = th.F(q0.f26040d.f26048a, m0.f26017d.f26048a, p0.f26033d.f26048a, r0.f26043d.f26048a, n0.f26023d.f26048a);
            r4.k kVar4 = (r4.k) t0VarX.getValue();
            int iIndexOf = listF.indexOf((kVar4 == null || (vVar = kVar4.f31339b) == null) ? null : vVar.C);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            float f10 = iIndexOf;
            b1 b1VarP = t.c.p(iVar.a(220), 0, null, 6);
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.t_e7a40906c0);
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                str = (String) (objI instanceof vf.h ? null : objI);
                if (str == null) {
                    str = "Main navigation position";
                }
            } else {
                str = "Main navigation position";
            }
            h2 h2VarA = t.d.a(f10, b1VarP, str, oVar, 0, 20);
            c3.h(serverViewModel, oVar, i10 & 14);
            l0.p.a(f25966a.a(h2VarA), t0.f.b(oVar, 920877946, new z0((Object) a0Var, (Object) iVar, (Object) serverViewModel, t0Var, 4)), oVar, 48);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new y0(serverViewModel, i4, 10);
        }
    }

    public static final void b(r4.a0 navController, s0 currentScreen, String activeServerId, String selectedServerId, l0.o oVar, int i4) throws Throwable {
        l0.o oVar2 = oVar;
        Integer num = 0;
        kotlin.jvm.internal.m.f(navController, "navController");
        kotlin.jvm.internal.m.f(currentScreen, "currentScreen");
        kotlin.jvm.internal.m.f(activeServerId, "activeServerId");
        kotlin.jvm.internal.m.f(selectedServerId, "selectedServerId");
        oVar2.X(-1438055291);
        int i10 = 2;
        if (((i4 | (oVar2.i(navController) ? 4 : 2) | (oVar2.g(currentScreen) ? 32 : 16)) & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            boolean z2 = true;
            List<s0> listF = th.F(q0.f26040d, m0.f26017d, p0.f26033d, r0.f26043d, n0.f26023d);
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            long j = of.k.f28728e;
            zb.d dVar = d1.h0.f19312a;
            x0.o oVarB = androidx.compose.foundation.a.b(fillElement, j, dVar);
            oVar2.W(1596175702);
            WeakHashMap weakHashMap = x.i1.f35183v;
            x.a aVar = x.b.e(oVar2).f35188e;
            oVar2.s(false);
            x0.o oVarA = l1.a(oVarB, aVar);
            float f10 = 6;
            x0.o oVarK = androidx.compose.foundation.layout.a.k(oVarA, f10, f10);
            x.d dVar2 = x.i.f35174a;
            q1.h0 h0VarA = a1.a(x8.b.e(4, oVar2, 693286680), x0.b.E, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarK);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar);
            }
            int i12 = 2058660585;
            l.c.v(oVar2, aVarH, oVar2, num, 2058660585);
            oVar2.W(-1906190232);
            for (s0 s0Var : listF) {
                boolean zA = kotlin.jvm.internal.m.a(currentScreen.f26048a, s0Var.f26048a);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                x0.o oVarB2 = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.g(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, z2), 58), zA ? of.k.f28742t : of.k.f28726c, dVar), zA ? i10 : 0), zA ? of.k.f28726c : of.k.f28728e, dVar);
                y1.g gVar = new y1.g(4);
                oVar2.W(-1633490746);
                boolean zI = oVar2.i(navController) | oVar2.g(s0Var);
                Object objM = oVar2.M();
                if (zI || objM == l0.k.f26310a) {
                    objM = new af.c0(13, navController, s0Var);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                x0.o oVarB3 = x0.a.b(oVarB2, new b0.a(zA, gVar, (kg.a) objM));
                x0.e eVar = x0.b.I;
                x.c cVar = x.i.f35178e;
                oVar2.W(-483455358);
                q1.h0 h0VarA2 = x.s.a(cVar, eVar, oVar2);
                oVar2.W(-1323940314);
                int i13 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = v0.h(oVarB3);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar2);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                    l.c.r(i13, oVar2, i13, hVar2);
                }
                l.c.v(oVar2, aVarH2, oVar2, num, i12);
                h1.f fVar = s0Var.f26049b;
                if (fVar == null && (fVar = t5.f4897d) == null) {
                    h1.e eVar2 = new h1.e("Filled.Circle", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i14 = h1.i0.f23008a;
                    d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                    ArrayList arrayList = new ArrayList(32);
                    arrayList.add(new h1.o(12.0f, 2.0f));
                    arrayList.add(new h1.l(6.47f, 2.0f, 2.0f, 6.47f, 2.0f, 12.0f));
                    arrayList.add(new h1.y(4.47f, 10.0f, 10.0f, 10.0f));
                    arrayList.add(new h1.y(10.0f, -4.47f, 10.0f, -10.0f));
                    arrayList.add(new h1.q(17.53f, 2.0f, 12.0f, 2.0f));
                    h1.f fVarF = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar2, arrayList, o0Var);
                    t5.f4897d = fVarF;
                    fVar = fVarF;
                }
                zb.d dVar3 = dVar;
                of.f0.g(fVar, s0Var.f26050c, androidx.compose.foundation.layout.c.l(x0.l.f35300a, 24), zA ? of.k.f28729f : of.k.f28744v, oVar2, 384, 0);
                String str = s0Var.f26050c;
                if (str == null) {
                    str = "";
                }
                a7.b(str, null, zA ? of.k.f28742t : of.k.f28744v, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(d7.f24060a)).f24020o, oVar, 0, 3072, 57338);
                oVar2 = oVar;
                l.c.w(oVar2, false, true, false, false);
                z2 = true;
                dVar = dVar3;
                num = num;
                i12 = 2058660585;
                i10 = 2;
            }
            l.c.w(oVar2, false, false, z2, false);
            oVar2.s(false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new n(navController, currentScreen, activeServerId, selectedServerId, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:113:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:119:0x040e  */
    /* JADX WARN: Code duplicated, block: B:146:0x052e  */
    /* JADX WARN: Code duplicated, block: B:173:0x05ca  */
    /* JADX WARN: Code duplicated, block: B:259:0x0827  */
    /* JADX WARN: Code duplicated, block: B:261:0x0836  */
    /* JADX WARN: Code duplicated, block: B:366:0x0b37  */
    /* JADX WARN: Code duplicated, block: B:393:0x0bb4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r10v12, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r15v13, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r15v14, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r15v16 */
    /* JADX WARN: Type inference failed for: r15v30 */
    /* JADX WARN: Type inference failed for: r28v0, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r2v194 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42, types: [java.lang.Number] */
    /* JADX WARN: Type inference failed for: r33v0, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r33v1, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r33v2, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r54v0 */
    /* JADX WARN: Type inference failed for: r54v1 */
    /* JADX WARN: Type inference failed for: r54v3 */
    /* JADX WARN: Type inference failed for: r5v116, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r5v71, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [qf.a3] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r8v12, types: [l0.o] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v39 */
    public static final void c(r4.a0 a0Var, l2 serverViewModel, s0 currentScreen, String str, String str2, t0.a aVar, l0.o oVar, int i4, int i10) throws Throwable {
        String str3;
        int i11;
        String str4;
        t0 t0Var;
        t0 t0Var2;
        ag.c cVar;
        l2 l2Var;
        l0.o oVar2;
        int i12;
        char c10;
        l0.o oVar3;
        ?? r54;
        l0.o oVar4;
        ag.c cVar2;
        l2 l2Var2;
        Context context;
        ag.c cVar3;
        boolean z2;
        String str5;
        ?? r7;
        t0 t0Var3;
        String str6;
        l0.o oVar5;
        char c11;
        ag.c cVar4;
        String str7;
        Object obj;
        l0.o oVar6;
        l2 l2Var3;
        l2 l2Var4;
        ?? r10;
        final int i13;
        ?? r11;
        final l2 l2Var5;
        ?? r12;
        int i14;
        t0 t0Var4;
        String str8;
        t0 t0Var5;
        int i15;
        int i16;
        ?? r15;
        s0 s0Var;
        t0.a aVar2;
        int i17;
        String str9;
        Object objI;
        ag.c cVar5;
        Object objC;
        Object j0Var;
        Context context2;
        Object objI2;
        long jD;
        h1.f fVarI;
        h1.f fVarM;
        qf.c3 c3Var;
        boolean z8;
        boolean zI;
        Object objM;
        r4.a0 navController = a0Var;
        vf.r rVar = vf.r.f34459a;
        Object obj2 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(navController, "navController");
        kotlin.jvm.internal.m.f(serverViewModel, "serverViewModel");
        kotlin.jvm.internal.m.f(currentScreen, "currentScreen");
        oVar.X(-1946979215);
        int i18 = i4 | (oVar.i(navController) ? 4 : 2) | (oVar.i(serverViewModel) ? 32 : 16);
        int i19 = i10 & 8;
        if (i19 != 0) {
            i11 = i18 | 3072;
            str3 = str;
        } else {
            str3 = str;
            i11 = i18 | (oVar.g(str3) ? 2048 : 1024);
        }
        int i20 = i11 | (oVar.g(str2) ? 16384 : 8192);
        if ((i20 & 74899) == 74898 && oVar.E()) {
            oVar.Q();
            aVar2 = aVar;
            s0Var = currentScreen;
        } else {
            if (i19 != 0) {
                str3 = "";
            }
            t0 t0VarY = l0.p.y(serverViewModel.D(), oVar);
            t0 t0VarY2 = l0.p.y(serverViewModel.f22569e0, oVar);
            t0 t0VarY3 = l0.p.y(serverViewModel.J(), oVar);
            t0 t0VarY4 = l0.p.y(serverViewModel.F(), oVar);
            t0 t0VarY5 = l0.p.y(serverViewModel.I(), oVar);
            t0 t0VarY6 = l0.p.y(serverViewModel.A(), oVar);
            t0 t0VarY7 = l0.p.y(serverViewModel.D0, oVar);
            oVar.W(1849434622);
            Object objM2 = oVar.M();
            if (objM2 == obj2) {
                objM2 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar.i0(objM2);
            }
            t0 t0Var6 = (t0) objM2;
            oVar.v();
            Boolean boolValueOf = Boolean.valueOf(o(t0VarY7));
            oVar.W(-1746271574);
            boolean zG = oVar.g(t0VarY7) | oVar.i(serverViewModel);
            Object objM3 = oVar.M();
            ag.c cVar6 = null;
            if (zG || objM3 == obj2) {
                str4 = str3;
                t0Var = t0VarY2;
                o1 o1Var = new o1(serverViewModel, t0VarY7, t0Var6, cVar6, 1);
                t0Var2 = t0VarY7;
                cVar = null;
                oVar.i0(o1Var);
                objM3 = o1Var;
            } else {
                str4 = str3;
                t0Var = t0VarY2;
                t0Var2 = t0VarY7;
                cVar = null;
            }
            oVar.v();
            l0.p.h(boolValueOf, (kg.e) objM3, oVar);
            t0 t0VarY8 = l0.p.y(r3.H(), oVar);
            t0 t0VarY9 = l0.p.y(r3.x(), oVar);
            t0 t0VarY10 = l0.p.y(r3.G(), oVar);
            t0 t0VarY11 = l0.p.y(r3.w(), oVar);
            t0 t0VarY12 = l0.p.y(r3.B(), oVar);
            t0 t0VarY13 = l0.p.y(r3.K, oVar);
            l0.p.y(r3.L, oVar);
            t0 t0VarY14 = l0.p.y(r3.M(), oVar);
            t0 t0VarY15 = l0.p.y(r3.L(), oVar);
            t0 t0VarY16 = l0.p.y(r3.N(), oVar);
            final Context context3 = (Context) oVar.l(t1.n0.c());
            Object obj3 = context3 instanceof Activity ? (Activity) context3 : cVar;
            oVar.W(5004770);
            boolean zI2 = oVar.i(r3);
            Object objM4 = oVar.M();
            if (zI2 || objM4 == obj2) {
                objM4 = new j2(serverViewModel, cVar, 2);
                oVar.i0(objM4);
            }
            oVar.v();
            l0.p.h(rVar, (kg.e) objM4, oVar);
            x0.o oVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.c(), d1.h0.f19312a);
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            int iF = l0.p.F(oVar);
            e1 e1VarA = oVar.A();
            s1.k.f31854y.getClass();
            s1.i iVarA = s1.j.a();
            t0.a aVarH = v0.h(oVarB);
            oVar.Z();
            if (oVar.D()) {
                oVar.n(iVarA);
            } else {
                oVar.l0();
            }
            s1.h hVarN = a4.a.n(oVar, h0VarC, oVar, e1VarA);
            if (oVar.D() || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(iF))) {
                l.c.r(iF, oVar, iF, hVarN);
            }
            l.c.s(0, aVarH, r1.a(oVar), oVar, 2058660585);
            int i21 = 5;
            int i22 = 11;
            int i23 = 1;
            if (((Boolean) t0VarY5.getValue()).booleanValue()) {
                oVar.W(-282514627);
                long jB = of.k.b();
                d1.m0 m0VarA = of.h0.a(20);
                oVar.W(5004770);
                l2Var = serverViewModel;
                boolean zI3 = oVar.i(l2Var);
                Object objM5 = oVar.M();
                if (zI3 || objM5 == obj2) {
                    objM5 = new s2(l2Var, i23);
                    oVar.i0(objM5);
                }
                oVar.v();
                i12 = 1;
                c10 = 16;
                j0.w.a((kg.a) objM5, t0.f.b(oVar, 1842940490, new x0(i22, l2Var, obj3, t0Var2)), null, t0.f.b(oVar, -1365067256, new y0(l2Var, i21)), null, i0.f25981k, t0.f.b(oVar, -1882111579, new h(t0VarY6, 2)), m0VarA, jB, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435888, 0, 15892);
                oVar2 = oVar;
                oVar2.v();
            } else {
                l2Var = serverViewModel;
                oVar2 = oVar;
                i12 = 1;
                c10 = 16;
                oVar2.W(-280646133);
                oVar2.v();
            }
            int i24 = 14;
            if (((Boolean) t0VarY4.getValue()).booleanValue()) {
                oVar2.W(-280537261);
                long jB2 = of.k.b();
                d1.m0 m0VarA2 = of.h0.a(20);
                oVar2.W(5004770);
                boolean zI4 = oVar2.i(l2Var);
                Object objM6 = oVar2.M();
                if (zI4 || objM6 == obj2) {
                    objM6 = new s2(l2Var, i24);
                    oVar2.i0(objM6);
                }
                oVar2.v();
                l0.o oVar7 = oVar2;
                j0.w.a((kg.a) objM6, t0.f.b(oVar2, -1258920575, new k(l2Var, t0Var2, i12)), null, t0.f.b(oVar2, -367845953, new y0(l2Var, 8)), null, i0.f25983m, i0.f25984n, m0VarA2, jB2, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar7, 102435888, 0, 15892);
                oVar3 = oVar7;
                oVar3.v();
            } else {
                oVar3 = oVar2;
                oVar3.W(-278843669);
                oVar3.v();
            }
            if (((Boolean) t0VarY8.getValue()).booleanValue()) {
                oVar3.W(-278676982);
                t0 t0VarY17 = l0.p.y(l2Var.R0, oVar3);
                t0 t0VarY18 = l0.p.y(l2Var.S0, oVar3);
                j3 j3Var = (j3) t0VarY17.getValue();
                if (j3Var instanceof h3) {
                    jD = of.k.a();
                } else if (j3Var instanceof f3) {
                    jD = of.k.h();
                } else if (j3Var instanceof i3) {
                    jD = of.k.f28737o;
                } else {
                    if (!(j3Var instanceof g3) && j3Var != null) {
                        throw new bb.m(19, (byte) 0);
                    }
                    jD = of.k.d();
                }
                j3 j3Var2 = (j3) t0VarY17.getValue();
                if (j3Var2 instanceof h3) {
                    fVarM = l3.A();
                } else if (j3Var2 instanceof i3) {
                    fVarM = v6.a.k();
                } else {
                    if (j3Var2 instanceof f3) {
                        fVarM = ii.m();
                    } else {
                        if (!(j3Var2 instanceof g3) && j3Var2 != null) {
                            throw new bb.m(19, (byte) 0);
                        }
                        fVarI = x2.i();
                    }
                    qf.c3 c3Var2 = qf.c3.f30565c;
                    qf.c3 c3Var3 = qf.c3.f30566d;
                    qf.c3 c3Var4 = qf.c3.C;
                    c3Var = qf.c3.f30568f;
                    qf.c3 c3Var5 = qf.c3.f30567e;
                    final boolean zContains = wf.d0.J(c3Var2, c3Var3, c3Var4, c3Var, c3Var5).contains(((o3) t0VarY18.getValue()).f30871a);
                    if (((o3) t0VarY18.getValue()).f30871a != c3Var || ((o3) t0VarY18.getValue()).f30871a == c3Var5) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    long jB3 = of.k.b();
                    d1.m0 m0VarA3 = of.h0.a(20);
                    oVar3.W(5004770);
                    zI = oVar3.i(l2Var);
                    objM = oVar3.M();
                    if (zI || objM == obj2) {
                        objM = new s2(l2Var, 16);
                        oVar3.i0(objM);
                    }
                    oVar3.v();
                    t0.a aVarB = t0.f.b(oVar3, 26141954, new k(l2Var, t0VarY17, 2));
                    final l2 l2Var6 = l2Var;
                    h1.f fVar = fVarI;
                    final ?? r13 = obj3;
                    final boolean z10 = z8;
                    final long j = jD;
                    cVar2 = null;
                    kg.e eVar = new kg.e() { // from class: kf.q
                        @Override // kg.e
                        public final Object invoke(Object obj4, Object obj5) throws Throwable {
                            l0.o oVar8 = (l0.o) obj4;
                            if ((((Integer) obj5).intValue() & 3) == 2 && oVar8.E()) {
                                oVar8.Q();
                            } else if (zContains) {
                                oVar8.W(976835565);
                                oVar8.W(-1746271574);
                                l2 l2Var7 = l2Var6;
                                boolean zI5 = oVar8.i(l2Var7);
                                Activity activity = r13;
                                boolean zI6 = zI5 | oVar8.i(activity);
                                Context context4 = context3;
                                boolean zI7 = zI6 | oVar8.i(context4);
                                Object objM7 = oVar8.M();
                                if (zI7 || objM7 == l0.k.f26310a) {
                                    objM7 = new ef.p(l2Var7, activity, context4, 2);
                                    oVar8.i0(objM7);
                                }
                                oVar8.s(false);
                                final boolean z11 = z10;
                                final long j10 = j;
                                of.f0.o((kg.a) objM7, null, false, null, null, null, null, t0.f.b(oVar8, 188209384, new kg.f() { // from class: kf.r
                                    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
                                    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
                                    @Override // kg.f
                                    public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                        String str10;
                                        Object objI3;
                                        Object objI4;
                                        boolean z12 = z11;
                                        long j11 = j10;
                                        x.b1 TextButton = (x.b1) obj6;
                                        l0.o oVar9 = (l0.o) obj7;
                                        int iIntValue = ((Integer) obj8).intValue();
                                        kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                                        if ((iIntValue & 17) == 16 && oVar9.E()) {
                                            oVar9.Q();
                                        } else {
                                            if (z12) {
                                                Context context5 = qf.c.f30553c;
                                                if (context5 != null) {
                                                    try {
                                                        objI4 = context5.getString(R.string.b109_manage);
                                                    } catch (Throwable th2) {
                                                        objI4 = n5.i(th2);
                                                    }
                                                    str10 = (String) (objI4 instanceof vf.h ? null : objI4);
                                                    if (str10 == null) {
                                                        str10 = "Manage or cancel subscription";
                                                    }
                                                } else {
                                                    str10 = "Manage or cancel subscription";
                                                }
                                            } else {
                                                Context context6 = qf.c.f30553c;
                                                if (context6 != null) {
                                                    try {
                                                        objI3 = context6.getString(R.string.p109b_fix_in_play);
                                                    } catch (Throwable th3) {
                                                        objI3 = n5.i(th3);
                                                    }
                                                    str10 = (String) (objI3 instanceof vf.h ? null : objI3);
                                                    if (str10 == null) {
                                                        str10 = "Fix it in Google Play";
                                                    }
                                                } else {
                                                    str10 = "Fix it in Google Play";
                                                }
                                            }
                                            a7.b(str10, null, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar9, 0, 0, 131066);
                                        }
                                        return vf.r.f34459a;
                                    }
                                }), oVar8, 805306368, 510);
                                oVar8.s(false);
                            } else {
                                oVar8.W(217635970);
                                oVar8.s(false);
                            }
                            return vf.r.f34459a;
                        }
                    };
                    l2Var2 = l2Var6;
                    r54 = r13;
                    context = context3;
                    l0.o oVar8 = oVar3;
                    j0.w.a((kg.a) objM, aVarB, null, t0.f.b(oVar3, 917216576, eVar), t0.f.b(oVar3, 1362753887, new ef.v(fVar, j)), t0.f.b(oVar3, 1808291198, new ef.v(t0VarY17, 2, j)), t0.f.b(oVar3, -2041138787, new h(t0VarY9, 0)), m0VarA3, jB3, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar8, 102460464, 0, 15876);
                    oVar4 = oVar8;
                    oVar4.v();
                }
                fVarI = fVarM;
                qf.c3 c3Var6 = qf.c3.f30565c;
                qf.c3 c3Var7 = qf.c3.f30566d;
                qf.c3 c3Var8 = qf.c3.C;
                c3Var = qf.c3.f30568f;
                qf.c3 c3Var9 = qf.c3.f30567e;
                final boolean zContains2 = wf.d0.J(c3Var6, c3Var7, c3Var8, c3Var, c3Var9).contains(((o3) t0VarY18.getValue()).f30871a);
                if (((o3) t0VarY18.getValue()).f30871a != c3Var) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                long jB4 = of.k.b();
                d1.m0 m0VarA4 = of.h0.a(20);
                oVar3.W(5004770);
                zI = oVar3.i(l2Var);
                objM = oVar3.M();
                if (zI) {
                    objM = new s2(l2Var, 16);
                    oVar3.i0(objM);
                } else {
                    objM = new s2(l2Var, 16);
                    oVar3.i0(objM);
                }
                oVar3.v();
                t0.a aVarB2 = t0.f.b(oVar3, 26141954, new k(l2Var, t0VarY17, 2));
                final l2 l2Var7 = l2Var;
                h1.f fVar2 = fVarI;
                final Activity r14 = obj3;
                final boolean z11 = z8;
                final long j10 = jD;
                cVar2 = null;
                kg.e eVar2 = new kg.e() { // from class: kf.q
                    @Override // kg.e
                    public final Object invoke(Object obj4, Object obj5) throws Throwable {
                        l0.o oVar9 = (l0.o) obj4;
                        if ((((Integer) obj5).intValue() & 3) == 2 && oVar9.E()) {
                            oVar9.Q();
                        } else if (zContains2) {
                            oVar9.W(976835565);
                            oVar9.W(-1746271574);
                            l2 l2Var8 = l2Var7;
                            boolean zI5 = oVar9.i(l2Var8);
                            Activity activity = r14;
                            boolean zI6 = zI5 | oVar9.i(activity);
                            Context context4 = context3;
                            boolean zI7 = zI6 | oVar9.i(context4);
                            Object objM7 = oVar9.M();
                            if (zI7 || objM7 == l0.k.f26310a) {
                                objM7 = new ef.p(l2Var8, activity, context4, 2);
                                oVar9.i0(objM7);
                            }
                            oVar9.s(false);
                            final boolean z12 = z11;
                            final long j11 = j10;
                            of.f0.o((kg.a) objM7, null, false, null, null, null, null, t0.f.b(oVar9, 188209384, new kg.f() { // from class: kf.r
                                /* JADX WARN: Code duplicated, block: B:23:0x004a  */
                                /* JADX WARN: Code duplicated, block: B:37:0x0068  */
                                @Override // kg.f
                                public final Object invoke(Object obj6, Object obj7, Object obj8) {
                                    String str10;
                                    Object objI3;
                                    Object objI4;
                                    boolean z13 = z12;
                                    long j12 = j11;
                                    x.b1 TextButton = (x.b1) obj6;
                                    l0.o oVar10 = (l0.o) obj7;
                                    int iIntValue = ((Integer) obj8).intValue();
                                    kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                                    if ((iIntValue & 17) == 16 && oVar10.E()) {
                                        oVar10.Q();
                                    } else {
                                        if (z13) {
                                            Context context5 = qf.c.f30553c;
                                            if (context5 != null) {
                                                try {
                                                    objI4 = context5.getString(R.string.b109_manage);
                                                } catch (Throwable th2) {
                                                    objI4 = n5.i(th2);
                                                }
                                                str10 = (String) (objI4 instanceof vf.h ? null : objI4);
                                                if (str10 == null) {
                                                    str10 = "Manage or cancel subscription";
                                                }
                                            } else {
                                                str10 = "Manage or cancel subscription";
                                            }
                                        } else {
                                            Context context6 = qf.c.f30553c;
                                            if (context6 != null) {
                                                try {
                                                    objI3 = context6.getString(R.string.p109b_fix_in_play);
                                                } catch (Throwable th3) {
                                                    objI3 = n5.i(th3);
                                                }
                                                str10 = (String) (objI3 instanceof vf.h ? null : objI3);
                                                if (str10 == null) {
                                                    str10 = "Fix it in Google Play";
                                                }
                                            } else {
                                                str10 = "Fix it in Google Play";
                                            }
                                        }
                                        a7.b(str10, null, j12, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar10, 0, 0, 131066);
                                    }
                                    return vf.r.f34459a;
                                }
                            }), oVar9, 805306368, 510);
                            oVar9.s(false);
                        } else {
                            oVar9.W(217635970);
                            oVar9.s(false);
                        }
                        return vf.r.f34459a;
                    }
                };
                l2Var2 = l2Var7;
                r54 = r14;
                context = context3;
                l0.o oVar9 = oVar3;
                j0.w.a((kg.a) objM, aVarB2, null, t0.f.b(oVar3, 917216576, eVar2), t0.f.b(oVar3, 1362753887, new ef.v(fVar2, j10)), t0.f.b(oVar3, 1808291198, new ef.v(t0VarY17, 2, j10)), t0.f.b(oVar3, -2041138787, new h(t0VarY9, 0)), m0VarA4, jB4, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar9, 102460464, 0, 15876);
                oVar4 = oVar9;
                oVar4.v();
            } else {
                r54 = obj3;
                oVar4 = oVar3;
                cVar2 = null;
                l2Var2 = l2Var;
                context = context3;
                oVar4.W(-274862773);
                oVar4.v();
            }
            t0 t0VarY19 = l0.p.y(b3.b(), oVar4);
            oVar4.W(1849434622);
            Object objM7 = oVar4.M();
            if (objM7 == obj2) {
                objM7 = l0.p.M(cVar2, l0.o0.f26392e);
                oVar4.i0(objM7);
            }
            t0 t0Var7 = (t0) objM7;
            oVar4.v();
            Boolean boolValueOf2 = Boolean.valueOf(d(t0Var));
            oVar4.W(-1633490746);
            t0 t0Var8 = t0Var;
            boolean zG2 = oVar4.g(t0Var8);
            Object objM8 = oVar4.M();
            if (zG2 || objM8 == obj2) {
                cVar3 = cVar2;
                z2 = true;
                objM8 = new g0(t0Var8, t0Var7, cVar3, 1);
                oVar4.i0(objM8);
            } else {
                cVar3 = cVar2;
                z2 = true;
            }
            oVar4.v();
            l0.p.h(boolValueOf2, (kg.e) objM8, oVar4);
            Context context4 = qf.c.f30553c;
            if (context4 != null) {
                try {
                    objI2 = context4.getString(R.string.premium_nudge_ads_title);
                } catch (Throwable th2) {
                    objI2 = n5.i(th2);
                }
                str5 = (String) (objI2 instanceof vf.h ? cVar3 : objI2);
                if (str5 == null) {
                    str5 = "Play without ads";
                }
            } else {
                str5 = "Play without ads";
            }
            String str10 = str5;
            t0 t0VarY20 = l0.p.y(l2Var2.C(), oVar4);
            Long l10 = (Long) t0VarY20.getValue();
            oVar4.W(-1633490746);
            boolean zG3 = oVar4.g(t0VarY20) | oVar4.i(context);
            Object objM9 = oVar4.M();
            if (zG3 || objM9 == obj2) {
                objM9 = new hf.j(t0VarY20, context, cVar3);
                oVar4.i0(objM9);
            }
            oVar4.v();
            l0.p.h(l10, (kg.e) objM9, oVar4);
            t0 t0VarY21 = l0.p.y(l2Var2.z(), oVar4);
            t0 t0VarY22 = l0.p.y(l2Var2.D, oVar4);
            t0 t0VarY23 = l0.p.y(l2Var2.f22605r0, oVar4);
            boolean z12 = (d(t0Var8) || ((Boolean) t0VarY10.getValue()).booleanValue() || ((Boolean) t0VarY3.getValue()).booleanValue() || ((g1) t0VarY23.getValue()) != null || ((f1) t0VarY21.getValue()) != null || ((String) t0Var7.getValue()) != null || ((xe.i) t0VarY22.getValue()) == xe.i.f35981b) ? false : z2;
            a3 a3Var = (a3) t0VarY19.getValue();
            if (a3Var == null || !z12) {
                r7 = cVar3;
            } else {
                r7 = a3Var;
                if (a3Var == a3.f30507c) {
                    r7 = cVar3;
                }
            }
            if (r7 == 0) {
                oVar4.W(-273278209);
                oVar4.v();
            } else {
                oVar4.W(-273278208);
                oVar4.W(-1746271574);
                boolean zI5 = oVar4.i(context) | oVar4.g(str10);
                Object objM10 = oVar4.M();
                if (zI5 || objM10 == obj2) {
                    objM10 = new af.r0(15, context, str10, t0Var7);
                    oVar4.i0(objM10);
                }
                kg.a aVar3 = (kg.a) objM10;
                oVar4.v();
                oVar4.W(5004770);
                boolean zI6 = oVar4.i(context);
                Object objM11 = oVar4.M();
                if (zI6 || objM11 == obj2) {
                    objM11 = new com.unity3d.services.core.di.l(context, 6);
                    oVar4.i0(objM11);
                }
                oVar4.v();
                c3.e(r7, aVar3, (kg.a) objM11, oVar4, 0);
                oVar4.v();
            }
            if (((a3) t0VarY19.getValue()) == a3.f30507c && z12) {
                oVar4.W(-272546639);
                oVar4.W(1890788296);
                h1 h1VarA = m4.b.a(oVar4);
                if (h1VarA == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                c1 c1VarH = cf.e1.h(h1VarA, oVar4);
                oVar4.W(1729797275);
                str6 = str10;
                l0.o oVar10 = oVar4;
                str7 = "getBaseContext(...)";
                t0Var3 = t0Var8;
                c11 = 6;
                androidx.lifecycle.z0 z0VarA = a5.A(z1.class, h1VarA, null, c1VarH, h1VarA instanceof androidx.lifecycle.j ? ((androidx.lifecycle.j) h1VarA).getDefaultViewModelCreationExtras() : l4.a.f26537b, oVar10);
                oVar10.v();
                oVar10.v();
                z1 z1Var = (z1) z0VarA;
                t0 t0VarY24 = l0.p.y(z1Var.e(), oVar10);
                oVar10.W(1849434622);
                Object objM12 = oVar10.M();
                if (objM12 == obj2) {
                    objM12 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                    oVar10.i0(objM12);
                }
                t0 t0Var9 = (t0) objM12;
                oVar10.v();
                oVar10.W(-1633490746);
                boolean zI7 = oVar10.i(z1Var);
                Object objM13 = oVar10.M();
                if (zI7 || objM13 == obj2) {
                    cVar5 = null;
                    objM13 = new e5.a(z1Var, t0Var9, cVar5, 24);
                    oVar10.i0(objM13);
                } else {
                    cVar5 = null;
                }
                oVar10.v();
                l0.p.h(rVar, (kg.e) objM13, oVar10);
                oVar10.W(5004770);
                boolean zG4 = oVar10.g(context);
                Object objM14 = oVar10.M();
                if (zG4 || objM14 == obj2) {
                    Context baseContext = context;
                    while ((baseContext instanceof ContextWrapper) && !(baseContext instanceof Activity)) {
                        baseContext = ((ContextWrapper) baseContext).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext, str7);
                    }
                    Object obj4 = baseContext instanceof Activity ? (Activity) baseContext : cVar5;
                    oVar10.i0(obj4);
                    objM14 = obj4;
                }
                Activity activity = (Activity) objM14;
                oVar10.v();
                String str11 = (String) ((q1) t0VarY24.getValue()).d().get("premium_week");
                if (e(t0Var9)) {
                    List listC = ((q1) t0VarY24.getValue()).c();
                    if (listC == null || !listC.isEmpty()) {
                        Iterator it = listC.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((d3) it.next()).a() > 0) {
                                    oVar10.W(129784098);
                                    oVar10.W(-1633490746);
                                    boolean zI8 = oVar10.i(context);
                                    Object objM15 = oVar10.M();
                                    if (zI8 || objM15 == obj2) {
                                        objM15 = new hf.j(context, t0Var7, null, 2);
                                        oVar10.i0(objM15);
                                    }
                                    oVar10.v();
                                    l0.p.h(rVar, (kg.e) objM15, oVar10);
                                    oVar10.v();
                                }
                            }
                        }
                    }
                    if (str11 != null) {
                        Set set = ef.k.f21006a;
                        if (ef.k.e((o3) l2Var2.S0.getValue())) {
                            oVar10.W(-271069613);
                            oVar10.W(5004770);
                            boolean zI9 = oVar10.i(l2Var2);
                            Object objM16 = oVar10.M();
                            if (zI9 || objM16 == obj2) {
                                cVar4 = null;
                                objM16 = new j2(l2Var2, cVar4, 3);
                                oVar10.i0(objM16);
                            } else {
                                cVar4 = null;
                            }
                            oVar10.v();
                            l0.p.h(rVar, (kg.e) objM16, oVar10);
                            oVar10.W(-1224400529);
                            boolean zI10 = oVar10.i(l2Var2) | oVar10.i(context) | oVar10.i(z1Var) | oVar10.i(activity);
                            Object objM17 = oVar10.M();
                            if (zI10 || objM17 == obj2) {
                                context2 = context;
                                oVar5 = oVar10;
                                j0Var = new af.j0(l2Var2, context2, z1Var, activity, 7);
                                oVar5.i0(j0Var);
                            } else {
                                j0Var = objM17;
                                context2 = context;
                                oVar5 = oVar10;
                            }
                            kg.a aVar4 = (kg.a) j0Var;
                            oVar5.v();
                            oVar5.W(5004770);
                            boolean zI11 = oVar5.i(context2);
                            Object objM18 = oVar5.M();
                            if (zI11 || objM18 == obj2) {
                                objM18 = new com.unity3d.services.core.di.l(context2, 7);
                                oVar5.i0(objM18);
                            }
                            oVar5.v();
                            c3.n(str11, aVar4, (kg.a) objM18, oVar5, 0);
                            oVar5.v();
                        } else {
                            oVar5 = oVar10;
                            cVar4 = null;
                            objC = t.f.c(129820674, 1849434622, oVar5);
                            if (objC == obj2) {
                                objC = new fy0();
                                oVar5.i0(objC);
                            }
                            oVar5.v();
                            l0.p.h(rVar, (kg.e) objC, oVar5);
                            oVar5.v();
                        }
                    } else {
                        oVar5 = oVar10;
                        cVar4 = null;
                        objC = t.f.c(129820674, 1849434622, oVar5);
                        if (objC == obj2) {
                            objC = new fy0();
                            oVar5.i0(objC);
                        }
                        oVar5.v();
                        l0.p.h(rVar, (kg.e) objC, oVar5);
                        oVar5.v();
                    }
                    oVar5.v();
                } else {
                    oVar10.W(129781435);
                    oVar10.v();
                }
                oVar5 = oVar10;
                cVar4 = null;
                oVar5.v();
            } else {
                t0Var3 = t0Var8;
                str6 = str10;
                oVar5 = oVar4;
                c11 = 6;
                cVar4 = null;
                str7 = "getBaseContext(...)";
                oVar5.W(-270399765);
                oVar5.v();
            }
            String str12 = (String) t0Var7.getValue();
            ?? r16 = (str12 == null || ((Boolean) t0VarY3.getValue()).booleanValue()) ? cVar4 : str12;
            if (r16 == 0) {
                oVar5.W(-270338510);
                oVar5.v();
                l2Var3 = serverViewModel;
                obj = obj2;
                oVar6 = oVar5;
            } else {
                Object objC2 = t.f.c(-270338509, 5004770, oVar5);
                if (objC2 == obj2) {
                    objC2 = new v2(t0Var7, 10);
                    oVar5.i0(objC2);
                }
                oVar5.v();
                obj = obj2;
                oVar6 = oVar;
                ef.h0.c(serverViewModel, false, (kg.a) objC2, null, r16, false, false, null, oVar6, ((i20 >> 3) & 14) | 432, 232);
                l2Var3 = serverViewModel;
                oVar6.v();
            }
            t0 t0VarY25 = l0.p.y(l2Var3.K(), oVar6);
            t0 t0VarY26 = l0.p.y(l2Var3.y(), oVar6);
            oVar6.W(1849434622);
            Object objM19 = oVar6.M();
            if (objM19 == obj) {
                objM19 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar6.i0(objM19);
            }
            t0 t0Var10 = (t0) objM19;
            oVar6.v();
            boolean z13 = !((Boolean) t0VarY10.getValue()).booleanValue() && !((Boolean) t0VarY3.getValue()).booleanValue() && ((g1) t0VarY23.getValue()) == null && ((f1) t0VarY21.getValue()) == null && ((String) t0Var7.getValue()) == null && ((a3) t0VarY19.getValue()) == null && !((Boolean) t0VarY8.getValue()).booleanValue() && !((Boolean) t0VarY4.getValue()).booleanValue() && !((Boolean) t0VarY5.getValue()).booleanValue() && ((xe.g) t0VarY12.getValue()) == null && f(l0.p.y(l2Var3.f22587l0, oVar6)) == null && g(l0.p.y(l2Var3.f22593n0, oVar6)) == null && !((Boolean) t0Var10.getValue()).booleanValue() && ((Long) t0VarY26.getValue()) == null && ((xe.i) t0VarY22.getValue()) != xe.i.f35981b;
            Long l11 = (Long) t0VarY25.getValue();
            ?? r17 = l11;
            if (l11 == null || !z13) {
                r17 = cVar4;
            }
            if (r17 == 0) {
                oVar6.W(-268979594);
                oVar6.v();
                r10 = oVar6;
                l2Var4 = l2Var3;
            } else {
                oVar6.W(-268979593);
                long jLongValue = r17.longValue();
                Long lValueOf = Long.valueOf(jLongValue);
                oVar6.W(-1633490746);
                boolean zI12 = oVar6.i(l2Var3) | oVar6.f(jLongValue);
                Object objM20 = oVar6.M();
                if (zI12 || objM20 == obj) {
                    y9 y9Var = new y9(l2Var3, jLongValue, cVar4, 1);
                    oVar6.i0(y9Var);
                    objM20 = y9Var;
                }
                oVar6.v();
                l0.p.h(lValueOf, (kg.e) objM20, oVar6);
                long jCurrentTimeMillis = System.currentTimeMillis();
                oVar6.W(5004770);
                boolean zI13 = oVar6.i(l2Var3);
                Object objM21 = oVar6.M();
                if (zI13 || objM21 == obj) {
                    objM21 = new s2(l2Var3, 3);
                    oVar6.i0(objM21);
                }
                oVar6.v();
                l0.o oVar11 = oVar6;
                l2Var4 = serverViewModel;
                c3.f(jLongValue, jCurrentTimeMillis, (kg.a) objM21, null, oVar11, 0);
                oVar11.v();
                r10 = oVar11;
            }
            Long lValueOf2 = Long.valueOf(System.currentTimeMillis());
            r10.W(1849434622);
            Object objM22 = r10.M();
            if (objM22 == obj) {
                objM22 = new uj();
                r10.i0(objM22);
            }
            r10.v();
            t0 t0VarO = l0.p.O(lValueOf2, (kg.e) objM22, r10);
            boolean z14 = d(t0Var3) && z13 && ((Long) t0VarY25.getValue()) == null && ((Long) t0VarY20.getValue()) != null;
            Boolean boolValueOf3 = Boolean.valueOf(z14);
            Long l12 = (Long) t0VarY20.getValue();
            Long lValueOf3 = Long.valueOf(h(t0VarO));
            r10.W(-1633490746);
            boolean zH = r10.h(z14) | r10.i(l2Var4);
            Object objM23 = r10.M();
            if (zH || objM23 == obj) {
                objM23 = new ef.g0(z14, l2Var4, cVar4, 2);
                r10.i0(objM23);
            }
            r10.v();
            l0.p.f(boolValueOf3, l12, lValueOf3, (kg.e) objM23, r10);
            Long l13 = (Long) t0VarY26.getValue();
            if (l13 == null) {
                r10.W(-268129264);
                r10.v();
                i13 = 1;
            } else {
                r10.W(-268129263);
                long jLongValue2 = l13.longValue();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                r10.W(-1633490746);
                boolean zI14 = r10.i(l2Var4);
                Object objM24 = r10.M();
                if (zI14 || objM24 == obj) {
                    i13 = 1;
                    objM24 = new d(l2Var4, t0Var10, i13);
                    r10.i0(objM24);
                } else {
                    i13 = 1;
                }
                kg.a aVar5 = (kg.a) objM24;
                r10.v();
                r10.W(5004770);
                boolean zI15 = r10.i(l2Var4);
                Object objM25 = r10.M();
                if (zI15 || objM25 == obj) {
                    objM25 = new s2(l2Var4, 4);
                    r10.i0(objM25);
                }
                r10.v();
                c3.b(jLongValue2, jCurrentTimeMillis2, aVar5, (kg.a) objM25, r10, 0);
                r10.v();
            }
            t0 t0VarY27 = l0.p.y(l2Var4.R0, r10);
            t0 t0VarY28 = l0.p.y(l2Var4.S0, r10);
            if (i(t0VarY27) instanceof h3) {
                r11 = i13;
            } else {
                Set set2 = ef.k.f21006a;
                if (ef.k.f(j(t0VarY28))) {
                    r11 = i13;
                } else {
                    r11 = 0;
                }
            }
            Boolean boolValueOf4 = Boolean.valueOf((boolean) r11);
            r10.W(-1633490746);
            boolean zH2 = r10.h(r11);
            Object objM26 = r10.M();
            if (zH2 || objM26 == obj) {
                objM26 = new gf.h(r11, t0Var10, cVar4, i13);
                r10.i0(objM26);
            }
            r10.v();
            l0.p.h(boolValueOf4, (kg.e) objM26, r10);
            if (!((Boolean) t0Var10.getValue()).booleanValue() || ((Boolean) t0VarY3.getValue()).booleanValue()) {
                l2Var5 = l2Var4;
                ?? r18 = r10;
                r18.W(-266904949);
                r18.v();
                r12 = r18;
            } else {
                Object objC3 = t.f.c(-267157692, 5004770, r10);
                if (objC3 == obj) {
                    objC3 = new v2(t0Var10, 11);
                    r10.i0(objC3);
                }
                kg.a aVar6 = (kg.a) objC3;
                r10.v();
                Context context5 = qf.c.f30553c;
                if (context5 != null) {
                    try {
                        objI = context5.getString(R.string.c109t_keep_title);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    str9 = (String) (objI instanceof vf.h ? cVar4 : objI);
                    if (str9 == null) {
                        str9 = "Keep Premium";
                    }
                } else {
                    str9 = "Keep Premium";
                }
                l2 l2Var8 = l2Var4;
                l0.o oVar12 = oVar;
                ef.h0.c(l2Var8, false, aVar6, null, str9, false, true, null, oVar12, ((i20 >> 3) & 14) | 1573296, 168);
                l2Var5 = l2Var8;
                oVar12.v();
                r12 = oVar12;
            }
            t0 t0VarY29 = l0.p.y(l2Var5.S0, r12);
            final f1 f1Var = (f1) t0VarY21.getValue();
            if (f1Var == null) {
                r12.W(-266388831);
                r12.v();
                t0Var4 = t0Var7;
                str8 = str6;
                i14 = 20;
            } else {
                r12.W(-266388830);
                Set set3 = ef.k.f21006a;
                int iL = p1.L(r12);
                o3 sub = (o3) t0VarY29.getValue();
                kotlin.jvm.internal.m.f(sub, "sub");
                int i25 = (ef.k.f21009d.contains(sub.f30871a) || iL < 0) ? 0 : iL;
                long jB5 = of.k.b();
                i14 = 20;
                d1.m0 m0VarA5 = of.h0.a(20);
                r12.W(5004770);
                boolean zI16 = r12.i(l2Var5);
                Object objM27 = r12.M();
                if (zI16 || objM27 == obj) {
                    objM27 = new s2(l2Var5, 5);
                    r12.i0(objM27);
                }
                kg.a aVar7 = (kg.a) objM27;
                r12.v();
                t0Var4 = t0Var7;
                str8 = str6;
                final int i26 = 0;
                j0.w.a(aVar7, t0.f.b(r12, 931744606, new i(l2Var5, str8, t0Var4, i25, 0)), null, t0.f.b(r12, 295189984, new y0(l2Var5, 4)), i0.f25986p, t0.f.b(r12, -341364638, new kg.e() { // from class: kf.j
                    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
                    /* JADX WARN: Code duplicated, block: B:62:0x0173  */
                    /* JADX WARN: Code duplicated, block: B:77:0x0192  */
                    @Override // kg.e
                    public final Object invoke(Object obj5, Object obj6) throws Throwable {
                        String str13;
                        Object objI3;
                        Object objI4;
                        String str14;
                        Object objI5;
                        switch (i26) {
                            case 0:
                                f1 f1Var2 = f1Var;
                                l0.o oVar13 = (l0.o) obj5;
                                if ((((Integer) obj6).intValue() & 3) == 2 && oVar13.E()) {
                                    oVar13.Q();
                                } else {
                                    if (f1Var2.f22412b) {
                                        Context context6 = qf.c.f30553c;
                                        if (context6 != null) {
                                            try {
                                                objI4 = context6.getString(R.string.p109b_closed_early_title);
                                            } catch (Throwable th4) {
                                                objI4 = n5.i(th4);
                                            }
                                            str13 = (String) (objI4 instanceof vf.h ? null : objI4);
                                            if (str13 == null) {
                                                str13 = "Ad not watched to the end";
                                            }
                                        } else {
                                            str13 = "Ad not watched to the end";
                                        }
                                    } else {
                                        Context context7 = qf.c.f30553c;
                                        if (context7 != null) {
                                            try {
                                                objI3 = context7.getString(R.string.p109b_no_ad_title);
                                            } catch (Throwable th5) {
                                                objI3 = n5.i(th5);
                                            }
                                            str13 = (String) (objI3 instanceof vf.h ? null : objI3);
                                            if (str13 == null) {
                                                str13 = "No ad available right now";
                                            }
                                        } else {
                                            str13 = "No ad available right now";
                                        }
                                    }
                                    a7.b(str13, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 384, 0, 131066);
                                }
                                break;
                            default:
                                f1 f1Var3 = f1Var;
                                l0.o oVar14 = (l0.o) obj5;
                                if ((((Integer) obj6).intValue() & 3) == 2 && oVar14.E()) {
                                    oVar14.Q();
                                } else {
                                    x.d dVar = x.i.f35174a;
                                    x.f fVar3 = new x.f(8);
                                    oVar14.W(-483455358);
                                    x0.l lVar = x0.l.f35300a;
                                    q1.h0 h0VarA = x.s.a(fVar3, x0.b.H, oVar14);
                                    oVar14.W(-1323940314);
                                    int i27 = oVar14.P;
                                    e1 e1VarO = oVar14.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar = s1.j.f31843b;
                                    t0.a aVarH2 = v0.h(lVar);
                                    oVar14.Z();
                                    if (oVar14.O) {
                                        oVar14.n(iVar);
                                    } else {
                                        oVar14.l0();
                                    }
                                    l0.p.V(h0VarA, s1.j.f31847f, oVar14);
                                    l0.p.V(e1VarO, s1.j.f31846e, oVar14);
                                    s1.h hVar = s1.j.f31848g;
                                    if (oVar14.O || !kotlin.jvm.internal.m.a(oVar14.M(), Integer.valueOf(i27))) {
                                        l.c.r(i27, oVar14, i27, hVar);
                                    }
                                    l.c.s(0, aVarH2, new r1(oVar14), oVar14, 2058660585);
                                    a7.b(f1Var3.f22412b ? qf.c.b(new Object[]{Long.valueOf(f1Var3.f22411a)}, R.string.win_closed_early, "The ad was not watched to the end, so you can play %1$s minutes over the internet.") : qf.c.b(new Object[]{Long.valueOf(f1Var3.f22411a)}, R.string.win_fallback_added, "No ad is available right now, so you can play %1$s minutes over the internet for free."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 384, 0, 131066);
                                    Context context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        try {
                                            objI5 = context8.getString(R.string.p109b_premium_no_wall);
                                        } catch (Throwable th6) {
                                            objI5 = n5.i(th6);
                                        }
                                        str14 = (String) (objI5 instanceof vf.h ? null : objI5);
                                        if (str14 == null) {
                                            str14 = "With Premium you play over the internet without ads and without a time limit.";
                                        }
                                    } else {
                                        str14 = "With Premium you play over the internet without ads and without a time limit.";
                                    }
                                    a7.b(str14, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                                    l.c.w(oVar14, false, true, false, false);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), t0.f.b(r12, 1487841699, new kg.e() { // from class: kf.j
                    /* JADX WARN: Code duplicated, block: B:37:0x00fe  */
                    /* JADX WARN: Code duplicated, block: B:62:0x0173  */
                    /* JADX WARN: Code duplicated, block: B:77:0x0192  */
                    @Override // kg.e
                    public final Object invoke(Object obj5, Object obj6) throws Throwable {
                        String str13;
                        Object objI3;
                        Object objI4;
                        String str14;
                        Object objI5;
                        switch (i13) {
                            case 0:
                                f1 f1Var2 = f1Var;
                                l0.o oVar13 = (l0.o) obj5;
                                if ((((Integer) obj6).intValue() & 3) == 2 && oVar13.E()) {
                                    oVar13.Q();
                                } else {
                                    if (f1Var2.f22412b) {
                                        Context context6 = qf.c.f30553c;
                                        if (context6 != null) {
                                            try {
                                                objI4 = context6.getString(R.string.p109b_closed_early_title);
                                            } catch (Throwable th4) {
                                                objI4 = n5.i(th4);
                                            }
                                            str13 = (String) (objI4 instanceof vf.h ? null : objI4);
                                            if (str13 == null) {
                                                str13 = "Ad not watched to the end";
                                            }
                                        } else {
                                            str13 = "Ad not watched to the end";
                                        }
                                    } else {
                                        Context context7 = qf.c.f30553c;
                                        if (context7 != null) {
                                            try {
                                                objI3 = context7.getString(R.string.p109b_no_ad_title);
                                            } catch (Throwable th5) {
                                                objI3 = n5.i(th5);
                                            }
                                            str13 = (String) (objI3 instanceof vf.h ? null : objI3);
                                            if (str13 == null) {
                                                str13 = "No ad available right now";
                                            }
                                        } else {
                                            str13 = "No ad available right now";
                                        }
                                    }
                                    a7.b(str13, null, d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar13, 384, 0, 131066);
                                }
                                break;
                            default:
                                f1 f1Var3 = f1Var;
                                l0.o oVar14 = (l0.o) obj5;
                                if ((((Integer) obj6).intValue() & 3) == 2 && oVar14.E()) {
                                    oVar14.Q();
                                } else {
                                    x.d dVar = x.i.f35174a;
                                    x.f fVar3 = new x.f(8);
                                    oVar14.W(-483455358);
                                    x0.l lVar = x0.l.f35300a;
                                    q1.h0 h0VarA = x.s.a(fVar3, x0.b.H, oVar14);
                                    oVar14.W(-1323940314);
                                    int i27 = oVar14.P;
                                    e1 e1VarO = oVar14.o();
                                    s1.k.f31854y.getClass();
                                    s1.i iVar = s1.j.f31843b;
                                    t0.a aVarH2 = v0.h(lVar);
                                    oVar14.Z();
                                    if (oVar14.O) {
                                        oVar14.n(iVar);
                                    } else {
                                        oVar14.l0();
                                    }
                                    l0.p.V(h0VarA, s1.j.f31847f, oVar14);
                                    l0.p.V(e1VarO, s1.j.f31846e, oVar14);
                                    s1.h hVar = s1.j.f31848g;
                                    if (oVar14.O || !kotlin.jvm.internal.m.a(oVar14.M(), Integer.valueOf(i27))) {
                                        l.c.r(i27, oVar14, i27, hVar);
                                    }
                                    l.c.s(0, aVarH2, new r1(oVar14), oVar14, 2058660585);
                                    a7.b(f1Var3.f22412b ? qf.c.b(new Object[]{Long.valueOf(f1Var3.f22411a)}, R.string.win_closed_early, "The ad was not watched to the end, so you can play %1$s minutes over the internet.") : qf.c.b(new Object[]{Long.valueOf(f1Var3.f22411a)}, R.string.win_fallback_added, "No ad is available right now, so you can play %1$s minutes over the internet for free."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar14, 384, 0, 131066);
                                    Context context8 = qf.c.f30553c;
                                    if (context8 != null) {
                                        try {
                                            objI5 = context8.getString(R.string.p109b_premium_no_wall);
                                        } catch (Throwable th6) {
                                            objI5 = n5.i(th6);
                                        }
                                        str14 = (String) (objI5 instanceof vf.h ? null : objI5);
                                        if (str14 == null) {
                                            str14 = "With Premium you play over the internet without ads and without a time limit.";
                                        }
                                    } else {
                                        str14 = "With Premium you play over the internet without ads and without a time limit.";
                                    }
                                    a7.b(str14, null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar14.l(d7.f24060a)).f24017l, oVar14, 384, 0, 65530);
                                    l.c.w(oVar14, false, true, false, false);
                                }
                                break;
                        }
                        return vf.r.f34459a;
                    }
                }), m0VarA5, jB5, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, r12, 102460464, 0, 15876);
                r12.v();
            }
            if (((Boolean) t0VarY10.getValue()).booleanValue()) {
                r12.W(-263787558);
                if (d(t0Var3)) {
                    r12.W(-263683896);
                    r12.v();
                    i17 = 0;
                } else {
                    r12.W(130042754);
                    Set set4 = ef.k.f21006a;
                    int iL2 = p1.L(r12);
                    o3 sub2 = (o3) t0VarY29.getValue();
                    kotlin.jvm.internal.m.f(sub2, "sub");
                    int i27 = (ef.k.f21009d.contains(sub2.f30871a) || iL2 < 0) ? 0 : iL2;
                    r12.v();
                    i17 = i27;
                }
                long jB6 = of.k.b();
                d1.m0 m0VarA6 = of.h0.a(i14);
                r12.W(5004770);
                boolean zI17 = r12.i(l2Var5);
                Object objM28 = r12.M();
                if (zI17 || objM28 == obj) {
                    objM28 = new s2(l2Var5, 6);
                    r12.i0(objM28);
                }
                kg.a aVar8 = (kg.a) objM28;
                r12.v();
                t0 t0Var11 = t0Var4;
                t0 t0Var12 = t0Var3;
                t0Var5 = t0Var12;
                j0.w.a(aVar8, t0.f.b(r12, -413637755, new b0(l2Var5, str8, t0Var12, t0Var11, i17, 2)), null, t0.f.b(r12, 477436867, new k(l2Var5, t0Var5, 0)), null, i0.f25989s, t0.f.b(r12, 1814048800, new h(t0VarY11, i13)), m0VarA6, jB6, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, r12, 102435888, 0, 15892);
                r12.v();
            } else {
                t0Var5 = t0Var3;
                r12.W(-261833845);
                r12.v();
            }
            xe.g gVar = (xe.g) t0VarY12.getValue();
            if (gVar == null) {
                r12.W(-261735886);
                r12.v();
            } else {
                r12.W(-261735885);
                long jB7 = of.k.b();
                d1.m0 m0VarA7 = of.h0.a(i14);
                r12.W(5004770);
                boolean zI18 = r12.i(l2Var5);
                Object objM29 = r12.M();
                if (zI18 || objM29 == obj) {
                    i15 = 7;
                    objM29 = new s2(l2Var5, i15);
                    r12.i0(objM29);
                } else {
                    i15 = 7;
                }
                r12.v();
                j0.w.a((kg.a) objM29, t0.f.b(r12, 1603736784, new y0(l2Var5, 6)), null, t0.f.b(r12, 1819777106, new y0(l2Var5, i15)), i0.f25992v, i0.f25993w, t0.f.b(r12, -3646059, new af.c1(gVar, i13)), m0VarA7, jB7, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, r12, 102460464, 0, 15876);
                r12.v();
            }
            if (((Boolean) t0VarY3.getValue()).booleanValue()) {
                r12.W(-259986555);
                r12.W(5004770);
                boolean zI19 = r12.i(l2Var5);
                Object objM30 = r12.M();
                if (zI19 || objM30 == obj) {
                    objM30 = new s2(l2Var5, 9);
                    r12.i0(objM30);
                }
                r12.v();
                ef.h0.c(serverViewModel, false, (kg.a) objM30, null, null, false, false, null, r12, ((i20 >> 3) & 14) | 48, 248);
                l2Var5 = serverViewModel;
                r12.v();
            } else {
                r12.W(-259827029);
                r12.v();
            }
            final g1 g1VarK = k(l0.p.y(l2Var5.f22605r0, r12));
            if (g1VarK == null) {
                r12.W(-259679997);
                r12.v();
                r15 = r12;
                i16 = 16;
            } else {
                r12.W(-259679996);
                Context baseContext2 = (Context) r12.l(t1.n0.c());
                r12.W(5004770);
                boolean zG5 = r12.g(baseContext2);
                Object objM31 = r12.M();
                if (zG5 || objM31 == obj) {
                    while ((baseContext2 instanceof ContextWrapper) && !(baseContext2 instanceof Activity)) {
                        baseContext2 = ((ContextWrapper) baseContext2).getBaseContext();
                        kotlin.jvm.internal.m.e(baseContext2, str7);
                    }
                    Object obj5 = baseContext2 instanceof Activity ? (Activity) baseContext2 : cVar4;
                    r12.i0(obj5);
                    objM31 = obj5;
                }
                Activity activity2 = (Activity) objM31;
                r12.v();
                t0 t0VarY30 = l0.p.y(l2Var5.K, r12);
                if (g1VarK.f22427b) {
                    r12.W(-1468194661);
                } else {
                    r12.W(1199562825);
                    qf.t.a(l2Var5.E(), "start_online", r12, 48);
                }
                r12.v();
                boolean z15 = g1VarK.f22427b;
                long jA = g1VarK.a();
                boolean zL = l(t0VarY30);
                r12.W(-1746271574);
                boolean zI20 = r12.i(activity2) | r12.i(l2Var5) | r12.g(g1VarK);
                Object objM32 = r12.M();
                if (zI20 || objM32 == obj) {
                    i16 = 16;
                    objM32 = new af.r0(i16, activity2, l2Var5, g1VarK);
                    r12.i0(objM32);
                } else {
                    i16 = 16;
                }
                kg.a aVar9 = (kg.a) objM32;
                r12.v();
                r12.W(-1633490746);
                boolean zI21 = r12.i(l2Var5) | r12.g(g1VarK);
                Object objM33 = r12.M();
                if (zI21 || objM33 == obj) {
                    final int i28 = 0;
                    objM33 = new kg.a() { // from class: kf.l
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i28) {
                                case 0:
                                    xe.g config = g1VarK.f22426a;
                                    l2 l2Var9 = l2Var5;
                                    l2Var9.getClass();
                                    kotlin.jvm.internal.m.f(config, "config");
                                    l2Var9.f22602q0.j(null);
                                    ug.e0.D(androidx.lifecycle.t0.j(l2Var9), null, null, new gf.h2(l2Var9, config, (ag.c) null, 0), 3);
                                    break;
                                case 1:
                                    xe.g config2 = g1VarK.f22426a;
                                    l2 l2Var10 = l2Var5;
                                    l2Var10.getClass();
                                    kotlin.jvm.internal.m.f(config2, "config");
                                    l2Var10.f22602q0.j(null);
                                    l2Var10.f22608s0 = config2.f35954a;
                                    l2Var10.k0(config2);
                                    break;
                                case 2:
                                    xe.g config3 = g1VarK.f22426a;
                                    l2 l2Var11 = l2Var5;
                                    l2Var11.getClass();
                                    kotlin.jvm.internal.m.f(config3, "config");
                                    l2Var11.f22602q0.j(null);
                                    l2Var11.U0 = new vf.g(config3, Long.valueOf(SystemClock.elapsedRealtime()));
                                    xg.h1 h1Var = l2Var11.f22596o0;
                                    Boolean bool = Boolean.TRUE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    break;
                                case 3:
                                    xe.g config4 = g1VarK.f22426a;
                                    l2 l2Var12 = l2Var5;
                                    l2Var12.getClass();
                                    kotlin.jvm.internal.m.f(config4, "config");
                                    l2Var12.f22602q0.j(null);
                                    l2.m(l2Var12, config4, true);
                                    break;
                                default:
                                    xe.g config5 = g1VarK.f22426a;
                                    l2 l2Var13 = l2Var5;
                                    l2Var13.getClass();
                                    kotlin.jvm.internal.m.f(config5, "config");
                                    l2Var13.f22602q0.j(null);
                                    l2Var13.f22611t0 = config5.f35954a;
                                    l2Var13.k0(config5);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    r12.i0(objM33);
                }
                kg.a aVar10 = (kg.a) objM33;
                r12.v();
                r12.W(-1633490746);
                boolean zI22 = r12.i(l2Var5) | r12.g(g1VarK);
                Object objM34 = r12.M();
                if (zI22 || objM34 == obj) {
                    objM34 = new kg.a() { // from class: kf.l
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i13) {
                                case 0:
                                    xe.g config = g1VarK.f22426a;
                                    l2 l2Var9 = l2Var5;
                                    l2Var9.getClass();
                                    kotlin.jvm.internal.m.f(config, "config");
                                    l2Var9.f22602q0.j(null);
                                    ug.e0.D(androidx.lifecycle.t0.j(l2Var9), null, null, new gf.h2(l2Var9, config, (ag.c) null, 0), 3);
                                    break;
                                case 1:
                                    xe.g config2 = g1VarK.f22426a;
                                    l2 l2Var10 = l2Var5;
                                    l2Var10.getClass();
                                    kotlin.jvm.internal.m.f(config2, "config");
                                    l2Var10.f22602q0.j(null);
                                    l2Var10.f22608s0 = config2.f35954a;
                                    l2Var10.k0(config2);
                                    break;
                                case 2:
                                    xe.g config3 = g1VarK.f22426a;
                                    l2 l2Var11 = l2Var5;
                                    l2Var11.getClass();
                                    kotlin.jvm.internal.m.f(config3, "config");
                                    l2Var11.f22602q0.j(null);
                                    l2Var11.U0 = new vf.g(config3, Long.valueOf(SystemClock.elapsedRealtime()));
                                    xg.h1 h1Var = l2Var11.f22596o0;
                                    Boolean bool = Boolean.TRUE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    break;
                                case 3:
                                    xe.g config4 = g1VarK.f22426a;
                                    l2 l2Var12 = l2Var5;
                                    l2Var12.getClass();
                                    kotlin.jvm.internal.m.f(config4, "config");
                                    l2Var12.f22602q0.j(null);
                                    l2.m(l2Var12, config4, true);
                                    break;
                                default:
                                    xe.g config5 = g1VarK.f22426a;
                                    l2 l2Var13 = l2Var5;
                                    l2Var13.getClass();
                                    kotlin.jvm.internal.m.f(config5, "config");
                                    l2Var13.f22602q0.j(null);
                                    l2Var13.f22611t0 = config5.f35954a;
                                    l2Var13.k0(config5);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    r12.i0(objM34);
                }
                kg.a aVar11 = (kg.a) objM34;
                r12.v();
                r12.W(-1633490746);
                boolean zI23 = r12.i(l2Var5) | r12.g(g1VarK);
                Object objM35 = r12.M();
                if (zI23 || objM35 == obj) {
                    final int i29 = 2;
                    objM35 = new kg.a() { // from class: kf.l
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i29) {
                                case 0:
                                    xe.g config = g1VarK.f22426a;
                                    l2 l2Var9 = l2Var5;
                                    l2Var9.getClass();
                                    kotlin.jvm.internal.m.f(config, "config");
                                    l2Var9.f22602q0.j(null);
                                    ug.e0.D(androidx.lifecycle.t0.j(l2Var9), null, null, new gf.h2(l2Var9, config, (ag.c) null, 0), 3);
                                    break;
                                case 1:
                                    xe.g config2 = g1VarK.f22426a;
                                    l2 l2Var10 = l2Var5;
                                    l2Var10.getClass();
                                    kotlin.jvm.internal.m.f(config2, "config");
                                    l2Var10.f22602q0.j(null);
                                    l2Var10.f22608s0 = config2.f35954a;
                                    l2Var10.k0(config2);
                                    break;
                                case 2:
                                    xe.g config3 = g1VarK.f22426a;
                                    l2 l2Var11 = l2Var5;
                                    l2Var11.getClass();
                                    kotlin.jvm.internal.m.f(config3, "config");
                                    l2Var11.f22602q0.j(null);
                                    l2Var11.U0 = new vf.g(config3, Long.valueOf(SystemClock.elapsedRealtime()));
                                    xg.h1 h1Var = l2Var11.f22596o0;
                                    Boolean bool = Boolean.TRUE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    break;
                                case 3:
                                    xe.g config4 = g1VarK.f22426a;
                                    l2 l2Var12 = l2Var5;
                                    l2Var12.getClass();
                                    kotlin.jvm.internal.m.f(config4, "config");
                                    l2Var12.f22602q0.j(null);
                                    l2.m(l2Var12, config4, true);
                                    break;
                                default:
                                    xe.g config5 = g1VarK.f22426a;
                                    l2 l2Var13 = l2Var5;
                                    l2Var13.getClass();
                                    kotlin.jvm.internal.m.f(config5, "config");
                                    l2Var13.f22602q0.j(null);
                                    l2Var13.f22611t0 = config5.f35954a;
                                    l2Var13.k0(config5);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    r12.i0(objM35);
                }
                kg.a aVar12 = (kg.a) objM35;
                r12.v();
                r12.W(-1633490746);
                boolean zI24 = r12.i(l2Var5) | r12.g(g1VarK);
                Object objM36 = r12.M();
                if (zI24 || objM36 == obj) {
                    final int i30 = 3;
                    objM36 = new kg.a() { // from class: kf.l
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i30) {
                                case 0:
                                    xe.g config = g1VarK.f22426a;
                                    l2 l2Var9 = l2Var5;
                                    l2Var9.getClass();
                                    kotlin.jvm.internal.m.f(config, "config");
                                    l2Var9.f22602q0.j(null);
                                    ug.e0.D(androidx.lifecycle.t0.j(l2Var9), null, null, new gf.h2(l2Var9, config, (ag.c) null, 0), 3);
                                    break;
                                case 1:
                                    xe.g config2 = g1VarK.f22426a;
                                    l2 l2Var10 = l2Var5;
                                    l2Var10.getClass();
                                    kotlin.jvm.internal.m.f(config2, "config");
                                    l2Var10.f22602q0.j(null);
                                    l2Var10.f22608s0 = config2.f35954a;
                                    l2Var10.k0(config2);
                                    break;
                                case 2:
                                    xe.g config3 = g1VarK.f22426a;
                                    l2 l2Var11 = l2Var5;
                                    l2Var11.getClass();
                                    kotlin.jvm.internal.m.f(config3, "config");
                                    l2Var11.f22602q0.j(null);
                                    l2Var11.U0 = new vf.g(config3, Long.valueOf(SystemClock.elapsedRealtime()));
                                    xg.h1 h1Var = l2Var11.f22596o0;
                                    Boolean bool = Boolean.TRUE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    break;
                                case 3:
                                    xe.g config4 = g1VarK.f22426a;
                                    l2 l2Var12 = l2Var5;
                                    l2Var12.getClass();
                                    kotlin.jvm.internal.m.f(config4, "config");
                                    l2Var12.f22602q0.j(null);
                                    l2.m(l2Var12, config4, true);
                                    break;
                                default:
                                    xe.g config5 = g1VarK.f22426a;
                                    l2 l2Var13 = l2Var5;
                                    l2Var13.getClass();
                                    kotlin.jvm.internal.m.f(config5, "config");
                                    l2Var13.f22602q0.j(null);
                                    l2Var13.f22611t0 = config5.f35954a;
                                    l2Var13.k0(config5);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    r12.i0(objM36);
                }
                kg.a aVar13 = (kg.a) objM36;
                r12.v();
                r12.W(5004770);
                boolean zI25 = r12.i(l2Var5);
                Object objM37 = r12.M();
                if (zI25 || objM37 == obj) {
                    objM37 = new s2(l2Var5, 11);
                    r12.i0(objM37);
                }
                kg.a aVar14 = (kg.a) objM37;
                r12.v();
                long jB8 = g1VarK.b();
                r12.W(-1633490746);
                boolean zI26 = r12.i(l2Var5) | r12.g(g1VarK);
                Object objM38 = r12.M();
                if (zI26 || objM38 == obj) {
                    final int i31 = 4;
                    objM38 = new kg.a() { // from class: kf.l
                        @Override // kg.a
                        public final Object invoke() {
                            switch (i31) {
                                case 0:
                                    xe.g config = g1VarK.f22426a;
                                    l2 l2Var9 = l2Var5;
                                    l2Var9.getClass();
                                    kotlin.jvm.internal.m.f(config, "config");
                                    l2Var9.f22602q0.j(null);
                                    ug.e0.D(androidx.lifecycle.t0.j(l2Var9), null, null, new gf.h2(l2Var9, config, (ag.c) null, 0), 3);
                                    break;
                                case 1:
                                    xe.g config2 = g1VarK.f22426a;
                                    l2 l2Var10 = l2Var5;
                                    l2Var10.getClass();
                                    kotlin.jvm.internal.m.f(config2, "config");
                                    l2Var10.f22602q0.j(null);
                                    l2Var10.f22608s0 = config2.f35954a;
                                    l2Var10.k0(config2);
                                    break;
                                case 2:
                                    xe.g config3 = g1VarK.f22426a;
                                    l2 l2Var11 = l2Var5;
                                    l2Var11.getClass();
                                    kotlin.jvm.internal.m.f(config3, "config");
                                    l2Var11.f22602q0.j(null);
                                    l2Var11.U0 = new vf.g(config3, Long.valueOf(SystemClock.elapsedRealtime()));
                                    xg.h1 h1Var = l2Var11.f22596o0;
                                    Boolean bool = Boolean.TRUE;
                                    h1Var.getClass();
                                    h1Var.k(null, bool);
                                    break;
                                case 3:
                                    xe.g config4 = g1VarK.f22426a;
                                    l2 l2Var12 = l2Var5;
                                    l2Var12.getClass();
                                    kotlin.jvm.internal.m.f(config4, "config");
                                    l2Var12.f22602q0.j(null);
                                    l2.m(l2Var12, config4, true);
                                    break;
                                default:
                                    xe.g config5 = g1VarK.f22426a;
                                    l2 l2Var13 = l2Var5;
                                    l2Var13.getClass();
                                    kotlin.jvm.internal.m.f(config5, "config");
                                    l2Var13.f22602q0.j(null);
                                    l2Var13.f22611t0 = config5.f35954a;
                                    l2Var13.k0(config5);
                                    break;
                            }
                            return vf.r.f34459a;
                        }
                    };
                    r12.i0(objM38);
                }
                r12.v();
                ?? r28 = r12;
                x6.o(z15, jA, zL, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, jB8, (kg.a) objM38, r28, 0);
                ?? r19 = r28;
                r19.v();
                r15 = r19;
            }
            xe.g gVarM = m(l0.p.y(l2Var5.f22587l0, r15));
            if (gVarM == null) {
                r15.W(-258117039);
                r15.v();
            } else {
                r15.W(-258117038);
                r15.W(-1633490746);
                boolean zI27 = r15.i(l2Var5) | r15.g(gVarM);
                Object objM39 = r15.M();
                if (zI27 || objM39 == obj) {
                    objM39 = new t2(i16, l2Var5, gVarM);
                    r15.i0(objM39);
                }
                kg.c cVar7 = (kg.c) objM39;
                r15.v();
                r15.W(5004770);
                boolean zI28 = r15.i(l2Var5);
                Object objM40 = r15.M();
                if (zI28 || objM40 == obj) {
                    objM40 = new s2(l2Var5, 12);
                    r15.i0(objM40);
                }
                r15.v();
                lf.x.g0(0, (kg.a) objM40, cVar7, r15);
                r15.v();
            }
            xe.g gVarN = n(l0.p.y(l2Var5.f22593n0, r15));
            if (gVarN == null) {
                r15.W(-257777713);
                r15.v();
            } else {
                r15.W(-257777712);
                String strE = gVarN.e();
                r15.W(-1633490746);
                boolean zI29 = r15.i(l2Var5) | r15.g(gVarN);
                Object objM41 = r15.M();
                if (zI29 || objM41 == obj) {
                    objM41 = new f(l2Var5, gVarN, i13);
                    r15.i0(objM41);
                }
                kg.a aVar15 = (kg.a) objM41;
                r15.v();
                r15.W(5004770);
                boolean zI30 = r15.i(l2Var5);
                Object objM42 = r15.M();
                if (zI30 || objM42 == obj) {
                    objM42 = new s2(l2Var5, 13);
                    r15.i0(objM42);
                }
                r15.v();
                lf.x.S(strE, aVar15, (kg.a) objM42, r15, 0);
                r15.v();
            }
            int i32 = d1.u.f19350h;
            s0Var = currentScreen;
            navController = a0Var;
            String str13 = str4;
            aVar2 = aVar;
            v4.b(null, t0.f.b(r15, 1692026939, new m(s0Var, l2Var5, r54, t0VarY14, t0VarY15, t0VarY16, t0Var5, t0VarY, t0VarY13)), t0.f.b(r15, -390524420, new n(navController, s0Var, str13, str2)), null, null, 0, d1.h0.n(), 0L, null, t0.f.b(r15, 715311174, new o(aVar2, 0)), oVar, 806879664, 441);
            oVar.v();
            oVar.u();
            oVar.v();
            oVar.v();
            str3 = str13;
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.d(new p(navController, serverViewModel, s0Var, str3, str2, aVar2, i4, i10));
        }
    }

    public static final boolean d(h2 h2Var) {
        return ((Boolean) h2Var.getValue()).booleanValue();
    }

    public static final boolean e(t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final xe.g f(t0 t0Var) {
        return (xe.g) t0Var.getValue();
    }

    public static final xe.g g(t0 t0Var) {
        return (xe.g) t0Var.getValue();
    }

    public static final long h(t0 t0Var) {
        return ((Number) t0Var.getValue()).longValue();
    }

    public static final j3 i(t0 t0Var) {
        return (j3) t0Var.getValue();
    }

    public static final o3 j(t0 t0Var) {
        return (o3) t0Var.getValue();
    }

    public static final g1 k(t0 t0Var) {
        return (g1) t0Var.getValue();
    }

    public static final boolean l(t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final xe.g m(t0 t0Var) {
        return (xe.g) t0Var.getValue();
    }

    public static final xe.g n(t0 t0Var) {
        return (xe.g) t0Var.getValue();
    }

    public static final boolean o(h2 h2Var) {
        return ((Boolean) h2Var.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0341  */
    /* JADX WARN: Code duplicated, block: B:33:0x0107  */
    /* JADX WARN: Code duplicated, block: B:34:0x010b  */
    /* JADX WARN: Code duplicated, block: B:41:0x012b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0180  */
    /* JADX WARN: Code duplicated, block: B:46:0x018b  */
    /* JADX WARN: Code duplicated, block: B:49:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:52:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:53:0x0246  */
    /* JADX WARN: Code duplicated, block: B:56:0x024d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0251  */
    /* JADX WARN: Code duplicated, block: B:66:0x0263  */
    /* JADX WARN: Code duplicated, block: B:69:0x0268  */
    /* JADX WARN: Code duplicated, block: B:70:0x026b  */
    /* JADX WARN: Code duplicated, block: B:72:0x026f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0281  */
    /* JADX WARN: Code duplicated, block: B:83:0x0286  */
    /* JADX WARN: Code duplicated, block: B:86:0x029d  */
    /* JADX WARN: Code duplicated, block: B:88:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:95:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:99:0x031a  */
    public static final void p(String str, h1.f fVar, boolean z2, kg.a onToggle, t0.a aVar, l0.o oVar, int i4) throws Throwable {
        int i10;
        x.t tVar;
        int i11;
        long j;
        String strB;
        a2.b0 b0Var;
        long j10;
        h1.f fVarJ;
        Context context;
        String str2;
        Object objI;
        t0.a aVar2;
        boolean z8;
        int i12;
        Context context2;
        Object objI2;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onToggle, "onToggle");
        oVar2.X(-1682993793);
        int i13 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(fVar) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128);
        if ((i13 & 9363) == 9362 && oVar2.E()) {
            oVar2.Q();
            aVar2 = aVar;
        } else {
            x0.l lVar = x0.l.f35300a;
            float f10 = 20;
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.f(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(f10)), of.k.f28725b, d1.h0.f19312a), false, null, null, onToggle, 7), 16);
            x.d dVar = x.i.f35174a;
            float f11 = 10;
            x.f fVarE = x8.b.e(f11, oVar2, -483455358);
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(fVarE, eVar, oVar2);
            oVar2.W(-1323940314);
            int i14 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarJ);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O) {
                i10 = i13;
            } else {
                i10 = i13;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                }
                l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                tVar = x.t.f35249a;
                x0.f fVar2 = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar2, oVar2);
                oVar2.W(-1323940314);
                i11 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = v0.h(lVar);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA2, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                    l.c.r(i11, oVar2, i11, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                j = of.k.f28743u;
                of.l.e(fVar, j, of.k.f28726c, null, 36, oVar, ((i10 >> 3) & 14) | 25008, 8);
                we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
                strB = B(str);
                b0Var = ((c7) oVar.l(d7.f24060a)).f24015i;
                j10 = of.k.f28742t;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                a7.b(strB, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65528);
                if (z2) {
                    fVarJ = d9.a.f19485d;
                    if (fVarJ == null) {
                        h1.e eVar2 = new h1.e("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i15 = h1.i0.f23008a;
                        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new h1.o(7.41f, 15.41f));
                        arrayList.add(new h1.n(12.0f, 10.83f));
                        arrayList.add(new h1.v(4.59f, 4.58f));
                        arrayList.add(new h1.n(18.0f, 14.0f));
                        arrayList.add(new h1.v(-6.0f, -6.0f));
                        arrayList.add(new h1.v(-6.0f, 6.0f));
                        fVarJ = com.google.android.recaptcha.internal.a.f(arrayList, h1.k.f23016c, eVar2, arrayList, o0Var);
                        d9.a.f19485d = fVarJ;
                    }
                } else {
                    fVarJ = sj.j();
                }
                if (z2) {
                    context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.t_9cf188d3a6);
                        } catch (Throwable th2) {
                            objI2 = n5.i(th2);
                        }
                        str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                        if (str2 == null) {
                            str2 = "Collapse";
                        }
                    } else {
                        str2 = "Collapse";
                    }
                } else {
                    context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.t_9869e506c3);
                        } catch (Throwable th3) {
                            objI = n5.i(th3);
                        }
                        str2 = (String) (objI instanceof vf.h ? null : objI);
                        if (str2 == null) {
                            str2 = "Expand";
                        }
                    } else {
                        str2 = "Expand";
                    }
                }
                oVar2 = oVar;
                of.f0.g(fVarJ, str2, androidx.compose.foundation.layout.c.l(lVar, f10), j, oVar2, 3456, 0);
                l.c.w(oVar2, false, true, false, false);
                if (z2) {
                    oVar2.W(178979360);
                    FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
                    x.f fVar3 = new x.f(f11);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA3 = x.s.a(fVar3, eVar, oVar2);
                    oVar2.W(-1323940314);
                    i12 = oVar2.P;
                    e1 e1VarO3 = oVar2.o();
                    t0.a aVarH3 = v0.h(fillElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA3, hVar, oVar2);
                    l0.p.V(e1VarO3, hVar2, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar2, i12, hVar3);
                    }
                    l.c.v(oVar2, aVarH3, oVar2, 0, 2058660585);
                    aVar2 = aVar;
                    aVar2.invoke(tVar, oVar2, 54);
                    z8 = false;
                    oVar2.s(false);
                    l.c.w(oVar2, true, false, false, false);
                } else {
                    aVar2 = aVar;
                    z8 = false;
                    oVar2.W(179176365);
                    oVar2.s(false);
                }
                l.c.w(oVar2, z8, true, z8, z8);
            }
            l.c.r(i14, oVar2, i14, hVar3);
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            tVar = x.t.f35249a;
            x0.f fVar4 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA4 = a1.a(x.i.f35174a, fVar4, oVar2);
            oVar2.W(-1323940314);
            i11 = oVar2.P;
            e1 e1VarO4 = oVar2.o();
            t0.a aVarH4 = v0.h(lVar);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA4, hVar, oVar2);
            l0.p.V(e1VarO4, hVar2, oVar2);
            if (oVar2.O) {
                l.c.r(i11, oVar2, i11, hVar3);
            } else {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
            j = of.k.f28743u;
            of.l.e(fVar, j, of.k.f28726c, null, 36, oVar, ((i10 >> 3) & 14) | 25008, 8);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
            strB = B(str);
            b0Var = ((c7) oVar.l(d7.f24060a)).f24015i;
            j10 = of.k.f28742t;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            a7.b(strB, new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar, 384, 0, 65528);
            if (z2) {
                fVarJ = d9.a.f19485d;
                if (fVarJ == null) {
                    h1.e eVar3 = new h1.e("Filled.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i16 = h1.i0.f23008a;
                    d1.o0 o0Var2 = new d1.o0(d1.u.f19344b);
                    ArrayList arrayList2 = new ArrayList(32);
                    arrayList2.add(new h1.o(7.41f, 15.41f));
                    arrayList2.add(new h1.n(12.0f, 10.83f));
                    arrayList2.add(new h1.v(4.59f, 4.58f));
                    arrayList2.add(new h1.n(18.0f, 14.0f));
                    arrayList2.add(new h1.v(-6.0f, -6.0f));
                    arrayList2.add(new h1.v(-6.0f, 6.0f));
                    fVarJ = com.google.android.recaptcha.internal.a.f(arrayList2, h1.k.f23016c, eVar3, arrayList2, o0Var2);
                    d9.a.f19485d = fVarJ;
                }
            } else {
                fVarJ = sj.j();
            }
            if (z2) {
                context2 = qf.c.f30553c;
                if (context2 != null) {
                    objI2 = context2.getString(R.string.t_9cf188d3a6);
                    str2 = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str2 == null) {
                        str2 = "Collapse";
                    }
                } else {
                    str2 = "Collapse";
                }
            } else {
                context = qf.c.f30553c;
                if (context != null) {
                    objI = context.getString(R.string.t_9869e506c3);
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "Expand";
                    }
                } else {
                    str2 = "Expand";
                }
            }
            oVar2 = oVar;
            of.f0.g(fVarJ, str2, androidx.compose.foundation.layout.c.l(lVar, f10), j, oVar2, 3456, 0);
            l.c.w(oVar2, false, true, false, false);
            if (z2) {
                oVar2.W(178979360);
                FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                x.f fVar5 = new x.f(f11);
                oVar2.W(-483455358);
                q1.h0 h0VarA5 = x.s.a(fVar5, eVar, oVar2);
                oVar2.W(-1323940314);
                i12 = oVar2.P;
                e1 e1VarO5 = oVar2.o();
                t0.a aVarH5 = v0.h(fillElement2);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA5, hVar, oVar2);
                l0.p.V(e1VarO5, hVar2, oVar2);
                if (oVar2.O) {
                    l.c.r(i12, oVar2, i12, hVar3);
                } else {
                    l.c.r(i12, oVar2, i12, hVar3);
                }
                l.c.v(oVar2, aVarH5, oVar2, 0, 2058660585);
                aVar2 = aVar;
                aVar2.invoke(tVar, oVar2, 54);
                z8 = false;
                oVar2.s(false);
                l.c.w(oVar2, true, false, false, false);
            } else {
                aVar2 = aVar;
                z8 = false;
                oVar2.W(179176365);
                oVar2.s(false);
            }
            l.c.w(oVar2, z8, true, z8, z8);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new af.g3(str, fVar, z2, onToggle, aVar2, i4);
        }
    }

    public static final void q(q4 q4Var, boolean z2, kg.a onRetry, kg.c onShare, l0.o oVar, int i4) throws Throwable {
        kg.c cVar;
        l0.o oVar2 = oVar;
        kotlin.jvm.internal.m.f(onRetry, "onRetry");
        kotlin.jvm.internal.m.f(onShare, "onShare");
        oVar2.X(1238359021);
        int i10 = i4 | (oVar2.g(q4Var) ? 4 : 2) | (oVar2.h(z2) ? 32 : 16) | (oVar2.i(onRetry) ? 256 : 128) | (oVar2.i(onShare) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
            cVar = onShare;
        } else {
            String strF = qf.c.f(R.string.invite_info, "Invite a friend: they get 2 hours right away. You get 2 hours after they play 30 minutes. When your friend pays for Premium for the first time, you get 1 month of Premium. Time rewards max. 5× per month.");
            long j = of.k.f28743u;
            a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
            oVar2 = oVar;
            if (q4Var == null && z2) {
                oVar2.W(357093702);
                of.f0.o(onRetry, null, false, null, null, null, null, i0.f25994x, oVar2, ((i10 >> 6) & 14) | 805306368, 510);
                oVar2.s(false);
            } else if (q4Var == null) {
                oVar2.W(357099450);
                a7.b(qf.c.f(R.string.t_db18178101, "Loading your invite code…"), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                oVar2 = oVar;
                oVar2.s(false);
            } else {
                int i11 = q4Var.f30967f;
                int i12 = q4Var.f30966e;
                int i13 = q4Var.f30965d;
                oVar2.W(-1814672120);
                a7.b(q4Var.f30962a, null, of.k.f28729f, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24012f, oVar, 196992, 0, 65498);
                String strB = qf.c.b(new Object[]{Integer.valueOf(q4Var.f30963b), Integer.valueOf(q4Var.f30964c)}, R.string.invite_counts, "Friends invited: %1$s · still to play 30 min: %2$s");
                long j10 = d1.u.f19345c;
                a7.b(strB, null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                a7.b(qf.c.b(new Object[]{Integer.valueOf(i13), Integer.valueOf(i12)}, R.string.invite_month, "Time rewards this month: %1$s of %2$s"), null, j10, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                oVar2 = oVar;
                if (i13 >= i12) {
                    oVar2.W(357120198);
                    a7.b(qf.c.f(R.string.invite_month_full, "You reached this month's limit. Friends still get their 2 hours."), null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    oVar2 = oVar;
                } else {
                    oVar2.W(-1814028715);
                }
                oVar2.s(false);
                if (i11 > 0) {
                    oVar2.W(357126301);
                    a7.b(qf.c.b(new Object[]{Integer.valueOf(i11)}, R.string.invite_premium_count, "Premium months earned: %1$s"), null, of.k.A, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 384, 0, 131066);
                    oVar2 = oVar;
                } else {
                    oVar2.W(-1813848171);
                }
                oVar2.s(false);
                oVar2.W(-1633490746);
                boolean z8 = ((i10 & 7168) == 2048) | ((i10 & 14) == 4);
                Object objM = oVar2.M();
                if (z8 || objM == l0.k.f26310a) {
                    cVar = onShare;
                    objM = new af.c0(14, cVar, q4Var);
                    oVar2.i0(objM);
                } else {
                    cVar = onShare;
                }
                oVar2.s(false);
                of.f0.a((kg.a) objM, androidx.compose.foundation.layout.c.f1153a, false, null, null, null, null, i0.f25995y, oVar2, 805306416, 508);
                oVar2.s(false);
            }
            cVar = onShare;
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new o2(q4Var, z2, onRetry, cVar, i4, 3);
        }
    }

    public static final void r(int i4, h1.f fVar, String str, String str2, kg.a onClick, l0.o oVar) throws Throwable {
        l0.o oVar2;
        kotlin.jvm.internal.m.f(onClick, "onClick");
        oVar.X(-1612070881);
        int i10 = (oVar.g(fVar) ? 4 : 2) | i4 | (oVar.g(str) ? 32 : 16) | (oVar.g(str2) ? 256 : 128);
        if ((i4 & 3072) == 0) {
            i10 |= oVar.i(onClick) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && oVar.E()) {
            oVar.Q();
            oVar2 = oVar;
        } else {
            float f10 = 10;
            x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.a.f(androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(f10)), false, null, null, onClick, 7), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 6, 1);
            x0.f fVar2 = x0.b.F;
            oVar.W(693286680);
            q1.h0 h0VarA = a1.a(x.i.f35174a, fVar2, oVar);
            oVar.W(-1323940314);
            int i11 = oVar.P;
            e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarL);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar, i11, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            x0.l lVar = x0.l.f35300a;
            x0.o oVarB = androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar, 36), of.h0.a(f10)), of.k.f28726c, d1.h0.f19312a);
            x0.g gVar = x0.b.f35287d;
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(gVar, false, oVar);
            oVar.W(-1323940314);
            int i12 = oVar.P;
            e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = v0.h(oVarB);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            long j = of.k.f28743u;
            int i13 = i10;
            of.f0.g(fVar, null, androidx.compose.foundation.layout.c.l(lVar, 18), j, oVar, (i10 & 14) | 3504, 0);
            l.c.w(oVar, false, true, false, false);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar, 12));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            oVar.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i14 = oVar.P;
            e1 e1VarO3 = oVar.o();
            t0.a aVarH3 = v0.h(layoutWeightElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar);
            l0.p.V(e1VarO3, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i14))) {
                l.c.r(i14, oVar, i14, hVar3);
            }
            l.c.v(oVar, aVarH3, oVar, 0, 2058660585);
            i2 i2Var = d7.f24060a;
            a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24015i, oVar, ((i13 >> 3) & 14) | 384, 0, 65530);
            a7.b(str2, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, ((i13 >> 6) & 14) | 384, 0, 65530);
            oVar2 = oVar;
            oVar2.s(false);
            oVar2.s(true);
            oVar2.s(false);
            oVar2.s(false);
            of.f0.g(l3.C(), null, androidx.compose.foundation.layout.c.l(lVar, 16), j, oVar2, 3504, 0);
            l.c.w(oVar2, false, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new b0(fVar, str, str2, onClick, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    public static final void s(k0 k0Var, kg.a onDismiss, l0.o oVar, int i4) {
        int i10;
        String str;
        Object objI;
        List listF;
        Object objI2;
        kotlin.jvm.internal.m.f(onDismiss, "onDismiss");
        oVar.X(587133748);
        if ((i4 & 6) == 0) {
            i10 = i4 | (oVar.e(k0Var.ordinal()) ? 4 : 2);
        } else {
            i10 = i4;
        }
        if ((i10 & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            int iOrdinal = k0Var.ordinal();
            if (iOrdinal == 0) {
                Context context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_7ceacdcaab);
                    } catch (Throwable th2) {
                        objI = n5.i(th2);
                    }
                    str = (String) (objI instanceof vf.h ? null : objI);
                    if (str == null) {
                        str = "Privacy policy";
                    }
                } else {
                    str = "Privacy policy";
                }
            } else {
                if (iOrdinal != 1) {
                    throw new bb.m(false);
                }
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_b37406acda);
                    } catch (Throwable th3) {
                        objI2 = n5.i(th3);
                    }
                    str = (String) (objI2 instanceof vf.h ? null : objI2);
                    if (str == null) {
                        str = "Terms and server rules";
                    }
                } else {
                    str = "Terms and server rules";
                }
            }
            int iOrdinal2 = k0Var.ordinal();
            if (iOrdinal2 == 0) {
                listF = th.F(qf.c.f(R.string.si_privacy_auth, "McHost uses Firebase Authentication (sign-in for example with Google or e-mail) to identify your account and protect the public relay from abuse."), qf.c.f(R.string.t_835f7ef455, "We store the minimum account data needed to run the service: Firebase user ID, optional Google display name and email, available time, premium status, server settings, and safety-related service logs."), qf.c.f(R.string.si_sync_info, "McHost uses Firebase/Firestore to sync your available time and premium state between app installs. This prevents repeated registration bonuses on the same account."), qf.c.f(R.string.t_933d7edef5, "McHost uses Google AdMob for ads. Google may process device, ad interaction, and diagnostic data according to Google's advertising and privacy rules."), qf.c.f(R.string.t_244f64089f, "Optional usage statistics (Firebase Analytics) and diagnostics (Crashlytics and Performance Monitoring) can be enabled separately in this profile. They send app interactions, device/app information, crash stack traces and performance measurements to Google. We do not attach your account identity, server names, addresses, files or console logs. Disabling stops future collection; it does not erase reports already sent. Outside the EEA (EU, Norway, Iceland, Liechtenstein), the UK and Switzerland, usage statistics also let Google use your advertising ID and in-app events (such as a running server) to measure which ad brought you to McHost, never for personalised ads."), qf.c.f(R.string.gift_privacy, "If you buy a Premium gift, we store the gift code, the purchase and, once redeemed, the account that used it, to deliver the gift and handle refunds."), qf.c.f(R.string.privacy_measurements, "With your consent, these statistics also include measurements of the server setup steps and of server start-up and stability (for example how long a start takes and what type of problem stopped it), plus a rough phone memory class. Only fixed codes are sent, never error messages, world or plugin names, paths or IP addresses. These measurements are not linked to your McHost account or name (pseudonymous). Outside the EEA (EU, Norway, Iceland, Liechtenstein), the UK and Switzerland, this consent also lets Google link them (for example a server running for a minute) to your advertising ID, only to measure which ad brought you to McHost, never for personalised ads."), qf.c.f(R.string.t_8696e4a3b2, "We do not sell your personal data. You can request account deletion or privacy support by emailing mchostappsupport@gmail.com."));
            } else {
                if (iOrdinal2 != 1) {
                    throw new bb.m(false);
                }
                listF = th.F(qf.c.f(R.string.t_6e7dcf7b8e, "You are responsible for your server name, server message, icon, world files, and player activity."), qf.c.f(R.string.t_9e50700055, "Do not use McHost for illegal content, malware, scams, harassment, DDoS activity, credential theft, or attempts to bypass service limits."), qf.c.f(R.string.t_17edbc32bf, "Public server addresses and relay access may be rate limited, suspended, or removed if they harm other users or the infrastructure."), qf.c.f(R.string.t_e64fc4e593, "Free accounts can earn play time by watching rewarded ads. Premium features must be purchased through Google Play Billing when available."), qf.c.f(R.string.gift_legal, "Premium gifts are bought only through Google Play Billing. A gift code works once, for 12 months, and not on the buyer's own account. If the purchase is refunded, the code stops working or the Premium it gave ends. Gift codes have no cash value and may not be resold."), qf.c.f(R.string.t_ab15316ff7, "Minecraft is a trademark of Mojang/Microsoft. McHost is not affiliated with or endorsed by Mojang or Microsoft."));
            }
            j0.w.a(onDismiss, t0.f.b(oVar, 1651636092, new af.y0(14, onDismiss)), null, null, null, t0.f.b(oVar, -919664000, new af.g0(str, 13)), t0.f.b(oVar, -488747199, new ef.g(listF, 1, (byte) 0)), of.h0.a(20), of.k.f28725b, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102432822, 0, 15900);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new ef.z(k0Var, i4, 3, onDismiss);
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:183:0x0604  */
    /* JADX WARN: Code duplicated, block: B:233:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:246:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:335:0x0a82  */
    /* JADX WARN: Code duplicated, block: B:362:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void t(l2 serverViewModel, kg.a aVar, l0.o oVar, int i4) {
        String str;
        l0.o0 o0Var;
        t0 t0Var;
        int i10;
        Context context;
        Integer num;
        t0 t0Var2;
        Activity activity;
        int i11;
        int i12;
        l0.o oVar2;
        String str2;
        Object objI;
        String str3;
        Object objI2;
        x.f0 f0Var;
        l0.o0 o0Var2;
        boolean z2;
        int i13;
        Object obj;
        int i14;
        l2 l2Var;
        Context context2;
        Activity activity2;
        l0.o oVar3;
        int i15;
        Activity activity3;
        float f10;
        l2 l2Var2;
        l2 l2Var3;
        Context context3;
        String str4;
        float f11;
        l0.o oVar4;
        float f12;
        float f13;
        String str5;
        Object objI3;
        String str6;
        Object objI4;
        t0 t0Var3;
        String str7;
        Object objI5;
        Object objI6;
        Object objI7;
        String str8;
        Object objI8;
        Object objI9;
        l0.o oVar5 = oVar;
        l0.o0 o0Var3 = l0.o0.f26392e;
        l0.o0 o0Var4 = l0.k.f26310a;
        kotlin.jvm.internal.m.f(serverViewModel, "serverViewModel");
        oVar5.X(184506574);
        int i16 = i4 | (oVar5.i(serverViewModel) ? 4 : 2) | (oVar5.i(aVar) ? 32 : 16);
        if ((i16 & 19) == 18 && oVar5.E()) {
            oVar5.Q();
        } else {
            t0 t0VarY = l0.p.y(serverViewModel.f22569e0, oVar5);
            t0 t0VarY2 = l0.p.y(serverViewModel.S0, oVar5);
            t0 t0VarY3 = l0.p.y(serverViewModel.f22577h1, oVar5);
            t0 t0VarY4 = l0.p.y(serverViewModel.D0, oVar5);
            l0.p.y(serverViewModel.K, oVar5);
            l0.p.y(serverViewModel.L, oVar5);
            Context context4 = (Context) oVar5.l(t1.n0.f32617b);
            Activity activity4 = context4 instanceof Activity ? (Activity) context4 : null;
            boolean z8 = ((ve.h) t0VarY3.getValue()).f34359a == ve.i.f34368a;
            if (z8) {
                Context context5 = qf.c.f30553c;
                if (context5 != null) {
                    try {
                        objI9 = context5.getString(R.string.t_87e15e1994);
                    } catch (Throwable th2) {
                        objI9 = n5.i(th2);
                    }
                    boolean z10 = objI9 instanceof vf.h;
                    Object obj2 = objI9;
                    if (z10) {
                        obj2 = null;
                    }
                    str = (String) obj2;
                    if (str == null) {
                        str = "Guest Mode";
                    }
                } else {
                    str = "Guest Mode";
                }
            } else {
                str = !sg.k.s0(((ve.h) t0VarY3.getValue()).f34361c) ? ((ve.h) t0VarY3.getValue()).f34361c : ((ve.h) t0VarY3.getValue()).f34360b;
            }
            String str9 = str;
            oVar5.W(1849434622);
            Object objM = oVar5.M();
            if (objM == o0Var4) {
                objM = l0.p.M(null, o0Var3);
                oVar5.i0(objM);
            }
            t0 t0Var4 = (t0) objM;
            Object objH = com.google.android.recaptcha.internal.a.h(1849434622, oVar5, false);
            if (objH == o0Var4) {
                objH = l0.p.M(Boolean.FALSE, o0Var3);
                oVar5.i0(objH);
            }
            t0 t0Var5 = (t0) objH;
            oVar5.v();
            if (((Boolean) t0Var5.getValue()).booleanValue()) {
                Object objC = t.f.c(1217197061, 5004770, oVar5);
                if (objC == o0Var4) {
                    objC = new v2(t0Var5, 18);
                    oVar5.i0(objC);
                }
                oVar5.v();
                lf.x.c0((kg.a) objC, oVar5, 6);
            } else {
                oVar5.W(-921543916);
            }
            oVar5.v();
            oVar5.W(1849434622);
            Object objM2 = oVar5.M();
            if (objM2 == o0Var4) {
                objM2 = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar5.i0(objM2);
            }
            t0 t0Var6 = (t0) objM2;
            Object objE = a4.a.e(1849434622, oVar5);
            if (objE == o0Var4) {
                objE = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar5.i0(objE);
            }
            Activity activity5 = activity4;
            t0 t0Var7 = (t0) objE;
            oVar5.v();
            t0 t0VarY5 = l0.p.y(serverViewModel.K1, oVar5);
            oVar5.W(1849434622);
            Object objM3 = oVar5.M();
            if (objM3 == o0Var4) {
                objM3 = l0.p.M(null, l0.o0.f26392e);
                oVar5.i0(objM3);
            }
            t0 t0Var8 = (t0) objM3;
            oVar5.v();
            boolean z11 = z8;
            int i17 = 3;
            if (((String) t0Var8.getValue()) != null) {
                oVar5.W(-921201583);
                d1.m0 m0VarA = of.h0.a(22.0f);
                long jB = of.k.b();
                oVar5.W(5004770);
                Object objM4 = oVar5.M();
                if (objM4 == o0Var4) {
                    objM4 = new v2(t0Var8, 19);
                    oVar5.i0(objM4);
                }
                oVar5.v();
                context = context4;
                i10 = 16;
                t0Var = t0Var8;
                o0Var = o0Var4;
                num = 0;
                t0Var2 = t0Var4;
                activity = activity5;
                j0.w.a((kg.a) objM4, t0.f.b(oVar5, -419671804, new k(serverViewModel, t0Var8, i17)), null, t0.f.b(oVar5, -964544378, new af.j2(t0Var8, 10)), null, t0.f.b(oVar5, -1509416952, new af.j2(t0Var8, 11)), i0.f25975d, m0VarA, jB, 0L, 0L, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, oVar, 102435894, 0, 15892);
                oVar5 = oVar;
                oVar5.v();
            } else {
                o0Var = o0Var4;
                t0Var = t0Var8;
                i10 = 16;
                context = context4;
                num = 0;
                t0Var2 = t0Var4;
                activity = activity5;
                oVar5.W(-920214636);
                oVar5.v();
            }
            x0.l lVar = x0.l.f35300a;
            float f14 = i10;
            float f15 = 4;
            x0.o oVarM = androidx.compose.foundation.layout.a.m(a2.o(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.d(1.0f), of.k.c(), d1.h0.f19312a), a2.l(oVar5)), f14, f15, f14, f14);
            float f16 = 12;
            x.f fVarG = x.i.g(f16);
            oVar5.W(-483455358);
            x0.e eVar = x0.b.H;
            q1.h0 h0VarA = x.s.a(fVarG, eVar, oVar5);
            oVar5.W(-1323940314);
            int iF = l0.p.F(oVar5);
            e1 e1VarA = oVar5.A();
            s1.k.f31854y.getClass();
            s1.i iVarA = s1.j.a();
            t0.a aVarH = v0.h(oVarM);
            oVar5.Z();
            if (oVar5.D()) {
                oVar5.n(iVarA);
            } else {
                oVar5.l0();
            }
            s1.h hVarN = a4.a.n(oVar5, h0VarA, oVar5, e1VarA);
            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF))) {
                l.c.r(iF, oVar5, iF, hVarN);
            }
            a4.a.v(oVar5, aVarH, oVar5, num, 2058660585);
            float f17 = 20;
            float f18 = 2;
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(nj.d(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f(lVar), of.h0.a(f17)), of.k.b(), d1.h0.f19312a), f18, u(t0VarY) ? d1.u.c(0.6f, of.k.e()) : of.k.b(), of.h0.a(f17)), f17);
            oVar5.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar5);
            oVar5.W(-1323940314);
            int iF2 = l0.p.F(oVar5);
            e1 e1VarA2 = oVar5.A();
            s1.i iVarA2 = s1.j.a();
            t0.a aVarH2 = v0.h(oVarJ);
            oVar5.Z();
            if (oVar5.D()) {
                oVar5.n(iVarA2);
            } else {
                oVar5.l0();
            }
            s1.h hVarN2 = a4.a.n(oVar5, h0VarC, oVar5, e1VarA2);
            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF2))) {
                l.c.r(iF2, oVar5, iF2, hVarN2);
            }
            a4.a.v(oVar5, aVarH2, oVar5, num, 2058660585);
            x.f fVarG2 = x.i.g(f16);
            oVar5.W(-483455358);
            q1.h0 h0VarA2 = x.s.a(fVarG2, eVar, oVar5);
            oVar5.W(-1323940314);
            int iF3 = l0.p.F(oVar5);
            e1 e1VarA3 = oVar5.A();
            s1.i iVarA3 = s1.j.a();
            t0.a aVarH3 = v0.h(lVar);
            oVar5.Z();
            if (oVar5.D()) {
                oVar5.n(iVarA3);
            } else {
                oVar5.l0();
            }
            s1.h hVarN3 = a4.a.n(oVar5, h0VarA2, oVar5, e1VarA3);
            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF3))) {
                l.c.r(iF3, oVar5, iF3, hVarN3);
            }
            a4.a.v(oVar5, aVarH3, oVar5, num, 2058660585);
            x0.f fVar = x0.b.F;
            oVar5.W(693286680);
            q1.h0 h0VarA3 = a1.a(x.i.f35174a, fVar, oVar5);
            oVar5.W(-1323940314);
            int iF4 = l0.p.F(oVar5);
            e1 e1VarA4 = oVar5.A();
            s1.i iVarA4 = s1.j.a();
            t0.a aVarH4 = v0.h(lVar);
            oVar5.Z();
            if (oVar5.D()) {
                oVar5.n(iVarA4);
            } else {
                oVar5.l0();
            }
            s1.h hVarN4 = a4.a.n(oVar5, h0VarA3, oVar5, e1VarA4);
            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF4))) {
                l.c.r(iF4, oVar5, iF4, hVarN4);
            }
            a4.a.v(oVar5, aVarH4, oVar5, num, 2058660585);
            x.f0 f0Var2 = x.f0.f35158c;
            x0.o oVarD = nj.d(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar, 56), of.h0.b()), u(t0VarY) ? d1.u.c(0.15f, of.k.e()) : d1.u.c(0.15f, of.k.a()), d1.h0.f19312a), f18, u(t0VarY) ? of.k.e() : of.k.a(), of.h0.b());
            x0.g gVar = x0.b.f35287d;
            oVar5.W(733328855);
            q1.h0 h0VarC2 = x.n.c(gVar, false, oVar5);
            oVar5.W(-1323940314);
            int iF5 = l0.p.F(oVar5);
            e1 e1VarA5 = oVar5.A();
            s1.i iVarA5 = s1.j.a();
            t0.a aVarH5 = v0.h(oVarD);
            oVar5.Z();
            if (oVar5.D()) {
                oVar5.n(iVarA5);
            } else {
                oVar5.l0();
            }
            s1.h hVarN5 = a4.a.n(oVar5, h0VarC2, oVar5, e1VarA5);
            if (oVar5.D() || !kotlin.jvm.internal.m.a(oVar5.M(), Integer.valueOf(iF5))) {
                l.c.r(iF5, oVar5, iF5, hVarN5);
            }
            a4.a.v(oVar5, aVarH5, oVar5, num, 2058660585);
            if (z11 != 0 || sg.k.s0(v(t0VarY3).f34362d)) {
                oVar5.W(-1346698014);
                i11 = -483455358;
                i12 = -1323940314;
                l0.o oVar6 = oVar5;
                of.f0.g(u(t0VarY) ? j5.r() : x5.j(), null, androidx.compose.foundation.layout.c.l(lVar, 28), u(t0VarY) ? of.k.e() : of.k.a(), oVar6, 432, 0);
                oVar2 = oVar6;
                oVar2.v();
            } else {
                oVar5.W(-1347171725);
                String str10 = v(t0VarY3).f34362d;
                Context context6 = qf.c.f30553c;
                if (context6 != null) {
                    try {
                        objI8 = context6.getString(R.string.t_1e3bfb07ed);
                    } catch (Throwable th3) {
                        objI8 = n5.i(th3);
                    }
                    Object obj3 = objI8;
                    if (obj3 instanceof vf.h) {
                        obj3 = null;
                    }
                    str8 = (String) obj3;
                    if (str8 == null) {
                        str8 = "Google account photo";
                    }
                } else {
                    str8 = "Google account photo";
                }
                l0.o oVar7 = oVar5;
                f6.n.b(str10, str8, androidx.room.p0.d(androidx.compose.foundation.layout.c.d(1.0f), of.h0.b()), oVar7, 1573248, 4024);
                oVar2 = oVar7;
                oVar2.v();
                i11 = -483455358;
                i12 = -1323940314;
            }
            oVar2.v();
            oVar2.u();
            oVar2.v();
            oVar2.v();
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f14));
            x0.o oVarB = f0Var2.b(1.0f, true);
            oVar2.W(i11);
            q1.h0 h0VarA4 = x.s.a(x.i.f35176c, eVar, oVar2);
            oVar2.W(i12);
            int iF6 = l0.p.F(oVar2);
            e1 e1VarA6 = oVar2.A();
            s1.i iVarA6 = s1.j.a();
            t0.a aVarH6 = v0.h(oVarB);
            oVar2.Z();
            if (oVar2.D()) {
                oVar2.n(iVarA6);
            } else {
                oVar2.l0();
            }
            s1.h hVarN6 = a4.a.n(oVar2, h0VarA4, oVar2, e1VarA6);
            if (oVar2.D() || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(iF6))) {
                l.c.r(iF6, oVar2, iF6, hVarN6);
            }
            a4.a.v(oVar2, aVarH6, oVar2, num, 2058660585);
            a2.b0 b0Var = ((c7) oVar2.l(d7.f24060a)).f24014h;
            f2.s sVar = f2.s.D;
            int i18 = d1.u.f19350h;
            Integer num2 = num;
            x0.l lVar2 = lVar;
            a7.b(str9, null, d1.h0.o(), 0L, sVar, null, 0L, null, 0L, 2, false, 1, 0, b0Var, oVar, 196992, 3120, 55258);
            if (u(t0VarY)) {
                Context context7 = qf.c.f30553c;
                if (context7 != null) {
                    try {
                        objI7 = context7.getString(R.string.t_ad7eea2c0f);
                    } catch (Throwable th4) {
                        objI7 = n5.i(th4);
                    }
                    Object obj4 = objI7;
                    if (obj4 instanceof vf.h) {
                        obj4 = null;
                    }
                    str3 = (String) obj4;
                    if (str3 == null) {
                        str3 = "Premium active";
                    }
                } else {
                    str3 = "Premium active";
                }
            } else if (z11 != 0) {
                Context context8 = qf.c.f30553c;
                if (context8 != null) {
                    try {
                        objI2 = context8.getString(R.string.t_e859b433ce);
                    } catch (Throwable th5) {
                        objI2 = n5.i(th5);
                    }
                    Object obj5 = objI2;
                    if (obj5 instanceof vf.h) {
                        obj5 = null;
                    }
                    str3 = (String) obj5;
                    if (str3 == null) {
                    }
                }
                str2 = "Sign in required before creating servers.";
                str3 = str2;
            } else {
                Context context9 = qf.c.f30553c;
                if (context9 != null) {
                    try {
                        objI = context9.getString(R.string.t_aa3c56487c);
                    } catch (Throwable th6) {
                        objI = n5.i(th6);
                    }
                    Object obj6 = objI;
                    if (obj6 instanceof vf.h) {
                        obj6 = null;
                    }
                    str3 = (String) obj6;
                    if (str3 == null) {
                    }
                }
                str2 = "Free account";
                str3 = str2;
            }
            a7.b(str3, null, u(t0VarY) ? of.k.e() : of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).a(), oVar, 0, 0, 65530);
            l0.o oVar8 = oVar;
            oVar8.v();
            oVar8.u();
            oVar8.v();
            oVar8.v();
            if (u(t0VarY)) {
                lVar2 = lVar2;
                f0Var = f0Var2;
                o0Var2 = o0Var;
                z2 = true;
                oVar8.W(1767907018);
                oVar8.v();
            } else {
                oVar8.W(1765871620);
                if (z11 != 0) {
                    Context context10 = qf.c.f30553c;
                    if (context10 != null) {
                        try {
                            objI6 = context10.getString(R.string.t_c8d6ea7f8e);
                        } catch (Throwable th7) {
                            objI6 = n5.i(th7);
                        }
                        Object obj7 = objI6;
                        if (obj7 instanceof vf.h) {
                            obj7 = null;
                        }
                        str7 = (String) obj7;
                        if (str7 == null) {
                            str7 = "GUEST";
                        }
                    } else {
                        str7 = "GUEST";
                    }
                } else {
                    Context context11 = qf.c.f30553c;
                    if (context11 != null) {
                        try {
                            objI5 = context11.getString(R.string.t_4a9768fab0);
                        } catch (Throwable th8) {
                            objI5 = n5.i(th8);
                        }
                        Object obj8 = objI5;
                        if (obj8 instanceof vf.h) {
                            obj8 = null;
                        }
                        str7 = (String) obj8;
                        if (str7 == null) {
                            str7 = "FREE";
                        }
                    } else {
                        str7 = "FREE";
                    }
                }
                z11 = z11;
                t0.a aVarB = t0.f.b(oVar8, 228460717, new ef.a0(z11, str7));
                if (z11) {
                    oVar8.W(1766986814);
                    z2 = true;
                    k6.a(null, of.h0.a(f17), d1.u.c(0.12f, of.k.a()), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.4f, of.k.a())), aVarB, oVar, 14156160, 57);
                    oVar8 = oVar;
                    oVar8.v();
                    f0Var = f0Var2;
                    o0Var2 = o0Var;
                } else {
                    Object objC2 = t.f.c(1767329736, 1849434622, oVar8);
                    l0.o0 o0Var5 = o0Var;
                    if (objC2 == o0Var5) {
                        objC2 = new n1(29);
                        oVar8.i0(objC2);
                    }
                    oVar8.v();
                    z2 = true;
                    f0Var = f0Var2;
                    o0Var2 = o0Var5;
                    k6.b(aVar, y1.l.a(lVar2, false, (kg.c) objC2), false, of.h0.a(f17), d1.u.c(0.12f, of.k.a()), 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(1, d1.u.c(0.4f, of.k.a())), null, aVarB, oVar, ((i16 >> 3) & 14) | 100687872, 740);
                    oVar8 = oVar;
                    oVar8.v();
                }
                oVar8.v();
            }
            oVar8.v();
            oVar8.u();
            oVar8.v();
            oVar8.v();
            if (z11) {
                oVar8.W(-1666711596);
                boolean zBooleanValue = ((Boolean) t0VarY4.getValue()).booleanValue();
                i14 = 5004770;
                oVar8.W(5004770);
                l2Var = serverViewModel;
                boolean zI = oVar8.i(l2Var);
                Object objM5 = oVar8.M();
                if (zI || objM5 == o0Var2) {
                    objM5 = new s2(l2Var, 22);
                    oVar8.i0(objM5);
                }
                oVar8.v();
                i13 = 0;
                obj = null;
                c3.c(zBooleanValue, (kg.a) objM5, null, oVar8, 0);
                oVar8.W(-1665758842);
                oVar8.v();
                oVar8.v();
            } else {
                i13 = 0;
                obj = null;
                i14 = 5004770;
                l2Var = serverViewModel;
                oVar8.W(-1665740986);
                oVar8.v();
            }
            oVar8.v();
            oVar8.u();
            oVar8.v();
            oVar8.v();
            oVar8.v();
            oVar8.u();
            oVar8.v();
            oVar8.v();
            if (z11 || !p1.I((o3) t0VarY2.getValue(), u(t0VarY))) {
                context2 = context;
                activity2 = activity;
                oVar8.W(-997023638);
                oVar8.v();
            } else {
                oVar8.W(-997205267);
                o3 o3Var = (o3) t0VarY2.getValue();
                boolean zU = u(t0VarY);
                oVar8.W(-1746271574);
                activity2 = activity;
                Context context12 = context;
                boolean zI2 = oVar8.i(l2Var) | oVar8.i(activity2) | oVar8.i(context12);
                Object objM6 = oVar8.M();
                if (zI2 || objM6 == o0Var2) {
                    objM6 = new ef.p(l2Var, activity2, context12, 3);
                    oVar8.i0(objM6);
                }
                oVar8.v();
                context2 = context12;
                p1.t(o3Var, zU, (kg.a) objM6, null, false, null, oVar, 0, 56);
                oVar8 = oVar;
                oVar8.v();
            }
            if (z11) {
                oVar3 = oVar8;
                i15 = i13;
                activity3 = activity2;
                f10 = 1.0f;
                oVar3.W(-996289558);
                oVar3.v();
            } else {
                oVar8.W(-996977634);
                x0.o oVarF = androidx.compose.foundation.layout.c.f(lVar2);
                x.f fVarG3 = x.i.g(10);
                oVar8.W(693286680);
                q1.h0 h0VarA5 = a1.a(fVarG3, x0.b.E, oVar8);
                oVar8.W(-1323940314);
                int iF7 = l0.p.F(oVar8);
                e1 e1VarA7 = oVar8.A();
                s1.i iVarA7 = s1.j.a();
                t0.a aVarH7 = v0.h(oVarF);
                oVar8.Z();
                if (oVar8.D()) {
                    oVar8.n(iVarA7);
                } else {
                    oVar8.l0();
                }
                s1.h hVarN7 = a4.a.n(oVar8, h0VarA5, oVar8, e1VarA7);
                if (oVar8.D() || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(iF7))) {
                    l.c.r(iF7, oVar8, iF7, hVarN7);
                }
                a4.a.v(oVar8, aVarH7, oVar8, num2, 2058660585);
                boolean z12 = (((Boolean) t0VarY5.getValue()).booleanValue() || ((Boolean) t0VarY4.getValue()).booleanValue()) ? i13 : z2;
                x.f0 f0Var3 = f0Var;
                x0.o oVarB2 = f0Var3.b(1.0f, true);
                d1.m0 m0VarA2 = of.h0.a(f16);
                oVar8.W(i14);
                Object objM7 = oVar8.M();
                if (objM7 == o0Var2) {
                    t0Var3 = t0Var;
                    objM7 = new v2(t0Var3, 13);
                    oVar8.i0(objM7);
                } else {
                    t0Var3 = t0Var;
                }
                oVar8.v();
                t0 t0Var9 = t0Var3;
                f10 = 1.0f;
                i15 = i13;
                activity3 = activity2;
                of.f0.j((kg.a) objM7, oVarB2, z12, m0VarA2, null, null, null, null, i0.f25976e, oVar, 805306374, 496);
                boolean z13 = (((Boolean) t0VarY5.getValue()).booleanValue() || ((Boolean) t0VarY4.getValue()).booleanValue()) ? i15 : z2;
                x0.o oVarB3 = f0Var3.b(1.0f, true);
                d1.m0 m0VarA3 = of.h0.a(f16);
                oVar.W(5004770);
                Object objM8 = oVar.M();
                if (objM8 == o0Var2) {
                    objM8 = new v2(t0Var9, 14);
                    oVar.i0(objM8);
                }
                oVar.v();
                of.f0.j((kg.a) objM8, oVarB3, z13, m0VarA3, null, null, null, null, i0.f25977f, oVar, 805306374, 496);
                oVar3 = oVar;
                oVar3.v();
                oVar3.u();
                oVar3.v();
                oVar3.v();
                oVar3.v();
            }
            if (z11) {
                l2Var2 = serverViewModel;
                oVar3.W(-996188374);
            } else {
                oVar3.W(937694232);
                l2Var2 = serverViewModel;
                c3.i(l2Var2, v(t0VarY3).f34363e, oVar3, i16 & 14);
            }
            oVar3.v();
            if (z11) {
                l2Var3 = l2Var2;
                context3 = context2;
                str4 = null;
                oVar3.W(-995087254);
                oVar3.v();
            } else {
                oVar3.W(-996131861);
                t0 t0VarY6 = l0.p.y(l2Var2.f22621x, oVar3);
                t0 t0VarY7 = l0.p.y(l2Var2.f22627z, oVar3);
                String str11 = v(t0VarY3).f34363e;
                oVar3.W(5004770);
                boolean zI3 = oVar3.i(l2Var2);
                Object objM9 = oVar3.M();
                if (zI3 || objM9 == o0Var2) {
                    str4 = null;
                    objM9 = new j2(l2Var2, false ? 1 : 0, 4);
                    oVar3.i0(objM9);
                } else {
                    str4 = null;
                }
                oVar3.v();
                l0.p.h(str11, (kg.e) objM9, oVar3);
                Context context13 = qf.c.f30553c;
                if (context13 != null) {
                    try {
                        objI4 = context13.getString(R.string.t_49acae939c);
                    } catch (Throwable th9) {
                        objI4 = n5.i(th9);
                    }
                    boolean z14 = objI4 instanceof vf.h;
                    Object obj9 = objI4;
                    if (z14) {
                        obj9 = str4;
                    }
                    str6 = (String) obj9;
                    if (str6 == null) {
                        str6 = "INVITE FRIENDS";
                    }
                } else {
                    str6 = "INVITE FRIENDS";
                }
                l2Var3 = l2Var2;
                Context context14 = context2;
                context3 = context14;
                w(str6, j5.q(), t0.f.b(oVar3, 700129161, new af.s0(l2Var3, context14, t0VarY6, t0VarY7, 2)), oVar3, 384);
                oVar3.v();
            }
            if (z11) {
                f11 = 16.0f;
                oVar4 = oVar3;
                f12 = 22.0f;
                f13 = 4.0f;
                oVar4.W(-993682582);
                oVar4.v();
            } else {
                oVar3.W(-995021255);
                t0 t0VarY8 = l0.p.y(l2Var3.f22610t, oVar3);
                t0 t0VarY9 = l0.p.y(l2Var3.f22615v, oVar3);
                String str12 = v(t0VarY3).f34363e;
                oVar3.W(5004770);
                boolean zG = oVar3.g(str12);
                Object objM10 = oVar3.M();
                if (zG || objM10 == o0Var2) {
                    sg.i iVar = qf.k0.f30762a;
                    kotlin.jvm.internal.m.f(context3, "context");
                    String string = context3.getApplicationContext().getSharedPreferences("invite_referrer", i15).getString("code", str4);
                    if (string == null) {
                        string = "";
                    }
                    objM10 = l0.p.M(string, l0.o0.f26392e);
                    oVar3.i0(objM10);
                }
                t0 t0Var10 = (t0) objM10;
                oVar3.v();
                Context context15 = qf.c.f30553c;
                if (context15 != null) {
                    try {
                        objI3 = context15.getString(R.string.t_29c5fec1dc);
                    } catch (Throwable th10) {
                        objI3 = n5.i(th10);
                    }
                    str5 = (String) (objI3 instanceof vf.h ? null : objI3);
                    if (str5 == null) {
                        str5 = "REDEEM CODE";
                    }
                } else {
                    str5 = "REDEEM CODE";
                }
                String str13 = str5;
                h1.f fVarB = ea.z.f20835d;
                if (fVarB != null) {
                    f12 = 22.0f;
                } else {
                    h1.e eVar2 = new h1.e("Filled.Redeem", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i19 = h1.i0.f23008a;
                    d1.o0 o0Var6 = new d1.o0(d1.u.f19344b);
                    h1.g gVar2 = new h1.g(i15);
                    gVar2.j(20.0f, 6.0f);
                    gVar2.g(-2.18f);
                    gVar2.e(0.11f, -0.31f, 0.18f, -0.65f, 0.18f, -1.0f);
                    gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                    gVar2.e(-1.05f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.96f, 0.54f, -2.5f, 1.35f);
                    gVar2.i(-0.5f, 0.67f);
                    gVar2.i(-0.5f, -0.68f);
                    gVar2.d(10.96f, 2.54f, 10.05f, 2.0f, 9.0f, 2.0f);
                    gVar2.d(7.34f, 2.0f, 6.0f, 3.34f, 6.0f, 5.0f);
                    gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.35f, 0.07f, 0.69f, 0.18f, 1.0f);
                    gVar2.h(4.0f, 6.0f);
                    gVar2.e(-1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.99f, 0.89f, -1.99f, 2.0f);
                    gVar2.h(2.0f, 19.0f);
                    gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
                    gVar2.g(16.0f);
                    gVar2.e(1.11f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.89f, 2.0f, -2.0f);
                    f12 = 22.0f;
                    gVar2.h(22.0f, 8.0f);
                    gVar2.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
                    gVar2.c();
                    gVar2.j(15.0f, 4.0f);
                    gVar2.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.45f, 1.0f, 1.0f);
                    gVar2.l(-0.45f, f10, -1.0f, f10);
                    gVar2.l(-1.0f, -0.45f, -1.0f, -1.0f);
                    gVar2.l(0.45f, -1.0f, f10, -1.0f);
                    gVar2.c();
                    gVar2.j(9.0f, 4.0f);
                    gVar2.e(0.55f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.45f, 1.0f, 1.0f);
                    gVar2.l(-0.45f, f10, -1.0f, f10);
                    gVar2.l(-1.0f, -0.45f, -1.0f, -1.0f);
                    gVar2.l(0.45f, -1.0f, f10, -1.0f);
                    gVar2.c();
                    gVar2.j(20.0f, 19.0f);
                    gVar2.h(4.0f, 19.0f);
                    gVar2.o(-2.0f);
                    gVar2.g(16.0f);
                    gVar2.o(2.0f);
                    gVar2.c();
                    gVar2.j(20.0f, 14.0f);
                    gVar2.h(4.0f, 14.0f);
                    gVar2.h(4.0f, 8.0f);
                    gVar2.g(5.08f);
                    gVar2.h(7.0f, 10.83f);
                    gVar2.h(8.62f, 12.0f);
                    gVar2.h(11.0f, 8.76f);
                    gVar2.i(f10, -1.36f);
                    gVar2.i(f10, 1.36f);
                    gVar2.h(15.38f, 12.0f);
                    gVar2.h(17.0f, 10.83f);
                    gVar2.h(14.92f, 8.0f);
                    gVar2.h(20.0f, 8.0f);
                    gVar2.o(6.0f);
                    gVar2.c();
                    h1.e.a(eVar2, gVar2.f22978a, o0Var6);
                    fVarB = eVar2.b();
                    ea.z.f20835d = fVarB;
                }
                f11 = 16.0f;
                f13 = 4.0f;
                oVar4 = oVar;
                w(str13, fVarB, t0.f.b(oVar4, 394494632, new af.s0(t0Var10, l2Var3, t0VarY8, t0VarY9, 3)), oVar4, 384);
                oVar4.v();
            }
            oVar4.W(937779867);
            String strF = qf.c.f(R.string.hr_profile_title, "NOTIFICATIONS");
            h1.f fVarB2 = cf.j3.f4025c;
            if (fVarB2 == null) {
                h1.e eVar3 = new h1.e("Filled.Notifications", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i20 = h1.i0.f23008a;
                d1.o0 o0Var7 = new d1.o0(d1.u.f19344b);
                h1.g gVarG = com.google.android.recaptcha.internal.a.g(12.0f, f12);
                gVarG.e(1.1f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, -0.9f, 2.0f, -2.0f);
                gVarG.g(-4.0f);
                gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                gVarG.c();
                gVarG.j(18.0f, f11);
                gVarG.o(-5.0f);
                gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.07f, -1.64f, -5.64f, -4.5f, -6.32f);
                gVarG.h(13.5f, f13);
                gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f);
                gVarG.l(-1.5f, 0.67f, -1.5f, 1.5f);
                gVarG.o(0.68f);
                gVarG.d(7.63f, 5.36f, 6.0f, 7.92f, 6.0f, 11.0f);
                gVarG.o(5.0f);
                gVarG.i(-2.0f, 2.0f);
                gVarG.o(f10);
                gVarG.g(f11);
                gVarG.o(-1.0f);
                gVarG.i(-2.0f, -2.0f);
                gVarG.c();
                h1.e.a(eVar3, gVarG.f22978a, o0Var7);
                fVarB2 = eVar3.b();
                cf.j3.f4025c = fVarB2;
            }
            w(strF, fVarB2, t0.f.b(oVar4, 88860103, new bf.l2(context3, 4)), oVar4, 384);
            oVar4.v();
            String strF2 = qf.c.f(R.string.t_59918b1af0, "SAFETY & LEGAL");
            h1.f fVarC = th.C();
            boolean zBooleanValue2 = ((Boolean) t0Var6.getValue()).booleanValue();
            oVar4.W(5004770);
            Object objM11 = oVar4.M();
            if (objM11 == o0Var2) {
                objM11 = new v2(t0Var6, 15);
                oVar4.i0(objM11);
            }
            oVar4.v();
            t0 t0Var11 = t0Var2;
            p(strF2, fVarC, zBooleanValue2, (kg.a) objM11, t0.f.b(oVar4, -1693064687, new af.s0(activity3, context3, t0Var11, t0Var5)), oVar4, 27648);
            String strF3 = qf.c.f(R.string.t_0f128892c0, "OPTIONAL APP MEASUREMENTS");
            h1.f fVarH = x2.h();
            boolean zBooleanValue3 = ((Boolean) r22.getValue()).booleanValue();
            oVar4.W(5004770);
            Object objM12 = oVar4.M();
            if (objM12 == o0Var2) {
                objM12 = new v2(t0Var7, 16);
                oVar4.i0(objM12);
            }
            oVar4.v();
            p(strF3, fVarH, zBooleanValue3, (kg.a) objM12, i0.f25979h, oVar4, 27648);
            float f19 = 8;
            Object obj10 = o0Var2;
            a7.b("v1.2.110 (113)", androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f(lVar2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f15, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f19, 5), of.k.g(), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).b(), oVar, 432, 0, 65528);
            oVar5 = oVar;
            we.c.c(oVar5, androidx.compose.foundation.layout.c.g(lVar2, f19));
            oVar5.v();
            oVar5.u();
            oVar5.v();
            oVar5.v();
            k0 k0Var = (k0) t0Var11.getValue();
            if (k0Var == null) {
                oVar5.W(-904623869);
                oVar5.v();
            } else {
                Object objC3 = t.f.c(-904623868, 5004770, oVar5);
                if (objC3 == obj10) {
                    objC3 = new v2(t0Var11, 17);
                    oVar5.i0(objC3);
                }
                oVar5.v();
                s(k0Var, (kg.a) objC3, oVar5, 48);
                oVar5.v();
            }
        }
        i1 i1VarW = oVar5.w();
        if (i1VarW != null) {
            i1VarW.d(new w(serverViewModel, aVar, i4, 0));
        }
    }

    public static final boolean u(t0 t0Var) {
        return ((Boolean) t0Var.getValue()).booleanValue();
    }

    public static final ve.h v(t0 t0Var) {
        return (ve.h) t0Var.getValue();
    }

    public static final void w(String str, h1.f fVar, t0.a aVar, l0.o oVar, int i4) {
        t0.a aVar2;
        l0.o oVar2 = oVar;
        oVar2.X(144709657);
        int i10 = i4 | (oVar2.g(str) ? 4 : 2) | (oVar2.g(fVar) ? 32 : 16);
        if ((i10 & 147) == 146 && oVar2.E()) {
            oVar2.Q();
            aVar2 = aVar;
        } else {
            x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.f1153a, of.h0.a(20)), of.k.f28725b, d1.h0.f19312a), 18);
            x.d dVar = x.i.f35174a;
            float f10 = 12;
            q1.h0 h0VarA = x.s.a(x8.b.e(f10, oVar2, -483455358), x0.b.H, oVar2);
            oVar2.W(-1323940314);
            int i11 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarJ);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarA, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i11))) {
                l.c.r(i11, oVar2, i11, hVar3);
            }
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.f fVar2 = x0.b.F;
            x0.l lVar = x0.l.f35300a;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(lVar, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, 7);
            oVar2.W(693286680);
            q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar2, oVar2);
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
            l0.p.V(h0VarA2, hVar, oVar2);
            l0.p.V(e1VarO2, hVar2, oVar2);
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar2, i12, hVar3);
            }
            l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
            of.l.e(fVar, of.k.f28729f, of.k.f28732i, null, 36, oVar2, ((i10 >> 3) & 14) | 25008, 8);
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar, f10));
            a7.b(B(str), null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, a2.b0.a(((c7) oVar2.l(d7.f24060a)).f24013g, 0L, cf.g1.j(22), null, null, 0L, cf.g1.j(26), null, 16646141), oVar, 384, 0, 65530);
            oVar2 = oVar;
            l.c.w(oVar2, false, true, false, false);
            aVar2 = aVar;
            aVar2.invoke(x.t.f35249a, oVar2, 54);
            oVar2.s(false);
            com.google.android.recaptcha.internal.a.t(oVar2, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z(str, fVar, aVar2, i4, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x022b  */
    /* JADX WARN: Code duplicated, block: B:105:0x0280  */
    /* JADX WARN: Code duplicated, block: B:107:0x028a  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:115:0x0335  */
    /* JADX WARN: Code duplicated, block: B:116:0x0339  */
    /* JADX WARN: Code duplicated, block: B:121:0x0354  */
    /* JADX WARN: Code duplicated, block: B:123:0x0393  */
    /* JADX WARN: Code duplicated, block: B:129:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:66:0x0148  */
    /* JADX WARN: Code duplicated, block: B:70:0x0151  */
    /* JADX WARN: Code duplicated, block: B:73:0x0198  */
    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:91:0x0213  */
    /* JADX WARN: Code duplicated, block: B:99:0x0225  */
    public static final void x(String timeFormatted, long j, boolean z2, kg.a onAddClick, l0.o oVar, int i4) throws Throwable {
        String str;
        long j10;
        x0.l lVar;
        boolean z8;
        Object objM;
        int i10;
        h1.f fVarK;
        long j11;
        long jC;
        long j12;
        x0.l lVar2;
        Context context;
        String str2;
        a2.b0 b0Var;
        f2.s sVar;
        float f10;
        boolean z10;
        boolean z11;
        Object objM2;
        int i11;
        Object objI;
        String str3;
        Object objI2;
        l0.o oVar2 = oVar;
        l0.o0 o0Var = l0.k.f26310a;
        kotlin.jvm.internal.m.f(timeFormatted, "timeFormatted");
        kotlin.jvm.internal.m.f(onAddClick, "onAddClick");
        oVar2.X(-178591304);
        int i12 = (oVar2.i(onAddClick) ? 2048 : 1024) | i4 | (oVar2.g(timeFormatted) ? 4 : 2) | (oVar2.f(j) ? 32 : 16) | (oVar2.h(z2) ? 256 : 128);
        if ((i12 & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            if (!z2) {
                int i13 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            }
            if (z2) {
                Context context2 = qf.c.f30553c;
                if (context2 != null) {
                    try {
                        objI2 = context2.getString(R.string.t_ad7eea2c0f);
                    } catch (Throwable th2) {
                        objI2 = n5.i(th2);
                    }
                    if (objI2 instanceof vf.h) {
                        objI2 = null;
                    }
                    str3 = (String) objI2;
                    if (str3 == null) {
                        str3 = "Premium active";
                    }
                } else {
                    str3 = "Premium active";
                }
                str = str3;
            } else {
                str = timeFormatted;
            }
            if (z2) {
                j10 = of.k.f28729f;
            } else if (j < 180) {
                j10 = of.k.f28748z;
            } else {
                j10 = j < 600 ? of.k.f28746x : of.k.f28729f;
            }
            x0.l lVar3 = x0.l.f35300a;
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            long j13 = j10;
            long j14 = of.k.f28724a;
            zb.d dVar = d1.h0.f19312a;
            x0.o oVarB = androidx.compose.foundation.a.b(fillElement, j14, dVar);
            float f11 = 16;
            float f12 = 8;
            x0.o oVarN = androidx.compose.foundation.layout.a.n(oVarB, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, f12, 2);
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
            oVar2.W(-1323940314);
            int i14 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = v0.h(oVarN);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            s1.h hVar = s1.j.f31847f;
            l0.p.V(h0VarC, hVar, oVar2);
            s1.h hVar2 = s1.j.f31846e;
            l0.p.V(e1VarO, hVar2, oVar2);
            s1.h hVar3 = s1.j.f31848g;
            if (oVar2.O) {
                lVar = lVar3;
            } else {
                lVar = lVar3;
                if (!kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                }
                l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                x0.o oVarB2 = androidx.compose.foundation.a.b(androidx.room.p0.d(fillElement, of.h0.a(14)), of.k.f28725b, dVar);
                boolean z12 = !z2;
                oVar2.W(5004770);
                if ((i12 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                objM = oVar2.M();
                if (z8 || objM == o0Var) {
                    objM = new t(0, onAddClick);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                float f13 = 10;
                x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(oVarB2, z12, null, null, (kg.a) objM, 6), f13, f12);
                x0.f fVar = x0.b.F;
                oVar2.W(693286680);
                q1.h0 h0VarA = a1.a(x.i.f35174a, fVar, oVar2);
                oVar2.W(-1323940314);
                i10 = oVar2.P;
                e1 e1VarO2 = oVar2.o();
                t0.a aVarH2 = v0.h(oVarK);
                oVar2.Z();
                if (oVar2.O) {
                    oVar2.n(iVar);
                } else {
                    oVar2.l0();
                }
                l0.p.V(h0VarA, hVar, oVar2);
                l0.p.V(e1VarO2, hVar2, oVar2);
                if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                    l.c.r(i10, oVar2, i10, hVar3);
                }
                l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                if (z2) {
                    fVarK = j5.r();
                } else {
                    fVarK = nh.k();
                }
                if (z2) {
                    jC = of.k.D;
                    j11 = j13;
                } else {
                    j11 = j13;
                    jC = d1.u.c(0.14f, j11);
                }
                of.l.e(fVarK, j11, jC, null, 36, oVar2, 24576, 8);
                j12 = j11;
                lVar2 = lVar;
                we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar2, f13));
                context = qf.c.f30553c;
                if (context != null) {
                    try {
                        objI = context.getString(R.string.t_8223db4711);
                    } catch (Throwable th3) {
                        objI = n5.i(th3);
                    }
                    str2 = (String) (objI instanceof vf.h ? null : objI);
                    if (str2 == null) {
                        str2 = "Server time:";
                    }
                } else {
                    str2 = "Server time:";
                }
                i2 i2Var = d7.f24060a;
                a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(i2Var)).f24016k, oVar, 384, 3072, 57338);
                we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar2, 6));
                b0Var = ((c7) oVar.l(i2Var)).f24014h;
                sVar = f2.s.D;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                f10 = 1.0f;
                if (1.0f > Float.MAX_VALUE) {
                    f10 = Float.MAX_VALUE;
                }
                a7.b(str, new LayoutWeightElement(f10, true), j12, 0L, sVar, null, 0L, null, 0L, 0, false, 1, 0, b0Var, oVar, 196608, 3072, 57304);
                if (z2) {
                    z10 = true;
                    oVar2 = oVar;
                    z11 = false;
                    oVar2.W(1440479380);
                    oVar2.s(false);
                } else {
                    oVar.W(1439863379);
                    x0.o blockFace = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar2, 40), of.h0.a(12));
                    long j15 = of.k.f28729f;
                    long j16 = of.k.f28730g;
                    kotlin.jvm.internal.m.f(blockFace, "$this$blockFace");
                    z11 = false;
                    x0.o oVarF = androidx.compose.foundation.a.f(androidx.compose.ui.draw.a.a(blockFace, new of.d(j16, j15)), false, null, null, onAddClick, 7);
                    oVar.W(1849434622);
                    objM2 = oVar.M();
                    if (objM2 == o0Var) {
                        objM2 = new n1(28);
                        oVar.i0(objM2);
                    }
                    oVar.s(false);
                    x0.o oVarA = y1.l.a(oVarF, false, (kg.c) objM2);
                    x0.g gVar = x0.b.f35287d;
                    oVar.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(gVar, false, oVar);
                    oVar.W(-1323940314);
                    i11 = oVar.P;
                    e1 e1VarO3 = oVar.o();
                    t0.a aVarH3 = v0.h(oVarA);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarC2, hVar, oVar);
                    l0.p.V(e1VarO3, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar, i11, hVar3);
                    }
                    aVarH3.invoke(new r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    oVar2 = oVar;
                    of.f0.g(androidx.datastore.preferences.protobuf.l1.f(), null, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.l(lVar2, 22), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, 7), of.k.f28731h, oVar2, 3504, 0);
                    z10 = true;
                    l.c.w(oVar2, false, true, false, false);
                    oVar2.s(false);
                }
                l.c.w(oVar2, z11, z10, z11, z11);
                l.c.w(oVar2, z11, z10, z11, z11);
            }
            l.c.r(i14, oVar2, i14, hVar3);
            l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
            x0.o oVarB3 = androidx.compose.foundation.a.b(androidx.room.p0.d(fillElement, of.h0.a(14)), of.k.f28725b, dVar);
            boolean z13 = !z2;
            oVar2.W(5004770);
            if ((i12 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            objM = oVar2.M();
            if (z8) {
                objM = new t(0, onAddClick);
                oVar2.i0(objM);
            } else {
                objM = new t(0, onAddClick);
                oVar2.i0(objM);
            }
            oVar2.s(false);
            float f14 = 10;
            x0.o oVarK2 = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(oVarB3, z13, null, null, (kg.a) objM, 6), f14, f12);
            x0.f fVar2 = x0.b.F;
            oVar2.W(693286680);
            q1.h0 h0VarA2 = a1.a(x.i.f35174a, fVar2, oVar2);
            oVar2.W(-1323940314);
            i10 = oVar2.P;
            e1 e1VarO4 = oVar2.o();
            t0.a aVarH4 = v0.h(oVarK2);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarA2, hVar, oVar2);
            l0.p.V(e1VarO4, hVar2, oVar2);
            if (oVar2.O) {
                l.c.r(i10, oVar2, i10, hVar3);
            } else {
                l.c.r(i10, oVar2, i10, hVar3);
            }
            l.c.v(oVar2, aVarH4, oVar2, 0, 2058660585);
            if (z2) {
                fVarK = j5.r();
            } else {
                fVarK = nh.k();
            }
            if (z2) {
                jC = of.k.D;
                j11 = j13;
            } else {
                j11 = j13;
                jC = d1.u.c(0.14f, j11);
            }
            of.l.e(fVarK, j11, jC, null, 36, oVar2, 24576, 8);
            j12 = j11;
            lVar2 = lVar;
            we.c.c(oVar2, androidx.compose.foundation.layout.c.o(lVar2, f14));
            context = qf.c.f30553c;
            if (context != null) {
                objI = context.getString(R.string.t_8223db4711);
                str2 = (String) (objI instanceof vf.h ? null : objI);
                if (str2 == null) {
                    str2 = "Server time:";
                }
            } else {
                str2 = "Server time:";
            }
            i2 i2Var2 = d7.f24060a;
            a7.b(str2, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar2.l(i2Var2)).f24016k, oVar, 384, 3072, 57338);
            we.c.c(oVar, androidx.compose.foundation.layout.c.o(lVar2, 6));
            b0Var = ((c7) oVar.l(i2Var2)).f24014h;
            sVar = f2.s.D;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            f10 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f10 = Float.MAX_VALUE;
            }
            a7.b(str, new LayoutWeightElement(f10, true), j12, 0L, sVar, null, 0L, null, 0L, 0, false, 1, 0, b0Var, oVar, 196608, 3072, 57304);
            if (z2) {
                oVar.W(1439863379);
                x0.o blockFace2 = androidx.room.p0.d(androidx.compose.foundation.layout.c.l(lVar2, 40), of.h0.a(12));
                long j17 = of.k.f28729f;
                long j18 = of.k.f28730g;
                kotlin.jvm.internal.m.f(blockFace2, "$this$blockFace");
                z11 = false;
                x0.o oVarF2 = androidx.compose.foundation.a.f(androidx.compose.ui.draw.a.a(blockFace2, new of.d(j18, j17)), false, null, null, onAddClick, 7);
                oVar.W(1849434622);
                objM2 = oVar.M();
                if (objM2 == o0Var) {
                    objM2 = new n1(28);
                    oVar.i0(objM2);
                }
                oVar.s(false);
                x0.o oVarA2 = y1.l.a(oVarF2, false, (kg.c) objM2);
                x0.g gVar2 = x0.b.f35287d;
                oVar.W(733328855);
                q1.h0 h0VarC3 = x.n.c(gVar2, false, oVar);
                oVar.W(-1323940314);
                i11 = oVar.P;
                e1 e1VarO5 = oVar.o();
                t0.a aVarH5 = v0.h(oVarA2);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarC3, hVar, oVar);
                l0.p.V(e1VarO5, hVar2, oVar);
                if (oVar.O) {
                    l.c.r(i11, oVar, i11, hVar3);
                } else {
                    l.c.r(i11, oVar, i11, hVar3);
                }
                aVarH5.invoke(new r1(oVar), oVar, 0);
                oVar.W(2058660585);
                oVar2 = oVar;
                of.f0.g(androidx.datastore.preferences.protobuf.l1.f(), null, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.l(lVar2, 22), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2, 7), of.k.f28731h, oVar2, 3504, 0);
                z10 = true;
                l.c.w(oVar2, false, true, false, false);
                oVar2.s(false);
            } else {
                z10 = true;
                oVar2 = oVar;
                z11 = false;
                oVar2.W(1440479380);
                oVar2.s(false);
            }
            l.c.w(oVar2, z11, z10, z11, z11);
            l.c.w(oVar2, z11, z10, z11, z11);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new u(timeFormatted, j, z2, onAddClick, i4);
        }
    }

    public static final void y(xe.l tunnelRoutePreference, xe.l lVar, List tunnelRouteStatuses, kg.c onTunnelRouteSelected, boolean z2, l0.o oVar, int i4) throws Throwable {
        kotlin.jvm.internal.m.f(tunnelRoutePreference, "tunnelRoutePreference");
        kotlin.jvm.internal.m.f(tunnelRouteStatuses, "tunnelRouteStatuses");
        kotlin.jvm.internal.m.f(onTunnelRouteSelected, "onTunnelRouteSelected");
        oVar.X(-1700937756);
        if (((i4 | (oVar.g(tunnelRoutePreference) ? 4 : 2) | (oVar.g(lVar) ? 32 : 16) | (oVar.i(tunnelRouteStatuses) ? 256 : 128) | (oVar.i(onTunnelRouteSelected) ? 2048 : 1024) | (oVar.h(z2) ? 16384 : 8192)) & 9363) == 9362 && oVar.E()) {
            oVar.Q();
        } else {
            FillElement fillElement = androidx.compose.foundation.layout.c.f1153a;
            oVar.W(-49441252);
            WeakHashMap weakHashMap = x.i1.f35183v;
            d1 d1Var = x.b.e(oVar).f35193k;
            oVar.s(false);
            k6.a(l1.a(fillElement, new x.p0(d1Var, 16)), null, of.k.f28724a, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, pj.b(0, d1.u.f19348f), t0.f.b(oVar, -591815639, new v(tunnelRoutePreference, lVar, tunnelRouteStatuses, onTunnelRouteSelected, z2)), oVar, 14156160, 58);
        }
        i1 i1VarW = oVar.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new v(tunnelRoutePreference, lVar, tunnelRouteStatuses, onTunnelRouteSelected, z2, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:93:0x0179  */
    public static final void z(xe.l lVar, xe.l lVar2, List list, kg.c cVar, l0.o oVar, int i4) {
        xe.l lVar3;
        String str;
        long jC;
        Integer num;
        Object next;
        l0.o oVar2 = oVar;
        oVar2.X(-1644731641);
        if (((i4 | (oVar2.g(lVar) ? 4 : 2) | (oVar2.g(lVar2) ? 32 : 16) | (oVar2.i(list) ? 256 : 128) | (oVar2.i(cVar) ? 2048 : 1024)) & 1171) == 1170 && oVar2.E()) {
            oVar2.Q();
        } else {
            oVar2.W(1849434622);
            Object objM = oVar2.M();
            l0.o0 o0Var = l0.k.f26310a;
            if (objM == o0Var) {
                objM = l0.p.M(Boolean.FALSE, l0.o0.f26392e);
                oVar2.i0(objM);
            }
            t0 t0Var = (t0) objM;
            oVar2.s(false);
            int iJ0 = wf.a0.j0(wf.n.T(list, 10));
            LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0 >= 16 ? iJ0 : 16);
            for (Object obj : list) {
                linkedHashMap.put(((xe.m) obj).f36010a, obj);
            }
            Integer num2 = null;
            if (lVar2 == null) {
                Collection collectionValues = linkedHashMap.values();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : collectionValues) {
                    xe.m mVar = (xe.m) obj2;
                    if (mVar.f36011b && mVar.f36010a.f36009d != null && mVar.f36012c != null) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        Integer num3 = ((xe.m) next).f36012c;
                        int iIntValue = num3 != null ? num3.intValue() : Integer.MAX_VALUE;
                        do {
                            Object next2 = it.next();
                            Integer num4 = ((xe.m) next2).f36012c;
                            int iIntValue2 = num4 != null ? num4.intValue() : Integer.MAX_VALUE;
                            if (iIntValue > iIntValue2) {
                                next = next2;
                                iIntValue = iIntValue2;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                xe.m mVar2 = (xe.m) next;
                lVar3 = mVar2 != null ? mVar2.f36010a : null;
            } else {
                lVar3 = lVar2;
            }
            xe.m mVar3 = (xe.m) linkedHashMap.get(lVar);
            xe.m mVar4 = lVar3 != null ? (xe.m) linkedHashMap.get(lVar3) : null;
            xe.l lVar4 = xe.l.f36001e;
            String strB = (!kotlin.jvm.internal.m.a(lVar, lVar4) || lVar3 == null) ? w5.b(lVar) : qf.c.b(new Object[]{w5.b(lVar3)}, R.string.t_0073ff1201, "Auto %1$s");
            if (kotlin.jvm.internal.m.a(lVar, lVar4)) {
                if (mVar4 != null && (num = mVar4.f36012c) != null) {
                    num2 = num;
                } else if (mVar3 != null) {
                    num2 = mVar3.f36012c;
                }
            } else if (mVar3 != null) {
                num2 = mVar3.f36012c;
            }
            if (num2 != null) {
                str = num2.intValue() + " ms";
                if (str == null) {
                    str = "--";
                }
            } else {
                str = "--";
            }
            boolean z2 = (mVar3 == null || mVar3.f36011b) ? false : true;
            boolean z8 = mVar3 != null && mVar3.f36011b;
            if (z2) {
                jC = d1.u.c(0.35f, of.k.f28743u);
            } else if (num2 == null) {
                jC = z8 ? of.k.f28746x : of.k.f28743u;
            } else {
                int iIntValue3 = num2.intValue();
                if (iIntValue3 < 0 || iIntValue3 >= 121) {
                    int iIntValue4 = num2.intValue();
                    jC = (121 > iIntValue4 || iIntValue4 >= 251) ? of.k.f28748z : of.k.f28746x;
                } else {
                    jC = of.k.f28729f;
                }
            }
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
            oVar2.W(-1323940314);
            int i10 = oVar2.P;
            e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            x0.l lVar5 = x0.l.f35300a;
            t0.a aVarH = v0.h(lVar5);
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
            l.c.s(0, aVarH, new r1(oVar2), oVar2, 2058660585);
            oVar2.W(5004770);
            Object objM2 = oVar2.M();
            if (objM2 == o0Var) {
                objM2 = new v2(t0Var, 24);
                oVar2.i0(objM2);
            }
            oVar2.s(false);
            k6.a(androidx.compose.foundation.a.f(lVar5, false, null, null, (kg.a) objM2, 7), of.h0.a(20), of.k.f28738p, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar2, -507946490, new x(jC, strB, str)), oVar, 12583296, 120);
            oVar2 = oVar;
            boolean zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
            oVar2.W(5004770);
            Object objM3 = oVar2.M();
            if (objM3 == o0Var) {
                objM3 = new v2(t0Var, 25);
                oVar2.i0(objM3);
            }
            kg.a aVar = (kg.a) objM3;
            oVar2.s(false);
            long j = of.k.f28725b;
            zb.d dVar = d1.h0.f19312a;
            t1.d(zBooleanValue, aVar, nj.d(androidx.compose.foundation.a.b(lVar5, j, dVar), 1, of.k.f28727d, dVar), 0L, null, null, t0.f.b(oVar2, -1784798418, new y2(list, linkedHashMap, cVar, t0Var, lVar)), oVar2, 1573296, 56);
            l.c.w(oVar2, false, true, false, false);
        }
        i1 i1VarW = oVar2.w();
        if (i1VarW != null) {
            i1VarW.f26296d = new z0(lVar, lVar2, list, cVar, i4, 3);
        }
    }
}

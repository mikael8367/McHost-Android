package bf;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import cf.ae;
import cf.n5;
import cf.ne;
import cf.pd;
import cf.pf;
import cf.rc;
import cf.sj;
import cf.th;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import j0.i4;
import j0.k6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicInteger;
import lf.a4;
import lf.g6;
import lf.x3;
import lf.z4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r2 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2698d;

    public /* synthetic */ r2(int i4, Object obj, Object obj2, Object obj3) {
        this.f2695a = i4;
        this.f2697c = obj;
        this.f2698d = obj2;
        this.f2696b = obj3;
    }

    private final Object b(Object obj, Object obj2, Object obj3) {
        String strB;
        ne neVar = (ne) this.f2697c;
        l0.t0 t0Var = (l0.t0) this.f2696b;
        ae aeVar = (ae) this.f2698d;
        y.c item = (y.c) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        kotlin.jvm.internal.m.f(item, "$this$item");
        if ((iIntValue & 17) == 16 && oVar.E()) {
            oVar.Q();
        } else {
            List list = ((gf.m) t0Var.getValue()).f22641m;
            if (list != null && list.isEmpty()) {
                strB = qf.c.b(new Object[]{neVar.f4436c}, R.string.pl_matching_release, "Matching release: %1$s");
                break;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    strB = qf.c.b(new Object[]{neVar.f4436c}, R.string.pl_matching_release, "Matching release: %1$s");
                    break;
                }
                if (kotlin.jvm.internal.m.a(((we.b) it.next()).f34972b, aeVar.f3231a.f3799a)) {
                    strB = qf.c.b(new Object[]{neVar.f4436c}, R.string.pl_installed_release, "Installed release: %1$s");
                    break;
                }
            }
            a7.b(strB, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
            a7.b(qf.c.b(new Object[]{wf.m.s0(neVar.f4438e, null, null, null, null, 63)}, R.string.t_97a4a9de87, "Platforms: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
            a7.b(qf.c.b(new Object[]{neVar.f4437d}, R.string.t_2750e17a0a, "Published: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
            a7.b(qf.c.b(new Object[]{Long.valueOf(neVar.f4441h / ((long) 1024))}, R.string.t_cb6488114c, "%1$s KB · SHA-512 verified before installation"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 0, 0, 131070);
        }
        return vf.r.f34459a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        l0.t0 t0Var;
        int i4;
        Integer num;
        int i10;
        x0.l lVar;
        float f10;
        xe.j jVar = (xe.j) this.f2697c;
        ArrayList arrayList = (ArrayList) this.f2698d;
        l0.t0 t0Var2 = (l0.t0) this.f2696b;
        x.r BoxWithConstraints = (x.r) obj;
        l0.o oVar = (l0.o) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        Integer num2 = 0;
        kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar.g(BoxWithConstraints) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar.E()) {
            oVar.Q();
        } else {
            if (Float.compare(BoxWithConstraints.a(), 280) < 0) {
                oVar.W(-1722145982);
                oVar.s(false);
                z2 = true;
            } else {
                oVar.W(914278882);
                z2 = ((m2.b) oVar.l(t1.c1.f32534e)).getFontScale() > 1.25f;
                oVar.s(false);
            }
            int i11 = z2 ? 2 : 3;
            boolean z11 = i11 == 2 || Float.compare(BoxWithConstraints.a(), (float) 330) >= 0;
            x.d dVar = x.i.f35174a;
            float f11 = 6;
            x.f fVar = new x.f(f11);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i12 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            x0.l lVar2 = x0.l.f35300a;
            t0.a aVarH = q1.v0.h(lVar2);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarA, s1.j.f31847f, oVar);
            l0.p.V(e1VarO, s1.j.f31846e, oVar);
            s1.h hVar = s1.j.f31848g;
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar);
            }
            l.c.v(oVar, aVarH, oVar, num2, 2058660585);
            if (jVar.j) {
                oVar.W(-1309271518);
                z8 = false;
                lf.x.d0(0, oVar);
            } else {
                z8 = false;
                oVar.W(-1932696016);
            }
            oVar.s(z8);
            ArrayList arrayListA0 = wf.m.A0(th.E(null), arrayList);
            oVar.W(-1309264610);
            ArrayList arrayListT0 = wf.m.T0(arrayListA0, i11, i11);
            int size = arrayListT0.size();
            int i13 = 0;
            while (i13 < size) {
                int i14 = i13 + 1;
                List<a4> list = (List) arrayListT0.get(i13);
                x0.o oVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
                x.d dVar2 = x.i.f35174a;
                q1.h0 h0VarA2 = x.a1.a(x8.b.e(f11, oVar, 693286680), x0.b.E, oVar);
                oVar.W(-1323940314);
                int i15 = oVar.P;
                l0.e1 e1VarO2 = oVar.o();
                s1.k.f31854y.getClass();
                s1.i iVar2 = s1.j.f31843b;
                t0.a aVarH2 = q1.v0.h(oVarF);
                oVar.Z();
                if (oVar.O) {
                    oVar.n(iVar2);
                } else {
                    oVar.l0();
                }
                l0.p.V(h0VarA2, s1.j.f31847f, oVar);
                l0.p.V(e1VarO2, s1.j.f31846e, oVar);
                s1.h hVar2 = s1.j.f31848g;
                if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i15))) {
                    l.c.r(i15, oVar, i15, hVar2);
                }
                l.c.v(oVar, aVarH2, oVar, num2, 2058660585);
                x.f0 f0Var = x.f0.f35158c;
                oVar.W(1146917909);
                for (a4 a4Var : list) {
                    l0.o0 o0Var = l0.k.f26310a;
                    if (a4Var == null) {
                        oVar.W(1470885338);
                        String strP = androidx.room.p0.p(((Boolean) t0Var2.getValue()).booleanValue() ? R.string.card_less : R.string.card_more, oVar);
                        l0.t0 t0Var3 = t0Var2;
                        x0.o oVarB = androidx.compose.foundation.a.b(androidx.room.p0.d(androidx.compose.foundation.layout.c.i(androidx.compose.foundation.layout.c.c(f0Var.b(1.0f, true), 1.0f), 44, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), of.h0.a(10)), of.k.f28726c, d1.h0.f19312a);
                        y1.g gVar = new y1.g(0);
                        oVar.W(5004770);
                        boolean zG = oVar.g(t0Var3);
                        Object objM = oVar.M();
                        if (zG || objM == o0Var) {
                            objM = new x3(t0Var3, 5);
                            oVar.i0(objM);
                        }
                        oVar.s(false);
                        x0.o oVarK = androidx.compose.foundation.layout.a.k(androidx.compose.foundation.a.f(oVarB, false, null, gVar, (kg.a) objM, 3), 8, 4);
                        x0.f fVar2 = x0.b.F;
                        x.c cVar = x.i.f35178e;
                        oVar.W(693286680);
                        q1.h0 h0VarA3 = x.a1.a(cVar, fVar2, oVar);
                        oVar.W(-1323940314);
                        int i16 = oVar.P;
                        l0.e1 e1VarO3 = oVar.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar3 = s1.j.f31843b;
                        t0.a aVarH3 = q1.v0.h(oVarK);
                        oVar.Z();
                        t0Var = t0Var3;
                        if (oVar.O) {
                            oVar.n(iVar3);
                        } else {
                            oVar.l0();
                        }
                        l0.p.V(h0VarA3, s1.j.f31847f, oVar);
                        l0.p.V(e1VarO3, s1.j.f31846e, oVar);
                        s1.h hVar3 = s1.j.f31848g;
                        if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i16))) {
                            l.c.r(i16, oVar, i16, hVar3);
                        }
                        l.c.v(oVar, aVarH3, oVar, num2, 2058660585);
                        l0.o oVar2 = oVar;
                        i10 = size;
                        f10 = f11;
                        i4 = i11;
                        lVar = lVar2;
                        num = num2;
                        a7.b(strP, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((c7) oVar.l(d7.f24060a)).f24018m, oVar2, 384, 3072, 57338);
                        of.f0.g(((Boolean) t0Var.getValue()).booleanValue() ? s5.r.k() : v6.a.h(), null, androidx.compose.foundation.layout.c.l(lVar, 18), of.k.f28743u, oVar2, 3504, 0);
                        oVar = oVar2;
                        l.c.w(oVar, false, true, false, false);
                        oVar.s(false);
                    } else {
                        t0Var = t0Var2;
                        i4 = i11;
                        num = num2;
                        i10 = size;
                        lVar = lVar2;
                        f10 = f11;
                        int i17 = 1;
                        oVar.W(1471943926);
                        x0.o oVarC = androidx.compose.foundation.layout.c.c(f0Var.b(1.0f, true), 1.0f);
                        oVar.W(5004770);
                        boolean zG2 = oVar.g(a4Var);
                        Object objM2 = oVar.M();
                        if (zG2 || objM2 == o0Var) {
                            objM2 = new kf.y(a4Var, 5);
                            oVar.i0(objM2);
                        }
                        oVar.s(false);
                        k6.a(y1.l.a(oVarC, true, (kg.c) objM2), of.h0.a(10), of.k.f28726c, 0L, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, t0.f.b(oVar, -1401311116, new jf.b(i17, a4Var, z11)), oVar, 12583296, 120);
                        oVar.s(false);
                    }
                    num2 = num;
                    lVar2 = lVar;
                    arrayListT0 = arrayListT0;
                    t0Var2 = t0Var;
                    size = i10;
                    f11 = f10;
                    i11 = i4;
                }
                ArrayList arrayList2 = arrayListT0;
                l0.t0 t0Var4 = t0Var2;
                int i18 = i11;
                Integer num3 = num2;
                int i19 = size;
                x0.l lVar3 = lVar2;
                float f12 = f11;
                oVar.s(false);
                oVar.W(1147004741);
                int size2 = i18 - list.size();
                for (int i20 = 0; i20 < size2; i20++) {
                    we.c.c(oVar, f0Var.b(1.0f, true));
                }
                l.c.w(oVar, false, false, true, false);
                oVar.s(false);
                num2 = num3;
                lVar2 = lVar3;
                i13 = i14;
                arrayListT0 = arrayList2;
                t0Var2 = t0Var4;
                size = i19;
                f11 = f12;
                i11 = i18;
            }
            oVar.s(false);
            if (!((Boolean) t0Var2.getValue()).booleanValue() || (!jVar.f35992h && jVar.f35985a == null)) {
                z10 = false;
                oVar.W(-1929463088);
            } else {
                oVar.W(-1309167323);
                z10 = false;
                jf.a.d(jVar, oVar, 0);
            }
            oVar.s(z10);
            l.c.w(oVar, z10, true, z10, z10);
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:101:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:108:0x040c  */
    /* JADX WARN: Code duplicated, block: B:111:0x0417  */
    /* JADX WARN: Code duplicated, block: B:118:0x0428  */
    /* JADX WARN: Code duplicated, block: B:119:0x042b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0435  */
    /* JADX WARN: Code duplicated, block: B:127:0x044b  */
    /* JADX WARN: Code duplicated, block: B:129:0x0451  */
    /* JADX WARN: Code duplicated, block: B:131:0x0455  */
    /* JADX WARN: Code duplicated, block: B:134:0x0483  */
    /* JADX WARN: Code duplicated, block: B:136:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:140:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:348:0x0c09  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        boolean z2;
        boolean z8;
        FillElement fillElement;
        x.t tVar;
        int i4;
        Context context;
        String str2;
        String str3;
        a2.b0 b0Var;
        long j;
        float f10;
        Object objI2;
        Object obj4;
        int i10 = 2;
        int i11 = 1;
        switch (this.f2695a) {
            case 0:
                p3 p3Var = (p3) this.f2697c;
                g3 g3Var = (g3) this.f2698d;
                l0.t0 t0Var = (l0.t0) this.f2696b;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) != 16 || !oVar.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI = context2.getString(R.string.t_b3175690c0);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        str = (String) (objI instanceof vf.h ? null : objI);
                        if (str == null) {
                            str = "Remote activity";
                        }
                    } else {
                        str = "Remote activity";
                    }
                    String str4 = str;
                    oVar.W(-1746271574);
                    boolean zI = oVar.i(p3Var) | oVar.i(g3Var);
                    Object objM = oVar.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new n2(p3Var, g3Var, t0Var, 1);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    of.l.b(str4, (kg.a) objM, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.c.f1153a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13), of.a.Stone, rc.n(), false, 48, false, false, oVar, 1576320, 416);
                    break;
                } else {
                    oVar.Q();
                }
                return vf.r.f34459a;
            case 1:
                ef.q1 q1Var = (ef.q1) this.f2697c;
                l0.t0 t0Var2 = (l0.t0) this.f2696b;
                kg.c cVar = (kg.c) this.f2698d;
                x.t ShopCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                l0.o0 o0Var = l0.k.f26310a;
                kotlin.jvm.internal.m.f(ShopCard, "$this$ShopCard");
                if ((iIntValue2 & 17) == 16 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.f fVar = x0.b.F;
                    x.d dVar = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    oVar2.W(693286680);
                    x0.l lVar = x0.l.f35300a;
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar2);
                    oVar2.W(-1323940314);
                    int i12 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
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
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar2, i12, hVar3);
                    }
                    aVarH.invoke(new l0.r1(oVar2), oVar2, 0);
                    oVar2.W(2058660585);
                    ef.p1.z(ea.z.h(), of.k.A, oVar2, 48, 0);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i13 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar2);
                    l0.p.V(e1VarO2, hVar2, oVar2);
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar2, i13, hVar3);
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    String strF = qf.c.f(R.string.shop_address_title, "Your server address");
                    long j10 = d1.u.f19345c;
                    l0.i2 i2Var = d7.f24060a;
                    a7.b(strF, null, j10, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24014h, oVar2, 196992, 0, 65498);
                    a7.b(qf.c.f(R.string.shop_address_note, "Friends join with this address instead of random letters."), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(i2Var)).f24017l, oVar2, 384, 0, 65530);
                    l.c.w(oVar2, false, true, false, false);
                    l.c.w(oVar2, false, true, false, false);
                    String str5 = (String) t0Var2.getValue();
                    boolean z10 = q1Var.f21098l;
                    boolean z11 = q1Var.f21089b;
                    boolean z12 = z10 && !z11;
                    FillElement fillElement2 = androidx.compose.foundation.layout.c.f1153a;
                    oVar2.W(5004770);
                    boolean zG = oVar2.g(t0Var2);
                    Object objM2 = oVar2.M();
                    if (zG || objM2 == o0Var) {
                        objM2 = new af.z(t0Var2, 10);
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    i4.a(str5, (kg.c) objM2, fillElement2, z12, null, null, ef.a.f20897s, null, null, t0.f.b(oVar2, 1763394595, new af.d0(q1Var, 5)), null, false, null, null, null, true, 0, 0, null, null, null, oVar2, 12583296, 12582960, 8255344);
                    String strF2 = qf.c.f(R.string.shop_address_save, "Save");
                    oVar2.W(-1633490746);
                    boolean zG2 = oVar2.g(cVar) | oVar2.g(t0Var2);
                    Object objM3 = oVar2.M();
                    if (zG2 || objM3 == o0Var) {
                        z2 = false;
                        objM3 = new ef.e1(cVar, t0Var2, 0);
                        oVar2.i0(objM3);
                    } else {
                        z2 = false;
                    }
                    kg.a aVar = (kg.a) objM3;
                    oVar2.s(z2);
                    of.l.b(strF2, aVar, fillElement2, of.a.Gold, null, q1Var.f21098l && !z11 && !kotlin.jvm.internal.m.a((String) t0Var2.getValue(), q1Var.j) && (((String) t0Var2.getValue()).length() == 0 || ((String) t0Var2.getValue()).length() >= 3), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false, false, oVar2, 3456, 464);
                }
                return vf.r.f34459a;
            case 2:
                ef.q1 q1Var2 = (ef.q1) this.f2697c;
                String str6 = (String) this.f2698d;
                kg.a aVar2 = (kg.a) this.f2696b;
                x.t ShopCard2 = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ShopCard2, "$this$ShopCard");
                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.f fVar3 = x0.b.F;
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar4 = new x.f(12);
                    oVar3.W(693286680);
                    x0.l lVar2 = x0.l.f35300a;
                    q1.h0 h0VarA3 = x.a1.a(fVar4, fVar3, oVar3);
                    oVar3.W(-1323940314);
                    int i14 = oVar3.P;
                    l0.e1 e1VarO3 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(lVar2);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    s1.h hVar4 = s1.j.f31847f;
                    l0.p.V(h0VarA3, hVar4, oVar3);
                    s1.h hVar5 = s1.j.f31846e;
                    l0.p.V(e1VarO3, hVar5, oVar3);
                    s1.h hVar6 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i14))) {
                        l.c.r(i14, oVar3, i14, hVar6);
                    }
                    aVarH3.invoke(new l0.r1(oVar3), oVar3, 0);
                    oVar3.W(2058660585);
                    ef.p1.z(v6.a.k(), 0L, oVar3, 0, 2);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar3.W(-483455358);
                    q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i15 = oVar3.P;
                    l0.e1 e1VarO4 = oVar3.o();
                    t0.a aVarH4 = q1.v0.h(layoutWeightElement2);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA4, hVar4, oVar3);
                    l0.p.V(e1VarO4, hVar5, oVar3);
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i15))) {
                        l.c.r(i15, oVar3, i15, hVar6);
                    }
                    l.c.v(oVar3, aVarH4, oVar3, 0, 2058660585);
                    String strF3 = qf.c.f(R.string.t_c58ef597ee, "10 hours");
                    l0.i2 i2Var2 = d7.f24060a;
                    a7.b(strF3, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var2)).f24014h, oVar3, 384, 0, 65530);
                    a7.b(qf.c.b(new Object[]{10}, R.string.win_pack_desc, "Play over the internet for %1$s h without ads"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar3.l(i2Var2)).f24017l, oVar3, 384, 0, 65530);
                    l.c.w(oVar3, false, true, false, false);
                    ef.p1.u(q1Var2, str6, true, null, null, aVar2, oVar3, 384, 24);
                    l.c.w(oVar3, false, true, false, false);
                }
                return vf.r.f34459a;
            case 3:
                ef.n nVar = (ef.n) this.f2697c;
                Integer num = (Integer) this.f2698d;
                l0.t0 t0Var3 = (l0.t0) this.f2696b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= oVar4.g(TextButton) ? 4 : 2;
                }
                if ((iIntValue4 & 19) == 18 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    String strF4 = ef.p1.F(nVar, num);
                    x0.o oVarB = TextButton.b(1.0f, true);
                    long j11 = of.k.A;
                    a7.b(strF4, oVarB, j11, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar4.l(d7.f24060a)).f24015i, oVar4, 384, 0, 65528);
                    of.f0.g(((Boolean) t0Var3.getValue()).booleanValue() ? s5.r.k() : v6.a.h(), null, null, j11, oVar4, 3120, 4);
                }
                return vf.r.f34459a;
            case 4:
                SharedPreferences sharedPreferences = (SharedPreferences) this.f2697c;
                kg.a aVar3 = (kg.a) this.f2698d;
                l0.t0 t0Var4 = (l0.t0) this.f2696b;
                x.t DropdownMenu = (x.t) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(DropdownMenu, "$this$DropdownMenu");
                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    t0.a aVar4 = hf.a.f23385l;
                    oVar5.W(-1746271574);
                    boolean zI2 = oVar5.i(sharedPreferences) | oVar5.g(aVar3);
                    Object objM4 = oVar5.M();
                    if (zI2 || objM4 == l0.k.f26310a) {
                        objM4 = new hf.g(aVar3, sharedPreferences, t0Var4, 1);
                        oVar5.i0(objM4);
                    }
                    oVar5.s(false);
                    j0.t1.e(aVar4, (kg.a) objM4, null, null, null, false, null, null, null, oVar5, 6, 508);
                }
                return vf.r.f34459a;
            case 5:
                m2.b bVar = (m2.b) this.f2697c;
                l0.t0 t0Var5 = (l0.t0) this.f2696b;
                l0.y0 y0Var = (l0.y0) this.f2698d;
                x.r BoxWithConstraints = (x.r) obj;
                l0.o oVar6 = (l0.o) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                l0.o0 o0Var2 = l0.k.f26310a;
                kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= oVar6.g(BoxWithConstraints) ? 4 : 2;
                }
                if ((iIntValue6 & 19) == 18 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    float fW = bVar.W(BoxWithConstraints.a());
                    jf.q qVar = (jf.q) t0Var5.getValue();
                    if (qVar != null) {
                        oVar6.W(969460837);
                        oVar6.W(-1633490746);
                        boolean zG3 = oVar6.g(qVar) | oVar6.d(fW);
                        Object objM5 = oVar6.M();
                        if (zG3 || objM5 == o0Var2) {
                            objM5 = new jf.p(qVar, fW, bVar.W(jf.c.f25017b));
                            oVar6.i0(objM5);
                        }
                        jf.p pVar = (jf.p) objM5;
                        oVar6.s(false);
                        x0.l lVar3 = x0.l.f35300a;
                        x0.o oVarB2 = androidx.compose.foundation.layout.b.f1152a.b();
                        oVar6.W(1849434622);
                        Object objM6 = oVar6.M();
                        if (objM6 == o0Var2) {
                            objM6 = new df.n1(22);
                            oVar6.i0(objM6);
                        }
                        oVar6.s(false);
                        AtomicInteger atomicInteger = y1.l.f36425a;
                        x0.o oVarJ = oVarB2.j(new ClearAndSetSemanticsElement((kg.c) objM6));
                        oVar6.W(-1224400529);
                        boolean zI3 = oVar6.i(pVar) | oVar6.i(qVar);
                        Object objM7 = oVar6.M();
                        if (zI3 || objM7 == o0Var2) {
                            pf pfVar = new pf(pVar, qVar, y0Var, t0Var5, 2);
                            oVar6.i0(pfVar);
                            objM7 = pfVar;
                        }
                        oVar6.s(false);
                        sj.a(oVarJ, (kg.c) objM7, oVar6, 0);
                        long jH = y0Var.h() - qVar.f25076d;
                        if (jH < 0) {
                            jH = 0;
                        }
                        if (qVar.f25073a != jf.e.f25022a || qVar.f25077e >= 0 || jH >= pVar.f25069h) {
                            z8 = false;
                            oVar6.W(970281221);
                            oVar6.s(false);
                        } else {
                            oVar6.W(970028478);
                            x0.o oVarM = androidx.compose.foundation.layout.c.m(androidx.compose.foundation.layout.a.h(lVar3, bVar.O(pVar.a(jH)) - 22, 0), 44, jf.c.f25016a + 6);
                            oVar6.W(1849434622);
                            Object objM8 = oVar6.M();
                            if (objM8 == o0Var2) {
                                objM8 = s.f0.v(oVar6);
                            }
                            w.k kVar = (w.k) objM8;
                            oVar6.s(false);
                            oVar6.W(-1633490746);
                            boolean zI4 = oVar6.i(qVar);
                            Object objM9 = oVar6.M();
                            if (zI4 || objM9 == o0Var2) {
                                objM9 = new af.c0(12, qVar, y0Var);
                                oVar6.i0(objM9);
                            }
                            z8 = false;
                            oVar6.s(false);
                            x.n.a(androidx.compose.foundation.a.e(oVarM, kVar, null, false, null, (kg.a) objM9, 28), oVar6, 0);
                            oVar6.s(false);
                        }
                        oVar6.s(z8);
                    } else {
                        oVar6.W(970291141);
                        oVar6.s(false);
                    }
                }
                return vf.r.f34459a;
            case 6:
                t0.a aVar5 = (t0.a) this.f2697c;
                kg.a aVar6 = (kg.a) this.f2698d;
                kg.a aVar7 = (kg.a) this.f2696b;
                x.t ModalBottomSheet = (x.t) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ModalBottomSheet, "$this$ModalBottomSheet");
                if ((iIntValue7 & 17) != 16 || !oVar7.E()) {
                    x0.l lVar4 = x0.l.f35300a;
                    FillElement fillElement3 = androidx.compose.foundation.layout.c.f1153a;
                    float f11 = 16;
                    x0.o oVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.layout.a.l(kb.a2.o(fillElement3, kb.a2.l(oVar7)), f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11, 7);
                    x.d dVar3 = x.i.f35174a;
                    x.f fVar5 = new x.f(14);
                    oVar7.W(-483455358);
                    q1.h0 h0VarA5 = x.s.a(fVar5, x0.b.H, oVar7);
                    oVar7.W(-1323940314);
                    int i16 = oVar7.P;
                    l0.e1 e1VarO5 = oVar7.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH5 = q1.v0.h(oVarN);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar3);
                    } else {
                        oVar7.l0();
                    }
                    s1.h hVar7 = s1.j.f31847f;
                    l0.p.V(h0VarA5, hVar7, oVar7);
                    s1.h hVar8 = s1.j.f31846e;
                    l0.p.V(e1VarO5, hVar8, oVar7);
                    s1.h hVar9 = s1.j.f31848g;
                    if (oVar7.O) {
                        fillElement = fillElement3;
                    } else {
                        fillElement = fillElement3;
                        if (!kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i16))) {
                        }
                        l.c.v(oVar7, aVarH5, oVar7, 0, 2058660585);
                        tVar = x.t.f35249a;
                        x.f fVar6 = new x.f(8);
                        x0.f fVar7 = x0.b.F;
                        oVar7.W(693286680);
                        q1.h0 h0VarA6 = x.a1.a(fVar6, fVar7, oVar7);
                        oVar7.W(-1323940314);
                        i4 = oVar7.P;
                        l0.e1 e1VarO6 = oVar7.o();
                        t0.a aVarH6 = q1.v0.h(fillElement);
                        oVar7.Z();
                        if (oVar7.O) {
                            oVar7.n(iVar3);
                        } else {
                            oVar7.l0();
                        }
                        l0.p.V(h0VarA6, hVar7, oVar7);
                        l0.p.V(e1VarO6, hVar8, oVar7);
                        if (oVar7.O || !kotlin.jvm.internal.m.a(oVar7.M(), Integer.valueOf(i4))) {
                            l.c.r(i4, oVar7, i4, hVar9);
                        }
                        l.c.v(oVar7, aVarH6, oVar7, 0, 2058660585);
                        context = qf.c.f30553c;
                        if (context != null) {
                            try {
                                objI2 = context.getString(R.string.fl_filter);
                            } catch (Throwable th3) {
                                objI2 = n5.i(th3);
                            }
                            if (objI2 instanceof vf.h) {
                                obj4 = null;
                            } else {
                                obj4 = objI2;
                            }
                            str2 = (String) obj4;
                            if (str2 == null) {
                                str2 = "Filter";
                            }
                        } else {
                            str2 = "Filter";
                        }
                        str3 = str2;
                        b0Var = ((c7) oVar7.l(d7.f24060a)).f24013g;
                        j = of.k.f28742t;
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        if (1.0f > Float.MAX_VALUE) {
                            f10 = Float.MAX_VALUE;
                        } else {
                            f10 = 1.0f;
                        }
                        a7.b(str3, new LayoutWeightElement(f10, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar7, 384, 0, 65528);
                        if (aVar6 != null) {
                            oVar7.W(1259924181);
                            of.f0.o(aVar6, null, false, null, null, null, null, lf.q.f27368g, oVar7, 805306368, 510);
                        } else {
                            oVar7.W(403054464);
                        }
                        oVar7.s(false);
                        of.f0.a(aVar7, null, false, null, null, null, null, lf.q.f27371h, oVar7, 805306368, 510);
                        l.c.w(oVar7, false, true, false, false);
                        aVar5.invoke(tVar, oVar7, 6);
                        we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar4, 48));
                        oVar7.s(false);
                        oVar7.s(true);
                        oVar7.s(false);
                        oVar7.s(false);
                    }
                    l.c.r(i16, oVar7, i16, hVar9);
                    l.c.v(oVar7, aVarH5, oVar7, 0, 2058660585);
                    tVar = x.t.f35249a;
                    x.f fVar8 = new x.f(8);
                    x0.f fVar9 = x0.b.F;
                    oVar7.W(693286680);
                    q1.h0 h0VarA7 = x.a1.a(fVar8, fVar9, oVar7);
                    oVar7.W(-1323940314);
                    i4 = oVar7.P;
                    l0.e1 e1VarO7 = oVar7.o();
                    t0.a aVarH7 = q1.v0.h(fillElement);
                    oVar7.Z();
                    if (oVar7.O) {
                        oVar7.n(iVar3);
                    } else {
                        oVar7.l0();
                    }
                    l0.p.V(h0VarA7, hVar7, oVar7);
                    l0.p.V(e1VarO7, hVar8, oVar7);
                    if (oVar7.O) {
                        l.c.r(i4, oVar7, i4, hVar9);
                    } else {
                        l.c.r(i4, oVar7, i4, hVar9);
                    }
                    l.c.v(oVar7, aVarH7, oVar7, 0, 2058660585);
                    context = qf.c.f30553c;
                    if (context != null) {
                        objI2 = context.getString(R.string.fl_filter);
                        if (objI2 instanceof vf.h) {
                            obj4 = null;
                        } else {
                            obj4 = objI2;
                        }
                        str2 = (String) obj4;
                        if (str2 == null) {
                            str2 = "Filter";
                        }
                    } else {
                        str2 = "Filter";
                    }
                    str3 = str2;
                    b0Var = ((c7) oVar7.l(d7.f24060a)).f24013g;
                    j = of.k.f28742t;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    if (1.0f > Float.MAX_VALUE) {
                        f10 = Float.MAX_VALUE;
                    } else {
                        f10 = 1.0f;
                    }
                    a7.b(str3, new LayoutWeightElement(f10, true), j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar7, 384, 0, 65528);
                    if (aVar6 != null) {
                        oVar7.W(1259924181);
                        of.f0.o(aVar6, null, false, null, null, null, null, lf.q.f27368g, oVar7, 805306368, 510);
                    } else {
                        oVar7.W(403054464);
                    }
                    oVar7.s(false);
                    of.f0.a(aVar7, null, false, null, null, null, null, lf.q.f27371h, oVar7, 805306368, 510);
                    l.c.w(oVar7, false, true, false, false);
                    aVar5.invoke(tVar, oVar7, 6);
                    we.c.c(oVar7, androidx.compose.foundation.layout.c.g(lVar4, 48));
                    oVar7.s(false);
                    oVar7.s(true);
                    oVar7.s(false);
                    oVar7.s(false);
                    break;
                } else {
                    oVar7.Q();
                }
                return vf.r.f34459a;
            case 7:
                pd pdVar = (pd) this.f2697c;
                l0.t0 t0Var6 = (l0.t0) this.f2696b;
                l0.t0 t0Var7 = (l0.t0) this.f2698d;
                x.t DropdownMenu2 = (x.t) obj;
                l0.o oVar8 = (l0.o) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(DropdownMenu2, "$this$DropdownMenu");
                if ((iIntValue8 & 17) == 16 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    for (String str7 : pdVar.f4602b) {
                        t0.a aVarB = t0.f.b(oVar8, 592583927, new af.a1(25, str7, pdVar));
                        oVar8.W(-1746271574);
                        boolean zG4 = oVar8.g(t0Var6) | oVar8.g(str7);
                        Object objM10 = oVar8.M();
                        if (zG4 || objM10 == l0.k.f26310a) {
                            objM10 = new lf.q1(str7, t0Var6, t0Var7, i11);
                            oVar8.i0(objM10);
                        }
                        oVar8.s(false);
                        j0.t1.e(aVarB, (kg.a) objM10, null, null, null, false, null, null, null, oVar8, 6, 508);
                    }
                }
                return vf.r.f34459a;
            case 8:
                List<String> list = (List) this.f2697c;
                kg.c cVar2 = (kg.c) this.f2698d;
                l0.t0 t0Var8 = (l0.t0) this.f2696b;
                x.t DropdownMenu3 = (x.t) obj;
                l0.o oVar9 = (l0.o) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(DropdownMenu3, "$this$DropdownMenu");
                if ((iIntValue9 & 17) == 16 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    for (String str8 : list) {
                        t0.a aVarB2 = t0.f.b(oVar9, -1551665243, new af.g0(str8, 20));
                        oVar9.W(-1746271574);
                        boolean zG5 = oVar9.g(cVar2) | oVar9.g(str8);
                        Object objM11 = oVar9.M();
                        if (zG5 || objM11 == l0.k.f26310a) {
                            objM11 = new lf.x1(cVar2, str8, t0Var8, 0);
                            oVar9.i0(objM11);
                        }
                        oVar9.s(false);
                        j0.t1.e(aVarB2, (kg.a) objM11, null, null, null, false, null, null, null, oVar9, 6, 508);
                    }
                }
                return vf.r.f34459a;
            case 9:
                return b(obj, obj2, obj3);
            case 10:
                return c(obj, obj2, obj3);
            case 11:
                v0.r rVar = (v0.r) this.f2697c;
                l0.t0 t0Var9 = (l0.t0) this.f2696b;
                l0.t0 t0Var10 = (l0.t0) this.f2698d;
                x.t DropdownMenu4 = (x.t) obj;
                l0.o oVar10 = (l0.o) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(DropdownMenu4, "$this$DropdownMenu");
                if ((iIntValue10 & 17) == 16 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    ListIterator listIterator = rVar.listIterator();
                    while (true) {
                        s1.q qVar2 = (s1.q) listIterator;
                        if (qVar2.hasNext()) {
                            String str9 = (String) qVar2.next();
                            t0.a aVarB3 = t0.f.b(oVar10, 177691611, new af.g0(str9, 23));
                            oVar10.W(-1746271574);
                            boolean zG6 = oVar10.g(str9);
                            Object objM12 = oVar10.M();
                            if (zG6 || objM12 == l0.k.f26310a) {
                                objM12 = new lf.q1(str9, t0Var9, t0Var10, i10);
                                oVar10.i0(objM12);
                            }
                            oVar10.s(false);
                            j0.t1.e(aVarB3, (kg.a) objM12, null, null, null, false, null, null, null, oVar10, 6, 508);
                        }
                    }
                }
                return vf.r.f34459a;
            default:
                String str10 = (String) this.f2697c;
                l0.t0 t0Var11 = (l0.t0) this.f2696b;
                kg.c cVar3 = (kg.c) this.f2698d;
                x.b1 SettingsRow = (x.b1) obj;
                l0.o oVar11 = (l0.o) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(SettingsRow, "$this$SettingsRow");
                if ((iIntValue11 & 17) == 16 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    oVar11.W(733328855);
                    x0.l lVar5 = x0.l.f35300a;
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar11);
                    oVar11.W(-1323940314);
                    int i17 = oVar11.P;
                    l0.e1 e1VarO8 = oVar11.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH8 = q1.v0.h(lVar5);
                    oVar11.Z();
                    if (oVar11.O) {
                        oVar11.n(iVar4);
                    } else {
                        oVar11.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar11);
                    l0.p.V(e1VarO8, s1.j.f31846e, oVar11);
                    s1.h hVar10 = s1.j.f31848g;
                    if (oVar11.O || !kotlin.jvm.internal.m.a(oVar11.M(), Integer.valueOf(i17))) {
                        l.c.r(i17, oVar11, i17, hVar10);
                    }
                    l.c.s(0, aVarH8, new l0.r1(oVar11), oVar11, 2058660585);
                    a7.b(g6.b(str10), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar11.l(d7.f24060a)).f24018m, oVar11, 384, 0, 65530);
                    boolean zBooleanValue = ((Boolean) t0Var11.getValue()).booleanValue();
                    oVar11.W(5004770);
                    Object objM13 = oVar11.M();
                    if (objM13 == l0.k.f26310a) {
                        objM13 = new z4(t0Var11, 3);
                        oVar11.i0(objM13);
                    }
                    oVar11.s(false);
                    j0.t1.d(zBooleanValue, (kg.a) objM13, null, 0L, null, null, t0.f.b(oVar11, -1173480839, new af.t0(13, cVar3, t0Var11)), oVar11, 1572912, 60);
                    oVar11.s(false);
                    oVar11.s(true);
                    oVar11.s(false);
                    oVar11.s(false);
                    of.f0.g(n5.l(), null, null, of.k.f28744v, oVar11, 3120, 4);
                }
                return vf.r.f34459a;
        }
    }

    public /* synthetic */ r2(int i4, Object obj, Object obj2, l0.t0 t0Var) {
        this.f2695a = i4;
        this.f2697c = obj;
        this.f2696b = t0Var;
        this.f2698d = obj2;
    }
}

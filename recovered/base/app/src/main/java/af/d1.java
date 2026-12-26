package af;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.n5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f499b;

    public /* synthetic */ d1(int i4, List list) {
        this.f498a = i4;
        this.f499b = list;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0410  */
    /* JADX WARN: Code duplicated, block: B:155:0x0437  */
    /* JADX WARN: Code duplicated, block: B:158:0x0442  */
    /* JADX WARN: Code duplicated, block: B:160:0x0446  */
    /* JADX WARN: Code duplicated, block: B:167:0x0457  */
    /* JADX WARN: Code duplicated, block: B:170:0x045c  */
    /* JADX WARN: Code duplicated, block: B:183:0x0479  */
    /* JADX WARN: Code duplicated, block: B:81:0x027d  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        boolean z2;
        String str;
        String str2;
        Object objI;
        Context context;
        Object objI2;
        Object objI3;
        Object objI4;
        Object objI5;
        int i4 = 693286680;
        int i10 = -483455358;
        int i11 = 8;
        int i12 = -1323940314;
        int i13 = 2058660585;
        switch (this.f498a) {
            case 0:
                List list = this.f499b;
                y.c item = (y.c) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    String strB = qf.c.b(new Object[]{Integer.valueOf(list.size())}, R.string.gr_title_count, "Graves (%1$s)");
                    x0.l lVar = x0.l.f35300a;
                    float f10 = 20;
                    a7.b(strB, androidx.compose.foundation.layout.a.n(lVar, f10, 16, f10, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 8), d1.u.f19345c, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(d7.f24060a)).f24014h, oVar, 432, 0, 65528);
                    if (list.isEmpty()) {
                        oVar.W(-1384588025);
                        a7.b(qf.c.f(R.string.gr_none, "When a player dies, a grave appears at that spot for 45 minutes."), androidx.compose.foundation.layout.a.j(lVar, f10), of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar, 432, 0, 131064);
                        z2 = false;
                    } else {
                        z2 = false;
                        oVar.W(27601791);
                    }
                    oVar.s(z2);
                }
                return vf.r.f34459a;
            case 1:
                List<ef.h> list2 = this.f499b;
                x.t ShopCard = (x.t) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ShopCard, "$this$ShopCard");
                if ((iIntValue2 & 17) != 16 || !oVar2.E()) {
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI5 = context2.getString(R.string.gift_mine);
                        } catch (Throwable th2) {
                            objI5 = n5.i(th2);
                        }
                        if (objI5 instanceof vf.h) {
                            objI5 = null;
                        }
                        str = (String) objI5;
                        if (str == null) {
                            str = "Your gifts";
                        }
                    } else {
                        str = "Your gifts";
                    }
                    a7.b(str, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24014h, oVar2, 384, 0, 65530);
                    for (ef.h hVar : list2) {
                        x0.f fVar = x0.b.F;
                        x.d dVar = x.i.f35174a;
                        x.f fVarE = x8.b.e(i11, oVar2, 693286680);
                        x0.l lVar2 = x0.l.f35300a;
                        q1.h0 h0VarA = x.a1.a(fVarE, fVar, oVar2);
                        oVar2.W(-1323940314);
                        int i14 = oVar2.P;
                        l0.e1 e1VarO = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar = s1.j.f31843b;
                        t0.a aVarH = q1.v0.h(lVar2);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        s1.h hVar2 = s1.j.f31847f;
                        l0.p.V(h0VarA, hVar2, oVar2);
                        s1.h hVar3 = s1.j.f31846e;
                        l0.p.V(e1VarO, hVar3, oVar2);
                        s1.h hVar4 = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i14))) {
                            l.c.r(i14, oVar2, i14, hVar4);
                        }
                        l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                        }
                        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                        oVar2.W(i10);
                        q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar2);
                        oVar2.W(-1323940314);
                        int i15 = oVar2.P;
                        l0.e1 e1VarO2 = oVar2.o();
                        t0.a aVarH2 = q1.v0.h(layoutWeightElement);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA2, hVar2, oVar2);
                        l0.p.V(e1VarO2, hVar3, oVar2);
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i15))) {
                            l.c.r(i15, oVar2, i15, hVar4);
                        }
                        l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                        a7.b(hVar.f20971a, null, kotlin.jvm.internal.m.a(hVar.f20975e, "unused") ? of.k.f28742t : of.k.f28743u, 0L, f2.s.D, f2.i.f21543c, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 196608, 0, 130970);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(ef.a.e(hVar.f20972b));
                        sb2.append(" · ");
                        List list3 = ef.i.f20983a;
                        String str3 = hVar.f20975e;
                        int iHashCode = str3.hashCode();
                        if (iHashCode != -1309235419) {
                            if (iHashCode != -707924457) {
                                if (iHashCode == 3599293 && str3.equals("used")) {
                                    Context context3 = qf.c.f30553c;
                                    if (context3 != null) {
                                        try {
                                            objI4 = context3.getString(R.string.gift_state_used);
                                        } catch (Throwable th3) {
                                            objI4 = n5.i(th3);
                                        }
                                        if (objI4 instanceof vf.h) {
                                            objI4 = null;
                                        }
                                        str2 = (String) objI4;
                                        if (str2 == null) {
                                            str2 = "Used";
                                        }
                                    } else {
                                        str2 = "Used";
                                    }
                                } else {
                                    context = qf.c.f30553c;
                                    if (context != null) {
                                        try {
                                            objI2 = context.getString(R.string.gift_state_unused);
                                        } catch (Throwable th4) {
                                            objI2 = n5.i(th4);
                                        }
                                        if (objI2 instanceof vf.h) {
                                            objI2 = null;
                                        }
                                        str2 = (String) objI2;
                                        if (str2 == null) {
                                            str2 = "Not used yet";
                                        }
                                    } else {
                                        str2 = "Not used yet";
                                    }
                                }
                                break;
                            } else if (str3.equals("refunded")) {
                                Context context4 = qf.c.f30553c;
                                if (context4 != null) {
                                    try {
                                        objI3 = context4.getString(R.string.gift_state_refunded);
                                    } catch (Throwable th5) {
                                        objI3 = n5.i(th5);
                                    }
                                    if (objI3 instanceof vf.h) {
                                        objI3 = null;
                                    }
                                    str2 = (String) objI3;
                                    if (str2 == null) {
                                        str2 = "Refunded";
                                    }
                                } else {
                                    str2 = "Refunded";
                                }
                                break;
                            } else {
                                context = qf.c.f30553c;
                                if (context != null) {
                                    objI2 = context.getString(R.string.gift_state_unused);
                                    if (objI2 instanceof vf.h) {
                                        objI2 = null;
                                    }
                                    str2 = (String) objI2;
                                    if (str2 == null) {
                                        str2 = "Not used yet";
                                    }
                                } else {
                                    str2 = "Not used yet";
                                }
                            }
                        } else if (str3.equals("expired")) {
                            Context context5 = qf.c.f30553c;
                            if (context5 != null) {
                                try {
                                    objI = context5.getString(R.string.gift_state_expired);
                                } catch (Throwable th6) {
                                    objI = n5.i(th6);
                                }
                                if (objI instanceof vf.h) {
                                    objI = null;
                                }
                                str2 = (String) objI;
                                if (str2 == null) {
                                    str2 = "Expired";
                                }
                            } else {
                                str2 = "Expired";
                            }
                            break;
                        } else {
                            context = qf.c.f30553c;
                            if (context != null) {
                                objI2 = context.getString(R.string.gift_state_unused);
                                if (objI2 instanceof vf.h) {
                                    objI2 = null;
                                }
                                str2 = (String) objI2;
                                if (str2 == null) {
                                    str2 = "Not used yet";
                                }
                            } else {
                                str2 = "Not used yet";
                            }
                        }
                        sb2.append(str2);
                        a7.b(sb2.toString(), null, kotlin.jvm.internal.m.a(hVar.f20975e, "unused") ? of.k.f28729f : of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 0, 0, 65530);
                        l.c.w(oVar2, false, true, false, false);
                        if (kotlin.jvm.internal.m.a(hVar.f20975e, "unused")) {
                            oVar2.W(1802529462);
                            ef.a.a(hVar, oVar2, 0);
                        } else {
                            oVar2.W(43854813);
                        }
                        oVar2.s(false);
                        l.c.w(oVar2, false, true, false, false);
                        i10 = -483455358;
                        i11 = 8;
                    }
                    break;
                } else {
                    oVar2.Q();
                }
                return vf.r.f34459a;
            case 2:
                List list4 = this.f499b;
                x.r BoxWithConstraints = (x.r) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                Integer num = 0;
                kotlin.jvm.internal.m.f(BoxWithConstraints, "$this$BoxWithConstraints");
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= oVar3.g(BoxWithConstraints) ? 4 : 2;
                }
                if ((iIntValue3 & 19) == 18 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    int i16 = Float.compare(BoxWithConstraints.a(), (float) 300) < 0 ? 1 : 2;
                    x.d dVar2 = x.i.f35174a;
                    float f11 = 8;
                    x.f fVar2 = new x.f(f11);
                    oVar3.W(-483455358);
                    x0.l lVar3 = x0.l.f35300a;
                    q1.h0 h0VarA3 = x.s.a(fVar2, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i17 = oVar3.P;
                    l0.e1 e1VarO3 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(lVar3);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA3, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar3);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i17))) {
                        l.c.r(i17, oVar3, i17, hVar5);
                    }
                    l.c.v(oVar3, aVarH3, oVar3, num, 2058660585);
                    oVar3.W(-1785061952);
                    ArrayList arrayListT0 = wf.m.T0(list4, i16, i16);
                    int size = arrayListT0.size();
                    int i18 = 0;
                    while (i18 < size) {
                        Object obj4 = arrayListT0.get(i18);
                        i18++;
                        List<vf.l> list5 = (List) obj4;
                        x0.o oVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.c.f1153a);
                        x.d dVar3 = x.i.f35174a;
                        q1.h0 h0VarA4 = x.a1.a(x8.b.e(f11, oVar3, i4), x0.b.E, oVar3);
                        oVar3.W(i12);
                        int i19 = oVar3.P;
                        l0.e1 e1VarO4 = oVar3.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar3 = s1.j.f31843b;
                        t0.a aVarH4 = q1.v0.h(oVarF);
                        oVar3.Z();
                        if (oVar3.O) {
                            oVar3.n(iVar3);
                        } else {
                            oVar3.l0();
                        }
                        l0.p.V(h0VarA4, s1.j.f31847f, oVar3);
                        l0.p.V(e1VarO4, s1.j.f31846e, oVar3);
                        s1.h hVar6 = s1.j.f31848g;
                        if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i19))) {
                            l.c.r(i19, oVar3, i19, hVar6);
                        }
                        l.c.v(oVar3, aVarH4, oVar3, num, i13);
                        x.f0 f0Var = x.f0.f35158c;
                        oVar3.W(2085482994);
                        for (vf.l lVar4 : list5) {
                            h1.f fVar3 = (h1.f) lVar4.f34455a;
                            String str4 = (String) lVar4.f34456b;
                            vf.g gVar = (vf.g) lVar4.f34457c;
                            l0.o oVar4 = oVar3;
                            lf.x.C0(fVar3, str4, (String) gVar.f34445a, (String) gVar.f34446b, androidx.compose.foundation.layout.c.c(f0Var.b(1.0f, true), 1.0f), oVar4, 0);
                            size = size;
                            num = num;
                            oVar3 = oVar4;
                            arrayListT0 = arrayListT0;
                        }
                        ArrayList arrayList = arrayListT0;
                        int i20 = size;
                        l0.o oVar5 = oVar3;
                        Integer num2 = num;
                        float f12 = 1.0f;
                        oVar5.s(false);
                        oVar5.W(2085487475);
                        int size2 = i16 - list5.size();
                        int i21 = 0;
                        while (i21 < size2) {
                            we.c.c(oVar5, f0Var.b(f12, true));
                            i21++;
                            f12 = 1.0f;
                        }
                        l.c.w(oVar5, false, false, true, false);
                        oVar5.s(false);
                        size = i20;
                        num = num2;
                        oVar3 = oVar5;
                        i4 = 693286680;
                        i12 = -1323940314;
                        i13 = 2058660585;
                        arrayListT0 = arrayList;
                    }
                    l0.o oVar6 = oVar3;
                    l.c.w(oVar6, false, false, true, false);
                    oVar6.s(false);
                }
                return vf.r.f34459a;
            default:
                List list6 = this.f499b;
                x.b1 TextButton = (x.b1) obj;
                l0.o oVar7 = (l0.o) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(TextButton, "$this$TextButton");
                if ((iIntValue4 & 17) == 16 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    a7.b(qf.c.b(new Object[]{Integer.valueOf(list6.size())}, R.string.t_379c328f7f, "Selected: %1$s · Edit"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar7, 0, 0, 131070);
                }
                return vf.r.f34459a;
        }
    }
}

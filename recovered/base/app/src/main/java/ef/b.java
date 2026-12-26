package ef;

import android.content.Context;
import cf.j3;
import cf.n5;
import com.fatfrog.mchost.R;
import j0.a7;
import j0.c7;
import j0.d7;
import java.util.ArrayList;
import java.util.List;
import l0.i2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f20909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f20910c;

    public /* synthetic */ b(q1 q1Var, kg.c cVar, int i4) {
        this.f20908a = i4;
        this.f20909b = q1Var;
        this.f20910c = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:94:0x03a7  */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        String str;
        Object objI;
        boolean z2;
        switch (this.f20908a) {
            case 0:
                x0.l lVar = x0.l.f35300a;
                q1 q1Var = this.f20909b;
                kg.c cVar = this.f20910c;
                x.t ShopCard = (x.t) obj;
                l0.o oVar = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                x.f0 f0Var = x.f0.f35158c;
                x0.f fVar = x0.b.F;
                kotlin.jvm.internal.m.f(ShopCard, "$this$ShopCard");
                if ((iIntValue & 17) == 16 && oVar.E()) {
                    oVar.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    float f10 = 12;
                    x.f fVar2 = new x.f(f10);
                    oVar.W(693286680);
                    q1.h0 h0VarA = x.a1.a(fVar2, fVar, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(lVar);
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
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar3);
                    }
                    aVarH.invoke(new l0.r1(oVar), oVar, 0);
                    oVar.W(2058660585);
                    kg.c cVar2 = cVar;
                    p1.z(j3.l(), 0L, oVar, 0, 2);
                    x0.o oVarB = f0Var.b(1.0f, true);
                    oVar.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(x.i.f35176c, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
                    l0.e1 e1VarO2 = oVar.o();
                    t0.a aVarH2 = q1.v0.h(oVarB);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA2, hVar, oVar);
                    l0.p.V(e1VarO2, hVar2, oVar);
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar3);
                    }
                    l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
                    String strF = qf.c.f(R.string.gift_title, "Give Premium to a friend");
                    long j = of.k.f28742t;
                    i2 i2Var = d7.f24060a;
                    Integer num = 0;
                    x0.f fVar3 = fVar;
                    a7.b(strF, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24014h, oVar, 384, 0, 65530);
                    a7.b(qf.c.f(R.string.gift_text, "You get a code and send it to your friend"), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24017l, oVar, 384, 0, 65530);
                    l.c.w(oVar, false, true, false, false);
                    l.c.w(oVar, false, true, false, false);
                    a7.b(qf.c.f(R.string.gift_terms, "One-time payment · does not renew · for a friend, not for you"), null, of.k.f28729f, 0L, f2.s.D, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar.l(i2Var)).f24015i, oVar, 196992, 0, 65498);
                    l0.o oVar2 = oVar;
                    oVar2.W(780730039);
                    List list = i.f20983a;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : list) {
                        if (q1Var.f21090c.containsKey((String) obj4)) {
                            arrayList.add(obj4);
                        }
                    }
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        int i12 = i11 + 1;
                        String str2 = (String) arrayList.get(i11);
                        x.d dVar2 = x.i.f35174a;
                        x.f fVar4 = new x.f(f10);
                        oVar2.W(693286680);
                        q1.h0 h0VarA3 = x.a1.a(fVar4, fVar3, oVar2);
                        oVar2.W(-1323940314);
                        int i13 = oVar2.P;
                        l0.e1 e1VarO3 = oVar2.o();
                        s1.k.f31854y.getClass();
                        s1.i iVar2 = s1.j.f31843b;
                        t0.a aVarH3 = q1.v0.h(lVar);
                        oVar2.Z();
                        if (oVar2.O) {
                            oVar2.n(iVar2);
                        } else {
                            oVar2.l0();
                        }
                        l0.p.V(h0VarA3, s1.j.f31847f, oVar2);
                        l0.p.V(e1VarO3, s1.j.f31846e, oVar2);
                        s1.h hVar4 = s1.j.f31848g;
                        if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i13))) {
                            l.c.r(i13, oVar2, i13, hVar4);
                        }
                        Integer num2 = num;
                        l.c.v(oVar2, aVarH3, oVar2, num2, 2058660585);
                        ArrayList arrayList2 = arrayList;
                        num = num2;
                        l0.o oVar3 = oVar2;
                        x0.f fVar5 = fVar3;
                        a7.b(a.e(str2), f0Var.b(1.0f, true), of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).j, oVar3, 384, 0, 65528);
                        x0.o oVarA = t1.f0.A(lVar, "gift_buy_".concat(str2));
                        oVar3.W(-1633490746);
                        kg.c cVar3 = cVar2;
                        boolean zG = oVar3.g(cVar3) | oVar3.g(str2);
                        Object objM = oVar3.M();
                        if (zG || objM == l0.k.f26310a) {
                            z2 = false;
                            objM = new d(cVar3, str2, 0);
                            oVar3.i0(objM);
                        } else {
                            z2 = false;
                        }
                        oVar3.s(z2);
                        p1.u(q1Var, str2, true, oVarA, null, (kg.a) objM, oVar3, 384, 16);
                        oVar2 = oVar3;
                        l.c.w(oVar2, z2, true, z2, z2);
                        cVar2 = cVar3;
                        i11 = i12;
                        fVar3 = fVar5;
                        arrayList = arrayList2;
                    }
                    oVar2.s(false);
                    Context context = qf.c.f30553c;
                    if (context != null) {
                        try {
                            objI = context.getString(R.string.gift_note);
                        } catch (Throwable th2) {
                            objI = n5.i(th2);
                        }
                        if (objI instanceof vf.h) {
                            objI = null;
                        }
                        str = (String) objI;
                        if (str == null) {
                            str = "The code works once, for 12 months. If your friend already has one-time Premium (7 days or a gift), the days are added after it. Friends who pay for a Premium subscription cannot use it, so give it to someone else. Gift codes have no cash value and may not be resold.";
                        }
                    } else {
                        str = "The code works once, for 12 months. If your friend already has one-time Premium (7 days or a gift), the days are added after it. Friends who pay for a Premium subscription cannot use it, so give it to someone else. Gift codes have no cash value and may not be resold.";
                    }
                    a7.b(str, null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((c7) oVar2.l(d7.f24060a)).f24017l, oVar2, 384, 0, 65530);
                }
                break;
            case 1:
                q1 q1Var2 = this.f20909b;
                kg.c cVar4 = this.f20910c;
                y.c item = (y.c) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item, "$this$item");
                if ((iIntValue2 & 17) == 16 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    p1.a(q1Var2, cVar4, oVar4, 0);
                }
                break;
            default:
                q1 q1Var3 = this.f20909b;
                kg.c cVar5 = this.f20910c;
                y.c item2 = (y.c) obj;
                l0.o oVar5 = (l0.o) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(item2, "$this$item");
                if ((iIntValue3 & 17) == 16 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    oVar5.W(5004770);
                    boolean zG2 = oVar5.g(cVar5);
                    Object objM2 = oVar5.M();
                    if (zG2 || objM2 == l0.k.f26310a) {
                        objM2 = new bf.p(cVar5, 4);
                        oVar5.i0(objM2);
                    }
                    oVar5.s(false);
                    a.b(q1Var3, (kg.c) objM2, oVar5, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

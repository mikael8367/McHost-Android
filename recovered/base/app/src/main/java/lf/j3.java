package lf;

import androidx.compose.foundation.layout.LayoutWeightElement;
import cf.ge;
import cf.wd;
import cf.yd;
import com.fatfrog.mchost.R;
import java.text.NumberFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j3 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f27075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f27076c;

    public /* synthetic */ j3(int i4, Object obj, Object obj2) {
        this.f27074a = i4;
        this.f27076c = obj;
        this.f27075b = obj2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        boolean z2;
        boolean z8;
        boolean z10;
        switch (this.f27074a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(4);
                    ge geVar = (ge) this.f27076c;
                    l0.t0 t0Var = (l0.t0) this.f27075b;
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i4 = oVar.P;
                    l0.e1 e1VarO = oVar.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
                    oVar.Z();
                    if (oVar.O) {
                        oVar.n(iVar);
                    } else {
                        oVar.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    String str = geVar.f3804f;
                    String str2 = geVar.f3799a;
                    String str3 = geVar.f3801c;
                    String str4 = geVar.f3803e;
                    String str5 = NumberFormat.getIntegerInstance().format(Long.valueOf(geVar.f3805g));
                    kotlin.jvm.internal.m.e(str5, "format(...)");
                    String strB = qf.c.b(new Object[]{str4, str5}, R.string.t_9489df1988, "%1$s · %2$s downloads");
                    List list = ((gf.m) t0Var.getValue()).f22641m;
                    if (list == null || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = false;
                            } else if (kotlin.jvm.internal.m.a(((we.b) it.next()).f34972b, str2)) {
                                z2 = true;
                            }
                        }
                    } else {
                        z2 = false;
                    }
                    x.l0(str, str3, strB, z2, oVar, 0);
                    t3.b(geVar.f3807i, null, geVar.j, null, oVar, 0, 10);
                    Map map = yd.f5360a;
                    if (yd.a(str2, geVar.f3806h)) {
                        oVar.W(226234615);
                        z8 = false;
                        t3.a(null, oVar, 0);
                    } else {
                        z8 = false;
                        oVar.W(-1576641344);
                    }
                    oVar.s(z8);
                    j0.a7.b(x6.C(geVar.f3802d), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, oVar, 384, 3120, 120826);
                    l.c.w(oVar, false, true, false, false);
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.o oVarJ2 = androidx.compose.foundation.layout.a.j(x0.l.f35300a, 12);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(4);
                    cf.k0 k0Var = (cf.k0) this.f27076c;
                    l0.t0 t0Var2 = (l0.t0) this.f27075b;
                    oVar2.W(-483455358);
                    q1.h0 h0VarA2 = x.s.a(fVar2, x0.b.H, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO2 = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarJ2);
                    oVar2.Z();
                    if (oVar2.O) {
                        oVar2.n(iVar2);
                    } else {
                        oVar2.l0();
                    }
                    l0.p.V(h0VarA2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar2);
                    }
                    l.c.s(0, aVarH2, new l0.r1(oVar2), oVar2, 2058660585);
                    String str6 = k0Var.f4101h;
                    String str7 = k0Var.f4099f;
                    String str8 = k0Var.f4096c;
                    String str9 = NumberFormat.getIntegerInstance().format(Long.valueOf(k0Var.f4102i));
                    kotlin.jvm.internal.m.e(str9, "format(...)");
                    String strB2 = qf.c.b(new Object[]{str7, str9}, R.string.t_9489df1988, "%1$s · %2$s downloads");
                    List list2 = ((gf.m) t0Var2.getValue()).f22651w;
                    if (list2 == null || !list2.isEmpty()) {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                z10 = false;
                            } else if (((cf.i0) it2.next()).f3946a == k0Var.f4094a) {
                                z10 = true;
                            }
                        }
                    } else {
                        z10 = false;
                    }
                    x.l0(str6, str8, strB2, z10, oVar2, 0);
                    t3.b(wd.f5201d, null, null, null, oVar2, 6, 14);
                    j0.a7.b(x6.C(k0Var.f4098e), null, of.k.f28743u, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, oVar2, 384, 3120, 120826);
                    x.l(k0Var.f4096c, str7, k0Var.f4100g, k0Var.f4106n, false, false, oVar2, 0, 48);
                    l.c.w(oVar2, false, true, false, false);
                }
                return vf.r.f34459a;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarK = androidx.compose.foundation.layout.a.k(x0.l.f35300a, 14, 12);
                    x0.f fVar3 = x0.b.F;
                    xe.g gVar = (xe.g) this.f27076c;
                    Map map2 = (Map) this.f27075b;
                    oVar3.W(693286680);
                    q1.h0 h0VarA3 = x.a1.a(x.i.f35174a, fVar3, oVar3);
                    oVar3.W(-1323940314);
                    int i11 = oVar3.P;
                    l0.e1 e1VarO3 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarK);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    s1.h hVar3 = s1.j.f31847f;
                    l0.p.V(h0VarA3, hVar3, oVar3);
                    s1.h hVar4 = s1.j.f31846e;
                    l0.p.V(e1VarO3, hVar4, oVar3);
                    s1.h hVar5 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar3, i11, hVar5);
                    }
                    l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    oVar3.W(-483455358);
                    q1.h0 h0VarA4 = x.s.a(x.i.f35176c, x0.b.H, oVar3);
                    oVar3.W(-1323940314);
                    int i12 = oVar3.P;
                    l0.e1 e1VarO4 = oVar3.o();
                    t0.a aVarH4 = q1.v0.h(layoutWeightElement);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA4, hVar3, oVar3);
                    l0.p.V(e1VarO4, hVar4, oVar3);
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar3, i12, hVar5);
                    }
                    l.c.v(oVar3, aVarH4, oVar3, 0, 2058660585);
                    String str10 = gVar.f35955b;
                    l0.i2 i2Var = j0.d7.f24060a;
                    j0.a7.b(str10, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, ((j0.c7) oVar3.l(i2Var)).f24015i, oVar3, 384, 3072, 57338);
                    Integer num = (Integer) map2.get(gVar.f35954a);
                    String strB3 = qf.c.b(new Object[]{Integer.valueOf(num != null ? num.intValue() : 0)}, R.string.uh_restore_count, "Backups: %1$d");
                    a2.b0 b0Var = ((j0.c7) oVar3.l(i2Var)).f24017l;
                    long j = of.k.f28743u;
                    j0.a7.b(strB3, null, j, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, b0Var, oVar3, 384, 0, 65530);
                    oVar3.s(false);
                    oVar3.s(true);
                    oVar3.s(false);
                    oVar3.s(false);
                    of.f0.g(cf.n5.l(), null, null, j, oVar3, 3120, 4);
                    l.c.w(oVar3, false, true, false, false);
                }
                return vf.r.f34459a;
        }
    }
}

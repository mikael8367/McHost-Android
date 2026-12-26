package bf;

import cf.n5;
import com.fatfrog.mchost.R;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2669a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f2671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2673e;

    public /* synthetic */ q(cf.l0 l0Var, String str, boolean z2, boolean z8) {
        this.f2672d = l0Var;
        this.f2670b = z2;
        this.f2673e = str;
        this.f2671c = z8;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f2669a;
        final boolean z2 = this.f2671c;
        final boolean z8 = this.f2670b;
        vf.r rVar = vf.r.f34459a;
        Object obj3 = this.f2673e;
        Object obj4 = this.f2672d;
        switch (i4) {
            case 0:
                kg.a aVar = (kg.a) obj4;
                String str = (String) obj3;
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (z8) {
                        oVar.W(-1464976160);
                        of.f0.o(aVar, null, (z2 || sg.k.s0(str)) ? false : true, null, null, null, null, a.f2308h, oVar, 805306368, 506);
                    } else {
                        oVar.W(1830494618);
                    }
                    oVar.s(false);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                hf.a.f((xe.i) obj3, this.f2670b, this.f2671c, (kg.a) obj4, (l0.o) obj, l0.p.X(1));
                break;
            default:
                final cf.l0 l0Var = (cf.l0) obj4;
                final String str2 = (String) obj3;
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(8);
                    oVar2.W(-1224400529);
                    boolean zI = oVar2.i(l0Var) | oVar2.h(z8) | oVar2.g(str2) | oVar2.h(z2);
                    Object objM = oVar2.M();
                    if (zI || objM == l0.k.f26310a) {
                        objM = new kg.c() { // from class: lf.f3
                            @Override // kg.c
                            public final Object invoke(Object obj5) {
                                y.f LazyColumn = (y.f) obj5;
                                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                final cf.l0 l0Var2 = l0Var;
                                boolean z10 = z8;
                                String str3 = str2;
                                y.f.a(LazyColumn, null, new t0.a(546905190, new t0(l0Var2, z10, str3), true), 3);
                                cf.h0 h0Var = l0Var2.f4187b;
                                if (h0Var != null) {
                                    y.f.a(LazyColumn, null, new t0.a(-1959267752, new bf.l2(h0Var, 7), true), 3);
                                }
                                if (!l0Var2.f4188c.isEmpty()) {
                                    final int i10 = 0;
                                    y.f.a(LazyColumn, null, new t0.a(-1839147029, new kg.f() { // from class: lf.i3
                                        @Override // kg.f
                                        public final Object invoke(Object obj6, Object obj7, Object obj8) throws Throwable {
                                            switch (i10) {
                                                case 0:
                                                    y.c item = (y.c) obj6;
                                                    l0.o oVar3 = (l0.o) obj7;
                                                    int iIntValue = ((Integer) obj8).intValue();
                                                    kotlin.jvm.internal.m.f(item, "$this$item");
                                                    if ((iIntValue & 17) == 16 && oVar3.E()) {
                                                        oVar3.Q();
                                                    } else {
                                                        List list = l0Var2.f4188c;
                                                        oVar3.W(1849434622);
                                                        Object objM2 = oVar3.M();
                                                        if (objM2 == l0.k.f26310a) {
                                                            objM2 = new kf.e0(27);
                                                            oVar3.i0(objM2);
                                                        }
                                                        oVar3.s(false);
                                                        j0.a7.b(qf.c.b(new Object[]{wf.m.s0(list, null, null, null, (kg.c) objM2, 31)}, R.string.cf_requires, "Requires: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                                                        j0.a7.b(qf.c.f(R.string.cf_deps_auto, "Required plugins are installed automatically."), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                    }
                                                    break;
                                                default:
                                                    y.c item2 = (y.c) obj6;
                                                    l0.o oVar4 = (l0.o) obj7;
                                                    int iIntValue2 = ((Integer) obj8).intValue();
                                                    kotlin.jvm.internal.m.f(item2, "$this$item");
                                                    if ((iIntValue2 & 17) == 16 && oVar4.E()) {
                                                        oVar4.Q();
                                                    } else {
                                                        cf.k0 k0Var = l0Var2.f4186a;
                                                        x.l(k0Var.f4096c, k0Var.f4099f, k0Var.f4100g, k0Var.f4106n, false, false, oVar4, 0, 48);
                                                    }
                                                    break;
                                            }
                                            return vf.r.f34459a;
                                        }
                                    }, true), 3);
                                }
                                if (z2) {
                                    y.f.a(LazyColumn, null, q.V0, 3);
                                } else if (kotlin.jvm.internal.m.a(l0Var2.f4189d, "NO_RELEASE")) {
                                    y.f.a(LazyColumn, null, new t0.a(-1382390773, new ef.k0(str3, 15), true), 3);
                                }
                                final int i11 = 1;
                                y.f.a(LazyColumn, null, new t0.a(1766116239, new kg.f() { // from class: lf.i3
                                    @Override // kg.f
                                    public final Object invoke(Object obj6, Object obj7, Object obj8) throws Throwable {
                                        switch (i11) {
                                            case 0:
                                                y.c item = (y.c) obj6;
                                                l0.o oVar3 = (l0.o) obj7;
                                                int iIntValue = ((Integer) obj8).intValue();
                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                if ((iIntValue & 17) == 16 && oVar3.E()) {
                                                    oVar3.Q();
                                                } else {
                                                    List list = l0Var2.f4188c;
                                                    oVar3.W(1849434622);
                                                    Object objM2 = oVar3.M();
                                                    if (objM2 == l0.k.f26310a) {
                                                        objM2 = new kf.e0(27);
                                                        oVar3.i0(objM2);
                                                    }
                                                    oVar3.s(false);
                                                    j0.a7.b(qf.c.b(new Object[]{wf.m.s0(list, null, null, null, (kg.c) objM2, 31)}, R.string.cf_requires, "Requires: %1$s"), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar3, 0, 0, 131070);
                                                    j0.a7.b(qf.c.f(R.string.cf_deps_auto, "Required plugins are installed automatically."), null, of.k.f28729f, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar3.l(j0.d7.f24060a)).f24017l, oVar3, 384, 0, 65530);
                                                }
                                                break;
                                            default:
                                                y.c item2 = (y.c) obj6;
                                                l0.o oVar4 = (l0.o) obj7;
                                                int iIntValue2 = ((Integer) obj8).intValue();
                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                if ((iIntValue2 & 17) == 16 && oVar4.E()) {
                                                    oVar4.Q();
                                                } else {
                                                    cf.k0 k0Var = l0Var2.f4186a;
                                                    x.l(k0Var.f4096c, k0Var.f4099f, k0Var.f4100g, k0Var.f4106n, false, false, oVar4, 0, 48);
                                                }
                                                break;
                                        }
                                        return vf.r.f34459a;
                                    }
                                }, true), 3);
                                return vf.r.f34459a;
                            }
                        };
                        oVar2.i0(objM);
                    }
                    oVar2.s(false);
                    n5.a(null, null, null, false, fVar, null, null, false, (kg.c) objM, oVar2, 24576, 239);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ q(xe.i iVar, boolean z2, boolean z8, kg.a aVar, int i4) {
        this.f2673e = iVar;
        this.f2670b = z2;
        this.f2671c = z8;
        this.f2672d = aVar;
    }

    public /* synthetic */ q(boolean z2, kg.a aVar, boolean z8, String str) {
        this.f2670b = z2;
        this.f2672d = aVar;
        this.f2671c = z8;
        this.f2673e = str;
    }
}

package lf;

import android.content.Context;
import cf.al;
import cf.cc;
import cf.dc;
import cf.pj;
import cf.qj;
import cf.th;
import cf.u8;
import cf.uc;
import cf.x8;
import cf.zk;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j1 implements kg.f {
    public final /* synthetic */ l0.t0 C;
    public final /* synthetic */ kg.a D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ l0.h2 G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ Object I;
    public final /* synthetic */ Object J;
    public final /* synthetic */ Object K;
    public final /* synthetic */ Object L;
    public final /* synthetic */ Object M;
    public final /* synthetic */ Object N;
    public final /* synthetic */ Object O;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27067a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f27068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f27072f;

    public /* synthetic */ j1(zk zkVar, boolean z2, l0.t0 t0Var, l0.t0 t0Var2, l0.t0 t0Var3, l0.t0 t0Var4, l0.t0 t0Var5, l0.t0 t0Var6, kg.a aVar, l0.t0 t0Var7, l0.t0 t0Var8, l0.t0 t0Var9, l0.t0 t0Var10, l0.t0 t0Var11, l0.t0 t0Var12, l0.x0 x0Var, l0.t0 t0Var13, l0.t0 t0Var14) {
        this.E = zkVar;
        this.f27068b = z2;
        this.f27069c = t0Var;
        this.f27070d = t0Var2;
        this.f27071e = t0Var3;
        this.f27072f = t0Var4;
        this.C = t0Var5;
        this.F = t0Var6;
        this.D = aVar;
        this.G = t0Var7;
        this.H = t0Var8;
        this.I = t0Var9;
        this.J = t0Var10;
        this.K = t0Var11;
        this.L = t0Var12;
        this.M = x0Var;
        this.N = t0Var13;
        this.O = t0Var14;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0450  */
    /* JADX WARN: Code duplicated, block: B:105:0x0462  */
    /* JADX WARN: Code duplicated, block: B:114:0x052e  */
    /* JADX WARN: Code duplicated, block: B:117:0x057b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0586  */
    /* JADX WARN: Code duplicated, block: B:121:0x05af  */
    /* JADX WARN: Code duplicated, block: B:124:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:129:0x043c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0465 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x032f  */
    /* JADX WARN: Code duplicated, block: B:71:0x034d  */
    /* JADX WARN: Code duplicated, block: B:77:0x037d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0392  */
    /* JADX WARN: Code duplicated, block: B:83:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:91:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:93:0x0404  */
    /* JADX WARN: Code duplicated, block: B:96:0x0427  */
    /* JADX WARN: Code duplicated, block: B:98:0x0439  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v16 */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        y.v vVar;
        boolean z2;
        final l0.t0 t0Var;
        boolean zBooleanValue;
        final boolean z8;
        boolean zG;
        Object objM;
        List items;
        af.t2 t2Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        final cf.n7 n7Var;
        Object objA0;
        final List list;
        final l0.h2 h2Var;
        final kg.a aVar;
        final l0.t0 t0Var2;
        final l0.t0 t0Var3;
        boolean zG2;
        Object objM2;
        l0.t0 t0Var4;
        vf.g gVar;
        dc dcVar;
        boolean zG3;
        Object objM3;
        Object objH;
        boolean zG4;
        Object objM4;
        boolean zI;
        Object objM5;
        ?? r12;
        kg.a aVar2;
        l0.o oVar;
        kg.a aVar3;
        boolean z10;
        int i4 = this.f27067a;
        vf.r rVar = vf.r.f34459a;
        Object obj4 = l0.k.f26310a;
        Object obj5 = this.O;
        Object obj6 = this.N;
        Object obj7 = this.M;
        Object obj8 = this.L;
        Object obj9 = this.K;
        Object obj10 = this.J;
        Object obj11 = this.I;
        Object obj12 = this.H;
        Object obj13 = this.F;
        Object obj14 = this.E;
        switch (i4) {
            case 0:
                final gf.l lVar = (gf.l) obj14;
                y.v vVar2 = (y.v) obj13;
                final t1.r0 r0Var = (t1.r0) obj12;
                final gf.z zVar = (gf.z) obj11;
                final Map map = (Map) obj10;
                final kg.e eVar = (kg.e) obj9;
                final e.h hVar = (e.h) obj7;
                final kg.e eVar2 = (kg.e) obj8;
                final String str = (String) obj6;
                cf.n7 n7Var2 = (cf.n7) obj5;
                x.t0 padding = (x.t0) obj;
                l0.o oVar2 = (l0.o) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(padding, "padding");
                if ((((iIntValue & 6) == 0 ? iIntValue | (oVar2.g(padding) ? 4 : 2) : iIntValue) & 19) == 18 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    final l0.t0 t0Var5 = this.f27070d;
                    if (((gf.j) t0Var5.getValue()).f22489a.f3344g) {
                        vVar = vVar2;
                        z2 = ((gf.j) t0Var5.getValue()).f22490b != u8.f4992b;
                        t0Var = this.f27069c;
                        zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                        z8 = this.f27068b;
                        if (zBooleanValue) {
                            oVar2.W(-1435220036);
                            oVar2.W(5004770);
                            zG4 = oVar2.g(t0Var);
                            objM4 = oVar2.M();
                            if (zG4 || objM4 == obj4) {
                                objM4 = new c(t0Var, 7);
                                oVar2.i0(objM4);
                            }
                            kg.a aVar4 = (kg.a) objM4;
                            oVar2.s(false);
                            oVar2.W(-1633490746);
                            zI = oVar2.i(lVar) | oVar2.g(t0Var5);
                            objM5 = oVar2.M();
                            if (!zI || objM5 == obj4) {
                                r12 = 0;
                                objM5 = new s0(lVar, t0Var5, 0);
                                oVar2.i0(objM5);
                            } else {
                                r12 = 0;
                            }
                            aVar2 = (kg.a) objM5;
                            oVar2.s(r12);
                            if (!z8) {
                                aVar2 = null;
                            }
                            x.f(aVar4, aVar2, t0.f.b(oVar2, -1789751715, new t0(r12, lVar, t0Var5, z2)), oVar2, 384);
                            oVar2.s(false);
                        } else {
                            hVar = hVar;
                            eVar = eVar;
                            oVar2.W(-1539835027);
                            oVar2.s(false);
                        }
                        List list2 = ((gf.j) t0Var5.getValue()).f22491c;
                        String str2 = ((gf.j) t0Var5.getValue()).f22489a.f3338a;
                        oVar2.W(-1633490746);
                        zG = oVar2.g(list2) | oVar2.g(str2);
                        objM = oVar2.M();
                        if (!zG || objM == obj4) {
                            if (sg.k.s0(((gf.j) t0Var5.getValue()).f22489a.f3338a)) {
                                items = ((gf.j) t0Var5.getValue()).f22491c;
                                t2Var = new af.t2(22, n7Var2, map);
                                kotlin.jvm.internal.m.f(items, "items");
                                arrayList = new ArrayList();
                                for (Object obj15 : items) {
                                    List list3 = items;
                                    if (!((Boolean) t2Var.invoke(obj15)).booleanValue()) {
                                        arrayList.add(obj15);
                                    }
                                    items = list3;
                                }
                                List list4 = items;
                                arrayList2 = new ArrayList();
                                for (Object obj16 : list4) {
                                    cf.n7 n7Var3 = n7Var2;
                                    if (((Boolean) t2Var.invoke(obj16)).booleanValue()) {
                                        arrayList2.add(obj16);
                                    }
                                    n7Var2 = n7Var3;
                                }
                                n7Var = n7Var2;
                                objA0 = wf.m.A0(arrayList2, arrayList);
                            } else {
                                objA0 = ((gf.j) t0Var5.getValue()).f22491c;
                                n7Var = n7Var2;
                            }
                            objM = objA0;
                            oVar2.i0(objM);
                        } else {
                            n7Var = n7Var2;
                        }
                        list = (List) objM;
                        oVar2.s(false);
                        x0.o oVarL = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.d(1.0f), padding), 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                        x.d dVar = x.i.f35174a;
                        x.f fVar = new x.f(12);
                        x.u0 u0VarB = androidx.compose.foundation.layout.a.b(24);
                        oVar2.W(-1224400529);
                        boolean zG5 = oVar2.g(t0Var5);
                        h2Var = this.G;
                        boolean zG6 = zG5 | oVar2.g(h2Var) | oVar2.i(r0Var) | oVar2.i(zVar) | oVar2.i(lVar);
                        aVar = this.D;
                        boolean zG7 = zG6 | oVar2.g(aVar) | oVar2.h(z8) | oVar2.g(t0Var) | oVar2.h(z2) | oVar2.i(list) | oVar2.i(map);
                        t0Var2 = this.f27071e;
                        boolean zG8 = zG7 | oVar2.g(t0Var2) | oVar2.g(eVar);
                        t0Var3 = this.f27072f;
                        zG2 = zG8 | oVar2.g(t0Var3) | oVar2.i(hVar) | oVar2.g(eVar2) | oVar2.g(str);
                        objM2 = oVar2.M();
                        if (zG2 || objM2 == obj4) {
                            final boolean z11 = z2;
                            objM2 = new kg.c() { // from class: lf.u0
                                @Override // kg.c
                                public final Object invoke(Object obj17) {
                                    Long lC0;
                                    int i10;
                                    String str3;
                                    int i11;
                                    int i12;
                                    boolean z12;
                                    String str4;
                                    Integer num;
                                    String str5;
                                    y.f LazyColumn = (y.f) obj17;
                                    kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                    final l0.t0 t0Var6 = t0Var5;
                                    String str6 = ((gf.j) t0Var6.getValue()).f22493e;
                                    final int i13 = 3;
                                    final int i14 = 1;
                                    if (str6 != null) {
                                        y.f.a(LazyColumn, null, new t0.a(-1878732183, new ef.k0(str6, 5), true), 3);
                                    }
                                    String str7 = ((gf.j) t0Var6.getValue()).f22499l;
                                    uc ucVar = str7 != null ? (uc) ((Map) h2Var.getValue()).get(str7) : null;
                                    String str8 = ((gf.j) t0Var6.getValue()).f22499l;
                                    final gf.l lVar2 = lVar;
                                    gf.z zVar2 = zVar;
                                    t1.r0 r0Var2 = r0Var;
                                    if (str8 != null) {
                                        y.f.a(LazyColumn, null, new t0.a(-2081951260, new z0(ucVar, zVar2, t0Var6, lVar2, aVar, r0Var2, 0), true), 3);
                                    } else {
                                        cc ccVar = ((gf.j) t0Var6.getValue()).f22496h;
                                        cf.n7 n7Var4 = n7Var;
                                        Map map2 = map;
                                        if (ccVar == null) {
                                            y.f.a(LazyColumn, null, new t0.a(-525023603, new a1(lVar2, t0Var6, z8, t0Var), true), 3);
                                            if (lVar2.f22539f && ((gf.j) t0Var6.getValue()).f22490b != u8.f4992b) {
                                                y.f.a(LazyColumn, null, new t0.a(-1695836056, new kg.f() { // from class: lf.w0
                                                    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        String str9;
                                                        Object objI;
                                                        switch (i14) {
                                                            case 0:
                                                                gf.l lVar3 = lVar2;
                                                                l0.t0 t0Var7 = t0Var6;
                                                                y.c item = (y.c) obj18;
                                                                l0.o oVar3 = (l0.o) obj19;
                                                                int iIntValue2 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                                    oVar3.Q();
                                                                } else {
                                                                    oVar3.W(-1633490746);
                                                                    boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                    Object objM6 = oVar3.M();
                                                                    if (zI2 || objM6 == l0.k.f26310a) {
                                                                        objM6 = new s0(lVar3, t0Var7, 1);
                                                                        oVar3.i0(objM6);
                                                                    }
                                                                    oVar3.s(false);
                                                                    of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                                }
                                                                break;
                                                            case 1:
                                                                gf.l lVar4 = lVar2;
                                                                l0.t0 t0Var8 = t0Var6;
                                                                y.c item2 = (y.c) obj18;
                                                                l0.o oVar4 = (l0.o) obj19;
                                                                int iIntValue3 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                                    oVar4.Q();
                                                                } else {
                                                                    boolean z13 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                    oVar4.W(5004770);
                                                                    boolean zI3 = oVar4.i(lVar4);
                                                                    Object objM7 = oVar4.M();
                                                                    if (zI3 || objM7 == l0.k.f26310a) {
                                                                        df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                        oVar4.i0(y1Var);
                                                                        objM7 = y1Var;
                                                                    }
                                                                    oVar4.s(false);
                                                                    x.G0(z13, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                                }
                                                                break;
                                                            case 2:
                                                                gf.l lVar5 = lVar2;
                                                                l0.t0 t0Var9 = t0Var6;
                                                                y.c item3 = (y.c) obj18;
                                                                l0.o oVar5 = (l0.o) obj19;
                                                                int iIntValue4 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item3, "$this$item");
                                                                if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                                    oVar5.Q();
                                                                } else {
                                                                    qf.a1.c(0, oVar5);
                                                                    oVar5.W(-1633490746);
                                                                    boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                    Object objM8 = oVar5.M();
                                                                    if (zI4 || objM8 == l0.k.f26310a) {
                                                                        objM8 = new s0(lVar5, t0Var9, 2);
                                                                        oVar5.i0(objM8);
                                                                    }
                                                                    oVar5.s(false);
                                                                    of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                                }
                                                                break;
                                                            default:
                                                                gf.l lVar6 = lVar2;
                                                                l0.t0 t0Var10 = t0Var6;
                                                                y.c item4 = (y.c) obj18;
                                                                l0.o oVar6 = (l0.o) obj19;
                                                                int iIntValue5 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item4, "$this$item");
                                                                if ((iIntValue5 & 17) == 16 && oVar6.E()) {
                                                                    oVar6.Q();
                                                                } else {
                                                                    int i15 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                    int i16 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                    int i17 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                    boolean z14 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                    Context context = qf.c.f30553c;
                                                                    if (context != null) {
                                                                        try {
                                                                            objI = context.getString(R.string.t_2a652ab1d9);
                                                                        } catch (Throwable th2) {
                                                                            objI = cf.n5.i(th2);
                                                                        }
                                                                        if (objI instanceof vf.h) {
                                                                            objI = null;
                                                                        }
                                                                        str9 = (String) objI;
                                                                        if (str9 == null) {
                                                                            str9 = "Modpacks";
                                                                        }
                                                                    } else {
                                                                        str9 = "Modpacks";
                                                                    }
                                                                    String str10 = str9;
                                                                    oVar6.W(-1633490746);
                                                                    boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                    Object objM9 = oVar6.M();
                                                                    if (zI5 || objM9 == l0.k.f26310a) {
                                                                        objM9 = new c1(lVar6, t0Var10, 4);
                                                                        oVar6.i0(objM9);
                                                                    }
                                                                    oVar6.s(false);
                                                                    x.g(i15, i16, i17, z14, str10, (kg.c) objM9, oVar6, 0, 0);
                                                                }
                                                                break;
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, true), 3);
                                            }
                                            if (((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                                y.f.a(LazyColumn, null, q.R, 3);
                                            }
                                            if (((gf.j) t0Var6.getValue()).f22492d && !((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                                y.f.a(LazyColumn, null, q.S, 3);
                                            }
                                            if (!((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty() && ((gf.j) t0Var6.getValue()).f22493e == null) {
                                                y.f.a(LazyColumn, null, new t0.a(-1970869663, new gf.w2(z11, t0Var6, 1), true), 3);
                                            }
                                            if (((gf.j) t0Var6.getValue()).f22493e != null) {
                                                final int i15 = 2;
                                                y.f.a(LazyColumn, null, new t0.a(-2109655070, new kg.f() { // from class: lf.w0
                                                    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        String str9;
                                                        Object objI;
                                                        switch (i15) {
                                                            case 0:
                                                                gf.l lVar3 = lVar2;
                                                                l0.t0 t0Var7 = t0Var6;
                                                                y.c item = (y.c) obj18;
                                                                l0.o oVar3 = (l0.o) obj19;
                                                                int iIntValue2 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                                    oVar3.Q();
                                                                } else {
                                                                    oVar3.W(-1633490746);
                                                                    boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                    Object objM6 = oVar3.M();
                                                                    if (zI2 || objM6 == l0.k.f26310a) {
                                                                        objM6 = new s0(lVar3, t0Var7, 1);
                                                                        oVar3.i0(objM6);
                                                                    }
                                                                    oVar3.s(false);
                                                                    of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                                }
                                                                break;
                                                            case 1:
                                                                gf.l lVar4 = lVar2;
                                                                l0.t0 t0Var8 = t0Var6;
                                                                y.c item2 = (y.c) obj18;
                                                                l0.o oVar4 = (l0.o) obj19;
                                                                int iIntValue3 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                                    oVar4.Q();
                                                                } else {
                                                                    boolean z13 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                    oVar4.W(5004770);
                                                                    boolean zI3 = oVar4.i(lVar4);
                                                                    Object objM7 = oVar4.M();
                                                                    if (zI3 || objM7 == l0.k.f26310a) {
                                                                        df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                        oVar4.i0(y1Var);
                                                                        objM7 = y1Var;
                                                                    }
                                                                    oVar4.s(false);
                                                                    x.G0(z13, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                                }
                                                                break;
                                                            case 2:
                                                                gf.l lVar5 = lVar2;
                                                                l0.t0 t0Var9 = t0Var6;
                                                                y.c item3 = (y.c) obj18;
                                                                l0.o oVar5 = (l0.o) obj19;
                                                                int iIntValue4 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item3, "$this$item");
                                                                if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                                    oVar5.Q();
                                                                } else {
                                                                    qf.a1.c(0, oVar5);
                                                                    oVar5.W(-1633490746);
                                                                    boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                    Object objM8 = oVar5.M();
                                                                    if (zI4 || objM8 == l0.k.f26310a) {
                                                                        objM8 = new s0(lVar5, t0Var9, 2);
                                                                        oVar5.i0(objM8);
                                                                    }
                                                                    oVar5.s(false);
                                                                    of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                                }
                                                                break;
                                                            default:
                                                                gf.l lVar6 = lVar2;
                                                                l0.t0 t0Var10 = t0Var6;
                                                                y.c item4 = (y.c) obj18;
                                                                l0.o oVar6 = (l0.o) obj19;
                                                                int iIntValue5 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item4, "$this$item");
                                                                if ((iIntValue5 & 17) == 16 && oVar6.E()) {
                                                                    oVar6.Q();
                                                                } else {
                                                                    int i16 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                    int i17 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                    int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                    boolean z14 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                    Context context = qf.c.f30553c;
                                                                    if (context != null) {
                                                                        try {
                                                                            objI = context.getString(R.string.t_2a652ab1d9);
                                                                        } catch (Throwable th2) {
                                                                            objI = cf.n5.i(th2);
                                                                        }
                                                                        if (objI instanceof vf.h) {
                                                                            objI = null;
                                                                        }
                                                                        str9 = (String) objI;
                                                                        if (str9 == null) {
                                                                            str9 = "Modpacks";
                                                                        }
                                                                    } else {
                                                                        str9 = "Modpacks";
                                                                    }
                                                                    String str10 = str9;
                                                                    oVar6.W(-1633490746);
                                                                    boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                    Object objM9 = oVar6.M();
                                                                    if (zI5 || objM9 == l0.k.f26310a) {
                                                                        objM9 = new c1(lVar6, t0Var10, 4);
                                                                        oVar6.i0(objM9);
                                                                    }
                                                                    oVar6.s(false);
                                                                    x.g(i16, i17, i18, z14, str10, (kg.c) objM9, oVar6, 0, 0);
                                                                }
                                                                break;
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, true), 3);
                                            }
                                            kf.e0 e0Var = new kf.e0(4);
                                            List list5 = list;
                                            LazyColumn.b(list5.size(), new af.x1(25, e0Var, list5), new af.a2(10, list5), new t0.a(-632812321, new bf.d3(list5, lVar2, map2, n7Var4, 2), true));
                                            y.f.a(LazyColumn, null, new t0.a(-1823963068, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str9;
                                                    Object objI;
                                                    switch (i13) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue2 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z13 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z13, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i16 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i17 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z14 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str9 = (String) objI;
                                                                    if (str9 == null) {
                                                                        str9 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str9 = "Modpacks";
                                                                }
                                                                String str10 = str9;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i16, i17, i18, z14, str10, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        } else {
                                            final cc ccVar2 = ((gf.j) t0Var6.getValue()).f22496h;
                                            kotlin.jvm.internal.m.c(ccVar2);
                                            boolean z13 = ccVar2.f3407l;
                                            String str9 = ccVar2.f3406k;
                                            List list6 = ccVar2.f3402f;
                                            if (list6 != null && list6.isEmpty()) {
                                                str9 = null;
                                                break;
                                            }
                                            Iterator it = list6.iterator();
                                            do {
                                                if (!it.hasNext()) {
                                                    str9 = null;
                                                    break;
                                                }
                                            } while (((qj) it.next()).f4717a != u8.f4991a);
                                            y.f.a(LazyColumn, null, new t0.a(-755076563, new kg.f() { // from class: lf.y0
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    switch (i14) {
                                                        case 0:
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue2 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                cc ccVar3 = ccVar2;
                                                                x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                            }
                                                            break;
                                                        default:
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                            if (str9 != null) {
                                                y.f.a(LazyColumn, null, new t0.a(1258711432, new af.t0(4, ccVar2, str9), true), 3);
                                            }
                                            final x8 x8VarV = x.V(map2, ccVar2);
                                            dc dcVar2 = (dc) wf.m.m0(((gf.j) t0Var6.getValue()).f22497i);
                                            if (dcVar2 == null || (str5 = dcVar2.f3521b) == null || (lC0 = sg.r.c0(str5)) == null) {
                                                String str10 = ccVar2.f3409n;
                                                lC0 = str10 != null ? sg.r.c0(str10) : null;
                                            }
                                            int[] iArr = cf.o7.f4494a;
                                            cf.m7 m7VarC = cf.o7.c(x8VarV, n7Var4.f4409a, lC0);
                                            cf.x7 x7VarE = cf.o7.e(x8VarV, n7Var4);
                                            if (m7VarC.f4309a != cf.l7.f4215f) {
                                                y.f.a(LazyColumn, null, new t0.a(-585812993, new bf.l2(m7VarC, 6), true), 3);
                                            }
                                            if (x8VarV == null || (num = x8VarV.j) == null) {
                                                i10 = 3;
                                                str3 = null;
                                            } else {
                                                final int iIntValue2 = num.intValue();
                                                i10 = 3;
                                                str3 = null;
                                                y.f.a(LazyColumn, null, new t0.a(-1712146684, new kg.f() { // from class: lf.v0
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        y.c item = (y.c) obj18;
                                                        l0.o oVar3 = (l0.o) obj19;
                                                        int iIntValue3 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                            oVar3.Q();
                                                        } else {
                                                            x.e0(iIntValue2, 0, x8VarV.f5262k, oVar3);
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, true), 3);
                                            }
                                            if (str9 != null && !z13) {
                                                y.f.a(LazyColumn, str3, q.U, i10);
                                            }
                                            if (((gf.j) t0Var6.getValue()).f22498k) {
                                                y.f.a(LazyColumn, str3, q.V, i10);
                                            }
                                            final int i16 = 0;
                                            if (((gf.j) t0Var6.getValue()).f22493e != null && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                                y.f.a(LazyColumn, null, new t0.a(-1279601150, new kg.f() { // from class: lf.w0
                                                    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        String str11;
                                                        Object objI;
                                                        switch (i16) {
                                                            case 0:
                                                                gf.l lVar3 = lVar2;
                                                                l0.t0 t0Var7 = t0Var6;
                                                                y.c item = (y.c) obj18;
                                                                l0.o oVar3 = (l0.o) obj19;
                                                                int iIntValue3 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                    oVar3.Q();
                                                                } else {
                                                                    oVar3.W(-1633490746);
                                                                    boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                    Object objM6 = oVar3.M();
                                                                    if (zI2 || objM6 == l0.k.f26310a) {
                                                                        objM6 = new s0(lVar3, t0Var7, 1);
                                                                        oVar3.i0(objM6);
                                                                    }
                                                                    oVar3.s(false);
                                                                    of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                                }
                                                                break;
                                                            case 1:
                                                                gf.l lVar4 = lVar2;
                                                                l0.t0 t0Var8 = t0Var6;
                                                                y.c item2 = (y.c) obj18;
                                                                l0.o oVar4 = (l0.o) obj19;
                                                                int iIntValue4 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                    oVar4.Q();
                                                                } else {
                                                                    boolean z14 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                    oVar4.W(5004770);
                                                                    boolean zI3 = oVar4.i(lVar4);
                                                                    Object objM7 = oVar4.M();
                                                                    if (zI3 || objM7 == l0.k.f26310a) {
                                                                        df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                        oVar4.i0(y1Var);
                                                                        objM7 = y1Var;
                                                                    }
                                                                    oVar4.s(false);
                                                                    x.G0(z14, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                                }
                                                                break;
                                                            case 2:
                                                                gf.l lVar5 = lVar2;
                                                                l0.t0 t0Var9 = t0Var6;
                                                                y.c item3 = (y.c) obj18;
                                                                l0.o oVar5 = (l0.o) obj19;
                                                                int iIntValue5 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item3, "$this$item");
                                                                if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                    oVar5.Q();
                                                                } else {
                                                                    qf.a1.c(0, oVar5);
                                                                    oVar5.W(-1633490746);
                                                                    boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                    Object objM8 = oVar5.M();
                                                                    if (zI4 || objM8 == l0.k.f26310a) {
                                                                        objM8 = new s0(lVar5, t0Var9, 2);
                                                                        oVar5.i0(objM8);
                                                                    }
                                                                    oVar5.s(false);
                                                                    of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                                }
                                                                break;
                                                            default:
                                                                gf.l lVar6 = lVar2;
                                                                l0.t0 t0Var10 = t0Var6;
                                                                y.c item4 = (y.c) obj18;
                                                                l0.o oVar6 = (l0.o) obj19;
                                                                int iIntValue6 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item4, "$this$item");
                                                                if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                    oVar6.Q();
                                                                } else {
                                                                    int i17 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                    int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                    int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                    boolean z15 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                    Context context = qf.c.f30553c;
                                                                    if (context != null) {
                                                                        try {
                                                                            objI = context.getString(R.string.t_2a652ab1d9);
                                                                        } catch (Throwable th2) {
                                                                            objI = cf.n5.i(th2);
                                                                        }
                                                                        if (objI instanceof vf.h) {
                                                                            objI = null;
                                                                        }
                                                                        str11 = (String) objI;
                                                                        if (str11 == null) {
                                                                            str11 = "Modpacks";
                                                                        }
                                                                    } else {
                                                                        str11 = "Modpacks";
                                                                    }
                                                                    String str12 = str11;
                                                                    oVar6.W(-1633490746);
                                                                    boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                    Object objM9 = oVar6.M();
                                                                    if (zI5 || objM9 == l0.k.f26310a) {
                                                                        objM9 = new c1(lVar6, t0Var10, 4);
                                                                        oVar6.i0(objM9);
                                                                    }
                                                                    oVar6.s(false);
                                                                    x.g(i17, i18, i19, z15, str12, (kg.c) objM9, oVar6, 0, 0);
                                                                }
                                                                break;
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, true), 3);
                                            }
                                            if (!((gf.j) t0Var6.getValue()).f22498k && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                                y.f.a(LazyColumn, null, new t0.a(-1510863869, new ef.k0(str9, 6), true), 3);
                                            }
                                            String str11 = (String) t0Var2.getValue();
                                            if (str11 != null) {
                                                i11 = 3;
                                                y.f.a(LazyColumn, null, new t0.a(-311758268, new ef.k0(str11, 7), true), 3);
                                            } else {
                                                i11 = 3;
                                            }
                                            List list7 = ((gf.j) t0Var6.getValue()).f22497i;
                                            String str12 = str9;
                                            LazyColumn.b(list7.size(), new af.x1(26, new kf.e0(i11), list7), new af.a2(11, list7), new t0.a(-632812321, new af.z1(list7, x8VarV, str12, n7Var4, x7VarE, eVar, t0Var6), true));
                                            if (((gf.j) t0Var6.getValue()).j != null) {
                                                boolean z14 = (str12 == null || z13) ? false : true;
                                                if (z14) {
                                                    x0 x0Var = new x0(r0Var2, str12, t0Var6, hVar, 0);
                                                    str12 = str12;
                                                    z12 = true;
                                                    t0.a aVar5 = new t0.a(2087865176, x0Var, true);
                                                    i12 = 3;
                                                    str4 = null;
                                                    y.f.a(LazyColumn, null, aVar5, 3);
                                                } else {
                                                    i12 = 3;
                                                    z12 = true;
                                                    str4 = null;
                                                }
                                                if (str12 != null) {
                                                    final int i17 = 0;
                                                    y.f.a(LazyColumn, str4, new t0.a(1712031705, new kg.f() { // from class: lf.y0
                                                        @Override // kg.f
                                                        public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                            switch (i17) {
                                                                case 0:
                                                                    y.c item = (y.c) obj18;
                                                                    l0.o oVar3 = (l0.o) obj19;
                                                                    int iIntValue3 = ((Integer) obj20).intValue();
                                                                    kotlin.jvm.internal.m.f(item, "$this$item");
                                                                    if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                        oVar3.Q();
                                                                    } else {
                                                                        cc ccVar3 = ccVar2;
                                                                        x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                                    }
                                                                    break;
                                                                default:
                                                                    y.c item2 = (y.c) obj18;
                                                                    l0.o oVar4 = (l0.o) obj19;
                                                                    int iIntValue4 = ((Integer) obj20).intValue();
                                                                    kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                    if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                        oVar4.Q();
                                                                    } else {
                                                                        j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                                    }
                                                                    break;
                                                            }
                                                            return vf.r.f34459a;
                                                        }
                                                    }, z12), i12);
                                                }
                                                if (z14) {
                                                    y.f.a(LazyColumn, null, new t0.a(1336198234, new af.n0(eVar2, t0Var3, lVar2, zVar2, str, ccVar2, t0Var6, x8VarV, n7Var4, x7VarE), z12), 3);
                                                }
                                            }
                                        }
                                    }
                                    return vf.r.f34459a;
                                }
                            };
                            oVar2.i0(objM2);
                        }
                        oVar2.s(false);
                        cf.n5.a(oVarL, vVar, u0VarB, false, fVar, null, null, false, (kg.c) objM2, oVar2, 24960, 232);
                        t0Var4 = this.C;
                        gVar = (vf.g) t0Var4.getValue();
                        if (gVar == null) {
                            oVar2.W(-1524679717);
                            oVar2.s(false);
                        } else {
                            oVar2.W(-1524679716);
                            dcVar = (dc) gVar.f34445a;
                            cf.m7 m7Var = (cf.m7) gVar.f34446b;
                            int i10 = n7Var.f4409a;
                            oVar2.W(-1746271574);
                            zG3 = oVar2.g(eVar) | oVar2.i(dcVar);
                            objM3 = oVar2.M();
                            if (zG3 || objM3 == obj4) {
                                objM3 = new af.r0(eVar, dcVar, t0Var4, 22);
                                oVar2.i0(objM3);
                            }
                            kg.a aVar5 = (kg.a) objM3;
                            objH = com.google.android.recaptcha.internal.a.h(5004770, oVar2, false);
                            if (objH == obj4) {
                                objH = new c(t0Var4, 8);
                                oVar2.i0(objH);
                            }
                            oVar2.s(false);
                            x.I0(m7Var, i10, aVar5, (kg.a) objH, oVar2, 3120);
                            oVar2.s(false);
                        }
                    } else {
                        vVar = vVar2;
                    }
                    t0Var = this.f27069c;
                    zBooleanValue = ((Boolean) t0Var.getValue()).booleanValue();
                    z8 = this.f27068b;
                    if (zBooleanValue) {
                        oVar2.W(-1435220036);
                        oVar2.W(5004770);
                        zG4 = oVar2.g(t0Var);
                        objM4 = oVar2.M();
                        if (zG4) {
                            objM4 = new c(t0Var, 7);
                            oVar2.i0(objM4);
                        } else {
                            objM4 = new c(t0Var, 7);
                            oVar2.i0(objM4);
                        }
                        kg.a aVar6 = (kg.a) objM4;
                        oVar2.s(false);
                        oVar2.W(-1633490746);
                        zI = oVar2.i(lVar) | oVar2.g(t0Var5);
                        objM5 = oVar2.M();
                        if (zI) {
                            r12 = 0;
                            objM5 = new s0(lVar, t0Var5, 0);
                            oVar2.i0(objM5);
                        } else {
                            r12 = 0;
                            objM5 = new s0(lVar, t0Var5, 0);
                            oVar2.i0(objM5);
                        }
                        aVar2 = (kg.a) objM5;
                        oVar2.s(r12);
                        if (!z8) {
                            aVar2 = null;
                        }
                        x.f(aVar6, aVar2, t0.f.b(oVar2, -1789751715, new t0(r12, lVar, t0Var5, z2)), oVar2, 384);
                        oVar2.s(false);
                    } else {
                        hVar = hVar;
                        eVar = eVar;
                        oVar2.W(-1539835027);
                        oVar2.s(false);
                    }
                    List list5 = ((gf.j) t0Var5.getValue()).f22491c;
                    String str3 = ((gf.j) t0Var5.getValue()).f22489a.f3338a;
                    oVar2.W(-1633490746);
                    zG = oVar2.g(list5) | oVar2.g(str3);
                    objM = oVar2.M();
                    if (zG) {
                        if (sg.k.s0(((gf.j) t0Var5.getValue()).f22489a.f3338a)) {
                            objA0 = ((gf.j) t0Var5.getValue()).f22491c;
                            n7Var = n7Var2;
                        } else {
                            items = ((gf.j) t0Var5.getValue()).f22491c;
                            t2Var = new af.t2(22, n7Var2, map);
                            kotlin.jvm.internal.m.f(items, "items");
                            arrayList = new ArrayList();
                            while (r12.hasNext()) {
                                List list6 = items;
                                if (!((Boolean) t2Var.invoke(obj15)).booleanValue()) {
                                    arrayList.add(obj15);
                                }
                                items = list6;
                            }
                            List list7 = items;
                            arrayList2 = new ArrayList();
                            while (r12.hasNext()) {
                                cf.n7 n7Var4 = n7Var2;
                                if (((Boolean) t2Var.invoke(obj16)).booleanValue()) {
                                    arrayList2.add(obj16);
                                }
                                n7Var2 = n7Var4;
                            }
                            n7Var = n7Var2;
                            objA0 = wf.m.A0(arrayList2, arrayList);
                        }
                        objM = objA0;
                        oVar2.i0(objM);
                    } else {
                        if (sg.k.s0(((gf.j) t0Var5.getValue()).f22489a.f3338a)) {
                            objA0 = ((gf.j) t0Var5.getValue()).f22491c;
                            n7Var = n7Var2;
                        } else {
                            items = ((gf.j) t0Var5.getValue()).f22491c;
                            t2Var = new af.t2(22, n7Var2, map);
                            kotlin.jvm.internal.m.f(items, "items");
                            arrayList = new ArrayList();
                            while (r12.hasNext()) {
                                List list8 = items;
                                if (!((Boolean) t2Var.invoke(obj15)).booleanValue()) {
                                    arrayList.add(obj15);
                                }
                                items = list8;
                            }
                            List list9 = items;
                            arrayList2 = new ArrayList();
                            while (r12.hasNext()) {
                                cf.n7 n7Var5 = n7Var2;
                                if (((Boolean) t2Var.invoke(obj16)).booleanValue()) {
                                    arrayList2.add(obj16);
                                }
                                n7Var2 = n7Var5;
                            }
                            n7Var = n7Var2;
                            objA0 = wf.m.A0(arrayList2, arrayList);
                        }
                        objM = objA0;
                        oVar2.i0(objM);
                    }
                    list = (List) objM;
                    oVar2.s(false);
                    x0.o oVarL2 = androidx.compose.foundation.layout.a.l(androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.d(1.0f), padding), 16, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    x.d dVar2 = x.i.f35174a;
                    x.f fVar2 = new x.f(12);
                    x.u0 u0VarB2 = androidx.compose.foundation.layout.a.b(24);
                    oVar2.W(-1224400529);
                    boolean zG9 = oVar2.g(t0Var5);
                    h2Var = this.G;
                    boolean zG10 = zG9 | oVar2.g(h2Var) | oVar2.i(r0Var) | oVar2.i(zVar) | oVar2.i(lVar);
                    aVar = this.D;
                    boolean zG11 = zG10 | oVar2.g(aVar) | oVar2.h(z8) | oVar2.g(t0Var) | oVar2.h(z2) | oVar2.i(list) | oVar2.i(map);
                    t0Var2 = this.f27071e;
                    boolean zG12 = zG11 | oVar2.g(t0Var2) | oVar2.g(eVar);
                    t0Var3 = this.f27072f;
                    zG2 = zG12 | oVar2.g(t0Var3) | oVar2.i(hVar) | oVar2.g(eVar2) | oVar2.g(str);
                    objM2 = oVar2.M();
                    if (zG2) {
                        final boolean z12 = z2;
                        objM2 = new kg.c() { // from class: lf.u0
                            @Override // kg.c
                            public final Object invoke(Object obj17) {
                                Long lC0;
                                int i11;
                                String str4;
                                int i12;
                                int i13;
                                boolean z13;
                                String str5;
                                Integer num;
                                String str6;
                                y.f LazyColumn = (y.f) obj17;
                                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                final l0.t0 t0Var6 = t0Var5;
                                String str7 = ((gf.j) t0Var6.getValue()).f22493e;
                                final int i14 = 3;
                                final int i15 = 1;
                                if (str7 != null) {
                                    y.f.a(LazyColumn, null, new t0.a(-1878732183, new ef.k0(str7, 5), true), 3);
                                }
                                String str8 = ((gf.j) t0Var6.getValue()).f22499l;
                                uc ucVar = str8 != null ? (uc) ((Map) h2Var.getValue()).get(str8) : null;
                                String str9 = ((gf.j) t0Var6.getValue()).f22499l;
                                final gf.l lVar2 = lVar;
                                gf.z zVar2 = zVar;
                                t1.r0 r0Var2 = r0Var;
                                if (str9 != null) {
                                    y.f.a(LazyColumn, null, new t0.a(-2081951260, new z0(ucVar, zVar2, t0Var6, lVar2, aVar, r0Var2, 0), true), 3);
                                } else {
                                    cc ccVar = ((gf.j) t0Var6.getValue()).f22496h;
                                    cf.n7 n7Var6 = n7Var;
                                    Map map2 = map;
                                    if (ccVar == null) {
                                        y.f.a(LazyColumn, null, new t0.a(-525023603, new a1(lVar2, t0Var6, z8, t0Var), true), 3);
                                        if (lVar2.f22539f && ((gf.j) t0Var6.getValue()).f22490b != u8.f4992b) {
                                            y.f.a(LazyColumn, null, new t0.a(-1695836056, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str11;
                                                    Object objI;
                                                    switch (i15) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z14 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z14, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i17 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z15 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str11 = (String) objI;
                                                                    if (str11 == null) {
                                                                        str11 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str11 = "Modpacks";
                                                                }
                                                                String str12 = str11;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i17, i18, i19, z15, str12, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                            y.f.a(LazyColumn, null, q.R, 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22492d && !((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                            y.f.a(LazyColumn, null, q.S, 3);
                                        }
                                        if (!((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty() && ((gf.j) t0Var6.getValue()).f22493e == null) {
                                            y.f.a(LazyColumn, null, new t0.a(-1970869663, new gf.w2(z12, t0Var6, 1), true), 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22493e != null) {
                                            final int i16 = 2;
                                            y.f.a(LazyColumn, null, new t0.a(-2109655070, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str11;
                                                    Object objI;
                                                    switch (i16) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z14 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z14, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i17 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z15 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str11 = (String) objI;
                                                                    if (str11 == null) {
                                                                        str11 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str11 = "Modpacks";
                                                                }
                                                                String str12 = str11;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i17, i18, i19, z15, str12, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        kf.e0 e0Var = new kf.e0(4);
                                        List list10 = list;
                                        LazyColumn.b(list10.size(), new af.x1(25, e0Var, list10), new af.a2(10, list10), new t0.a(-632812321, new bf.d3(list10, lVar2, map2, n7Var6, 2), true));
                                        y.f.a(LazyColumn, null, new t0.a(-1823963068, new kg.f() { // from class: lf.w0
                                            /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                            @Override // kg.f
                                            public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                String str11;
                                                Object objI;
                                                switch (i14) {
                                                    case 0:
                                                        gf.l lVar3 = lVar2;
                                                        l0.t0 t0Var7 = t0Var6;
                                                        y.c item = (y.c) obj18;
                                                        l0.o oVar3 = (l0.o) obj19;
                                                        int iIntValue3 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                            oVar3.Q();
                                                        } else {
                                                            oVar3.W(-1633490746);
                                                            boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                            Object objM6 = oVar3.M();
                                                            if (zI2 || objM6 == l0.k.f26310a) {
                                                                objM6 = new s0(lVar3, t0Var7, 1);
                                                                oVar3.i0(objM6);
                                                            }
                                                            oVar3.s(false);
                                                            of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                        }
                                                        break;
                                                    case 1:
                                                        gf.l lVar4 = lVar2;
                                                        l0.t0 t0Var8 = t0Var6;
                                                        y.c item2 = (y.c) obj18;
                                                        l0.o oVar4 = (l0.o) obj19;
                                                        int iIntValue4 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                                        if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                            oVar4.Q();
                                                        } else {
                                                            boolean z14 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                            oVar4.W(5004770);
                                                            boolean zI3 = oVar4.i(lVar4);
                                                            Object objM7 = oVar4.M();
                                                            if (zI3 || objM7 == l0.k.f26310a) {
                                                                df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                oVar4.i0(y1Var);
                                                                objM7 = y1Var;
                                                            }
                                                            oVar4.s(false);
                                                            x.G0(z14, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                        }
                                                        break;
                                                    case 2:
                                                        gf.l lVar5 = lVar2;
                                                        l0.t0 t0Var9 = t0Var6;
                                                        y.c item3 = (y.c) obj18;
                                                        l0.o oVar5 = (l0.o) obj19;
                                                        int iIntValue5 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item3, "$this$item");
                                                        if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                            oVar5.Q();
                                                        } else {
                                                            qf.a1.c(0, oVar5);
                                                            oVar5.W(-1633490746);
                                                            boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                            Object objM8 = oVar5.M();
                                                            if (zI4 || objM8 == l0.k.f26310a) {
                                                                objM8 = new s0(lVar5, t0Var9, 2);
                                                                oVar5.i0(objM8);
                                                            }
                                                            oVar5.s(false);
                                                            of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                        }
                                                        break;
                                                    default:
                                                        gf.l lVar6 = lVar2;
                                                        l0.t0 t0Var10 = t0Var6;
                                                        y.c item4 = (y.c) obj18;
                                                        l0.o oVar6 = (l0.o) obj19;
                                                        int iIntValue6 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item4, "$this$item");
                                                        if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                            oVar6.Q();
                                                        } else {
                                                            int i17 = ((gf.j) t0Var10.getValue()).f22495g;
                                                            int i18 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                            int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                            boolean z15 = ((gf.j) t0Var10.getValue()).f22492d;
                                                            Context context = qf.c.f30553c;
                                                            if (context != null) {
                                                                try {
                                                                    objI = context.getString(R.string.t_2a652ab1d9);
                                                                } catch (Throwable th2) {
                                                                    objI = cf.n5.i(th2);
                                                                }
                                                                if (objI instanceof vf.h) {
                                                                    objI = null;
                                                                }
                                                                str11 = (String) objI;
                                                                if (str11 == null) {
                                                                    str11 = "Modpacks";
                                                                }
                                                            } else {
                                                                str11 = "Modpacks";
                                                            }
                                                            String str12 = str11;
                                                            oVar6.W(-1633490746);
                                                            boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                            Object objM9 = oVar6.M();
                                                            if (zI5 || objM9 == l0.k.f26310a) {
                                                                objM9 = new c1(lVar6, t0Var10, 4);
                                                                oVar6.i0(objM9);
                                                            }
                                                            oVar6.s(false);
                                                            x.g(i17, i18, i19, z15, str12, (kg.c) objM9, oVar6, 0, 0);
                                                        }
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        }, true), 3);
                                    } else {
                                        final cc ccVar2 = ((gf.j) t0Var6.getValue()).f22496h;
                                        kotlin.jvm.internal.m.c(ccVar2);
                                        boolean z14 = ccVar2.f3407l;
                                        String str10 = ccVar2.f3406k;
                                        List list11 = ccVar2.f3402f;
                                        if (list11 != null && list11.isEmpty()) {
                                            str10 = null;
                                            break;
                                        }
                                        Iterator it = list11.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                str10 = null;
                                                break;
                                            }
                                        } while (((qj) it.next()).f4717a != u8.f4991a);
                                        y.f.a(LazyColumn, null, new t0.a(-755076563, new kg.f() { // from class: lf.y0
                                            @Override // kg.f
                                            public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                switch (i15) {
                                                    case 0:
                                                        y.c item = (y.c) obj18;
                                                        l0.o oVar3 = (l0.o) obj19;
                                                        int iIntValue3 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                            oVar3.Q();
                                                        } else {
                                                            cc ccVar3 = ccVar2;
                                                            x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                        }
                                                        break;
                                                    default:
                                                        y.c item2 = (y.c) obj18;
                                                        l0.o oVar4 = (l0.o) obj19;
                                                        int iIntValue4 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                                        if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                            oVar4.Q();
                                                        } else {
                                                            j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                        }
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        }, true), 3);
                                        if (str10 != null) {
                                            y.f.a(LazyColumn, null, new t0.a(1258711432, new af.t0(4, ccVar2, str10), true), 3);
                                        }
                                        final x8 x8VarV = x.V(map2, ccVar2);
                                        dc dcVar2 = (dc) wf.m.m0(((gf.j) t0Var6.getValue()).f22497i);
                                        if (dcVar2 == null || (str6 = dcVar2.f3521b) == null || (lC0 = sg.r.c0(str6)) == null) {
                                            String str11 = ccVar2.f3409n;
                                            lC0 = str11 != null ? sg.r.c0(str11) : null;
                                        }
                                        int[] iArr = cf.o7.f4494a;
                                        cf.m7 m7VarC = cf.o7.c(x8VarV, n7Var6.f4409a, lC0);
                                        cf.x7 x7VarE = cf.o7.e(x8VarV, n7Var6);
                                        if (m7VarC.f4309a != cf.l7.f4215f) {
                                            y.f.a(LazyColumn, null, new t0.a(-585812993, new bf.l2(m7VarC, 6), true), 3);
                                        }
                                        if (x8VarV == null || (num = x8VarV.j) == null) {
                                            i11 = 3;
                                            str4 = null;
                                        } else {
                                            final int iIntValue2 = num.intValue();
                                            i11 = 3;
                                            str4 = null;
                                            y.f.a(LazyColumn, null, new t0.a(-1712146684, new kg.f() { // from class: lf.v0
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    y.c item = (y.c) obj18;
                                                    l0.o oVar3 = (l0.o) obj19;
                                                    int iIntValue3 = ((Integer) obj20).intValue();
                                                    kotlin.jvm.internal.m.f(item, "$this$item");
                                                    if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                        oVar3.Q();
                                                    } else {
                                                        x.e0(iIntValue2, 0, x8VarV.f5262k, oVar3);
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (str10 != null && !z14) {
                                            y.f.a(LazyColumn, str4, q.U, i11);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22498k) {
                                            y.f.a(LazyColumn, str4, q.V, i11);
                                        }
                                        final int i17 = 0;
                                        if (((gf.j) t0Var6.getValue()).f22493e != null && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                            y.f.a(LazyColumn, null, new t0.a(-1279601150, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str12;
                                                    Object objI;
                                                    switch (i17) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z15 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z15, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i110 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z16 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str12 = (String) objI;
                                                                    if (str12 == null) {
                                                                        str12 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str12 = "Modpacks";
                                                                }
                                                                String str13 = str12;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i18, i19, i110, z16, str13, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (!((gf.j) t0Var6.getValue()).f22498k && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                            y.f.a(LazyColumn, null, new t0.a(-1510863869, new ef.k0(str10, 6), true), 3);
                                        }
                                        String str12 = (String) t0Var2.getValue();
                                        if (str12 != null) {
                                            i12 = 3;
                                            y.f.a(LazyColumn, null, new t0.a(-311758268, new ef.k0(str12, 7), true), 3);
                                        } else {
                                            i12 = 3;
                                        }
                                        List list12 = ((gf.j) t0Var6.getValue()).f22497i;
                                        String str13 = str10;
                                        LazyColumn.b(list12.size(), new af.x1(26, new kf.e0(i12), list12), new af.a2(11, list12), new t0.a(-632812321, new af.z1(list12, x8VarV, str13, n7Var6, x7VarE, eVar, t0Var6), true));
                                        if (((gf.j) t0Var6.getValue()).j != null) {
                                            boolean z15 = (str13 == null || z14) ? false : true;
                                            if (z15) {
                                                x0 x0Var = new x0(r0Var2, str13, t0Var6, hVar, 0);
                                                str13 = str13;
                                                z13 = true;
                                                t0.a aVar7 = new t0.a(2087865176, x0Var, true);
                                                i13 = 3;
                                                str5 = null;
                                                y.f.a(LazyColumn, null, aVar7, 3);
                                            } else {
                                                i13 = 3;
                                                z13 = true;
                                                str5 = null;
                                            }
                                            if (str13 != null) {
                                                final int i18 = 0;
                                                y.f.a(LazyColumn, str5, new t0.a(1712031705, new kg.f() { // from class: lf.y0
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        switch (i18) {
                                                            case 0:
                                                                y.c item = (y.c) obj18;
                                                                l0.o oVar3 = (l0.o) obj19;
                                                                int iIntValue3 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                    oVar3.Q();
                                                                } else {
                                                                    cc ccVar3 = ccVar2;
                                                                    x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                                }
                                                                break;
                                                            default:
                                                                y.c item2 = (y.c) obj18;
                                                                l0.o oVar4 = (l0.o) obj19;
                                                                int iIntValue4 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                    oVar4.Q();
                                                                } else {
                                                                    j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                                }
                                                                break;
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, z13), i13);
                                            }
                                            if (z15) {
                                                y.f.a(LazyColumn, null, new t0.a(1336198234, new af.n0(eVar2, t0Var3, lVar2, zVar2, str, ccVar2, t0Var6, x8VarV, n7Var6, x7VarE), z13), 3);
                                            }
                                        }
                                    }
                                }
                                return vf.r.f34459a;
                            }
                        };
                        oVar2.i0(objM2);
                    } else {
                        final boolean z13 = z2;
                        objM2 = new kg.c() { // from class: lf.u0
                            @Override // kg.c
                            public final Object invoke(Object obj17) {
                                Long lC0;
                                int i11;
                                String str4;
                                int i12;
                                int i13;
                                boolean z14;
                                String str5;
                                Integer num;
                                String str6;
                                y.f LazyColumn = (y.f) obj17;
                                kotlin.jvm.internal.m.f(LazyColumn, "$this$LazyColumn");
                                final l0.t0 t0Var6 = t0Var5;
                                String str7 = ((gf.j) t0Var6.getValue()).f22493e;
                                final int i14 = 3;
                                final int i15 = 1;
                                if (str7 != null) {
                                    y.f.a(LazyColumn, null, new t0.a(-1878732183, new ef.k0(str7, 5), true), 3);
                                }
                                String str8 = ((gf.j) t0Var6.getValue()).f22499l;
                                uc ucVar = str8 != null ? (uc) ((Map) h2Var.getValue()).get(str8) : null;
                                String str9 = ((gf.j) t0Var6.getValue()).f22499l;
                                final gf.l lVar2 = lVar;
                                gf.z zVar2 = zVar;
                                t1.r0 r0Var2 = r0Var;
                                if (str9 != null) {
                                    y.f.a(LazyColumn, null, new t0.a(-2081951260, new z0(ucVar, zVar2, t0Var6, lVar2, aVar, r0Var2, 0), true), 3);
                                } else {
                                    cc ccVar = ((gf.j) t0Var6.getValue()).f22496h;
                                    cf.n7 n7Var6 = n7Var;
                                    Map map2 = map;
                                    if (ccVar == null) {
                                        y.f.a(LazyColumn, null, new t0.a(-525023603, new a1(lVar2, t0Var6, z8, t0Var), true), 3);
                                        if (lVar2.f22539f && ((gf.j) t0Var6.getValue()).f22490b != u8.f4992b) {
                                            y.f.a(LazyColumn, null, new t0.a(-1695836056, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str12;
                                                    Object objI;
                                                    switch (i15) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z15 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z15, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i110 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z16 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str12 = (String) objI;
                                                                    if (str12 == null) {
                                                                        str12 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str12 = "Modpacks";
                                                                }
                                                                String str13 = str12;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i18, i19, i110, z16, str13, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                            y.f.a(LazyColumn, null, q.R, 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22492d && !((gf.j) t0Var6.getValue()).f22491c.isEmpty()) {
                                            y.f.a(LazyColumn, null, q.S, 3);
                                        }
                                        if (!((gf.j) t0Var6.getValue()).f22492d && ((gf.j) t0Var6.getValue()).f22491c.isEmpty() && ((gf.j) t0Var6.getValue()).f22493e == null) {
                                            y.f.a(LazyColumn, null, new t0.a(-1970869663, new gf.w2(z13, t0Var6, 1), true), 3);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22493e != null) {
                                            final int i16 = 2;
                                            y.f.a(LazyColumn, null, new t0.a(-2109655070, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str12;
                                                    Object objI;
                                                    switch (i16) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z15 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z15, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i110 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z16 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str12 = (String) objI;
                                                                    if (str12 == null) {
                                                                        str12 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str12 = "Modpacks";
                                                                }
                                                                String str13 = str12;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i18, i19, i110, z16, str13, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        kf.e0 e0Var = new kf.e0(4);
                                        List list10 = list;
                                        LazyColumn.b(list10.size(), new af.x1(25, e0Var, list10), new af.a2(10, list10), new t0.a(-632812321, new bf.d3(list10, lVar2, map2, n7Var6, 2), true));
                                        y.f.a(LazyColumn, null, new t0.a(-1823963068, new kg.f() { // from class: lf.w0
                                            /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                            @Override // kg.f
                                            public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                String str12;
                                                Object objI;
                                                switch (i14) {
                                                    case 0:
                                                        gf.l lVar3 = lVar2;
                                                        l0.t0 t0Var7 = t0Var6;
                                                        y.c item = (y.c) obj18;
                                                        l0.o oVar3 = (l0.o) obj19;
                                                        int iIntValue3 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                            oVar3.Q();
                                                        } else {
                                                            oVar3.W(-1633490746);
                                                            boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                            Object objM6 = oVar3.M();
                                                            if (zI2 || objM6 == l0.k.f26310a) {
                                                                objM6 = new s0(lVar3, t0Var7, 1);
                                                                oVar3.i0(objM6);
                                                            }
                                                            oVar3.s(false);
                                                            of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                        }
                                                        break;
                                                    case 1:
                                                        gf.l lVar4 = lVar2;
                                                        l0.t0 t0Var8 = t0Var6;
                                                        y.c item2 = (y.c) obj18;
                                                        l0.o oVar4 = (l0.o) obj19;
                                                        int iIntValue4 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                                        if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                            oVar4.Q();
                                                        } else {
                                                            boolean z15 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                            oVar4.W(5004770);
                                                            boolean zI3 = oVar4.i(lVar4);
                                                            Object objM7 = oVar4.M();
                                                            if (zI3 || objM7 == l0.k.f26310a) {
                                                                df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                oVar4.i0(y1Var);
                                                                objM7 = y1Var;
                                                            }
                                                            oVar4.s(false);
                                                            x.G0(z15, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                        }
                                                        break;
                                                    case 2:
                                                        gf.l lVar5 = lVar2;
                                                        l0.t0 t0Var9 = t0Var6;
                                                        y.c item3 = (y.c) obj18;
                                                        l0.o oVar5 = (l0.o) obj19;
                                                        int iIntValue5 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item3, "$this$item");
                                                        if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                            oVar5.Q();
                                                        } else {
                                                            qf.a1.c(0, oVar5);
                                                            oVar5.W(-1633490746);
                                                            boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                            Object objM8 = oVar5.M();
                                                            if (zI4 || objM8 == l0.k.f26310a) {
                                                                objM8 = new s0(lVar5, t0Var9, 2);
                                                                oVar5.i0(objM8);
                                                            }
                                                            oVar5.s(false);
                                                            of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                        }
                                                        break;
                                                    default:
                                                        gf.l lVar6 = lVar2;
                                                        l0.t0 t0Var10 = t0Var6;
                                                        y.c item4 = (y.c) obj18;
                                                        l0.o oVar6 = (l0.o) obj19;
                                                        int iIntValue6 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item4, "$this$item");
                                                        if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                            oVar6.Q();
                                                        } else {
                                                            int i18 = ((gf.j) t0Var10.getValue()).f22495g;
                                                            int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                            int i110 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                            boolean z16 = ((gf.j) t0Var10.getValue()).f22492d;
                                                            Context context = qf.c.f30553c;
                                                            if (context != null) {
                                                                try {
                                                                    objI = context.getString(R.string.t_2a652ab1d9);
                                                                } catch (Throwable th2) {
                                                                    objI = cf.n5.i(th2);
                                                                }
                                                                if (objI instanceof vf.h) {
                                                                    objI = null;
                                                                }
                                                                str12 = (String) objI;
                                                                if (str12 == null) {
                                                                    str12 = "Modpacks";
                                                                }
                                                            } else {
                                                                str12 = "Modpacks";
                                                            }
                                                            String str13 = str12;
                                                            oVar6.W(-1633490746);
                                                            boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                            Object objM9 = oVar6.M();
                                                            if (zI5 || objM9 == l0.k.f26310a) {
                                                                objM9 = new c1(lVar6, t0Var10, 4);
                                                                oVar6.i0(objM9);
                                                            }
                                                            oVar6.s(false);
                                                            x.g(i18, i19, i110, z16, str13, (kg.c) objM9, oVar6, 0, 0);
                                                        }
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        }, true), 3);
                                    } else {
                                        final cc ccVar2 = ((gf.j) t0Var6.getValue()).f22496h;
                                        kotlin.jvm.internal.m.c(ccVar2);
                                        boolean z15 = ccVar2.f3407l;
                                        String str10 = ccVar2.f3406k;
                                        List list11 = ccVar2.f3402f;
                                        if (list11 != null && list11.isEmpty()) {
                                            str10 = null;
                                            break;
                                        }
                                        Iterator it = list11.iterator();
                                        do {
                                            if (!it.hasNext()) {
                                                str10 = null;
                                                break;
                                            }
                                        } while (((qj) it.next()).f4717a != u8.f4991a);
                                        y.f.a(LazyColumn, null, new t0.a(-755076563, new kg.f() { // from class: lf.y0
                                            @Override // kg.f
                                            public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                switch (i15) {
                                                    case 0:
                                                        y.c item = (y.c) obj18;
                                                        l0.o oVar3 = (l0.o) obj19;
                                                        int iIntValue3 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item, "$this$item");
                                                        if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                            oVar3.Q();
                                                        } else {
                                                            cc ccVar3 = ccVar2;
                                                            x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                        }
                                                        break;
                                                    default:
                                                        y.c item2 = (y.c) obj18;
                                                        l0.o oVar4 = (l0.o) obj19;
                                                        int iIntValue4 = ((Integer) obj20).intValue();
                                                        kotlin.jvm.internal.m.f(item2, "$this$item");
                                                        if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                            oVar4.Q();
                                                        } else {
                                                            j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                        }
                                                        break;
                                                }
                                                return vf.r.f34459a;
                                            }
                                        }, true), 3);
                                        if (str10 != null) {
                                            y.f.a(LazyColumn, null, new t0.a(1258711432, new af.t0(4, ccVar2, str10), true), 3);
                                        }
                                        final x8 x8VarV = x.V(map2, ccVar2);
                                        dc dcVar2 = (dc) wf.m.m0(((gf.j) t0Var6.getValue()).f22497i);
                                        if (dcVar2 == null || (str6 = dcVar2.f3521b) == null || (lC0 = sg.r.c0(str6)) == null) {
                                            String str11 = ccVar2.f3409n;
                                            lC0 = str11 != null ? sg.r.c0(str11) : null;
                                        }
                                        int[] iArr = cf.o7.f4494a;
                                        cf.m7 m7VarC = cf.o7.c(x8VarV, n7Var6.f4409a, lC0);
                                        cf.x7 x7VarE = cf.o7.e(x8VarV, n7Var6);
                                        if (m7VarC.f4309a != cf.l7.f4215f) {
                                            y.f.a(LazyColumn, null, new t0.a(-585812993, new bf.l2(m7VarC, 6), true), 3);
                                        }
                                        if (x8VarV == null || (num = x8VarV.j) == null) {
                                            i11 = 3;
                                            str4 = null;
                                        } else {
                                            final int iIntValue2 = num.intValue();
                                            i11 = 3;
                                            str4 = null;
                                            y.f.a(LazyColumn, null, new t0.a(-1712146684, new kg.f() { // from class: lf.v0
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    y.c item = (y.c) obj18;
                                                    l0.o oVar3 = (l0.o) obj19;
                                                    int iIntValue3 = ((Integer) obj20).intValue();
                                                    kotlin.jvm.internal.m.f(item, "$this$item");
                                                    if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                        oVar3.Q();
                                                    } else {
                                                        x.e0(iIntValue2, 0, x8VarV.f5262k, oVar3);
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (str10 != null && !z15) {
                                            y.f.a(LazyColumn, str4, q.U, i11);
                                        }
                                        if (((gf.j) t0Var6.getValue()).f22498k) {
                                            y.f.a(LazyColumn, str4, q.V, i11);
                                        }
                                        final int i17 = 0;
                                        if (((gf.j) t0Var6.getValue()).f22493e != null && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                            y.f.a(LazyColumn, null, new t0.a(-1279601150, new kg.f() { // from class: lf.w0
                                                /* JADX WARN: Code duplicated, block: B:24:0x006f  */
                                                @Override // kg.f
                                                public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                    String str12;
                                                    Object objI;
                                                    switch (i17) {
                                                        case 0:
                                                            gf.l lVar3 = lVar2;
                                                            l0.t0 t0Var7 = t0Var6;
                                                            y.c item = (y.c) obj18;
                                                            l0.o oVar3 = (l0.o) obj19;
                                                            int iIntValue3 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item, "$this$item");
                                                            if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                oVar3.Q();
                                                            } else {
                                                                oVar3.W(-1633490746);
                                                                boolean zI2 = oVar3.i(lVar3) | oVar3.g(t0Var7);
                                                                Object objM6 = oVar3.M();
                                                                if (zI2 || objM6 == l0.k.f26310a) {
                                                                    objM6 = new s0(lVar3, t0Var7, 1);
                                                                    oVar3.i0(objM6);
                                                                }
                                                                oVar3.s(false);
                                                                of.f0.o((kg.a) objM6, null, false, null, null, null, null, q.W, oVar3, 805306368, 510);
                                                            }
                                                            break;
                                                        case 1:
                                                            gf.l lVar4 = lVar2;
                                                            l0.t0 t0Var8 = t0Var6;
                                                            y.c item2 = (y.c) obj18;
                                                            l0.o oVar4 = (l0.o) obj19;
                                                            int iIntValue4 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item2, "$this$item");
                                                            if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                oVar4.Q();
                                                            } else {
                                                                boolean z16 = ((gf.j) t0Var8.getValue()).f22489a.f3344g;
                                                                oVar4.W(5004770);
                                                                boolean zI3 = oVar4.i(lVar4);
                                                                Object objM7 = oVar4.M();
                                                                if (zI3 || objM7 == l0.k.f26310a) {
                                                                    df.y1 y1Var = new df.y1(1, lVar4, gf.l.class, "tested", "tested(Z)V", 0, 10);
                                                                    oVar4.i0(y1Var);
                                                                    objM7 = y1Var;
                                                                }
                                                                oVar4.s(false);
                                                                x.G0(z16, (kg.c) ((qg.e) objM7), null, oVar4, 0);
                                                            }
                                                            break;
                                                        case 2:
                                                            gf.l lVar5 = lVar2;
                                                            l0.t0 t0Var9 = t0Var6;
                                                            y.c item3 = (y.c) obj18;
                                                            l0.o oVar5 = (l0.o) obj19;
                                                            int iIntValue5 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item3, "$this$item");
                                                            if ((iIntValue5 & 17) == 16 && oVar5.E()) {
                                                                oVar5.Q();
                                                            } else {
                                                                qf.a1.c(0, oVar5);
                                                                oVar5.W(-1633490746);
                                                                boolean zI4 = oVar5.i(lVar5) | oVar5.g(t0Var9);
                                                                Object objM8 = oVar5.M();
                                                                if (zI4 || objM8 == l0.k.f26310a) {
                                                                    objM8 = new s0(lVar5, t0Var9, 2);
                                                                    oVar5.i0(objM8);
                                                                }
                                                                oVar5.s(false);
                                                                of.f0.o((kg.a) objM8, null, false, null, null, null, null, q.T, oVar5, 805306368, 510);
                                                            }
                                                            break;
                                                        default:
                                                            gf.l lVar6 = lVar2;
                                                            l0.t0 t0Var10 = t0Var6;
                                                            y.c item4 = (y.c) obj18;
                                                            l0.o oVar6 = (l0.o) obj19;
                                                            int iIntValue6 = ((Integer) obj20).intValue();
                                                            kotlin.jvm.internal.m.f(item4, "$this$item");
                                                            if ((iIntValue6 & 17) == 16 && oVar6.E()) {
                                                                oVar6.Q();
                                                            } else {
                                                                int i18 = ((gf.j) t0Var10.getValue()).f22495g;
                                                                int i19 = ((gf.j) t0Var10.getValue()).f22489a.f3339b;
                                                                int i110 = ((gf.j) t0Var10.getValue()).f22489a.f3340c;
                                                                boolean z17 = ((gf.j) t0Var10.getValue()).f22492d;
                                                                Context context = qf.c.f30553c;
                                                                if (context != null) {
                                                                    try {
                                                                        objI = context.getString(R.string.t_2a652ab1d9);
                                                                    } catch (Throwable th2) {
                                                                        objI = cf.n5.i(th2);
                                                                    }
                                                                    if (objI instanceof vf.h) {
                                                                        objI = null;
                                                                    }
                                                                    str12 = (String) objI;
                                                                    if (str12 == null) {
                                                                        str12 = "Modpacks";
                                                                    }
                                                                } else {
                                                                    str12 = "Modpacks";
                                                                }
                                                                String str13 = str12;
                                                                oVar6.W(-1633490746);
                                                                boolean zI5 = oVar6.i(lVar6) | oVar6.g(t0Var10);
                                                                Object objM9 = oVar6.M();
                                                                if (zI5 || objM9 == l0.k.f26310a) {
                                                                    objM9 = new c1(lVar6, t0Var10, 4);
                                                                    oVar6.i0(objM9);
                                                                }
                                                                oVar6.s(false);
                                                                x.g(i18, i19, i110, z17, str13, (kg.c) objM9, oVar6, 0, 0);
                                                            }
                                                            break;
                                                    }
                                                    return vf.r.f34459a;
                                                }
                                            }, true), 3);
                                        }
                                        if (!((gf.j) t0Var6.getValue()).f22498k && ((gf.j) t0Var6.getValue()).f22497i.isEmpty()) {
                                            y.f.a(LazyColumn, null, new t0.a(-1510863869, new ef.k0(str10, 6), true), 3);
                                        }
                                        String str12 = (String) t0Var2.getValue();
                                        if (str12 != null) {
                                            i12 = 3;
                                            y.f.a(LazyColumn, null, new t0.a(-311758268, new ef.k0(str12, 7), true), 3);
                                        } else {
                                            i12 = 3;
                                        }
                                        List list12 = ((gf.j) t0Var6.getValue()).f22497i;
                                        String str13 = str10;
                                        LazyColumn.b(list12.size(), new af.x1(26, new kf.e0(i12), list12), new af.a2(11, list12), new t0.a(-632812321, new af.z1(list12, x8VarV, str13, n7Var6, x7VarE, eVar, t0Var6), true));
                                        if (((gf.j) t0Var6.getValue()).j != null) {
                                            boolean z16 = (str13 == null || z15) ? false : true;
                                            if (z16) {
                                                x0 x0Var = new x0(r0Var2, str13, t0Var6, hVar, 0);
                                                str13 = str13;
                                                z14 = true;
                                                t0.a aVar7 = new t0.a(2087865176, x0Var, true);
                                                i13 = 3;
                                                str5 = null;
                                                y.f.a(LazyColumn, null, aVar7, 3);
                                            } else {
                                                i13 = 3;
                                                z14 = true;
                                                str5 = null;
                                            }
                                            if (str13 != null) {
                                                final int i18 = 0;
                                                y.f.a(LazyColumn, str5, new t0.a(1712031705, new kg.f() { // from class: lf.y0
                                                    @Override // kg.f
                                                    public final Object invoke(Object obj18, Object obj19, Object obj20) throws Throwable {
                                                        switch (i18) {
                                                            case 0:
                                                                y.c item = (y.c) obj18;
                                                                l0.o oVar3 = (l0.o) obj19;
                                                                int iIntValue3 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item, "$this$item");
                                                                if ((iIntValue3 & 17) == 16 && oVar3.E()) {
                                                                    oVar3.Q();
                                                                } else {
                                                                    cc ccVar3 = ccVar2;
                                                                    x.l(ccVar3.f3398b, ccVar3.f3401e, null, null, false, false, oVar3, 28032, 32);
                                                                }
                                                                break;
                                                            default:
                                                                y.c item2 = (y.c) obj18;
                                                                l0.o oVar4 = (l0.o) obj19;
                                                                int iIntValue4 = ((Integer) obj20).intValue();
                                                                kotlin.jvm.internal.m.f(item2, "$this$item");
                                                                if ((iIntValue4 & 17) == 16 && oVar4.E()) {
                                                                    oVar4.Q();
                                                                } else {
                                                                    j0.a7.b(ccVar2.f3398b, null, of.k.f28742t, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar4.l(j0.d7.f24060a)).f24012f, oVar4, 384, 0, 65530);
                                                                }
                                                                break;
                                                        }
                                                        return vf.r.f34459a;
                                                    }
                                                }, z14), i13);
                                            }
                                            if (z16) {
                                                y.f.a(LazyColumn, null, new t0.a(1336198234, new af.n0(eVar2, t0Var3, lVar2, zVar2, str, ccVar2, t0Var6, x8VarV, n7Var6, x7VarE), z14), 3);
                                            }
                                        }
                                    }
                                }
                                return vf.r.f34459a;
                            }
                        };
                        oVar2.i0(objM2);
                    }
                    oVar2.s(false);
                    cf.n5.a(oVarL2, vVar, u0VarB2, false, fVar2, null, null, false, (kg.c) objM2, oVar2, 24960, 232);
                    t0Var4 = this.C;
                    gVar = (vf.g) t0Var4.getValue();
                    if (gVar == null) {
                        oVar2.W(-1524679717);
                        oVar2.s(false);
                    } else {
                        oVar2.W(-1524679716);
                        dcVar = (dc) gVar.f34445a;
                        cf.m7 m7Var2 = (cf.m7) gVar.f34446b;
                        int i11 = n7Var.f4409a;
                        oVar2.W(-1746271574);
                        zG3 = oVar2.g(eVar) | oVar2.i(dcVar);
                        objM3 = oVar2.M();
                        if (zG3) {
                            objM3 = new af.r0(eVar, dcVar, t0Var4, 22);
                            oVar2.i0(objM3);
                        } else {
                            objM3 = new af.r0(eVar, dcVar, t0Var4, 22);
                            oVar2.i0(objM3);
                        }
                        kg.a aVar7 = (kg.a) objM3;
                        objH = com.google.android.recaptcha.internal.a.h(5004770, oVar2, false);
                        if (objH == obj4) {
                            objH = new c(t0Var4, 8);
                            oVar2.i0(objH);
                        }
                        oVar2.s(false);
                        x.I0(m7Var2, i11, aVar7, (kg.a) objH, oVar2, 3120);
                        oVar2.s(false);
                    }
                }
                break;
            default:
                zk zkVar = (zk) obj14;
                l0.t0 t0Var6 = (l0.t0) obj13;
                l0.t0 t0Var7 = (l0.t0) this.G;
                l0.t0 t0Var8 = (l0.t0) obj12;
                l0.t0 t0Var9 = (l0.t0) obj11;
                l0.t0 t0Var10 = (l0.t0) obj10;
                l0.t0 t0Var11 = (l0.t0) obj9;
                l0.t0 t0Var12 = (l0.t0) obj8;
                l0.x0 x0Var = (l0.x0) obj7;
                l0.t0 t0Var13 = (l0.t0) obj6;
                l0.t0 t0Var14 = (l0.t0) obj5;
                x.t ServerWizardSection = (x.t) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                kotlin.jvm.internal.m.f(ServerWizardSection, "$this$ServerWizardSection");
                if ((iIntValue2 & 17) == 16 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    boolean zA = kotlin.jvm.internal.m.a((String) t0Var10.getValue(), "LIGHT");
                    kg.a aVar8 = this.D;
                    if (zA) {
                        oVar = oVar3;
                        aVar3 = aVar8;
                        z10 = false;
                        oVar.W(28511394);
                        oVar.s(false);
                    } else {
                        oVar3.W(1802024066);
                        boolean z14 = !this.f27068b;
                        boolean zBooleanValue2 = ((Boolean) t0Var11.getValue()).booleanValue();
                        String str4 = (String) t0Var12.getValue();
                        oVar3.W(-1224400529);
                        l0.t0 t0Var15 = this.f27069c;
                        boolean zG13 = oVar3.g(t0Var15);
                        l0.t0 t0Var16 = this.f27070d;
                        boolean zG14 = zG13 | oVar3.g(t0Var16);
                        l0.t0 t0Var17 = this.f27071e;
                        boolean zG15 = zG14 | oVar3.g(t0Var17);
                        l0.t0 t0Var18 = this.f27072f;
                        boolean zG16 = zG15 | oVar3.g(t0Var18);
                        l0.t0 t0Var19 = this.C;
                        boolean zG17 = zG16 | oVar3.g(t0Var19) | oVar3.g(t0Var6);
                        Object objM6 = oVar3.M();
                        if (zG17 || objM6 == obj4) {
                            objM6 = new r1(t0Var15, t0Var16, t0Var17, t0Var18, t0Var19, t0Var6);
                            oVar3.i0(objM6);
                        }
                        kg.c cVar = (kg.c) objM6;
                        z10 = false;
                        Object objH2 = com.google.android.recaptcha.internal.a.h(5004770, oVar3, false);
                        if (objH2 == obj4) {
                            objH2 = new s1(x0Var, 0);
                            oVar3.i0(objH2);
                        }
                        oVar3.s(false);
                        mf.a.b(zkVar, z14, zBooleanValue2, str4, cVar, (kg.a) objH2, ((Boolean) t0Var13.getValue()).booleanValue(), aVar8, oVar3, 196608);
                        aVar3 = aVar8;
                        oVar = oVar3;
                        oVar.s(false);
                    }
                    al alVar = (al) t0Var14.getValue();
                    if (alVar == null) {
                        oVar.W(28547725);
                    } else {
                        oVar.W(28547726);
                        j0.a7.b(qf.c.b(new Object[]{alVar.f3261a.f5462a, alVar.f3264d.f4436c, alVar.f3262b}, R.string.t_b4be1fec41, "%1$s %2$s · Paper %3$s"), null, q6.f27456a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((j0.c7) oVar.l(j0.d7.f24060a)).f24017l, oVar, 384, 0, 65530);
                        z10 = false;
                    }
                    oVar.s(z10);
                    String strF = qf.c.f(R.string.t_49906eeed1, "Gamemode");
                    String str5 = (String) t0Var7.getValue();
                    List listF = th.F("Survival", "Creative", "Adventure", "Spectator");
                    oVar.W(5004770);
                    boolean zG18 = oVar.g(t0Var7);
                    Object objM7 = oVar.M();
                    if (zG18 || objM7 == obj4) {
                        objM7 = new af.z(t0Var7, 21);
                        oVar.i0(objM7);
                    }
                    oVar.s(false);
                    u2.S(strF, str5, listF, (kg.c) objM7, oVar, 384);
                    String strF2 = qf.c.f(R.string.t_7945d3c8f7, "Difficulty");
                    String str6 = (String) t0Var8.getValue();
                    List listF2 = th.F("Peaceful", "Easy", "Normal", "Hard");
                    oVar.W(5004770);
                    boolean zG19 = oVar.g(t0Var8);
                    Object objM8 = oVar.M();
                    if (zG19 || objM8 == obj4) {
                        objM8 = new af.z(t0Var8, 22);
                        oVar.i0(objM8);
                    }
                    oVar.s(false);
                    u2.S(strF2, str6, listF2, (kg.c) objM8, oVar, 384);
                    if (((Boolean) t0Var13.getValue()).booleanValue()) {
                        oVar.W(29440495);
                        String strF3 = qf.c.f(R.string.t_14ce8bd95f, "Hardcore mode");
                        boolean zBooleanValue3 = ((Boolean) t0Var9.getValue()).booleanValue();
                        oVar.W(5004770);
                        boolean zG20 = oVar.g(t0Var9);
                        Object objM9 = oVar.M();
                        if (zG20 || objM9 == obj4) {
                            objM9 = new af.z(t0Var9, 23);
                            oVar.i0(objM9);
                        }
                        oVar.s(false);
                        u2.V(strF3, "", zBooleanValue3, (kg.c) objM9, pj.n(), false, oVar, 48, 32);
                        oVar.s(false);
                    } else {
                        oVar.W(29694881);
                        u2.b(0, pj.n(), qf.c.f(R.string.t_14ce8bd95f, "Hardcore mode"), qf.c.f(R.string.c109p_lock_hardcore, "A real challenge with friends: the hardest difficulty and only one life."), aVar3, oVar);
                        oVar.s(false);
                    }
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ j1(l0.t0 t0Var, gf.l lVar, l0.t0 t0Var2, y.v vVar, l0.h2 h2Var, t1.r0 r0Var, gf.z zVar, kg.a aVar, boolean z2, Map map, l0.t0 t0Var3, kg.e eVar, l0.t0 t0Var4, e.h hVar, kg.e eVar2, String str, cf.n7 n7Var, l0.t0 t0Var5) {
        this.f27069c = t0Var;
        this.E = lVar;
        this.f27070d = t0Var2;
        this.F = vVar;
        this.G = h2Var;
        this.H = r0Var;
        this.I = zVar;
        this.D = aVar;
        this.f27068b = z2;
        this.J = map;
        this.f27071e = t0Var3;
        this.K = eVar;
        this.f27072f = t0Var4;
        this.M = hVar;
        this.L = eVar2;
        this.N = str;
        this.O = n7Var;
        this.C = t0Var5;
    }
}

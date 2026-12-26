package d0;

import cf.pj;
import com.unity3d.services.UnityAdsConstants;
import j0.s5;
import j0.v5;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f19111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f19112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f19113e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k1(Object obj, Object obj2, Object obj3, Object obj4, int i4) {
        super(3);
        this.f19109a = i4;
        this.f19110b = obj;
        this.f19111c = obj2;
        this.f19112d = obj3;
        this.f19113e = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0191  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [boolean, int] */
    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        Object objC;
        int i4;
        Object obj4;
        ?? r7;
        switch (this.f19109a) {
            case 0:
                z1 z1Var = (z1) this.f19111c;
                d1.o0 o0Var = (d1.o0) this.f19110b;
                x0.o oVar = (x0.o) obj;
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                g2.u uVar = (g2.u) this.f19112d;
                long j = uVar.f21873b;
                Object objC2 = t.f.c(1634330012, -492369756, oVar2);
                if (objC2 == l0.k.f26310a) {
                    objC2 = t.c.a(1.0f);
                    oVar2.i0(objC2);
                }
                oVar2.s(false);
                t.b bVar = (t.b) objC2;
                boolean z2 = o0Var.f19337a != d1.u.f19349g;
                if (z1Var.b() && a2.a0.b(j) && z2) {
                    l0.p.g(uVar.f21872a, new a2.a0(j), new i1(bVar, null, 1), oVar2);
                    objC = androidx.compose.ui.draw.a.c(oVar, new j1(bVar, (g2.o) this.f19113e, uVar, z1Var, o0Var, 0));
                } else {
                    objC = x0.l.f35300a;
                }
                oVar2.s(false);
                return objC;
            case 1:
                kg.e eVar = (kg.e) obj;
                l0.o oVar3 = (l0.o) obj2;
                int iIntValue = ((Number) obj3).intValue();
                j0.b2 b2Var = (j0.b2) this.f19113e;
                v5 v5Var = (v5) this.f19110b;
                if ((iIntValue & 6) == 0) {
                    iIntValue |= oVar3.i(eVar) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    boolean zA = kotlin.jvm.internal.m.a(v5Var, (v5) this.f19111c);
                    int i10 = zA ? 150 : 75;
                    if (zA) {
                        ArrayList arrayList = (ArrayList) this.f19112d;
                        ArrayList arrayList2 = new ArrayList(arrayList.size());
                        int size = arrayList.size();
                        for (int i11 = 0; i11 < size; i11++) {
                            Object obj5 = arrayList.get(i11);
                            if (obj5 != null) {
                                arrayList2.add(obj5);
                            }
                        }
                        i4 = arrayList2.size() == 1 ? 0 : 75;
                    }
                    t.b1 b1Var = new t.b1(i10, i4, t.v.f32464d);
                    oVar3.W(870026295);
                    boolean zG = oVar3.g(v5Var) | oVar3.i(b2Var);
                    Object objM = oVar3.M();
                    Object obj6 = l0.k.f26310a;
                    if (zG || objM == obj6) {
                        objM = new a0.g(13, v5Var, b2Var);
                        oVar3.i0(objM);
                    }
                    kg.a aVar = (kg.a) objM;
                    oVar3.s(false);
                    oVar3.W(1431889134);
                    oVar3.W(1730440772);
                    Object objM2 = oVar3.M();
                    if (objM2 == obj6) {
                        objM2 = t.c.a(!zA ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                        oVar3.i0(objM2);
                    }
                    t.b bVar2 = (t.b) objM2;
                    oVar3.s(false);
                    Boolean boolValueOf = Boolean.valueOf(zA);
                    oVar3.W(1730440850);
                    boolean zI = oVar3.i(bVar2) | oVar3.h(zA) | oVar3.i(b1Var) | oVar3.g(aVar);
                    Object objM3 = oVar3.M();
                    if (zI || objM3 == obj6) {
                        obj4 = obj6;
                        r7 = 0;
                        objM3 = new androidx.room.k0(bVar2, zA, b1Var, aVar, null, 7);
                        oVar3.i0(objM3);
                    } else {
                        obj4 = obj6;
                        r7 = 0;
                    }
                    oVar3.s(r7);
                    l0.p.h(boolValueOf, (kg.e) objM3, oVar3);
                    t.i iVar = bVar2.f32329c;
                    oVar3.s(r7);
                    t.b1 b1Var2 = new t.b1(i10, i4, t.v.f32461a);
                    oVar3.W(1966809761);
                    oVar3.W(-92311588);
                    Object objM4 = oVar3.M();
                    if (objM4 == obj4) {
                        objM4 = t.c.a(zA ? 0.8f : 1.0f);
                        oVar3.i0(objM4);
                    }
                    t.b bVar3 = (t.b) objM4;
                    oVar3.s(r7);
                    Boolean boolValueOf2 = Boolean.valueOf(zA);
                    oVar3.W(-92311508);
                    boolean zI2 = oVar3.i(bVar3) | oVar3.h(zA) | oVar3.i(b1Var2);
                    Object objM5 = oVar3.M();
                    if (zI2 || objM5 == obj4) {
                        androidx.room.l0 l0Var = new androidx.room.l0(bVar3, zA, b1Var2, null, 2);
                        oVar3.i0(l0Var);
                        objM5 = l0Var;
                    }
                    oVar3.s(r7);
                    l0.p.h(boolValueOf2, (kg.e) objM5, oVar3);
                    t.i iVar2 = bVar3.f32329c;
                    oVar3.s(r7);
                    x0.o oVarB = androidx.compose.ui.graphics.a.b(x0.l.f35300a, ((Number) iVar2.f32389b.getValue()).floatValue(), ((Number) iVar2.f32389b.getValue()).floatValue(), ((Number) iVar.f32389b.getValue()).floatValue(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, null, false, 131064);
                    oVar3.W(870027225);
                    boolean zG2 = oVar3.g(v5Var);
                    Object objM6 = oVar3.M();
                    if (zG2 || objM6 == obj4) {
                        objM6 = new s5(v5Var, 0);
                        oVar3.i0(objM6);
                    }
                    oVar3.s(r7);
                    x0.o oVarA = y1.l.a(oVarB, r7, (kg.c) objM6);
                    oVar3.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, r7, oVar3);
                    oVar3.W(-1323940314);
                    int i12 = oVar3.P;
                    l0.e1 e1VarO = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarA);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarC, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar3);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar3, i12, hVar);
                    }
                    l.c.s(r7, aVarH, new l0.r1(oVar3), oVar3, 2058660585);
                    eVar.invoke(oVar3, Integer.valueOf(iIntValue & 14));
                    oVar3.s(r7);
                    oVar3.s(true);
                    oVar3.s(r7);
                    oVar3.s(r7);
                }
                return vf.r.f34459a;
            case 2:
                s.p pVar = (s.p) obj;
                l0.o oVar4 = (l0.o) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                s.l lVar = (s.l) this.f19110b;
                if ((iIntValue2 & 14) == 0) {
                    iIntValue2 |= oVar4.g(pVar) ? 4 : 2;
                }
                if ((iIntValue2 & 91) == 18 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    v0.r rVar = (v0.r) this.f19112d;
                    Object obj7 = this.f19111c;
                    l0.p.e(pVar, new b1.e(8, rVar, obj7, lVar), oVar4);
                    LinkedHashMap linkedHashMap = lVar.f31732d;
                    kotlin.jvm.internal.m.d(pVar, "null cannot be cast to non-null type androidx.compose.animation.AnimatedVisibilityScopeImpl");
                    linkedHashMap.put(obj7, ((s.q) pVar).f31755a);
                    oVar4.W(-492369756);
                    Object objM7 = oVar4.M();
                    if (objM7 == l0.k.f26310a) {
                        objM7 = new s.i();
                        oVar4.i0(objM7);
                    }
                    oVar4.s(false);
                    ((t0.a) this.f19113e).f((s.i) objM7, obj7, oVar4, 0);
                }
                return vf.r.f34459a;
            default:
                u0.c cVar = (u0.c) obj;
                l0.o oVar5 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oj.a aVar2 = (oj.a) this.f19110b;
                l0.t0 t0Var = (l0.t0) this.f19113e;
                oVar5.W(-492369756);
                Object objM8 = oVar5.M();
                l0.o0 o0Var2 = l0.k.f26310a;
                if (objM8 == o0Var2) {
                    objM8 = new z.r(cVar, new o(t0Var, 4));
                    oVar5.i0(objM8);
                }
                oVar5.s(false);
                z.r rVar2 = (z.r) objM8;
                oVar5.W(-492369756);
                Object objM9 = oVar5.M();
                if (objM9 == o0Var2) {
                    objM9 = new q1.y0(new s1.v(rVar2));
                    oVar5.i0(objM9);
                }
                oVar5.s(false);
                q1.y0 y0Var = (q1.y0) objM9;
                oVar5.W(-1523807258);
                if (aVar2 != null) {
                    pj.f(aVar2, rVar2, y0Var, oVar5, 576);
                }
                oVar5.s(false);
                x0.o oVar6 = (x0.o) this.f19111c;
                kg.e eVar2 = (kg.e) this.f19112d;
                oVar5.W(511388516);
                boolean zG3 = oVar5.g(rVar2) | oVar5.g(eVar2);
                Object objM10 = oVar5.M();
                if (zG3 || objM10 == o0Var2) {
                    objM10 = new f0.a0(20, rVar2, eVar2);
                    oVar5.i0(objM10);
                }
                oVar5.s(false);
                q1.v0.b(y0Var, oVar6, (kg.e) objM10, oVar5, 8);
                return vf.r.f34459a;
        }
    }
}

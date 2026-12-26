package f0;

import android.os.Build;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import cf.th;
import com.google.android.gms.internal.ads.b70;
import com.unity3d.services.UnityAdsConstants;
import j0.a7;
import j0.c7;
import j0.r2;
import j0.x2;
import java.util.Collection;
import java.util.List;
import l0.r1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21250c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(int i4, Object obj, Object obj2) {
        super(2);
        this.f21248a = i4;
        this.f21249b = obj;
        this.f21250c = obj2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        s sVarF;
        switch (this.f21248a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Number) obj2).intValue();
                w0 w0Var = (w0) this.f21250c;
                if ((iIntValue & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    ((t0.a) this.f21249b).invoke(oVar, 0);
                    if (w0Var.g() && w0Var.e()) {
                        s sVarF2 = w0Var.f();
                        if (!(sVarF2 == null ? true : kotlin.jvm.internal.m.a(sVarF2.f21439a, sVarF2.f21440b)) && (sVarF = w0Var.f()) != null) {
                            List listF = th.F(Boolean.TRUE, Boolean.FALSE);
                            int size = listF.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                Boolean bool = (Boolean) listF.get(i4);
                                boolean zBooleanValue = bool.booleanValue();
                                oVar.W(1157296644);
                                boolean zG = oVar.g(bool);
                                Object objM = oVar.M();
                                l0.o0 o0Var = l0.k.f26310a;
                                if (zG || objM == o0Var) {
                                    objM = new v0(zBooleanValue, w0Var);
                                    oVar.i0(objM);
                                }
                                oVar.s(false);
                                d0.h1 h1Var = (d0.h1) objM;
                                oVar.W(1157296644);
                                boolean zG2 = oVar.g(bool);
                                Object objM2 = oVar.M();
                                if (zG2 || objM2 == o0Var) {
                                    objM2 = zBooleanValue ? new z(w0Var, 0) : new z(w0Var, 1);
                                    oVar.i0(objM2);
                                }
                                oVar.s(false);
                                y0.d(new e0((kg.a) objM2), zBooleanValue, zBooleanValue ? sVarF.f21439a.f21432a : sVarF.f21440b.f21432a, sVarF.f21441c, n1.x.a(x0.l.f35300a, h1Var, new y(h1Var, null, 0)), oVar, 0);
                            }
                        }
                    }
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.i(x0.l.f35300a, j0.f.f24097e).j(new HorizontalAlignElement(((kg.e) this.f21249b) == null ? x0.b.H : x0.b.I));
                    kg.e eVar = (kg.e) this.f21250c;
                    oVar2.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
                    oVar2.W(-1323940314);
                    int i10 = oVar2.P;
                    l0.e1 e1VarO = oVar2.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar = s1.j.f31843b;
                    t0.a aVarH = q1.v0.h(oVarJ);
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
                    l.c.v(oVar2, aVarH, oVar2, 0, 2058660585);
                    eVar.invoke(oVar2, 0);
                    oVar2.s(false);
                    oVar2.s(true);
                    oVar2.s(false);
                    oVar2.s(false);
                }
                return vf.r.f34459a;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                b70 b70Var = ((j0.q) this.f21249b).f24471a;
                ((l0.w0) b70Var.f6494h).i(fFloatValue);
                ((l0.w0) b70Var.f6495i).i(fFloatValue2);
                ((kotlin.jvm.internal.z) this.f21250c).f26134a = fFloatValue;
                return vf.r.f34459a;
            case 3:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarI = androidx.compose.foundation.layout.a.i(androidx.compose.foundation.layout.c.a(x0.l.f35300a, j0.n0.f24400c, j0.n0.f24401d), (x.t0) this.f21249b);
                    x.c cVar = x.i.f35178e;
                    x0.f fVar = x0.b.F;
                    kg.f fVar2 = (kg.f) this.f21250c;
                    oVar3.W(693286680);
                    q1.h0 h0VarA = x.a1.a(cVar, fVar, oVar3);
                    oVar3.W(-1323940314);
                    int i11 = oVar3.P;
                    l0.e1 e1VarO2 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar2 = s1.j.f31843b;
                    t0.a aVarH2 = q1.v0.h(oVarI);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar2);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarA, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar3);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar3, i11, hVar2);
                    }
                    l.c.s(0, aVarH2, new r1(oVar3), oVar3, 2058660585);
                    fVar2.invoke(x.f0.f35158c, oVar3, 6);
                    oVar3.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar3, true, false, false);
                }
                return vf.r.f34459a;
            case 4:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x2.c(((r2) this.f21250c).f24510b, k0.p.f25330e, (t0.a) this.f21249b, oVar4, 48);
                }
                return vf.r.f34459a;
            case 5:
                l0.o oVar5 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar5.E()) {
                    oVar5.Q();
                } else {
                    a7.a(((c7) this.f21250c).j, (t0.a) this.f21249b, oVar5, 0);
                }
                return vf.r.f34459a;
            case 6:
                l0.o oVar6 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar6.E()) {
                    oVar6.Q();
                } else {
                    j0.r0 r0Var = j0.r0.C;
                    x0.o oVarK = x0.l.f35300a;
                    x0.o oVarA = x.l1.a(y1.l.a(oVarK, false, r0Var), (x.h1) this.f21249b);
                    if (Build.VERSION.SDK_INT >= 33) {
                        oVarK = z7.e0.k(oVarK);
                    }
                    x0.o oVarJ2 = oVarA.j(oVarK);
                    l0.t0 t0Var = (l0.t0) this.f21250c;
                    oVar6.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar6);
                    oVar6.W(-1323940314);
                    int i12 = oVar6.P;
                    l0.e1 e1VarO3 = oVar6.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarJ2);
                    oVar6.Z();
                    if (oVar6.O) {
                        oVar6.n(iVar3);
                    } else {
                        oVar6.l0();
                    }
                    l0.p.V(h0VarC2, s1.j.f31847f, oVar6);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar6);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar6.O || !kotlin.jvm.internal.m.a(oVar6.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar6, i12, hVar3);
                    }
                    l.c.v(oVar6, aVarH3, oVar6, 0, 2058660585);
                    ((kg.e) t0Var.getValue()).invoke(oVar6, 0);
                    oVar6.s(false);
                    oVar6.s(true);
                    oVar6.s(false);
                    oVar6.s(false);
                }
                return vf.r.f34459a;
            case 7:
                ((Number) obj2).intValue();
                l0.p.b((q5.j) this.f21250c, (t0.a) this.f21249b, (l0.o) obj, l0.p.X(49));
                return vf.r.f34459a;
            case 8:
                l0.o oVar7 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar7.E()) {
                    oVar7.Q();
                } else {
                    Boolean bool2 = (Boolean) ((q1.v) this.f21249b).f30226f.getValue();
                    boolean zBooleanValue2 = bool2.booleanValue();
                    kg.e eVar2 = (kg.e) this.f21250c;
                    oVar7.Y(bool2);
                    boolean zH = oVar7.h(zBooleanValue2);
                    if (zBooleanValue2) {
                        eVar2.invoke(oVar7, 0);
                    } else {
                        oVar7.p(zH);
                    }
                    oVar7.x();
                }
                return vf.r.f34459a;
            case 9:
                l0.o oVar8 = (l0.o) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                q2.u uVar = (q2.u) this.f21249b;
                if ((iIntValue2 & 11) == 2 && oVar8.E()) {
                    oVar8.Q();
                } else {
                    x0.o oVarB = a.a.b(q1.v0.i(y1.l.a(x0.l.f35300a, false, q2.c.f30262e), new q2.h(uVar, 1)), uVar.getCanCalculatePosition() ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    t0.a aVarB = t0.f.b(oVar8, 606497925, new j0.z((l0.t0) this.f21250c, 3));
                    oVar8.W(1406149896);
                    q2.e eVar3 = q2.e.f30270c;
                    oVar8.W(-1323940314);
                    int i13 = oVar8.P;
                    l0.e1 e1VarO4 = oVar8.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarB);
                    oVar8.Z();
                    if (oVar8.O) {
                        oVar8.n(iVar4);
                    } else {
                        oVar8.l0();
                    }
                    l0.p.V(eVar3, s1.j.f31847f, oVar8);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar8);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar8.O || !kotlin.jvm.internal.m.a(oVar8.M(), Integer.valueOf(i13))) {
                        l.c.r(i13, oVar8, i13, hVar4);
                    }
                    l.c.s(0, aVarH4, new r1(oVar8), oVar8, 2058660585);
                    aVarB.invoke(oVar8, 6);
                    oVar8.s(false);
                    oVar8.s(true);
                    oVar8.s(false);
                    oVar8.s(false);
                }
                return vf.r.f34459a;
            case 10:
                l0.o oVar9 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar9.E()) {
                    oVar9.Q();
                } else {
                    ((s4.k) this.f21249b).F.invoke((r4.k) this.f21250c, oVar9, 8);
                }
                return vf.r.f34459a;
            case 11:
                ((Number) obj2).intValue();
                s5.r.b((List) this.f21249b, (Collection) this.f21250c, (l0.o) obj, l0.p.X(65));
                return vf.r.f34459a;
            case 12:
                l0.o oVar10 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar10.E()) {
                    oVar10.Q();
                } else {
                    v6.a.b((u0.c) this.f21250c, (t0.a) this.f21249b, oVar10, 56);
                }
                return vf.r.f34459a;
            case 13:
                l0.o oVar11 = (l0.o) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                r4.k kVar = (r4.k) this.f21249b;
                if ((iIntValue3 & 11) == 2 && oVar11.E()) {
                    oVar11.Q();
                } else {
                    r4.v vVar = kVar.f31339b;
                    kotlin.jvm.internal.m.d(vVar, "null cannot be cast to non-null type androidx.navigation.compose.ComposeNavigator.Destination");
                    ((s4.h) vVar).E.f((s.i) this.f21250c, kVar, oVar11, 72);
                }
                return vf.r.f34459a;
            case 14:
                ((Number) obj2).intValue();
                t1.n0.a((t1.s) this.f21249b, (kg.e) this.f21250c, (l0.o) obj, l0.p.X(9));
                return vf.r.f34459a;
            case 15:
                n1.q qVar = (n1.q) obj;
                long j = ((c1.c) obj2).f2940a;
                o1.c.a((o1.b) this.f21249b, qVar);
                qVar.a();
                ((kotlin.jvm.internal.b0) this.f21250c).f26124a = j;
                return vf.r.f34459a;
            case 16:
                float fFloatValue3 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                kotlin.jvm.internal.z zVar = (kotlin.jvm.internal.z) this.f21249b;
                float f10 = zVar.f26134a;
                zVar.f26134a = ((v.y0) this.f21250c).a(fFloatValue3 - f10) + f10;
                return vf.r.f34459a;
            case 17:
                l0.o oVar12 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar12.E()) {
                    oVar12.Q();
                } else {
                    ((t0.a) this.f21249b).invoke((x.r) this.f21250c, oVar12, 0);
                }
                return vf.r.f34459a;
            case 18:
                q1.z0 z0Var = (q1.z0) obj;
                long j10 = ((m2.a) obj2).f28095a;
                return ((q1.h0) this.f21250c).c(z0Var, z0Var.t(vf.r.f34459a, new t0.a(-1945019079, new a0(17, (t0.a) this.f21249b, new x.r(z0Var, j10)), true)), j10);
            case 19:
                l0.o oVar13 = (l0.o) obj;
                int iIntValue4 = ((Number) obj2).intValue();
                z.r rVar = (z.r) this.f21249b;
                z.q qVar2 = (z.q) this.f21250c;
                Object obj3 = qVar2.f36854a;
                if ((iIntValue4 & 11) == 2 && oVar13.E()) {
                    oVar13.Q();
                } else {
                    y.k kVar2 = (y.k) rVar.f36860b.invoke();
                    int iA = qVar2.f36856c;
                    if ((iA >= kVar2.c() || !kVar2.d(iA).equals(obj3)) && (iA = kVar2.f36294d.a(obj3)) != -1) {
                        qVar2.f36856c = iA;
                    }
                    boolean z2 = iA != -1;
                    oVar13.Y(Boolean.valueOf(z2));
                    boolean zH2 = oVar13.h(z2);
                    if (z2) {
                        th.a(kVar2, rVar.f36859a, iA, obj3, oVar13, 0);
                    } else {
                        oVar13.p(zH2);
                    }
                    oVar13.x();
                    l0.p.e(obj3, new u.c(qVar2, 15), oVar13);
                }
                return vf.r.f34459a;
            case 20:
                return (q1.i0) ((kg.e) this.f21250c).invoke(new z.t((z.r) this.f21249b, (q1.z0) obj), new m2.a(((m2.a) obj2).f28095a));
            default:
                l0.o oVar14 = (l0.o) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                z.f0 f0Var = (z.f0) this.f21250c;
                if ((iIntValue5 & 11) == 2 && oVar14.E()) {
                    oVar14.Q();
                } else {
                    f0Var.f36822b.setValue(af.x2.o(oVar14));
                    ((t0.a) this.f21249b).invoke(f0Var, oVar14, 8);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(Object obj, int i4, int i10, Object obj2) {
        super(2);
        this.f21248a = i10;
        this.f21249b = obj;
        this.f21250c = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(Object obj, t0.a aVar, int i4) {
        super(2);
        this.f21248a = i4;
        this.f21250c = obj;
        this.f21249b = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a0(Object obj, t0.a aVar, int i4, int i10) {
        super(2);
        this.f21248a = i10;
        this.f21250c = obj;
        this.f21249b = aVar;
    }
}

package j0;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f23936b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(kg.e eVar, int i4) {
        super(2);
        this.f23935a = i4;
        this.f23936b = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        u0.j jVar;
        switch (this.f23935a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    x0.o oVarJ = androidx.compose.foundation.layout.a.i(x0.l.f35300a, f.f24096d).j(new HorizontalAlignElement(x0.b.I));
                    oVar.W(733328855);
                    q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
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
                    l0.p.V(h0VarC, s1.j.f31847f, oVar);
                    l0.p.V(e1VarO, s1.j.f31846e, oVar);
                    s1.h hVar = s1.j.f31848g;
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i4))) {
                        l.c.r(i4, oVar, i4, hVar);
                    }
                    l.c.v(oVar, aVarH, oVar, 0, 2058660585);
                    this.f23936b.invoke(oVar, 0);
                    oVar.s(false);
                    oVar.s(true);
                    oVar.s(false);
                    oVar.s(false);
                }
                return vf.r.f34459a;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(l.c.g("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    x0.o oVarJ2 = androidx.compose.foundation.layout.a.i(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), f.f24098f).j(new HorizontalAlignElement(x0.b.H));
                    oVar2.W(733328855);
                    q1.h0 h0VarC2 = x.n.c(x0.b.f35284a, false, oVar2);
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
                    l0.p.V(h0VarC2, s1.j.f31847f, oVar2);
                    l0.p.V(e1VarO2, s1.j.f31846e, oVar2);
                    s1.h hVar2 = s1.j.f31848g;
                    if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar2, i10, hVar2);
                    }
                    l.c.v(oVar2, aVarH2, oVar2, 0, 2058660585);
                    this.f23936b.invoke(oVar2, 0);
                    oVar2.s(false);
                    oVar2.s(true);
                    oVar2.s(false);
                    oVar2.s(false);
                }
                return vf.r.f34459a;
            case 2:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    x0.o oVarB = androidx.compose.foundation.layout.c.b(x0.l.f35300a, k0.q.f25352i, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar3.W(733328855);
                    q1.h0 h0VarC3 = x.n.c(x0.b.f35284a, false, oVar3);
                    oVar3.W(-1323940314);
                    int i11 = oVar3.P;
                    l0.e1 e1VarO3 = oVar3.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar3 = s1.j.f31843b;
                    t0.a aVarH3 = q1.v0.h(oVarB);
                    oVar3.Z();
                    if (oVar3.O) {
                        oVar3.n(iVar3);
                    } else {
                        oVar3.l0();
                    }
                    l0.p.V(h0VarC3, s1.j.f31847f, oVar3);
                    l0.p.V(e1VarO3, s1.j.f31846e, oVar3);
                    s1.h hVar3 = s1.j.f31848g;
                    if (oVar3.O || !kotlin.jvm.internal.m.a(oVar3.M(), Integer.valueOf(i11))) {
                        l.c.r(i11, oVar3, i11, hVar3);
                    }
                    l.c.v(oVar3, aVarH3, oVar3, 0, 2058660585);
                    this.f23936b.invoke(oVar3, 0);
                    oVar3.s(false);
                    oVar3.s(true);
                    oVar3.s(false);
                    oVar3.s(false);
                }
                return vf.r.f34459a;
            case 3:
                l0.o oVar4 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar4.E()) {
                    oVar4.Q();
                } else {
                    x0.o oVarB2 = androidx.compose.foundation.layout.c.b(x0.l.f35300a, k0.q.f25354l, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2);
                    oVar4.W(733328855);
                    q1.h0 h0VarC4 = x.n.c(x0.b.f35284a, false, oVar4);
                    oVar4.W(-1323940314);
                    int i12 = oVar4.P;
                    l0.e1 e1VarO4 = oVar4.o();
                    s1.k.f31854y.getClass();
                    s1.i iVar4 = s1.j.f31843b;
                    t0.a aVarH4 = q1.v0.h(oVarB2);
                    oVar4.Z();
                    if (oVar4.O) {
                        oVar4.n(iVar4);
                    } else {
                        oVar4.l0();
                    }
                    l0.p.V(h0VarC4, s1.j.f31847f, oVar4);
                    l0.p.V(e1VarO4, s1.j.f31846e, oVar4);
                    s1.h hVar4 = s1.j.f31848g;
                    if (oVar4.O || !kotlin.jvm.internal.m.a(oVar4.M(), Integer.valueOf(i12))) {
                        l.c.r(i12, oVar4, i12, hVar4);
                    }
                    l.c.v(oVar4, aVarH4, oVar4, 0, 2058660585);
                    this.f23936b.invoke(oVar4, 0);
                    oVar4.s(false);
                    oVar4.s(true);
                    oVar4.s(false);
                    oVar4.s(false);
                }
                return vf.r.f34459a;
            default:
                u0.b bVar = (u0.b) obj;
                List list = (List) this.f23936b.invoke(bVar, obj2);
                int size = list.size();
                for (int i13 = 0; i13 < size; i13++) {
                    Object obj3 = list.get(i13);
                    if (obj3 != null && (jVar = bVar.f33200b) != null && !jVar.a(obj3)) {
                        throw new IllegalArgumentException("item can't be saved");
                    }
                }
                if (list.isEmpty()) {
                    return null;
                }
                return new ArrayList(list);
        }
    }
}

package f0;

import androidx.compose.foundation.ScrollingLayoutElement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21331a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f21332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21333c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(a2.a aVar, boolean z2) {
        super(3);
        this.f21333c = aVar;
        this.f21332b = z2;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        switch (this.f21331a) {
            case 0:
                x0.o oVar = (x0.o) obj;
                l0.o oVar2 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar2.W(-196777734);
                long j = ((o1) oVar2.l(p1.f21422a)).f21415a;
                oVar2.W(442417347);
                boolean zF = oVar2.f(j);
                a2.a aVar = (a2.a) this.f21333c;
                boolean zI = zF | oVar2.i(aVar);
                boolean z2 = this.f21332b;
                boolean zH = zI | oVar2.h(z2);
                Object objM = oVar2.M();
                if (zH || objM == l0.k.f26310a) {
                    objM = new h(j, aVar, z2);
                    oVar2.i0(objM);
                }
                oVar2.s(false);
                x0.o oVarB = androidx.compose.ui.draw.a.b(oVar, (kg.c) objM);
                oVar2.s(false);
                return oVarB;
            default:
                u.n1 n1Var = (u.n1) this.f21333c;
                l0.o oVar3 = (l0.o) obj2;
                ((Number) obj3).intValue();
                oVar3.W(1478351300);
                u.e1 e1VarM = v.i0.m(oVar3);
                oVar3.W(773894976);
                oVar3.W(-492369756);
                Object objM2 = oVar3.M();
                if (objM2 == l0.k.f26310a) {
                    objM2 = s.f0.s(l0.p.A(oVar3), oVar3);
                }
                oVar3.s(false);
                zg.d dVar = ((l0.w) objM2).f26446a;
                oVar3.s(false);
                boolean z8 = this.f21332b;
                d0.j0 j0Var = new d0.j0(3, n1Var, dVar, z8);
                x0.l lVar = x0.l.f35300a;
                x0.o oVarA = y1.l.a(lVar, false, j0Var);
                v.r0 r0Var = v.r0.f33811a;
                v.r0 r0Var2 = z8 ? r0Var : v.r0.f33812b;
                x0.o oVarJ = oVarA.j(r0Var2 == r0Var ? u.w.f33177c : u.w.f33176b).j(e1VarM.a()).j(androidx.compose.foundation.gestures.a.b(lVar, n1Var, r0Var2, e1VarM, true, ((m2.l) oVar3.l(t1.c1.f32539k)) != m2.l.f28119b || r0Var2 == r0Var, null, n1Var.f33136c)).j(new ScrollingLayoutElement(n1Var, z8));
                oVar3.s(false);
                return oVarJ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(u.n1 n1Var, boolean z2) {
        super(3);
        this.f21332b = z2;
        this.f21333c = n1Var;
    }
}

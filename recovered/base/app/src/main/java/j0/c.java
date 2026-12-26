package j0;

import androidx.compose.foundation.layout.HorizontalAlignElement;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ t0.a D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f23972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f23973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f23974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f23975d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f23976e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f23977f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(kg.e eVar, kg.e eVar2, kg.e eVar3, long j, long j10, long j11, long j12, t0.a aVar) {
        super(2);
        this.f23972a = eVar;
        this.f23973b = eVar2;
        this.f23974c = eVar3;
        this.f23975d = j;
        this.f23976e = j10;
        this.f23977f = j11;
        this.C = j12;
        this.D = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        int i4 = 0;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarI = androidx.compose.foundation.layout.a.i(x0.l.f35300a, f.f24095c);
            oVar.W(-483455358);
            q1.h0 h0VarA = x.s.a(x.i.f35176c, x0.b.H, oVar);
            oVar.W(-1323940314);
            int i10 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarI);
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
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                l.c.r(i10, oVar, i10, hVar3);
            }
            l.c.v(oVar, aVarH, oVar, 0, 2058660585);
            oVar.W(76440827);
            kg.e eVar = this.f23972a;
            if (eVar != null) {
                l0.p.a(s1.f24544a.a(new d1.u(this.f23975d)), t0.f.b(oVar, 934657765, new b(eVar, i4)), oVar, 48);
            }
            oVar.s(false);
            oVar.W(76441222);
            int i11 = 1;
            kg.e eVar2 = this.f23973b;
            if (eVar2 != null) {
                t1.o(this.f23976e, d7.a((c7) oVar.l(d7.f24060a), k0.d.f25258d), t0.f.b(oVar, 434448772, new f0.a0(i11, eVar, eVar2)), oVar, 384);
            }
            oVar.s(false);
            oVar.W(76442054);
            kg.e eVar3 = this.f23974c;
            if (eVar3 != null) {
                t1.o(this.f23977f, d7.a((c7) oVar.l(d7.f24060a), k0.d.f25260f), t0.f.b(oVar, -796843771, new b(eVar3, i11)), oVar, 384);
            }
            oVar.s(false);
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement(x0.b.J);
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            int i12 = oVar.P;
            l0.e1 e1VarO2 = oVar.o();
            t0.a aVarH2 = q1.v0.h(horizontalAlignElement);
            oVar.Z();
            if (oVar.O) {
                oVar.n(iVar);
            } else {
                oVar.l0();
            }
            l0.p.V(h0VarC, hVar, oVar);
            l0.p.V(e1VarO2, hVar2, oVar);
            if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i12))) {
                l.c.r(i12, oVar, i12, hVar3);
            }
            l.c.v(oVar, aVarH2, oVar, 0, 2058660585);
            c7 c7Var = (c7) oVar.l(d7.f24060a);
            float f10 = k0.d.f25255a;
            t1.o(this.C, d7.a(c7Var, k0.d0.f25265d), this.D, oVar, 0);
            l.c.w(oVar, false, true, false, false);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }
}

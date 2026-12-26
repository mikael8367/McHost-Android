package ef;

import cf.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c1 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20925a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f20926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f20927c;

    public /* synthetic */ c1(boolean z2, t0.a aVar) {
        this.f20926b = z2;
        this.f20927c = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        d1.b0 b0Var;
        int i4 = this.f20925a;
        vf.r rVar = vf.r.f34459a;
        t0.a aVar = this.f20927c;
        boolean z2 = this.f20926b;
        l0.o oVar = (l0.o) obj;
        Integer num = (Integer) obj2;
        switch (i4) {
            case 0:
                if ((num.intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    if (z2) {
                        b0Var = new d1.b0(th.F(new d1.u(of.k.D), new d1.u(of.k.f28725b)), c1.c.f2936b, c1.c.f2937c);
                    } else {
                        long j = of.k.f28725b;
                        b0Var = new d1.b0(th.F(new d1.u(j), new d1.u(j)), c1.c.f2936b, c1.c.f2937c);
                    }
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(androidx.compose.foundation.a.a(x0.l.f35300a, b0Var), 18);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(14);
                    oVar.W(-483455358);
                    q1.h0 h0VarA = x.s.a(fVar, x0.b.H, oVar);
                    oVar.W(-1323940314);
                    int i10 = oVar.P;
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
                    if (oVar.O || !kotlin.jvm.internal.m.a(oVar.M(), Integer.valueOf(i10))) {
                        l.c.r(i10, oVar, i10, hVar);
                    }
                    l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
                    aVar.invoke(x.t.f35249a, oVar, 6);
                    oVar.s(false);
                    com.google.android.recaptcha.internal.a.t(oVar, true, false, false);
                }
                break;
            default:
                num.getClass();
                of.i0.a(z2, aVar, oVar, l0.p.X(49));
                break;
        }
        return rVar;
    }

    public /* synthetic */ c1(boolean z2, t0.a aVar, int i4) {
        this.f20926b = z2;
        this.f20927c = aVar;
    }
}

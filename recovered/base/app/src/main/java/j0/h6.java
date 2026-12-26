package j0;

import com.google.android.gms.internal.ads.fy0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d1.m0 f24194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f24196d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u.n f24197e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f24198f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h6(x0.o oVar, d1.m0 m0Var, long j, float f10, u.n nVar, float f11, t0.a aVar) {
        super(2);
        this.f24193a = oVar;
        this.f24194b = m0Var;
        this.f24195c = j;
        this.f24196d = f10;
        this.f24197e = nVar;
        this.f24198f = f11;
        this.C = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        int iIntValue = ((Number) obj2).intValue() & 3;
        vf.r rVar = vf.r.f34459a;
        if (iIntValue == 2 && oVar.E()) {
            oVar.Q();
            return rVar;
        }
        x0.o oVarA = n1.x.a(y1.l.a(k6.c(this.f24193a, this.f24194b, k6.d(this.f24195c, this.f24196d, oVar), this.f24197e, ((m2.b) oVar.l(t1.c1.f32534e)).W(this.f24198f)), false, r0.G), rVar, new fy0(2, null, 1));
        oVar.W(733328855);
        q1.h0 h0VarC = x.n.c(x0.b.f35284a, true, oVar);
        oVar.W(-1323940314);
        int i4 = oVar.P;
        l0.e1 e1VarO = oVar.o();
        s1.k.f31854y.getClass();
        s1.i iVar = s1.j.f31843b;
        t0.a aVarH = q1.v0.h(oVarA);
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
        this.C.invoke(oVar, 0);
        oVar.s(false);
        oVar.s(true);
        oVar.s(false);
        oVar.s(false);
        return rVar;
    }
}

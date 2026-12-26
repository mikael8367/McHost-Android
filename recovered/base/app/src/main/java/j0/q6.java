package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q6 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f24496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f24497d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(float f10, long j, a2.b0 b0Var, kg.e eVar) {
        super(2);
        this.f24494a = f10;
        this.f24495b = j;
        this.f24496c = b0Var;
        this.f24497d = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            x0.o oVarB = a.a.b(x0.l.f35300a, this.f24494a);
            oVar.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar);
            oVar.W(-1323940314);
            int i4 = oVar.P;
            l0.e1 e1VarO = oVar.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarB);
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
            l.c.s(0, aVarH, new l0.r1(oVar), oVar, 2058660585);
            u6.b(this.f24495b, this.f24496c, this.f24497d, oVar, 0, 0);
            l.c.w(oVar, false, true, false, false);
        }
        return vf.r.f34459a;
    }
}

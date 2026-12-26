package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p6 extends kotlin.jvm.internal.n implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f24468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24470c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(float f10, long j, kg.e eVar) {
        super(3);
        this.f24468a = f10;
        this.f24469b = j;
        this.f24470c = eVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        x0.o oVar = (x0.o) obj;
        l0.o oVar2 = (l0.o) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= oVar2.g(oVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && oVar2.E()) {
            oVar2.Q();
        } else {
            x0.o oVarB = a.a.b(oVar, this.f24468a);
            oVar2.W(733328855);
            q1.h0 h0VarC = x.n.c(x0.b.f35284a, false, oVar2);
            oVar2.W(-1323940314);
            int i4 = oVar2.P;
            l0.e1 e1VarO = oVar2.o();
            s1.k.f31854y.getClass();
            s1.i iVar = s1.j.f31843b;
            t0.a aVarH = q1.v0.h(oVarB);
            oVar2.Z();
            if (oVar2.O) {
                oVar2.n(iVar);
            } else {
                oVar2.l0();
            }
            l0.p.V(h0VarC, s1.j.f31847f, oVar2);
            l0.p.V(e1VarO, s1.j.f31846e, oVar2);
            s1.h hVar = s1.j.f31848g;
            if (oVar2.O || !kotlin.jvm.internal.m.a(oVar2.M(), Integer.valueOf(i4))) {
                l.c.r(i4, oVar2, i4, hVar);
            }
            l.c.s(0, aVarH, new l0.r1(oVar2), oVar2, 2058660585);
            u6.b(this.f24469b, ((c7) oVar2.l(d7.f24060a)).j, this.f24470c, oVar2, 0, 0);
            l.c.w(oVar2, false, true, false, false);
        }
        return vf.r.f34459a;
    }
}

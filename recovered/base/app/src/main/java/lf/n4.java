package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n4 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f27238b;

    public /* synthetic */ n4(t0.a aVar, int i4) {
        this.f27237a = i4;
        this.f27238b = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27237a;
        vf.r rVar = vf.r.f34459a;
        t0.a aVar = this.f27238b;
        l0.o oVar = (l0.o) obj;
        Integer num = (Integer) obj2;
        switch (i4) {
            case 0:
                if ((num.intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    aVar.invoke(Boolean.FALSE, oVar, 54);
                }
                break;
            case 1:
                num.getClass();
                g6.h(aVar, oVar, l0.p.X(7));
                break;
            case 2:
                if ((num.intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    float f10 = 10;
                    x0.o oVarJ = androidx.compose.foundation.layout.a.j(x0.l.f35300a, f10);
                    x.d dVar = x.i.f35174a;
                    x.f fVar = new x.f(f10);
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
            case 3:
                if ((num.intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    aVar.invoke(oVar, 0);
                }
                break;
            case 4:
                num.getClass();
                qf.a1.d(aVar, oVar, l0.p.X(7));
                break;
            default:
                if ((num.intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    aVar.invoke(oVar, 0);
                }
                break;
        }
        return rVar;
    }

    public /* synthetic */ n4(t0.a aVar, int i4, int i10) {
        this.f27237a = i10;
        this.f27238b = aVar;
    }
}

package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b0 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23937a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f23938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f23939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f23940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f23941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f23942f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(t.y0 y0Var, Object obj, kg.c cVar, s.l lVar, v0.r rVar, t0.a aVar) {
        super(2);
        this.f23939c = y0Var;
        this.f23940d = obj;
        this.f23941e = cVar;
        this.f23942f = lVar;
        this.C = rVar;
        this.f23938b = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f23937a) {
            case 0:
                ((Number) obj2).intValue();
                i0.a(this.f23938b, (x0.o) this.f23941e, (t0.a) this.f23939c, (t0.a) this.f23940d, (x.h1) this.f23942f, (b7) this.C, (l0.o) obj, l0.p.X(3463));
                break;
            default:
                l0.o oVar = (l0.o) obj;
                int iIntValue = ((Number) obj2).intValue();
                kg.c cVar = (kg.c) this.f23941e;
                s.l lVar = (s.l) this.f23942f;
                t.y0 y0Var = (t.y0) this.f23939c;
                if ((iIntValue & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-492369756);
                    Object objM = oVar.M();
                    l0.o0 o0Var = l0.k.f26310a;
                    if (objM == o0Var) {
                        objM = (s.t) cVar.invoke(lVar);
                        oVar.i0(objM);
                    }
                    oVar.s(false);
                    s.t tVar = (s.t) objM;
                    t.u0 u0VarC = y0Var.c();
                    l0.a1 a1Var = y0Var.f32481c;
                    Object objC = u0VarC.c();
                    Object obj3 = this.f23940d;
                    Boolean boolValueOf = Boolean.valueOf(kotlin.jvm.internal.m.a(objC, obj3));
                    oVar.W(1157296644);
                    boolean zG = oVar.g(boolValueOf);
                    Object objM2 = oVar.M();
                    if (zG || objM2 == o0Var) {
                        objM2 = kotlin.jvm.internal.m.a(y0Var.c().c(), obj3) ? s.d0.f31703b : ((s.t) cVar.invoke(lVar)).f31761b;
                        oVar.i0(objM2);
                    }
                    oVar.s(false);
                    s.d0 d0Var = (s.d0) objM2;
                    oVar.W(-492369756);
                    Object objM3 = oVar.M();
                    Object obj4 = objM3;
                    if (objM3 == o0Var) {
                        boolean zA = kotlin.jvm.internal.m.a(obj3, a1Var.getValue());
                        s.j jVar = new s.j();
                        jVar.f31724a = zA;
                        oVar.i0(jVar);
                        obj4 = jVar;
                    }
                    oVar.s(false);
                    s.j jVar2 = (s.j) obj4;
                    s.c0 c0Var = tVar.f31760a;
                    x0.o oVarB = androidx.compose.ui.layout.a.b(x0.l.f35300a, new d0.y1(tVar, 5));
                    jVar2.f31724a = kotlin.jvm.internal.m.a(obj3, a1Var.getValue());
                    x0.o oVarJ = oVarB.j(jVar2);
                    s.e eVar = new s.e(obj3, 0);
                    oVar.W(841088387);
                    boolean zG2 = oVar.g(d0Var);
                    Object objM4 = oVar.M();
                    if (zG2 || objM4 == o0Var) {
                        objM4 = new d0.s(d0Var, 11);
                        oVar.i0(objM4);
                    }
                    oVar.s(false);
                    androidx.compose.animation.a.a(y0Var, eVar, oVarJ, c0Var, d0Var, (kg.e) objM4, t0.f.b(oVar, -616195562, new d0.k1(lVar, obj3, (v0.r) this.C, this.f23938b, 2)), oVar, 12582912);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(t0.a aVar, x0.o oVar, t0.a aVar2, t0.a aVar3, x.h1 h1Var, b7 b7Var, int i4) {
        super(2);
        this.f23938b = aVar;
        this.f23941e = oVar;
        this.f23939c = aVar2;
        this.f23940d = aVar3;
        this.f23942f = h1Var;
        this.C = b7Var;
    }
}

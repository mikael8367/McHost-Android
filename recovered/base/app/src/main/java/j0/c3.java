package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c3 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kg.e f23990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b3 f23991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f23992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.e f23993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0.a f23994e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(kg.e eVar, b3 b3Var, boolean z2, kg.e eVar2, t0.a aVar) {
        super(2);
        this.f23990a = eVar;
        this.f23991b = b3Var;
        this.f23992c = z2;
        this.f23993d = eVar2;
        this.f23994e = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        l0.o oVar = (l0.o) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
            oVar.Q();
        } else {
            oVar.W(1426260804);
            boolean z2 = this.f23992c;
            b3 b3Var = this.f23991b;
            kg.e eVar = this.f23990a;
            if (eVar != null) {
                l0.e0 e0Var = s1.f24544a;
                b3Var.getClass();
                oVar.W(-395881771);
                long j = z2 ? b3Var.f23949b : b3Var.f23952e;
                oVar.s(false);
                l0.p.a(e0Var.a(new d1.u(j)), t0.f.b(oVar, 2035552199, new b(eVar, 2)), oVar, 48);
            }
            oVar.s(false);
            l0.e0 e0Var2 = s1.f24544a;
            b3Var.getClass();
            oVar.W(-1023108655);
            l0.t0 t0VarR = l0.p.R(new d1.u(z2 ? b3Var.f23948a : b3Var.f23951d), oVar);
            oVar.s(false);
            l0.h1 h1VarA = e0Var2.a(t0VarR.getValue());
            kg.e eVar2 = this.f23993d;
            l0.p.a(h1VarA, t0.f.b(oVar, -1728894036, new d0.m0(eVar, eVar2, this.f23994e, 3)), oVar, 48);
            if (eVar2 != null) {
                oVar.W(-892832569);
                long j10 = z2 ? b3Var.f23950c : b3Var.f23953f;
                oVar.s(false);
                l0.p.a(e0Var2.a(new d1.u(j10)), t0.f.b(oVar, 580312062, new b(eVar2, 3)), oVar, 48);
            }
        }
        return vf.r.f34459a;
    }
}

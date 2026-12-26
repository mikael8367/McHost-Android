package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u5 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24626c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(v5 v5Var, int i4) {
        super(2);
        this.f24624a = 0;
        t0.a aVar = r1.f24508a;
        this.f24626c = v5Var;
        this.f24625b = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f24624a;
        vf.r rVar = vf.r.f34459a;
        int i10 = this.f24625b;
        Object obj3 = this.f24626c;
        switch (i4) {
            case 0:
                ((Number) obj2).intValue();
                t0.a aVar = r1.f24508a;
                t1.f((v5) obj3, (l0.o) obj, l0.p.X(i10 | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                x.n.a((x0.o) obj3, (l0.o) obj, l0.p.X(i10 | 1));
                break;
            default:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    y.k kVar = (y.k) obj3;
                    z.f fVarL = kVar.f36292b.f36282a.l(i10);
                    ((t0.a) fVarL.f36820c.f25508d).f(kVar.f36293c, Integer.valueOf(i10 - fVarL.f36818a), oVar, 0);
                }
                break;
        }
        return rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u5(Object obj, int i4, int i10) {
        super(2);
        this.f24624a = i10;
        this.f24626c = obj;
        this.f24625b = i4;
    }
}

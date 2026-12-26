package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24552a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0.a f24553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f24554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f24555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f24556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f24557f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(int i4, t0.a aVar, t0.a aVar2, kg.e eVar, kg.e eVar2, z3 z3Var, kg.e eVar3) {
        super(2);
        this.f24554c = i4;
        this.f24553b = aVar;
        this.f24555d = aVar2;
        this.f24556e = eVar;
        this.f24557f = eVar2;
        this.D = z3Var;
        this.C = eVar3;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24552a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    v4.d(this.f24554c, this.f24553b, (t0.a) this.f24555d, (kg.e) this.f24556e, (kg.e) this.f24557f, (z3) this.D, (kg.e) this.C, oVar, 0);
                }
                break;
            case 1:
                ((Number) obj2).intValue();
                t.y0 y0Var = (t.y0) this.f24555d;
                x0.o oVar2 = (x0.o) this.f24556e;
                kg.c cVar = (kg.c) this.f24557f;
                x0.g gVar = (x0.g) this.C;
                kg.c cVar2 = (kg.c) this.D;
                we.c.b(y0Var, oVar2, cVar, gVar, cVar2, this.f24553b, (l0.o) obj, l0.p.X(this.f24554c | 1));
                break;
            default:
                ((Number) obj2).intValue();
                Float f10 = (Float) this.f24555d;
                d1.u uVar = (d1.u) this.f24556e;
                d1.u uVar2 = (d1.u) this.f24557f;
                Float f11 = (Float) this.C;
                Float f12 = (Float) this.D;
                this.f24553b.b(f10, uVar, uVar2, f11, f12, (l0.o) obj, l0.p.X(this.f24554c) | 1);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(t.y0 y0Var, x0.o oVar, kg.c cVar, x0.g gVar, kg.c cVar2, t0.a aVar, int i4) {
        super(2);
        this.f24555d = y0Var;
        this.f24556e = oVar;
        this.f24557f = cVar;
        this.C = gVar;
        this.D = cVar2;
        this.f24553b = aVar;
        this.f24554c = i4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(t0.a aVar, Float f10, d1.u uVar, d1.u uVar2, Float f11, Float f12, int i4) {
        super(2);
        this.f24553b = aVar;
        this.f24555d = f10;
        this.f24556e = uVar;
        this.f24557f = uVar2;
        this.C = f11;
        this.D = f12;
        this.f24554c = i4;
    }
}

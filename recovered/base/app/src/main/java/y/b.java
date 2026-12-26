package y;

import cf.n5;
import x.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ boolean C;
    public final /* synthetic */ kg.c D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f36271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f36272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f36273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x.e f36274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0.f f36275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v.n f36276f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(x0.o oVar, v vVar, t0 t0Var, x.e eVar, x0.f fVar, v.n nVar, boolean z2, kg.c cVar, int i4) {
        super(2);
        this.f36271a = oVar;
        this.f36272b = vVar;
        this.f36273c = t0Var;
        this.f36274d = eVar;
        this.f36275e = fVar;
        this.f36276f = nVar;
        this.C = z2;
        this.D = cVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(196615);
        n5.b(this.f36271a, this.f36272b, this.f36273c, this.f36274d, this.f36275e, this.f36276f, this.C, this.D, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}

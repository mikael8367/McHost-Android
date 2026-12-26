package d0;

import j0.k2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ vf.a E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19205a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f19206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f19207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f19208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19209e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f19210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a2.g gVar, x0.o oVar, a2.b0 b0Var, boolean z2, int i4, int i10, kg.c cVar, kg.c cVar2, int i11) {
        super(2);
        this.f19210f = gVar;
        this.f19206b = oVar;
        this.C = b0Var;
        this.f19207c = z2;
        this.f19208d = i4;
        this.f19209e = i10;
        this.D = cVar;
        this.E = cVar2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f19205a) {
            case 0:
                ((Number) obj2).intValue();
                a2.g gVar = (a2.g) this.f19210f;
                a2.b0 b0Var = (a2.b0) this.C;
                kg.c cVar = (kg.c) this.D;
                kg.c cVar2 = (kg.c) this.E;
                z0.d(gVar, this.f19206b, b0Var, this.f19207c, this.f19208d, this.f19209e, cVar, cVar2, (l0.o) obj, l0.p.X(1));
                break;
            default:
                ((Number) obj2).intValue();
                kg.a aVar = (kg.a) this.f19210f;
                k2 k2Var = (k2) this.C;
                w.k kVar = (w.k) this.D;
                kg.e eVar = (kg.e) this.E;
                j0.t1.i(aVar, this.f19206b, this.f19207c, k2Var, kVar, eVar, (l0.o) obj, l0.p.X(this.f19208d | 1), this.f19209e);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(kg.a aVar, x0.o oVar, boolean z2, k2 k2Var, w.k kVar, kg.e eVar, int i4, int i10) {
        super(2);
        this.f19210f = aVar;
        this.f19206b = oVar;
        this.f19207c = z2;
        this.C = k2Var;
        this.D = kVar;
        this.E = eVar;
        this.f19208d = i4;
        this.f19209e = i10;
    }
}

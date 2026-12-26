package d0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ int D;
    public final /* synthetic */ Map E;
    public final /* synthetic */ int F;
    public final /* synthetic */ int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2.g f19165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f19166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a2.b0 f19167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.c f19168d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19169e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19170f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a2.g gVar, x0.o oVar, a2.b0 b0Var, kg.c cVar, int i4, boolean z2, int i10, int i11, Map map, int i12, int i13) {
        super(2);
        this.f19165a = gVar;
        this.f19166b = oVar;
        this.f19167c = b0Var;
        this.f19168d = cVar;
        this.f19169e = i4;
        this.f19170f = z2;
        this.C = i10;
        this.D = i11;
        this.E = map;
        this.F = i12;
        this.G = i13;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        z0.a(this.f19165a, this.f19166b, this.f19167c, this.f19168d, this.f19169e, this.f19170f, this.C, this.D, this.E, (l0.o) obj, l0.p.X(this.F | 1), this.G);
        return vf.r.f34459a;
    }
}

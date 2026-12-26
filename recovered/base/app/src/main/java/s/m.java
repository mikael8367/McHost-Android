package s;

import t.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ t0.a C;
    public final /* synthetic */ int D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y0 f31735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.n f31736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x0.o f31737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f31738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f31739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.e f31740f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m(y0 y0Var, kg.c cVar, x0.o oVar, c0 c0Var, d0 d0Var, kg.e eVar, t0.a aVar, int i4) {
        super(2);
        this.f31735a = y0Var;
        this.f31736b = (kotlin.jvm.internal.n) cVar;
        this.f31737c = oVar;
        this.f31738d = c0Var;
        this.f31739e = d0Var;
        this.f31740f = eVar;
        this.C = aVar;
        this.D = i4;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [kg.c, kotlin.jvm.internal.n] */
    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        androidx.compose.animation.a.a(this.f31735a, this.f31736b, this.f31737c, this.f31738d, this.f31739e, this.f31740f, this.C, (l0.o) obj, l0.p.X(this.D | 1));
        return vf.r.f34459a;
    }
}

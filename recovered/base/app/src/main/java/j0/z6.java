package j0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z6 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ int C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ int E;
    public final /* synthetic */ int F;
    public final /* synthetic */ Map G;
    public final /* synthetic */ kg.c H;
    public final /* synthetic */ a2.b0 I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a2.g f24808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f24809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f24811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24813f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(a2.g gVar, x0.o oVar, long j, long j10, long j11, long j12, int i4, boolean z2, int i10, int i11, Map map, kg.c cVar, a2.b0 b0Var, int i12) {
        super(2);
        this.f24808a = gVar;
        this.f24809b = oVar;
        this.f24810c = j;
        this.f24811d = j10;
        this.f24812e = j11;
        this.f24813f = j12;
        this.C = i4;
        this.D = z2;
        this.E = i10;
        this.F = i11;
        this.G = map;
        this.H = cVar;
        this.I = b0Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        int iX = l0.p.X(433);
        a7.c(this.f24808a, this.f24809b, this.f24810c, this.f24811d, this.f24812e, this.f24813f, this.C, this.D, this.E, this.F, this.G, this.H, this.I, (l0.o) obj, iX);
        return vf.r.f34459a;
    }
}

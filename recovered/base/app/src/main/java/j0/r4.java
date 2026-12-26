package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r4 extends kotlin.jvm.internal.n implements kg.e {
    public final /* synthetic */ x.h1 C;
    public final /* synthetic */ kg.e D;
    public final /* synthetic */ int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f24521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f24522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0.a f24523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.e f24524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kg.e f24525f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r4(int i4, t0.a aVar, t0.a aVar2, kg.e eVar, kg.e eVar2, x.h1 h1Var, kg.e eVar3, int i10, int i11) {
        super(2);
        this.f24520a = i11;
        this.f24521b = i4;
        this.f24522c = aVar;
        this.f24523d = aVar2;
        this.f24524e = eVar;
        this.f24525f = eVar2;
        this.C = h1Var;
        this.D = eVar3;
        this.E = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24520a) {
            case 0:
                ((Number) obj2).intValue();
                v4.a(this.f24521b, this.f24522c, this.f24523d, this.f24524e, this.f24525f, this.C, this.D, (l0.o) obj, l0.p.X(this.E | 1));
                break;
            case 1:
                ((Number) obj2).intValue();
                v4.d(this.f24521b, this.f24522c, this.f24523d, this.f24524e, this.f24525f, this.C, this.D, (l0.o) obj, l0.p.X(this.E | 1));
                break;
            default:
                ((Number) obj2).intValue();
                v4.c(this.f24521b, this.f24522c, this.f24523d, this.f24524e, this.f24525f, this.C, this.D, (l0.o) obj, l0.p.X(this.E | 1));
                break;
        }
        return vf.r.f34459a;
    }
}

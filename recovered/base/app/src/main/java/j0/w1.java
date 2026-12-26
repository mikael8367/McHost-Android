package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w1 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x0.o f24671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f24672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f24673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f24675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x0.o oVar, float f10, long j, int i4, int i10) {
        super(2);
        this.f24671a = oVar;
        this.f24672b = f10;
        this.f24673c = j;
        this.f24674d = i4;
        this.f24675e = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        t1.h(this.f24671a, this.f24672b, this.f24673c, (l0.o) obj, l0.p.X(this.f24674d | 1), this.f24675e);
        return vf.r.f34459a;
    }
}

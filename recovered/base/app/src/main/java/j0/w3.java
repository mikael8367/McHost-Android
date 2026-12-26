package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w3 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f24682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.a f24683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f24684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f24685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w3(long j, kg.a aVar, boolean z2, int i4) {
        super(2);
        this.f24682a = j;
        this.f24683b = aVar;
        this.f24684c = z2;
        this.f24685d = i4;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((Number) obj2).intValue();
        t1.r(this.f24682a, this.f24683b, this.f24684c, (l0.o) obj, l0.p.X(this.f24685d | 1));
        return vf.r.f34459a;
    }
}

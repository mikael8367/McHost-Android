package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p0 f21417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f21418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p0 f21419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p0 f21420e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21421a;

    static {
        int i4 = 1;
        f21417b = new p0(i4, 0);
        f21418c = new p0(i4, 1);
        f21419d = new p0(i4, 2);
        f21420e = new p0(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0(int i4, int i10) {
        super(i4);
        this.f21421a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21421a) {
            case 0:
                long j = ((c1.c) obj).f2940a;
                return d9.a.o(j) ? new t.k(c1.c.d(j), c1.c.e(j)) : s0.f21442a;
            case 1:
                t.k kVar = (t.k) obj;
                return new c1.c(d9.a.a(kVar.f32404a, kVar.f32405b));
            case 2:
                return new d1(((Number) obj).longValue());
            default:
                return vf.r.f34459a;
        }
    }
}

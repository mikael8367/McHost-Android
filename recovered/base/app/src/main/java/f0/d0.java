package f0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d0 f21276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d0 f21277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d0 f21278d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21279a;

    static {
        int i4 = 0;
        f21276b = new d0(i4, 0);
        f21277c = new d0(i4, 1);
        f21278d = new d0(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d0(int i4, int i10) {
        super(i4);
        this.f21279a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f21279a) {
            case 0:
                return new d1(1L);
            case 1:
                return null;
            default:
                return p1.f21423b;
        }
    }
}

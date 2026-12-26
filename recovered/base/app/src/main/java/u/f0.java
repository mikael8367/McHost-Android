package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f0 extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f0 f33082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f33083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f33084d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33085a;

    static {
        int i4 = 0;
        f33082b = new f0(i4, 0);
        f33083c = new f0(i4, 1);
        f33084d = new f0(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(int i4, int i10) {
        super(i4);
        this.f33085a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f33085a) {
            case 0:
                return null;
            case 1:
                return y.f33185b;
            case 2:
                return new c1();
            default:
                return new n1(0);
        }
    }
}

package t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f32623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o f32624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final o f32625d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32626a;

    static {
        int i4 = 1;
        f32623b = new o(i4, 0);
        f32624c = new o(i4, 1);
        f32625d = new o(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i4, int i10) {
        super(i4);
        this.f32626a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f32626a) {
            case 0:
                return vf.r.f34459a;
            case 1:
                return Boolean.FALSE;
            default:
                return Boolean.valueOf(f0.n(obj));
        }
    }
}

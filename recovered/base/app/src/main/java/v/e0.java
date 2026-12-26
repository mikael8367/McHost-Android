package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e0 f33701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f33702c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33703a;

    static {
        int i4 = 1;
        f33701b = new e0(i4, 0);
        f33702c = new e0(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(int i4, int i10) {
        super(i4);
        this.f33703a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f33703a) {
            case 0:
                return Boolean.TRUE;
            default:
                return Boolean.valueOf(!(((n1.q) obj).f28325i == 2));
        }
    }
}

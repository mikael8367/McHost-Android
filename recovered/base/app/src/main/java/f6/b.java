package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f21614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f21615c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21616a;

    static {
        int i4 = 1;
        f21614b = new b(i4, 0);
        f21615c = new b(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, int i10) {
        super(i4);
        this.f21616a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f21616a) {
            case 0:
                return vf.r.f34459a;
            default:
                return (i) obj;
        }
    }
}

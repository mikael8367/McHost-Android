package g2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {
    public static final e C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f21827b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f21828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f21829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f21830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f21831f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21832a;

    static {
        int i4 = 1;
        f21827b = new e(i4, 0);
        f21828c = new e(i4, 1);
        f21829d = new e(i4, 2);
        f21830e = new e(i4, 3);
        f21831f = new e(i4, 4);
        C = new e(i4, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i10) {
        super(i4);
        this.f21832a = i10;
    }

    @Override // kg.c
    public final /* synthetic */ Object invoke(Object obj) {
        switch (this.f21832a) {
            case 0:
                float[] fArr = ((d1.c0) obj).f19294a;
                break;
            case 1:
                float[] fArr2 = ((d1.c0) obj).f19294a;
                break;
            case 2:
                break;
            case 3:
                int i4 = ((l) obj).f21854a;
                break;
            case 4:
                break;
            default:
                int i10 = ((l) obj).f21854a;
                break;
        }
        return vf.r.f34459a;
    }
}

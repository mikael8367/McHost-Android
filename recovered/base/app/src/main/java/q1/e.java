package q1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f30177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f30178c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30179a;

    static {
        int i4 = 0;
        f30177b = new e(i4, 0);
        f30178c = new e(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i10) {
        super(i4);
        this.f30179a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f30179a) {
            case 0:
                return null;
            case 1:
                return null;
            default:
                return new androidx.compose.ui.node.a(3);
        }
    }
}

package q2;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f30265b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f30266c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f30267d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30268a;

    static {
        int i4 = 0;
        f30265b = new d(i4, 0);
        f30266c = new d(i4, 1);
        f30267d = new d(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i4, int i10) {
        super(i4);
        this.f30268a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f30268a) {
            case 0:
                return UUID.randomUUID();
            case 1:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}

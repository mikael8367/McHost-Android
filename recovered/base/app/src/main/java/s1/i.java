package s1;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f31835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f31836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f31837d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31838a;

    static {
        int i4 = 0;
        f31835b = new i(i4, 0);
        f31836c = new i(i4, 1);
        f31837d = new i(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i4, int i10) {
        super(i4);
        this.f31838a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f31838a) {
            case 0:
                return new androidx.compose.ui.node.a(2);
            case 1:
                return new LinkedHashMap();
            default:
                return new androidx.compose.ui.node.a(3);
        }
    }
}

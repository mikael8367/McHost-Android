package u0;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f33218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f33219c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33220a;

    static {
        int i4 = 0;
        f33218b = new h(i4, 0);
        f33219c = new h(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4, int i10) {
        super(i4);
        this.f33220a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f33220a) {
            case 0:
                return new g(new LinkedHashMap());
            default:
                return null;
        }
    }
}

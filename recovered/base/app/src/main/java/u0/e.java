package u0;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f33208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f33209c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33210a;

    static {
        int i4 = 1;
        f33208b = new e(i4, 0);
        f33209c = new e(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i4, int i10) {
        super(i4);
        this.f33210a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f33210a) {
            case 0:
                return new g((Map) obj);
            default:
                return obj;
        }
    }
}

package e;

import java.util.UUID;
import kotlin.jvm.internal.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends n implements kg.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f20347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f20348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f20349d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20350a;

    static {
        int i4 = 0;
        f20347b = new c(i4, 0);
        f20348c = new c(i4, 1);
        f20349d = new c(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i4, int i10) {
        super(i4);
        this.f20350a = i10;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f20350a) {
            case 0:
                return UUID.randomUUID().toString();
            case 1:
                return null;
            default:
                return null;
        }
    }
}

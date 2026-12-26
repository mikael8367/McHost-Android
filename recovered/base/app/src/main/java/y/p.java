package y;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p f36312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f36313c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f36314d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36315a;

    static {
        int i4 = 1;
        f36312b = new p(i4, 0);
        f36313c = new p(i4, 1);
        f36314d = new p(i4, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p(int i4, int i10) {
        super(i4);
        this.f36315a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f36315a) {
            case 0:
                return vf.r.f34459a;
            case 1:
                ((Number) obj).intValue();
                return null;
            case 2:
                List list = (List) obj;
                return new v(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            default:
                ((Number) obj).intValue();
                return null;
        }
    }
}

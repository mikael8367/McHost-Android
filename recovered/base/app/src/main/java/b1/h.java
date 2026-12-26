package b1;

import cf.j3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends kotlin.jvm.internal.n implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f1824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f1825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f1826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f1827e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1828a;

    static {
        int i4 = 1;
        f1824b = new h(i4, 0);
        f1825c = new h(i4, 1);
        f1826d = new h(i4, 2);
        f1827e = new h(i4, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i4, int i10) {
        super(i4);
        this.f1828a = i10;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f1828a) {
            case 0:
                int i4 = ((b) obj).f1813a;
                return k.f1839b;
            case 1:
                int i10 = ((b) obj).f1813a;
                return k.f1839b;
            case 2:
                return Boolean.valueOf(j3.u((o) obj));
            default:
                return Boolean.valueOf(j3.u((o) obj));
        }
    }
}

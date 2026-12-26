package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x2 implements kg.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final x2 f2804b = new x2(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x2 f2805c = new x2(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2806a;

    public /* synthetic */ x2(int i4) {
        this.f2806a = i4;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        switch (this.f2806a) {
            case 0:
                g2 it = (g2) obj;
                kotlin.jvm.internal.m.f(it, "it");
                return a.o(it);
            default:
                g2 it2 = (g2) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                return a.o(it2);
        }
    }
}

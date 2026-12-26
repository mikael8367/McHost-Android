package q2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f30288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f30289c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30290a;

    static {
        int i4 = 2;
        f30288b = new l(i4, 0);
        f30289c = new l(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i4, int i10) {
        super(i4);
        this.f30290a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f30290a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar2.E()) {
                    oVar2.Q();
                }
                break;
        }
        return vf.r.f34459a;
    }
}

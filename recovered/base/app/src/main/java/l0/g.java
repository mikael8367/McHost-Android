package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g f26274b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f26275c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26276a;

    static {
        int i4 = 2;
        f26274b = new g(i4, 0);
        f26275c = new g(i4, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i4, int i10) {
        super(i4);
        this.f26276a = i10;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f26276a) {
            case 0:
                o oVar = (o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                }
                break;
            default:
                o oVar2 = (o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar2.E()) {
                    oVar2.Q();
                }
                break;
        }
        return vf.r.f34459a;
    }
}

package y;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36287a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f36288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i4, Object obj, k kVar) {
        super(2);
        this.f36288b = kVar;
        this.f36289c = i4;
        this.f36290d = obj;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f36287a) {
            case 0:
                ((Number) obj2).intValue();
                int iX = l0.p.X(65);
                this.f36288b.a(this.f36289c, this.f36290d, (l0.o) obj, iX);
                break;
            default:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    this.f36288b.a(this.f36289c, this.f36290d, oVar, 64);
                }
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, int i4, Object obj, int i10) {
        super(2);
        this.f36288b = kVar;
        this.f36289c = i4;
        this.f36290d = obj;
    }
}

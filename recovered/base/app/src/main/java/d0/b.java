package d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18970a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x0.o f18971b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(x0.o oVar) {
        super(2);
        this.f18971b = oVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f18970a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(1275643845);
                    g.b(this.f18971b, oVar, 0);
                    oVar.s(false);
                }
                break;
            default:
                ((Number) obj2).intValue();
                int iX = l0.p.X(1);
                g.b(this.f18971b, (l0.o) obj, iX);
                break;
        }
        return vf.r.f34459a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(x0.o oVar, int i4) {
        super(2);
        this.f18971b = oVar;
    }
}

package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o6 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24440c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o6(long j, kg.e eVar, int i4) {
        super(2);
        this.f24438a = i4;
        this.f24439b = j;
        this.f24440c = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24438a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    u6.b(this.f24439b, null, this.f24440c, oVar, 0, 2);
                }
                break;
            case 1:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    u6.b(this.f24439b, null, this.f24440c, oVar2, 0, 2);
                }
                break;
            default:
                l0.o oVar3 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar3.E()) {
                    oVar3.Q();
                } else {
                    l0.p.a(s1.f24544a.a(new d1.u(this.f24439b)), this.f24440c, oVar3, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

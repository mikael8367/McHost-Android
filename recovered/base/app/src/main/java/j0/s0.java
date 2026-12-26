package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f24541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f24542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf.a f24543d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0(long j, Object obj, vf.a aVar, int i4) {
        super(2);
        this.f24540a = i4;
        this.f24541b = j;
        this.f24542c = obj;
        this.f24543d = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f24540a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    t1.o(this.f24541b, ((c7) oVar.l(d7.f24060a)).f24018m, t0.f.b(oVar, 1327513942, new f0.a0(3, (x.t0) this.f24542c, (kg.f) this.f24543d)), oVar, 384);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    u6.b(this.f24541b, (a2.b0) this.f24542c, (kg.e) this.f24543d, oVar2, 0, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

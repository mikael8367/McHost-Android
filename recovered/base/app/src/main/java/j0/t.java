package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kg.e f24567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0.a f24568c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t(kg.e eVar, t0.a aVar, int i4) {
        super(2);
        this.f24566a = i4;
        this.f24567b = eVar;
        this.f24568c = aVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f24566a;
        vf.r rVar = vf.r.f34459a;
        int i10 = 0;
        t0.a aVar = this.f24568c;
        kg.e eVar = this.f24567b;
        switch (i4) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    oVar.W(-1969500671);
                    if (eVar != null) {
                        eVar.invoke(oVar, 0);
                    }
                    oVar.s(false);
                    aVar.invoke(oVar, 0);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    float f10 = w.f24663a;
                    f.b(t0.f.b(oVar2, -909933713, new t(eVar, aVar, i10)), oVar2, 438);
                }
                break;
        }
        return rVar;
    }
}

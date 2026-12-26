package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t2 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22768a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f22769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.a f22770c;

    public /* synthetic */ t2(kg.a aVar, boolean z2) {
        this.f22770c = aVar;
        this.f22769b = z2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22768a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    of.f0.o(this.f22770c, null, !this.f22769b, null, null, null, null, c3.f22349h, oVar, 805306368, 506);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    of.f0.o(this.f22770c, null, !this.f22769b, null, null, null, null, lf.x.H, oVar2, 805306368, 506);
                }
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ t2(boolean z2, kg.a aVar) {
        this.f22769b = z2;
        this.f22770c = aVar;
    }
}

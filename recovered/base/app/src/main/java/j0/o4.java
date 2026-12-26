package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.google.android.gms.internal.ads.q3 f24434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.e f24435c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o4(com.google.android.gms.internal.ads.q3 q3Var, kg.e eVar, int i4) {
        super(2);
        this.f24433a = i4;
        this.f24434b = q3Var;
        this.f24435c = eVar;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24433a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    l0.p.a(v4.f24653b.a(this.f24434b), this.f24435c, oVar, 0);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    l0.p.a(v4.f24653b.a(this.f24434b), this.f24435c, oVar2, 0);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

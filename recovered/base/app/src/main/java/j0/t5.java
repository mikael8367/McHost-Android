package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t5 extends kotlin.jvm.internal.n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v5 f24593b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(v5 v5Var, int i4) {
        super(2);
        this.f24592a = i4;
        switch (i4) {
            case 1:
                this.f24593b = v5Var;
                super(2);
                break;
            default:
                t0.a aVar = r1.f24508a;
                this.f24593b = v5Var;
                break;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f24592a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    t0.a aVar = r1.f24508a;
                    v5 v5Var = this.f24593b;
                    kotlin.jvm.internal.m.c(v5Var);
                    aVar.invoke(v5Var, oVar, 0);
                }
                break;
            default:
                l0.o oVar2 = (l0.o) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && oVar2.E()) {
                    oVar2.Q();
                } else {
                    a7.b(this.f24593b.f24655a.f24692a, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, oVar2, 0, 0, 131070);
                }
                break;
        }
        return vf.r.f34459a;
    }
}

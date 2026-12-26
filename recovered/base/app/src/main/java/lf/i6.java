package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i6 implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h6 f27048b;

    public /* synthetic */ i6(h6 h6Var, int i4, int i10) {
        this.f27047a = i10;
        this.f27048b = h6Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i4 = this.f27047a;
        l0.o oVar = (l0.o) obj;
        ((Integer) obj2).getClass();
        switch (i4) {
            case 0:
                x.F0(this.f27048b, oVar, l0.p.X(1));
                break;
            default:
                x.r0(this.f27048b, oVar, l0.p.X(1));
                break;
        }
        return vf.r.f34459a;
    }
}

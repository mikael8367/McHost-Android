package kf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26018a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r4.a0 f26019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s0 f26020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f26021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f26022e;

    public /* synthetic */ n(r4.a0 a0Var, s0 s0Var, String str, String str2) {
        this.f26019b = a0Var;
        this.f26020c = s0Var;
        this.f26021d = str;
        this.f26022e = str2;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.f26018a) {
            case 0:
                l0.o oVar = (l0.o) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && oVar.E()) {
                    oVar.Q();
                } else {
                    h0.b(this.f26019b, this.f26020c, this.f26021d, this.f26022e, oVar, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                int iX = l0.p.X(1);
                h0.b(this.f26019b, this.f26020c, this.f26021d, this.f26022e, (l0.o) obj, iX);
                break;
        }
        return vf.r.f34459a;
    }

    public /* synthetic */ n(r4.a0 a0Var, s0 s0Var, String str, String str2, int i4) {
        this.f26019b = a0Var;
        this.f26020c = s0Var;
        this.f26021d = str;
        this.f26022e = str2;
    }
}

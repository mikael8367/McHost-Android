package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class u1 extends cg.c {
    public long C;
    public long D;
    public long E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public /* synthetic */ Object O;
    public final /* synthetic */ w1 P;
    public int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f4963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f4964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f4965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(w1 w1Var, cg.c cVar) {
        super(cVar);
        this.P = w1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.O = obj;
        this.Q |= Integer.MIN_VALUE;
        return w1.c(this.P, null, 0L, null, 0, this);
    }
}

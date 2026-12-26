package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f31052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f31053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2 f31054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f31055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f31054c = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31053b = obj;
        this.f31055d |= Integer.MIN_VALUE;
        return this.f31054c.a(null, this);
    }
}

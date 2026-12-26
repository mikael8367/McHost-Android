package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p2 f30713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30714d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i2(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f30713c = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30712b = obj;
        this.f30714d |= Integer.MIN_VALUE;
        return this.f30713c.u(null, this);
    }
}

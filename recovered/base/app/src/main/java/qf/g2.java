package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p2 f30657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30658c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f30657b = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30656a = obj;
        this.f30658c |= Integer.MIN_VALUE;
        return this.f30657b.p(this);
    }
}

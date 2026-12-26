package j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h2 f24145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h2 f24147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24148d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, cg.c cVar) {
        super(cVar);
        this.f24147c = h2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f24146b = obj;
        this.f24148d |= Integer.MIN_VALUE;
        return this.f24147c.b(this);
    }
}

package wg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f35078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35079c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, cg.c cVar) {
        super(cVar);
        this.f35078b = hVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f35077a = obj;
        this.f35079c |= Integer.MIN_VALUE;
        Object objD = this.f35078b.D(null, 0, 0L, this);
        return objD == bg.a.f2840a ? objD : new o(objD);
    }
}

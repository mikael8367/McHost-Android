package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(x xVar, cg.c cVar) {
        super(cVar);
        this.f740c = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f739b = obj;
        this.f741d |= Integer.MIN_VALUE;
        return this.f740c.d(null, this);
    }
}

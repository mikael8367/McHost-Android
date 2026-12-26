package y4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f36493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f36495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36496d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, ag.c cVar) {
        super(cVar);
        this.f36495c = gVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36494b = obj;
        this.f36496d |= Integer.MIN_VALUE;
        return g.d(this.f36495c, null, this);
    }
}

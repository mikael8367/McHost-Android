package m1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f28079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f28080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f28081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f28082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f28083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28084f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar, cg.c cVar) {
        super(cVar);
        this.f28083e = gVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f28082d = obj;
        this.f28084f |= Integer.MIN_VALUE;
        return this.f28083e.Q(0L, 0L, this);
    }
}

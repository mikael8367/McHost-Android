package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class md extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f4332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f4334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f4335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public md(od odVar, cg.c cVar) {
        super(cVar);
        this.f4335e = odVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4334d = obj;
        this.f4336f |= Integer.MIN_VALUE;
        return this.f4335e.h(null, null, this);
    }
}

package y3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f36470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f36472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36473d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, cg.c cVar2) {
        super(cVar2);
        this.f36472c = cVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36471b = obj;
        this.f36473d |= Integer.MIN_VALUE;
        return this.f36472c.shouldMigrate(null, this);
    }
}

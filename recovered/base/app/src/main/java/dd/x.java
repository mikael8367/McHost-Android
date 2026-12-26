package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f19705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19706b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p f19707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19708d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(p pVar, cg.c cVar) {
        super(cVar);
        this.f19707c = pVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19706b = obj;
        this.f19708d |= Integer.MIN_VALUE;
        return this.f19707c.a(null, this);
    }
}

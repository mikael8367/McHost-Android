package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ic.v f34572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f34573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ic.v f34574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34575d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ic.v vVar, cg.c cVar) {
        super(cVar);
        this.f34574c = vVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34573b = obj;
        this.f34575d |= Integer.MIN_VALUE;
        return this.f34574c.a(this);
    }
}

package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f21641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.e f21643c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(d6.e eVar, ag.c cVar) {
        super(cVar);
        this.f21643c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f21641a = obj;
        this.f21642b |= Integer.MIN_VALUE;
        return this.f21643c.emit(null, this);
    }
}

package f6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f21632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.e f21634c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(d6.e eVar, ag.c cVar) {
        super(cVar);
        this.f21634c = eVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f21632a = obj;
        this.f21633b |= Integer.MIN_VALUE;
        return this.f21634c.emit(null, this);
    }
}

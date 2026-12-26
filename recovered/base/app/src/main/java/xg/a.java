package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public yg.s f36037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d6.f f36039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36040d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d6.f fVar, ag.c cVar) {
        super(cVar);
        this.f36039c = fVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36038b = obj;
        this.f36040d |= Integer.MIN_VALUE;
        return this.f36039c.collect(null, this);
    }
}

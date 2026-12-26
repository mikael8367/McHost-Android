package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f33048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f33049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f33051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar, cg.c cVar) {
        super(cVar);
        this.f33051d = dVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33050c = obj;
        this.f33052e |= Integer.MIN_VALUE;
        return this.f33051d.d(0L, null, this);
    }
}

package we;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f35019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f35020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f35021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f35022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f35023e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(m mVar, ag.c cVar) {
        super(cVar);
        this.f35022d = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f35021c = obj;
        this.f35023e |= Integer.MIN_VALUE;
        return m.q(this.f35022d, null, this);
    }
}

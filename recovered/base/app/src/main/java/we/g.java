package we;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends cg.c {
    public /* synthetic */ Object C;
    public final /* synthetic */ m D;
    public int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f35001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f35002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public xe.g f35003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f35004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public xe.g f35005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f35006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(m mVar, ag.c cVar) {
        super(cVar);
        this.D = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return m.n(this.D, null, this);
    }
}

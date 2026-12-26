package we;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f35013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public xe.g f35014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f35015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f35016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f35017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f35018f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(m mVar, ag.c cVar) {
        super(cVar);
        this.f35017e = mVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f35016d = obj;
        this.f35018f |= Integer.MIN_VALUE;
        return m.p(this.f35017e, null, 0, this);
    }
}

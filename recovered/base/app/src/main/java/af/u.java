package af;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public xe.g f852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f856e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(x xVar, cg.c cVar) {
        super(cVar);
        this.f855d = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f854c = obj;
        this.f856e |= Integer.MIN_VALUE;
        return this.f855d.l(null, false, this);
    }
}

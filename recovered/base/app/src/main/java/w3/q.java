package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x f34636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.b f34637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f34639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34640e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar, cg.c cVar) {
        super(cVar);
        this.f34639d = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34638c = obj;
        this.f34640e |= Integer.MIN_VALUE;
        return x.b(this.f34639d, this);
    }
}

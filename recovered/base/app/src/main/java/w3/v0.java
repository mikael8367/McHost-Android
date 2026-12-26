package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public dh.b f34681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f34683d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34684e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var, cg.c cVar) {
        super(cVar);
        this.f34683d = x0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34682c = obj;
        this.f34684e |= Integer.MIN_VALUE;
        return this.f34683d.c(null, this);
    }
}

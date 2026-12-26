package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f34644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public x f34645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.t f34646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f34648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34649f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(x xVar, cg.c cVar) {
        super(cVar);
        this.f34648e = xVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34647d = obj;
        this.f34649f |= Integer.MIN_VALUE;
        return x.c(this.f34648e, null, this);
    }
}

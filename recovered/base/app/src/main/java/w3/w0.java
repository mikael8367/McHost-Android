package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public dh.b f34689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34691c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f34692d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34693e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(x0 x0Var, cg.c cVar) {
        super(cVar);
        this.f34692d = x0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34691c = obj;
        this.f34693e |= Integer.MIN_VALUE;
        return this.f34692d.a(null, this);
    }
}

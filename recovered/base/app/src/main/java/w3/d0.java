package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f34549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34550b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34551c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g0 f34552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34553e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e0 f34554f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, cg.c cVar) {
        super(cVar);
        this.f34554f = e0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34553e = obj;
        this.C |= Integer.MIN_VALUE;
        return this.f34554f.b(null, this);
    }
}

package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u0 f33818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u0 f33820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, cg.c cVar) {
        super(cVar);
        this.f33820c = u0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33819b = obj;
        this.f33821d |= Integer.MIN_VALUE;
        return this.f33820c.a(this);
    }
}

package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l0 f2501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2502d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(l0 l0Var, cg.c cVar) {
        super(cVar);
        this.f2501c = l0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2500b = obj;
        this.f2502d |= Integer.MIN_VALUE;
        return this.f2501c.b(this);
    }
}

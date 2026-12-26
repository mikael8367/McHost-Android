package u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n0 f33105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w.h f33106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f33108d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(n0 n0Var, cg.c cVar) {
        super(cVar);
        this.f33108d = n0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33107c = obj;
        this.f33109e |= Integer.MIN_VALUE;
        return this.f33108d.z0(this);
    }
}

package w3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f34541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public z f34542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f34543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f34544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f34545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f34546f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, cg.c cVar) {
        super(cVar);
        this.f34545e = e0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f34544d = obj;
        this.f34546f |= Integer.MIN_VALUE;
        return this.f34545e.a(null, this);
    }
}

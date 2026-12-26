package dd;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c1 f19568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f1 f19570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19571e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var, ag.c cVar) {
        super(cVar);
        this.f19570d = f1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19569c = obj;
        this.f19571e |= Integer.MIN_VALUE;
        return f1.a(this.f19570d, null, null, this);
    }
}

package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0 f5322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f5323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f5324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f5325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f5326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5327f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(g3 g3Var, cg.c cVar) {
        super(cVar);
        this.f5326e = g3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5325d = obj;
        this.f5327f |= Integer.MIN_VALUE;
        return this.f5326e.a(null, null, this);
    }
}

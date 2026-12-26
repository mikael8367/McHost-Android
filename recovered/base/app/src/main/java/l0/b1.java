package l0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c1 f26235a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public kg.c f26236b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26237c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f26238d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(c1 c1Var, cg.c cVar) {
        super(cVar);
        this.f26238d = c1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f26237c = obj;
        this.f26239e |= Integer.MIN_VALUE;
        return this.f26238d.X(null, this);
    }
}

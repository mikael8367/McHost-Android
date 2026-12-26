package t1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0 f32524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q.f f32525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public wg.c f32526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f32527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f32528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32529f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, cg.c cVar) {
        super(cVar);
        this.f32528e = e0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f32527d = obj;
        this.f32529f |= Integer.MIN_VALUE;
        return this.f32528e.g(this);
    }
}

package xg;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k1 f36111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public yg.s f36112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k1 f36114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(k1 k1Var, cg.c cVar) {
        super(cVar);
        this.f36114d = k1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f36113c = obj;
        this.f36115e |= Integer.MIN_VALUE;
        return this.f36114d.a(this);
    }
}

package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f31139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f31140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31141c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f31142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f31142d = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31141c = obj;
        this.f31143e |= Integer.MIN_VALUE;
        return this.f31142d.d(null, null, this);
    }
}

package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f31082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f31083b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f31084c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p2 f31085d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f31086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(p2 p2Var, cg.c cVar) {
        super(cVar);
        this.f31085d = p2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31084c = obj;
        this.f31086e |= Integer.MIN_VALUE;
        return this.f31085d.b(null, this);
    }
}

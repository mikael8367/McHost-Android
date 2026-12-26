package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a9 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qj f3218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h9 f3220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3221d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a9(h9 h9Var, cg.c cVar) {
        super(cVar);
        this.f3220c = h9Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f3219b = obj;
        this.f3221d |= Integer.MIN_VALUE;
        return this.f3220c.c(null, this);
    }
}

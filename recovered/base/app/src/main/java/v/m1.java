package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o1 f33771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o1 f33773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33774d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(o1 o1Var, cg.c cVar) {
        super(cVar);
        this.f33773c = o1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33772b = obj;
        this.f33774d |= Integer.MIN_VALUE;
        return this.f33773c.c(0L, this);
    }
}

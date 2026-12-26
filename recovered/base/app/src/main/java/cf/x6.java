package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x6 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f5247a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z6 f5248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5249c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x6(z6 z6Var, cg.c cVar) {
        super(cVar);
        this.f5248b = z6Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f5247a = obj;
        this.f5249c |= Integer.MIN_VALUE;
        return this.f5248b.i(null, 0, null, this);
    }
}

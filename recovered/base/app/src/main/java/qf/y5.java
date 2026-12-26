package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y5 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f31152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a6 f31153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f31154c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(a6 a6Var, cg.c cVar) {
        super(cVar);
        this.f31153b = a6Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f31152a = obj;
        this.f31154c |= Integer.MIN_VALUE;
        return this.f31153b.a(null, null, this);
    }
}

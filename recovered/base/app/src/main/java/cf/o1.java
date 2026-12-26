package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f4480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4481c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(w1 w1Var, cg.c cVar) {
        super(cVar);
        this.f4480b = w1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4479a = obj;
        this.f4481c |= Integer.MIN_VALUE;
        return w1.a(this.f4480b, null, null, this);
    }
}

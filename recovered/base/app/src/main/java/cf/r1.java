package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w1 f4730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4731c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(w1 w1Var, cg.c cVar) {
        super(cVar);
        this.f4730b = w1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4729a = obj;
        this.f4731c |= Integer.MIN_VALUE;
        return w1.b(this.f4730b, null, null, null, this);
    }
}

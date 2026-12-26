package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class p0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f30897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30898c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(r0 r0Var, cg.c cVar) {
        super(cVar);
        this.f30897b = r0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30896a = obj;
        this.f30898c |= Integer.MIN_VALUE;
        return this.f30897b.e(this);
    }
}

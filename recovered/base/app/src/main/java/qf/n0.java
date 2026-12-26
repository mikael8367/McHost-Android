package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f30838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30839c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var, ag.c cVar) {
        super(cVar);
        this.f30838b = r0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30837a = obj;
        this.f30839c |= Integer.MIN_VALUE;
        return this.f30838b.d(0L, null, this);
    }
}

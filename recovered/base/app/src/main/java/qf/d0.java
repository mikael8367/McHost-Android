package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f30577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30578c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var, cg.c cVar) {
        super(cVar);
        this.f30577b = i0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30576a = obj;
        this.f30578c |= Integer.MIN_VALUE;
        return this.f30577b.a(null, this);
    }
}

package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m5 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n5 f30835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m5(n5 n5Var, cg.c cVar) {
        super(cVar);
        this.f30835c = n5Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30834b = obj;
        this.f30836d |= Integer.MIN_VALUE;
        return this.f30835c.b(null, null, this);
    }
}

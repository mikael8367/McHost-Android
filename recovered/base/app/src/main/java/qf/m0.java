package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class m0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f30818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r0 f30819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30820c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(r0 r0Var, cg.c cVar) {
        super(cVar);
        this.f30819b = r0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30818a = obj;
        this.f30820c |= Integer.MIN_VALUE;
        Object objC = this.f30819b.c(null, this);
        return objC == bg.a.f2840a ? objC : new vf.i(objC);
    }
}

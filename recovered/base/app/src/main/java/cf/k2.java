package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k2 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public qj f4112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f4113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f4114c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f4115d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(v2 v2Var, cg.c cVar) {
        super(cVar);
        this.f4115d = v2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f4114c = obj;
        this.f4116e |= Integer.MIN_VALUE;
        return this.f4115d.c(null, this);
    }
}

package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l5 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ n5 f30810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30811d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(n5 n5Var, cg.c cVar) {
        super(cVar);
        this.f30810c = n5Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30809b = obj;
        this.f30811d |= Integer.MIN_VALUE;
        return this.f30810c.a(null, null, false, this);
    }
}

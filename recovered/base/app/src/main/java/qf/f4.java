package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f4 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f30638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g4 f30639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(g4 g4Var, cg.c cVar) {
        super(cVar);
        this.f30639c = g4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30638b = obj;
        this.f30640d |= Integer.MIN_VALUE;
        return this.f30639c.a(false, this);
    }
}

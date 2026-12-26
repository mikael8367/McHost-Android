package df;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class k4 extends cg.c {
    public int C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public u3 f19982a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f19983b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f19986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l4 f19987f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(l4 l4Var, cg.c cVar) {
        super(cVar);
        this.f19987f = l4Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f19986e = obj;
        this.C |= Integer.MIN_VALUE;
        return l4.C(this.f19987f, null, this);
    }
}

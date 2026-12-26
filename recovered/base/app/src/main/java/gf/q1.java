package gf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends cg.c {
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public /* synthetic */ Object H;
    public final /* synthetic */ l2 I;
    public int J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f22716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l2 f22717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f22718f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(l2 l2Var, cg.c cVar) {
        super(cVar);
        this.I = l2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.H = obj;
        this.J |= Integer.MIN_VALUE;
        return l2.b(this.I, null, false, false, false, false, false, this);
    }
}

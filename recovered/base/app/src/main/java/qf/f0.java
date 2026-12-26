package qf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f30626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f30627b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30628c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f30629d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i0 f30630e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30631f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var, cg.c cVar) {
        super(cVar);
        this.f30630e = i0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f30629d = obj;
        this.f30631f |= Integer.MIN_VALUE;
        return this.f30630e.c(null, null, null, null, this);
    }
}

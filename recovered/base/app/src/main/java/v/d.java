package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k0 f33684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ug.c0 f33685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f33686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f33687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33688e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k0 k0Var, cg.c cVar) {
        super(cVar);
        this.f33687d = k0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33686c = obj;
        this.f33688e |= Integer.MIN_VALUE;
        return k0.A0(this.f33687d, null, this);
    }
}

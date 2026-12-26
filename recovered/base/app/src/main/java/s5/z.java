package s5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a0 f32052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f32053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0 f32054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f32055d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var, cg.c cVar) {
        super(cVar);
        this.f32054c = a0Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f32053b = obj;
        this.f32055d |= Integer.MIN_VALUE;
        return a0.a(this.f32054c, this);
    }
}

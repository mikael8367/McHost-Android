package v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlin.jvm.internal.b0 f33744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f33745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o1 f33746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(o1 o1Var, cg.c cVar) {
        super(cVar);
        this.f33746c = o1Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f33745b = obj;
        this.f33747d |= Integer.MIN_VALUE;
        return this.f33746c.b(0L, this);
    }
}

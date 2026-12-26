package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o3 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p3 f2627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var, cg.c cVar) {
        super(cVar);
        this.f2627c = p3Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2626b = obj;
        this.f2628d |= Integer.MIN_VALUE;
        return this.f2627c.f(this);
    }
}

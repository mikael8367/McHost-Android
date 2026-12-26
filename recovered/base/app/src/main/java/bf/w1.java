package bf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends cg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c2 f2780c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2781d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(c2 c2Var, cg.c cVar) {
        super(cVar);
        this.f2780c = c2Var;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        this.f2779b = obj;
        this.f2781d |= Integer.MIN_VALUE;
        return this.f2780c.o(null, this);
    }
}

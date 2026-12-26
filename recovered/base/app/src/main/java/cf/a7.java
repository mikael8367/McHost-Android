package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a7 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f3212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f3213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f3214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f3215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe.g f3216f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(kotlin.jvm.internal.c0 c0Var, h7 h7Var, xe.g gVar, ag.c cVar) {
        super(3, cVar);
        this.f3214d = c0Var;
        this.f3215e = h7Var;
        this.f3216f = gVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        h7 h7Var = this.f3215e;
        xe.g gVar = this.f3216f;
        a7 a7Var = new a7(this.f3214d, h7Var, gVar, (ag.c) obj3);
        a7Var.f3212b = jLongValue;
        a7Var.f3213c = jLongValue2;
        return a7Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j = this.f3212b;
        long j10 = this.f3213c;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f3211a;
        if (i4 == 0) {
            n5.y(obj);
            tc tcVar = tc.f4932b;
            this.f3212b = j;
            this.f3213c = j10;
            this.f3211a = 1;
            if (e7.k(this.f3214d, this.f3215e, this.f3216f, tcVar, j, j10, null, null, this, 192) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        return vf.r.f34459a;
    }
}

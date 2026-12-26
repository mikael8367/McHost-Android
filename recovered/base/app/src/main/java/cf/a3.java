package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a3 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g3 f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.c f3194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a3(long j, ag.c cVar, g3 g3Var, String str, kg.c cVar2) {
        super(1, cVar);
        this.f3191b = g3Var;
        this.f3192c = str;
        this.f3193d = j;
        this.f3194e = cVar2;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new a3(this.f3193d, cVar, this.f3191b, this.f3192c, this.f3194e);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((a3) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f3190a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        this.f3190a = 1;
        bh.e eVar = ug.p0.f33590a;
        Object objP = ug.e0.P(bh.d.f2868b, new d3(this.f3193d, null, this.f3191b, this.f3192c, this.f3194e), this);
        return objP == aVar ? aVar : objP;
    }
}

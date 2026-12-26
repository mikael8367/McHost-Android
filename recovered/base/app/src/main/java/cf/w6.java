package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class w6 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z6 f5161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f5162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f5163d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(z6 z6Var, String str, int i4, ag.c cVar) {
        super(1, cVar);
        this.f5161b = z6Var;
        this.f5162c = str;
        this.f5163d = i4;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new w6(this.f5161b, this.f5162c, this.f5163d, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        return ((w6) create((ag.c) obj)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f5160a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return obj;
        }
        n5.y(obj);
        this.f5160a = 1;
        Object objI = this.f5161b.i(this.f5162c, this.f5163d, null, this);
        return objI == aVar ? aVar : objI;
    }
}

package lf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f26898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ xe.g f26899c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(j jVar, xe.g gVar, ag.c cVar, int i4) {
        super(2, cVar);
        this.f26897a = i4;
        this.f26898b = jVar;
        this.f26899c = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f26897a) {
            case 0:
                return new f(this.f26898b, this.f26899c, cVar, 0);
            case 1:
                return new f(this.f26898b, this.f26899c, cVar, 1);
            default:
                return new f(this.f26898b, this.f26899c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f26897a) {
            case 0:
                f fVar = (f) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                fVar.invokeSuspend(rVar);
                return rVar;
            case 1:
                f fVar2 = (f) create(c0Var, cVar);
                vf.r rVar2 = vf.r.f34459a;
                fVar2.invokeSuspend(rVar2);
                return rVar2;
            default:
                f fVar3 = (f) create(c0Var, cVar);
                vf.r rVar3 = vf.r.f34459a;
                fVar3.invokeSuspend(rVar3);
                return rVar3;
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f26897a;
        vf.r rVar = vf.r.f34459a;
        xe.g gVar = this.f26899c;
        j jVar = this.f26898b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                cf.n5.y(obj);
                jVar.a(gVar.f35954a);
                break;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                cf.n5.y(obj);
                jVar.a(gVar.f35954a);
                break;
            default:
                bg.a aVar3 = bg.a.f2840a;
                cf.n5.y(obj);
                jVar.a(gVar.f35954a);
                break;
        }
        return rVar;
    }
}

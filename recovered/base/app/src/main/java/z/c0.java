package z;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y.d f36810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36811c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(y.d dVar, int i4, ag.c cVar) {
        super(2, cVar);
        this.f36810b = dVar;
        this.f36811c = i4;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new c0(this.f36810b, this.f36811c, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f36809a;
        vf.r rVar = vf.r.f34459a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        this.f36809a = 1;
        Object objL = y.v.l(this.f36810b.f36279a, this.f36811c, this);
        if (objL != aVar) {
            objL = rVar;
        }
        return objL == aVar ? aVar : rVar;
    }
}

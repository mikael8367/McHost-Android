package u;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ v.u0 f33166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f33167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f33168d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, ag.c cVar) {
        super(3, cVar);
        this.f33168d = tVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((c1.c) obj2).f2940a;
        s sVar = new s(this.f33168d, (ag.c) obj3);
        sVar.f33166b = (v.u0) obj;
        sVar.f33167c = j;
        return sVar.invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objM;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33165a;
        vf.r rVar = vf.r.f34459a;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            return rVar;
        }
        n5.y(obj);
        v.u0 u0Var = this.f33166b;
        long j = this.f33167c;
        t tVar = this.f33168d;
        if (tVar.L) {
            this.f33165a = 1;
            w.k kVar = tVar.M;
            if (kVar == null) {
                objM = rVar;
            } else {
                objM = ug.e0.m(new q(u0Var, j, kVar, tVar.O, tVar.P, null), this);
                if (objM != aVar) {
                    objM = rVar;
                }
                if (objM != aVar) {
                    objM = rVar;
                }
            }
            if (objM == aVar) {
                return aVar;
            }
        }
        return rVar;
    }
}

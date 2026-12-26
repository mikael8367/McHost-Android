package d0;

import cf.e3;
import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r1 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ v.u0 f19191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f19192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zg.d f19193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0.t0 f19194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w.k f19195f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(zg.d dVar, l0.t0 t0Var, w.k kVar, ag.c cVar) {
        super(3, cVar);
        this.f19193d = dVar;
        this.f19194e = t0Var;
        this.f19195f = kVar;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((c1.c) obj2).f2940a;
        l0.t0 t0Var = this.f19194e;
        w.k kVar = this.f19195f;
        r1 r1Var = new r1(this.f19193d, t0Var, kVar, (ag.c) obj3);
        r1Var.f19191b = (v.u0) obj;
        r1Var.f19192c = j;
        return r1Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f19190a;
        zg.d dVar = this.f19193d;
        if (i4 == 0) {
            n5.y(obj);
            v.u0 u0Var = this.f19191b;
            ug.e0.D(dVar, null, null, new e3(this.f19194e, this.f19192c, this.f19195f, (ag.c) null), 3);
            this.f19190a = 1;
            objC = u0Var.c(this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
            objC = obj;
        }
        ug.e0.D(dVar, null, null, new androidx.room.k0(this.f19194e, ((Boolean) objC).booleanValue(), this.f19195f, (ag.c) null, 2), 3);
        return vf.r.f34459a;
    }
}

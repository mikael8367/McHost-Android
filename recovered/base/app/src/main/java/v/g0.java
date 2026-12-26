package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ ug.c0 f33726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f33727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kg.f f33728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r0 f33729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(kg.f fVar, r0 r0Var, ag.c cVar) {
        super(3, cVar);
        this.f33728d = fVar;
        this.f33729e = r0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((m2.p) obj2).f28128a;
        g0 g0Var = new g0(this.f33728d, this.f33729e, (ag.c) obj3);
        g0Var.f33726b = (ug.c0) obj;
        g0Var.f33727c = j;
        return g0Var.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33725a;
        if (i4 == 0) {
            n5.y(obj);
            ug.c0 c0Var = this.f33726b;
            long j = this.f33727c;
            Float f10 = new Float(this.f33729e == r0.f33811a ? m2.p.c(j) : m2.p.b(j));
            this.f33725a = 1;
            if (this.f33728d.invoke(c0Var, f10, this) == aVar) {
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

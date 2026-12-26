package cf;

import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b3 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ long f3271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f3272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kg.c f3273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f3274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(kg.c cVar, k0 k0Var, ag.c cVar2) {
        super(3, cVar2);
        this.f3273c = cVar;
        this.f3274d = k0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        b3 b3Var = new b3(this.f3273c, this.f3274d, (ag.c) obj3);
        b3Var.f3271a = jLongValue;
        b3Var.f3272b = jLongValue2;
        vf.r rVar = vf.r.f34459a;
        b3Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j = this.f3271a;
        long j10 = this.f3272b;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        if (j10 > 0) {
            this.f3273c.invoke(qf.c.b(new Object[]{this.f3274d.f4096c, new Long((j * ((long) 100)) / j10)}, R.string.cf_p_downloading_pct, "Downloading %1$s: %2$d %%"));
        }
        return vf.r.f34459a;
    }
}

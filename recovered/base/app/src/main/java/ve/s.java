package ve;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f34410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f34411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f34412c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(d0 d0Var, ag.c cVar) {
        super(3, cVar);
        this.f34412c = d0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        s sVar = new s(this.f34412c, (ag.c) obj3);
        sVar.f34410a = zBooleanValue;
        sVar.f34411b = jLongValue;
        return sVar.invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        boolean z2;
        boolean z8 = this.f34410a;
        long j = this.f34411b;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        if (z8) {
            d0 d0Var = this.f34412c;
            if (!d0Var.f() || j >= d0Var.f34329l) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        return Boolean.valueOf(z2);
    }
}

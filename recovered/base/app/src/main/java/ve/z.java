package ve;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f34437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ int f34438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f34439c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(d0 d0Var, ag.c cVar) {
        super(3, cVar);
        this.f34439c = d0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        z zVar = new z(this.f34439c, (ag.c) obj3);
        zVar.f34437a = zBooleanValue;
        zVar.f34438b = iIntValue;
        return zVar.invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4;
        boolean z2 = this.f34437a;
        int i10 = this.f34438b;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        if (z2) {
            i4 = 999;
        } else {
            if (!this.f34439c.f()) {
                i10 = 0;
            }
            i4 = i10 + 2;
        }
        return new Integer(i4);
    }
}

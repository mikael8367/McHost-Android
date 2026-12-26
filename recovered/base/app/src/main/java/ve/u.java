package ve;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ long f34420b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f34421c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u(int i4, ag.c cVar, int i10) {
        super(i4, cVar);
        this.f34419a = i10;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Number number = (Number) obj;
        switch (this.f34419a) {
            case 0:
                long jLongValue = number.longValue();
                long jLongValue2 = ((Number) obj2).longValue();
                u uVar = new u(3, (ag.c) obj3, 0);
                uVar.f34420b = jLongValue;
                uVar.f34421c = jLongValue2;
                return uVar.invokeSuspend(vf.r.f34459a);
            default:
                long jLongValue3 = number.longValue();
                long jLongValue4 = ((Number) obj2).longValue();
                u uVar2 = new u(3, (ag.c) obj3, 1);
                uVar2.f34420b = jLongValue3;
                uVar2.f34421c = jLongValue4;
                return uVar2.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f34419a) {
            case 0:
                long j = this.f34420b;
                long j10 = this.f34421c;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                return new Long(j + j10);
            default:
                long j11 = this.f34420b;
                long j12 = this.f34421c;
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                long j13 = (j11 - j12) / ((long) 1000);
                if (j13 < 0) {
                    j13 = 0;
                }
                return new Long(j13);
        }
    }
}

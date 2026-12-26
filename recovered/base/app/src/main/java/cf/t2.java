package cf;

import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4882b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f4883c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ long f4884d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.h f4885e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f4886f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t2(kg.h hVar, j0 j0Var, ag.c cVar, int i4) {
        super(3, cVar);
        this.f4881a = i4;
        this.f4885e = hVar;
        this.f4886f = j0Var;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Number number = (Number) obj;
        switch (this.f4881a) {
            case 0:
                long jLongValue = number.longValue();
                long jLongValue2 = ((Number) obj2).longValue();
                j0 j0Var = this.f4886f;
                t2 t2Var = new t2(this.f4885e, j0Var, (ag.c) obj3, 0);
                t2Var.f4883c = jLongValue;
                t2Var.f4884d = jLongValue2;
                return t2Var.invokeSuspend(vf.r.f34459a);
            default:
                long jLongValue3 = number.longValue();
                long jLongValue4 = ((Number) obj2).longValue();
                j0 j0Var2 = this.f4886f;
                t2 t2Var2 = new t2(this.f4885e, j0Var2, (ag.c) obj3, 1);
                t2Var2.f4883c = jLongValue3;
                t2Var2.f4884d = jLongValue4;
                return t2Var2.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f4881a;
        vf.r rVar = vf.r.f34459a;
        j0 j0Var = this.f4886f;
        switch (i4) {
            case 0:
                long j = this.f4883c;
                long j10 = this.f4884d;
                bg.a aVar = bg.a.f2840a;
                int i10 = this.f4882b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                tc tcVar = tc.E;
                Long l10 = new Long(j);
                Long l11 = new Long(j10);
                d dVar = v2.f5054h;
                String strB = qf.c.b(new Object[]{"Fabric", j0Var.f4012d}, R.string.cf_m_loader, "Installing %1$s %2$s…");
                this.f4883c = j;
                this.f4884d = j10;
                this.f4882b = 1;
                return this.f4885e.a(tcVar, l10, l11, strB, this) == aVar ? aVar : rVar;
            default:
                long j11 = this.f4883c;
                long j12 = this.f4884d;
                bg.a aVar2 = bg.a.f2840a;
                int i11 = this.f4882b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return rVar;
                }
                n5.y(obj);
                tc tcVar2 = tc.E;
                Long l12 = new Long(j11);
                Long l13 = new Long(j12);
                d dVar2 = v2.f5054h;
                String strB2 = qf.c.b(new Object[]{"Quilt", j0Var.f4012d}, R.string.cf_m_loader, "Installing %1$s %2$s…");
                this.f4883c = j11;
                this.f4884d = j12;
                this.f4882b = 1;
                return this.f4885e.a(tcVar2, l12, l13, strB2, this) == aVar2 ? aVar2 : rVar;
        }
    }
}

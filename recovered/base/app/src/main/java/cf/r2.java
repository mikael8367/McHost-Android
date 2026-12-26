package cf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class r2 extends cg.i implements kg.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f4734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ long f4735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kg.h f4736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f4737f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r2(kg.h hVar, String str, ag.c cVar, int i4) {
        super(3, cVar);
        this.f4732a = i4;
        this.f4736e = hVar;
        this.f4737f = str;
    }

    @Override // kg.f
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Number number = (Number) obj;
        switch (this.f4732a) {
            case 0:
                long jLongValue = number.longValue();
                long jLongValue2 = ((Number) obj2).longValue();
                String str = this.f4737f;
                r2 r2Var = new r2(this.f4736e, str, (ag.c) obj3, 0);
                r2Var.f4734c = jLongValue;
                r2Var.f4735d = jLongValue2;
                return r2Var.invokeSuspend(vf.r.f34459a);
            case 1:
                long jLongValue3 = number.longValue();
                long jLongValue4 = ((Number) obj2).longValue();
                String str2 = this.f4737f;
                r2 r2Var2 = new r2(this.f4736e, str2, (ag.c) obj3, 1);
                r2Var2.f4734c = jLongValue3;
                r2Var2.f4735d = jLongValue4;
                return r2Var2.invokeSuspend(vf.r.f34459a);
            default:
                long jLongValue5 = number.longValue();
                long jLongValue6 = ((Number) obj2).longValue();
                String str3 = this.f4737f;
                r2 r2Var3 = new r2(this.f4736e, str3, (ag.c) obj3, 2);
                r2Var3.f4734c = jLongValue5;
                r2Var3.f4735d = jLongValue6;
                return r2Var3.invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f4732a) {
            case 0:
                long j = this.f4734c;
                long j10 = this.f4735d;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f4733b;
                if (i4 == 0) {
                    n5.y(obj);
                    tc tcVar = tc.C;
                    Long l10 = new Long(j);
                    Long l11 = new Long(j10);
                    this.f4734c = j;
                    this.f4735d = j10;
                    this.f4733b = 1;
                    if (this.f4736e.a(tcVar, l10, l11, this.f4737f, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 1:
                long j11 = this.f4734c;
                long j12 = this.f4735d;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f4733b;
                if (i10 == 0) {
                    n5.y(obj);
                    tc tcVar2 = tc.E;
                    Long l12 = new Long(j11);
                    Long l13 = new Long(j12);
                    String strM = l.c.m(new StringBuilder("Installing Fabric "), this.f4737f, (char) 8230);
                    this.f4734c = j11;
                    this.f4735d = j12;
                    this.f4733b = 1;
                    if (this.f4736e.a(tcVar2, l12, l13, strM, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                long j13 = this.f4734c;
                long j14 = this.f4735d;
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f4733b;
                if (i11 == 0) {
                    n5.y(obj);
                    tc tcVar3 = tc.E;
                    Long l14 = new Long(j13);
                    Long l15 = new Long(j14);
                    String strM2 = l.c.m(new StringBuilder("Installing Quilt "), this.f4737f, (char) 8230);
                    this.f4734c = j13;
                    this.f4735d = j14;
                    this.f4733b = 1;
                    if (this.f4736e.a(tcVar3, l14, l15, strM2, this) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}

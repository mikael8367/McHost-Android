package v;

import cf.n5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f33777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ long f33779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f33780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(o1 o1Var, ag.c cVar) {
        super(2, cVar);
        this.f33780d = o1Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        n1 n1Var = new n1(this.f33780d, cVar);
        n1Var.f33779c = ((m2.p) obj).f28128a;
        return n1Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((n1) create(new m2.p(((m2.p) obj).f28128a), (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long j;
        long j10;
        long j11;
        long j12;
        long j13;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f33778b;
        o1 o1Var = this.f33780d;
        if (i4 == 0) {
            n5.y(obj);
            j = this.f33779c;
            m1.d dVar = o1Var.f33791f;
            this.f33779c = j;
            this.f33778b = 1;
            obj = dVar.b(j, this);
            if (obj != aVar) {
            }
            return aVar;
        }
        if (i4 == 1) {
            j = this.f33779c;
            n5.y(obj);
        } else {
            if (i4 == 2) {
                j10 = this.f33777a;
                j = this.f33779c;
                n5.y(obj);
                j11 = ((m2.p) obj).f28128a;
                m1.d dVar2 = o1Var.f33791f;
                long jD = m2.p.d(j10, j11);
                this.f33779c = j;
                this.f33777a = j11;
                this.f33778b = 3;
                obj = dVar2.a(jD, j11, this);
                if (obj != aVar) {
                    j12 = j;
                    j13 = j11;
                }
                return aVar;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j13 = this.f33777a;
            j12 = this.f33779c;
            n5.y(obj);
        }
        return new m2.p(m2.p.d(j12, m2.p.d(j13, ((m2.p) obj).f28128a)));
        long jD2 = m2.p.d(j, ((m2.p) obj).f28128a);
        this.f33779c = j;
        this.f33777a = jD2;
        this.f33778b = 2;
        obj = o1Var.b(jD2, this);
        if (obj != aVar) {
            j10 = jD2;
            j11 = ((m2.p) obj).f28128a;
            m1.d dVar3 = o1Var.f33791f;
            long jD3 = m2.p.d(j10, j11);
            this.f33779c = j;
            this.f33777a = j11;
            this.f33778b = 3;
            obj = dVar3.a(jD3, j11, this);
            if (obj != aVar) {
                j12 = j;
                j13 = j11;
                return new m2.p(m2.p.d(j12, m2.p.d(j13, ((m2.p) obj).f28128a)));
            }
        }
        return aVar;
    }
}

package f0;

import android.os.SystemClock;
import cf.n5;
import gf.l2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f21438d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(long j, n1.z zVar, ag.c cVar) {
        super(2, cVar);
        this.f21435a = 3;
        this.f21437c = j;
        this.f21438d = zVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f21435a) {
            case 0:
                return new r0((t.b) this.f21438d, this.f21437c, cVar, 0);
            case 1:
                return new r0((l2) this.f21438d, this.f21437c, cVar, 1);
            case 2:
                return new r0((l0.y0) this.f21438d, cVar);
            case 3:
                return new r0(this.f21437c, (n1.z) this.f21438d, cVar);
            case 4:
                return new r0((p2.h) this.f21438d, this.f21437c, cVar, 4);
            default:
                return new r0((v.z0) this.f21438d, this.f21437c, cVar, 5);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f21435a) {
            case 0:
                return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 3:
                return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 4:
                return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                return ((r0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        long jElapsedRealtime;
        ug.m mVar;
        switch (this.f21435a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f21436b;
                if (i4 == 0) {
                    n5.y(obj);
                    t.b bVar = (t.b) this.f21438d;
                    c1.c cVar = new c1.c(this.f21437c);
                    t.k0 k0Var = s0.f21445d;
                    this.f21436b = 1;
                    if (t.b.c(bVar, cVar, k0Var, this) == aVar) {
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
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f21436b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f21436b = 1;
                    if (ug.e0.n(5000L, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                l2 l2Var = (l2) this.f21438d;
                if (l2Var.V0 == this.f21437c) {
                    l2Var.V0 = 0L;
                    xg.h1 h1Var = l2Var.O0;
                    Boolean bool = Boolean.FALSE;
                    h1Var.getClass();
                    h1Var.k(null, bool);
                }
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f21436b;
                if (i11 == 0) {
                    n5.y(obj);
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jElapsedRealtime = this.f21437c;
                    n5.y(obj);
                }
                do {
                    ((l0.y0) this.f21438d).i(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    this.f21437c = jElapsedRealtime;
                    this.f21436b = 1;
                } while (ug.e0.n(5000L, this) != aVar3);
                return aVar3;
            case 3:
                long j = this.f21437c;
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f21436b;
                if (i12 != 0) {
                    if (i12 == 1) {
                        n5.y(obj);
                    } else {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    mVar = ((n1.z) this.f21438d).f28358c;
                    if (mVar != null) {
                        mVar.resumeWith(n5.i(new n1.j(j)));
                    }
                    return vf.r.f34459a;
                }
                n5.y(obj);
                this.f21436b = 1;
                if (ug.e0.n(j - 1, this) == aVar4) {
                    return aVar4;
                }
                this.f21436b = 2;
                if (ug.e0.n(1L, this) == aVar4) {
                    return aVar4;
                }
                mVar = ((n1.z) this.f21438d).f28358c;
                if (mVar != null) {
                    mVar.resumeWith(n5.i(new n1.j(j)));
                }
                return vf.r.f34459a;
            case 4:
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f21436b;
                if (i13 == 0) {
                    n5.y(obj);
                    m1.d dVar = ((p2.h) this.f21438d).f29593a;
                    long j10 = this.f21437c;
                    this.f21436b = 1;
                    if (dVar.b(j10, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f21436b;
                if (i14 == 0) {
                    n5.y(obj);
                    v.o1 o1Var = ((v.z0) this.f21438d).L;
                    long j11 = this.f21437c;
                    this.f21436b = 1;
                    if (o1Var.c(j11, this) == aVar6) {
                        return aVar6;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r0(Object obj, long j, ag.c cVar, int i4) {
        super(2, cVar);
        this.f21435a = i4;
        this.f21438d = obj;
        this.f21437c = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(l0.y0 y0Var, ag.c cVar) {
        super(2, cVar);
        this.f21435a = 2;
        this.f21438d = y0Var;
    }
}

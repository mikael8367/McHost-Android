package qf;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f30605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i0 f30606c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e0(i0 i0Var, ag.c cVar, int i4) {
        super(2, cVar);
        this.f30604a = i4;
        this.f30606c = i0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f30604a) {
            case 0:
                return new e0(this.f30606c, cVar, 0);
            case 1:
                return new e0(this.f30606c, cVar, 1);
            default:
                return new e0(this.f30606c, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f30604a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((e0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Exception {
        switch (this.f30604a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f30605b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                cf.n5.y(obj);
                Task taskD = ((q8.a) this.f30606c.f30704d.getValue()).d();
                kotlin.jvm.internal.m.e(taskD, "signOut(...)");
                this.f30605b = 1;
                Object objD = s5.r.d(taskD, this);
                return objD == aVar ? aVar : objD;
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f30605b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                cf.n5.y(obj);
                Task taskD2 = ((q8.a) this.f30606c.f30704d.getValue()).d();
                kotlin.jvm.internal.m.e(taskD2, "signOut(...)");
                this.f30605b = 1;
                Object objD2 = s5.r.d(taskD2, this);
                return objD2 == aVar2 ? aVar2 : objD2;
            default:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f30605b;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    cf.n5.y(obj);
                    return obj;
                }
                cf.n5.y(obj);
                Task taskD3 = ((q8.a) this.f30606c.f30704d.getValue()).d();
                kotlin.jvm.internal.m.e(taskD3, "signOut(...)");
                this.f30605b = 1;
                Object objD3 = s5.r.d(taskD3, this);
                return objD3 == aVar3 ? aVar3 : objD3;
        }
    }
}

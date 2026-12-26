package df;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import qf.w4;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class x2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20276a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f20278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(ServerProcess serverProcess, ServerService serverService, ag.c cVar) {
        super(2, cVar);
        this.f20279d = serverProcess;
        this.f20278c = serverService;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20276a) {
            case 0:
                return new x2(this.f20279d, this.f20278c, cVar);
            default:
                return new x2(this.f20278c, this.f20279d, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20276a) {
            case 0:
                ((x2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            default:
                return ((x2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        switch (this.f20276a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f20277b;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                xg.r0 r0Var = this.f20279d.U;
                w2 w2Var = new w2(this.f20278c, 1);
                this.f20277b = 1;
                r0Var.f36170a.collect(w2Var, this);
                return aVar;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f20277b;
                if (i10 == 0) {
                    n5.y(obj);
                    w4 w4Var = w4.f31098a;
                    xg.s0 s0Var = this.f20279d.f18729a0;
                    this.f20277b = 1;
                    if (w4Var.c(this.f20278c, s0Var, 300000L, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(ServerService serverService, ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.f20278c = serverService;
        this.f20279d = serverProcess;
    }
}

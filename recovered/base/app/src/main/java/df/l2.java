package df;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerService f19997c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l2(int i4, ag.c cVar, ServerService serverService) {
        super(2, cVar);
        this.f19995a = i4;
        this.f19997c = serverService;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19995a) {
            case 0:
                return new l2(0, cVar, this.f19997c);
            case 1:
                return new l2(1, cVar, this.f19997c);
            case 2:
                return new l2(2, cVar, this.f19997c);
            case 3:
                return new l2(3, cVar, this.f19997c);
            case 4:
                return new l2(4, cVar, this.f19997c);
            case 5:
                return new l2(5, cVar, this.f19997c);
            case 6:
                return new l2(6, cVar, this.f19997c);
            case 7:
                return new l2(7, cVar, this.f19997c);
            default:
                return new l2(8, cVar, this.f19997c);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f19995a) {
            case 0:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 1:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 2:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 3:
                ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 4:
                ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 5:
                ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
                return bg.a.f2840a;
            case 6:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            case 7:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
            default:
                return ((l2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        xe.g gVar;
        String str;
        List listN0;
        switch (this.f19995a) {
            case 0:
                ServerService serverService = this.f19997c;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19996b;
                if (i4 == 0) {
                    n5.y(obj);
                    ServerProcess serverProcess = serverService.f18785f;
                    if (serverProcess != null && (gVar = serverProcess.f18728a) != null && (str = gVar.f35954a) != null) {
                        serverService.t().n(str);
                    }
                    this.f19996b = 1;
                    if (ServerService.G(serverService, null, null, 0L, null, null, this, 63) == aVar) {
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
                int i10 = this.f19996b;
                if (i10 == 0) {
                    n5.y(obj);
                    this.f19996b = 1;
                    if (ug.e0.n(250L, this) == aVar2) {
                        return aVar2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                ServerService serverService2 = this.f19997c;
                xg.h1 h1Var = serverService2.F;
                synchronized (serverService2.E) {
                    listN0 = wf.m.N0(serverService2.E);
                }
                h1Var.getClass();
                h1Var.k(null, listN0);
                return vf.r.f34459a;
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f19996b;
                if (i11 == 0) {
                    n5.y(obj);
                    ServerService serverService3 = this.f19997c;
                    ze.i0 i0Var = ze.i0.f37330f;
                    this.f19996b = 1;
                    if (ServerService.G(serverService3, null, null, 0L, i0Var, null, this, 47) == aVar3) {
                        return aVar3;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 3:
                ServerService serverService4 = this.f19997c;
                bg.a aVar4 = bg.a.f2840a;
                int i12 = this.f19996b;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    throw new bb.m(18, (byte) 0);
                }
                n5.y(obj);
                xg.r0 r0Var = serverService4.w().f20024w;
                w2 w2Var = new w2(serverService4, 0);
                this.f19996b = 1;
                r0Var.f36170a.collect(w2Var, this);
                return aVar4;
            case 4:
                ServerService serverService5 = this.f19997c;
                bg.a aVar5 = bg.a.f2840a;
                int i13 = this.f19996b;
                if (i13 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var = serverService5.w().f20026y;
                    w2 w2Var2 = new w2(serverService5, 2);
                    this.f19996b = 1;
                    if (s0Var.f36175a.collect(w2Var2, this) == aVar5) {
                        return aVar5;
                    }
                } else {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 5:
                ServerService serverService6 = this.f19997c;
                bg.a aVar6 = bg.a.f2840a;
                int i14 = this.f19996b;
                if (i14 == 0) {
                    n5.y(obj);
                    xg.s0 s0Var2 = serverService6.w().j;
                    w2 w2Var3 = new w2(serverService6, 3);
                    this.f19996b = 1;
                    if (s0Var2.f36175a.collect(w2Var3, this) == aVar6) {
                        return aVar6;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                throw new bb.m(18, (byte) 0);
            case 6:
                bg.a aVar7 = bg.a.f2840a;
                int i15 = this.f19996b;
                if (i15 == 0) {
                    n5.y(obj);
                    ServerService serverService7 = this.f19997c;
                    this.f19996b = 1;
                    if (ServerService.G(serverService7, null, null, 0L, null, null, this, 63) == aVar7) {
                        return aVar7;
                    }
                } else {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            case 7:
                bg.a aVar8 = bg.a.f2840a;
                int i16 = this.f19996b;
                if (i16 == 0) {
                    n5.y(obj);
                    ServerService serverService8 = this.f19997c;
                    ze.i0 i0Var2 = ze.i0.f37329e;
                    this.f19996b = 1;
                    if (ServerService.G(serverService8, null, null, 0L, i0Var2, null, this, 47) == aVar8) {
                        return aVar8;
                    }
                } else {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar9 = bg.a.f2840a;
                int i17 = this.f19996b;
                if (i17 == 0) {
                    n5.y(obj);
                    ServerService serverService9 = this.f19997c;
                    ze.i0 i0Var3 = ze.i0.D;
                    this.f19996b = 1;
                    if (ServerService.G(serverService9, null, null, 0L, i0Var3, null, this, 47) == aVar9) {
                        return aVar9;
                    }
                } else {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
        }
    }
}

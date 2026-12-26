package df;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20306a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f20308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerService f20309d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe.g f20310e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(ServerProcess serverProcess, ServerService serverService, xe.g gVar, ag.c cVar) {
        super(2, cVar);
        this.f20308c = serverProcess;
        this.f20309d = serverService;
        this.f20310e = gVar;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f20306a) {
            case 0:
                return new z2(this.f20309d, this.f20310e, this.f20308c, cVar);
            default:
                return new z2(this.f20308c, this.f20309d, this.f20310e, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f20306a) {
            case 0:
                break;
        }
        return ((z2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f20306a) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f20307b;
                if (i4 == 0) {
                    n5.y(obj);
                    qf.n3 n3Var = qf.n3.f30844a;
                    xe.g gVar = this.f20310e;
                    String str = gVar.f35954a;
                    String str2 = gVar.f35955b;
                    xg.r0 r0Var = this.f20308c.U;
                    ServerService serverService = this.f20309d;
                    xg.s0 s0Var = serverService.w().f20013l;
                    p2 p2Var = new p2(1, null, serverService);
                    af.i iVar = new af.i(serverService, 21);
                    y2 y2Var = new y2(serverService, null);
                    this.f20307b = 1;
                    if (n3Var.h(serverService, str, str2, r0Var, s0Var, p2Var, iVar, y2Var, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f20307b;
                if (i10 == 0) {
                    n5.y(obj);
                    ServerProcess serverProcess = this.f20308c;
                    xg.g gVarM = xg.k.m(new b3(serverProcess.f18729a0, 0));
                    b5.k kVar = new b5.k(1, this.f20309d, serverProcess, this.f20310e);
                    this.f20307b = 1;
                    if (gVarM.collect(kVar, this) == aVar2) {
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
    public z2(ServerService serverService, xe.g gVar, ServerProcess serverProcess, ag.c cVar) {
        super(2, cVar);
        this.f20309d = serverService;
        this.f20310e = gVar;
        this.f20308c = serverProcess;
    }
}

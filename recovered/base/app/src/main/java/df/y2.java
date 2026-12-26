package df;

import cf.n5;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class y2 extends cg.i implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ServerService f20293a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(ServerService serverService, ag.c cVar) {
        super(1, cVar);
        this.f20293a = serverService;
    }

    @Override // cg.a
    public final ag.c create(ag.c cVar) {
        return new y2(this.f20293a, cVar);
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        y2 y2Var = (y2) create((ag.c) obj);
        vf.r rVar = vf.r.f34459a;
        y2Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        ServerService serverService = this.f20293a;
        ug.e0.D(serverService.f18781d, null, null, new l2(6, null, serverService), 3);
        return vf.r.f34459a;
    }
}

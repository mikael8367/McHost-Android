package df;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f3 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f19861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServerService f19862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f19863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f19864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f19865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19866f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(ServerService serverService, ServerProcess serverProcess, xe.g gVar, long j, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.f19862b = serverService;
        this.f19863c = serverProcess;
        this.f19864d = gVar;
        this.f19865e = j;
        this.f19866f = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        f3 f3Var = new f3(this.f19862b, this.f19863c, this.f19864d, this.f19865e, this.f19866f, cVar);
        f3Var.f19861a = obj;
        return f3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        f3 f3Var = (f3) create((ug.c0) obj, (ag.c) obj2);
        vf.r rVar = vf.r.f34459a;
        f3Var.invokeSuspend(rVar);
        return rVar;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ug.c0 c0Var = (ug.c0) this.f19861a;
        bg.a aVar = bg.a.f2840a;
        n5.y(obj);
        kotlin.jvm.internal.x xVar = new kotlin.jvm.internal.x();
        kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
        ag.c cVar = null;
        ServerService serverService = this.f19862b;
        ug.e0.D(c0Var, null, null, new l2(3, cVar, serverService), 3);
        ServerProcess serverProcess = this.f19863c;
        ug.e0.D(c0Var, null, null, new x2(serverProcess, serverService, (ag.c) null), 3);
        ug.e0.D(c0Var, null, null, new l2(4, cVar, serverService), 3);
        ug.e0.D(c0Var, null, null, new l2(5, cVar, serverService), 3);
        ug.e0.D(c0Var, null, null, new e3(serverProcess, this.f19864d, this.f19862b, xVar, this.f19865e, this.f19866f, c0Var2, null), 3);
        return vf.r.f34459a;
    }
}

package df;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class e3 extends cg.i implements kg.e {
    public final /* synthetic */ long C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ kotlin.jvm.internal.c0 E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f19836c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xe.g f19837d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ServerService f19838e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.x f19839f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(ServerProcess serverProcess, xe.g gVar, ServerService serverService, kotlin.jvm.internal.x xVar, long j, boolean z2, kotlin.jvm.internal.c0 c0Var, ag.c cVar) {
        super(2, cVar);
        this.f19836c = serverProcess;
        this.f19837d = gVar;
        this.f19838e = serverService;
        this.f19839f = xVar;
        this.C = j;
        this.D = z2;
        this.E = c0Var;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        e3 e3Var = new e3(this.f19836c, this.f19837d, this.f19838e, this.f19839f, this.C, this.D, this.E, cVar);
        e3Var.f19835b = obj;
        return e3Var;
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ((e3) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        return bg.a.f2840a;
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ug.c0 c0Var = (ug.c0) this.f19835b;
        bg.a aVar = bg.a.f2840a;
        int i4 = this.f19834a;
        if (i4 == 0) {
            n5.y(obj);
            ServerProcess serverProcess = this.f19836c;
            xg.s0 s0Var = serverProcess.W;
            d3 d3Var = new d3(this.f19837d, this.f19838e, serverProcess, this.f19839f, this.C, this.D, c0Var, this.E);
            this.f19835b = null;
            this.f19834a = 1;
            if (s0Var.f36175a.collect(d3Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(obj);
        }
        throw new bb.m(18, (byte) 0);
    }
}

package androidx.room;

import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f1678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1680e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(ag.c cVar, ServerProcess serverProcess, ServerService serverService, boolean z2) {
        super(2, cVar);
        this.f1676a = 1;
        this.f1679d = serverService;
        this.f1680e = serverProcess;
        this.f1678c = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f1676a) {
            case 0:
                return new l0((m0) this.f1679d, this.f1678c, (String[]) this.f1680e, cVar, 0);
            case 1:
                return new l0(cVar, (ServerProcess) this.f1680e, (ServerService) this.f1679d, this.f1678c);
            default:
                return new l0((t.b) this.f1679d, this.f1678c, (t.b1) this.f1680e, cVar, 2);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f1676a) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((l0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f1676a) {
            case 0:
                m0 m0Var = (m0) this.f1679d;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f1677b;
                if (i4 == 0) {
                    n5.y(obj);
                    b0 b0Var = m0Var.connectionManager;
                    ag.c cVar = null;
                    if (b0Var == null) {
                        kotlin.jvm.internal.m.l("connectionManager");
                        throw null;
                    }
                    k0 k0Var = new k0(m0Var, this.f1678c, (String[]) this.f1680e, cVar, 0);
                    this.f1677b = 1;
                    if (b0Var.f1570f.F(false, k0Var, this) == aVar) {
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
                int i10 = this.f1677b;
                if (i10 == 0) {
                    n5.y(obj);
                    ServerService serverService = (ServerService) this.f1679d;
                    xe.g gVar = ((ServerProcess) this.f1680e).f18728a;
                    this.f1677b = 1;
                    if (ServerService.b(serverService, gVar, this.f1678c, this) == aVar2) {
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
                bg.a aVar3 = bg.a.f2840a;
                int i11 = this.f1677b;
                if (i11 == 0) {
                    n5.y(obj);
                    t.b bVar = (t.b) this.f1679d;
                    Float f10 = new Float(this.f1678c ? 1.0f : 0.8f);
                    t.b1 b1Var = (t.b1) this.f1680e;
                    this.f1677b = 1;
                    if (t.b.c(bVar, f10, b1Var, this) == aVar3) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l0(Object obj, boolean z2, Object obj2, ag.c cVar, int i4) {
        super(2, cVar);
        this.f1676a = i4;
        this.f1679d = obj;
        this.f1678c = z2;
        this.f1680e = obj2;
    }
}

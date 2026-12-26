package bf;

import android.content.Context;
import cf.n5;
import com.mcdroid.service.ServerProcess;
import com.mcdroid.service.ServerService;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2428a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f2429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f2430c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f2431d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2432e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f2433f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(ServerService serverService, ServerProcess serverProcess, ze.i0 i0Var, boolean z2, Boolean bool, ag.c cVar) {
        super(2, cVar);
        this.f2430c = serverService;
        this.f2431d = serverProcess;
        this.f2432e = i0Var;
        this.f2429b = z2;
        this.f2433f = bool;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f2428a) {
            case 0:
                return new f0(this.f2429b, (l0) this.f2430c, (l0.t0) this.f2431d, (l0.t0) this.f2432e, (l0.h2) this.f2433f, cVar);
            default:
                return new f0((ServerService) this.f2430c, (ServerProcess) this.f2431d, (ze.i0) this.f2432e, this.f2429b, (Boolean) this.f2433f, cVar);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f2428a) {
            case 0:
                f0 f0Var = (f0) create(c0Var, cVar);
                vf.r rVar = vf.r.f34459a;
                f0Var.invokeSuspend(rVar);
                return rVar;
            default:
                return ((f0) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        ze.i0 i0Var;
        Object[] objArr = 0;
        switch (this.f2428a) {
            case 0:
                l0.t0 t0Var = (l0.t0) this.f2432e;
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                if (this.f2429b && ((Boolean) ((l0.t0) this.f2431d).getValue()).booleanValue() && !sg.k.s0((String) t0Var.getValue()) && ((h2) ((l0.h2) this.f2433f).getValue()) == null) {
                    l0 l0Var = (l0) this.f2430c;
                    String raw = (String) t0Var.getValue();
                    kotlin.jvm.internal.m.f(raw, "raw");
                    l0Var.a(new b5.q((Object) raw, (Object) l0Var, (ag.c) (objArr == true ? 1 : 0), 3));
                }
                return vf.r.f34459a;
            default:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                ze.m0 m0Var = ze.m0.f37386a;
                Context applicationContext = ((ServerService) this.f2430c).getApplicationContext();
                kotlin.jvm.internal.m.e(applicationContext, "getApplicationContext(...)");
                String run = ((ServerProcess) this.f2431d).f18747l;
                ze.i0 i0Var2 = (ze.i0) this.f2432e;
                boolean z2 = this.f2429b;
                Boolean bool = (Boolean) this.f2433f;
                synchronized (m0Var) {
                    kotlin.jvm.internal.m.f(run, "run");
                    ze.l0 l0VarF = ze.m0.f(applicationContext, run, new we.l(i0Var2, z2, bool));
                    i0Var = l0VarF != null ? l0VarF.f37365k : null;
                    break;
                }
                return i0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(boolean z2, l0 l0Var, l0.t0 t0Var, l0.t0 t0Var2, l0.h2 h2Var, ag.c cVar) {
        super(2, cVar);
        this.f2429b = z2;
        this.f2430c = l0Var;
        this.f2431d = t0Var;
        this.f2432e = t0Var2;
        this.f2433f = h2Var;
    }
}

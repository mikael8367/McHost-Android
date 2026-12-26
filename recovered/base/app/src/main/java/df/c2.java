package df;

import cf.d6;
import cf.e6;
import cf.f6;
import cf.hj;
import cf.n5;
import com.fatfrog.mchost.R;
import com.mcdroid.service.ServerProcess;
import java.io.File;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f19789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServerProcess f19790d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c2(ServerProcess serverProcess, ag.c cVar, int i4) {
        super(2, cVar);
        this.f19787a = i4;
        this.f19790d = serverProcess;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f19787a) {
            case 0:
                c2 c2Var = new c2(this.f19790d, cVar, 0);
                c2Var.f19789c = obj;
                return c2Var;
            default:
                c2 c2Var2 = new c2(this.f19790d, cVar, 1);
                c2Var2.f19789c = obj;
                return c2Var2;
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f19787a) {
            case 0:
                return ((c2) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
            default:
                return ((c2) create((File) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
        }
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        e6 e6Var;
        String strB;
        j1 j1VarB;
        List listN0;
        d6 d6Var;
        switch (this.f19787a) {
            case 0:
                ug.c0 c0Var = (ug.c0) this.f19789c;
                bg.a aVar = bg.a.f2840a;
                int i4 = this.f19788b;
                try {
                    if (i4 == 0) {
                        n5.y(obj);
                        ServerProcess serverProcess = this.f19790d;
                        this.f19789c = c0Var;
                        this.f19788b = 1;
                        obj = ServerProcess.D(serverProcess, this);
                        if (obj == aVar) {
                            return aVar;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        n5.y(obj);
                    }
                    e6Var = (e6) obj;
                    break;
                } catch (CancellationException e10) {
                    throw e10;
                } catch (Exception e11) {
                    ServerProcess serverProcess2 = this.f19790d;
                    StringBuilder sb2 = new StringBuilder("Modpack repair failed: ");
                    String message = e11.getMessage();
                    sb2.append(message != null ? sg.k.T0(240, message) : null);
                    serverProcess2.u0(sb2.toString());
                    e6Var = null;
                }
                if (this.f19790d.C || !ug.e0.z(c0Var)) {
                    return vf.r.f34459a;
                }
                f6 f6Var = e6Var != null ? e6Var.f3579a : null;
                if (f6Var != null) {
                    this.f19790d.u0("Repaired: " + hj.e(f6Var) + ". Starting again...");
                    this.f19790d.L = false;
                    this.f19790d.S = null;
                    this.f19790d.J = null;
                    this.f19790d.h0();
                    return vf.r.f34459a;
                }
                if (e6Var == null || (d6Var = e6Var.f3581c) == null) {
                    strB = null;
                } else {
                    String str = d6Var.f3484b;
                    String str2 = d6Var.f3483a;
                    if (str2.equals("HOST")) {
                        strB = qf.c.b(new Object[]{str}, R.string.rp_hint_host, "The mod %1$s downloads something when the server starts, but that address does not answer. Try again later.");
                    } else {
                        strB = str2.equals("MINECRAFT") ? qf.c.b(new Object[]{str}, R.string.rp_hint_mc, "The mod %1$s needs another Minecraft version than this pack has. McHost cannot repair this.") : qf.c.b(new Object[]{str}, R.string.rp_hint_suspect, "The server crashed because of the mod %1$s.");
                    }
                }
                if (strB != null) {
                    this.f19790d.s0("[McHost] ".concat(strB), xe.a.f35935d);
                }
                ServerProcess serverProcess3 = this.f19790d;
                if (strB != null) {
                    j1VarB = new j1("Modpack could not start", strB);
                } else {
                    j1VarB = serverProcess3.S;
                    if (j1VarB == null) {
                        sg.i iVar = i1.f19917a;
                        ServerProcess serverProcess4 = this.f19790d;
                        synchronized (serverProcess4.f18771x) {
                            listN0 = wf.m.N0(serverProcess4.f18771x);
                        }
                        j1VarB = i1.b(this.f19790d.f18728a.f35973u, listN0);
                    }
                }
                serverProcess3.S = j1VarB;
                ServerProcess serverProcess5 = this.f19790d;
                xg.h1 h1Var = serverProcess5.f18735d0;
                j1 j1Var = serverProcess5.S;
                String str3 = j1Var != null ? j1Var.f19942a : "Startup failed";
                h1Var.getClass();
                h1Var.k(null, str3);
                xg.h1 h1Var2 = this.f19790d.V;
                xe.i iVar2 = xe.i.f35983d;
                h1Var2.getClass();
                h1Var2.k(null, iVar2);
                this.f19790d.J = null;
                return vf.r.f34459a;
            default:
                File file = (File) this.f19789c;
                bg.a aVar2 = bg.a.f2840a;
                int i10 = this.f19788b;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(obj);
                    return obj;
                }
                n5.y(obj);
                ServerProcess serverProcess6 = this.f19790d;
                this.f19789c = null;
                this.f19788b = 1;
                Object objE0 = serverProcess6.e0(file, this);
                return objE0 == aVar2 ? aVar2 : objE0;
        }
    }
}

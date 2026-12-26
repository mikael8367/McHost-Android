package gf;

import com.mcdroid.service.ServerService;
import java.util.Set;
import qf.u5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x0 implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l2 f22834b;

    public /* synthetic */ x0(l2 l2Var, int i4) {
        this.f22833a = i4;
        this.f22834b = l2Var;
    }

    @Override // kg.c
    public final Object invoke(Object obj) {
        int i4 = 1;
        ag.c cVar = null;
        switch (this.f22833a) {
            case 0:
                l2 l2Var = this.f22834b;
                if (((Boolean) obj).booleanValue()) {
                    ServerService serverService = l2Var.A;
                    if (serverService != null && serverService.f18778a0 != null) {
                        serverService.f18779b0 = true;
                    }
                } else {
                    Set set = l2.Q1;
                }
                return vf.r.f34459a;
            case 1:
                l2 l2Var2 = this.f22834b;
                l2Var2.V0 = 0L;
                xg.h1 h1Var = l2Var2.O0;
                Boolean bool = Boolean.TRUE;
                h1Var.getClass();
                h1Var.k(null, bool);
                ug.e0.D(androidx.lifecycle.t0.j(l2Var2), null, null, new e5.a((qf.u2) obj, l2Var2, cVar, 11), 3);
                break;
            case 2:
                l2 l2Var3 = this.f22834b;
                String it = (String) obj;
                kotlin.jvm.internal.m.f(it, "it");
                xg.h1 h1Var2 = l2Var3.C0;
                String email = sg.k.V0(it).toString();
                kotlin.jvm.internal.m.f(email, "email");
                int length = email.length();
                if (6 > length || length >= 255 || !x8.b.f("^[^@\\s]+@[^@\\s]+\\.[^@\\s]{2,}$", "compile(...)", email)) {
                    xg.h1 h1Var3 = l2Var3.G0;
                    u5 u5Var = u5.f31044b;
                    sg.k.V0(it).toString();
                    String strI0 = l2.i0(u5Var);
                    h1Var3.getClass();
                    h1Var3.k(null, strI0);
                } else if (!((Boolean) h1Var2.getValue()).booleanValue()) {
                    h1Var2.k(null, Boolean.TRUE);
                    ug.e0.D(androidx.lifecycle.t0.j(l2Var3), null, null, new u1(l2Var3, it, cVar, i4), 3);
                }
                return vf.r.f34459a;
            default:
                l2 l2Var4 = this.f22834b;
                String it2 = (String) obj;
                kotlin.jvm.internal.m.f(it2, "it");
                l2Var4.e0(it2);
                break;
        }
        return vf.r.f34459a;
    }
}

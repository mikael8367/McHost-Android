package lf;

import android.content.Context;
import cf.wa;
import com.fatfrog.mchost.R;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends androidx.lifecycle.z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wa f27055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final xg.s0 f27056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xg.s0 f27057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xg.h1 f27058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final xg.s0 f27059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ug.b2 f27060f;

    public j(wa plugins, df.l4 tunnel) {
        kotlin.jvm.internal.m.f(plugins, "plugins");
        kotlin.jvm.internal.m.f(tunnel, "tunnel");
        this.f27055a = plugins;
        this.f27056b = tunnel.H;
        this.f27057c = tunnel.J;
        xg.h1 h1VarC = xg.k.c(new h(null, 127));
        this.f27058d = h1VarC;
        this.f27059e = new xg.s0(h1VarC);
    }

    public final void a(String serverId) {
        kotlin.jvm.internal.m.f(serverId, "serverId");
        xg.h1 h1Var = this.f27058d;
        if (kotlin.jvm.internal.m.a(((h) h1Var.getValue()).f26980a, serverId) && ((h) h1Var.getValue()).f26982c) {
            return;
        }
        if (!kotlin.jvm.internal.m.a(((h) h1Var.getValue()).f26980a, serverId)) {
            h hVar = new h(serverId, 126);
            h1Var.getClass();
            h1Var.k(null, hVar);
        }
        ug.b2 b2Var = this.f27060f;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.f27060f = ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new i(this, serverId, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    public final void b(String serverId, boolean z2) {
        String str;
        Object objI;
        Object objI2;
        kotlin.jvm.internal.m.f(serverId, "serverId");
        if (((h) this.f27058d.getValue()).f26982c) {
            return;
        }
        ug.b2 b2Var = this.f27060f;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        xg.h1 h1Var = this.f27058d;
        h hVar = (h) h1Var.getValue();
        if (z2) {
            Context context = qf.c.f30553c;
            if (context != null) {
                try {
                    objI2 = context.getString(R.string.rd_br_preparing);
                } catch (Throwable th2) {
                    objI2 = cf.n5.i(th2);
                }
                if (objI2 instanceof vf.h) {
                    objI2 = null;
                }
                str = (String) objI2;
                if (str == null) {
                    str = "Preparing…";
                }
            } else {
                str = "Preparing…";
            }
        } else {
            Context context2 = qf.c.f30553c;
            if (context2 != null) {
                try {
                    objI = context2.getString(R.string.rd_br_turning_off);
                } catch (Throwable th3) {
                    objI = cf.n5.i(th3);
                }
                if (objI instanceof vf.h) {
                    objI = null;
                }
                str = (String) objI;
                if (str == null) {
                    str = "Turning off…";
                }
            } else {
                str = "Turning off…";
            }
        }
        h hVarA = h.a(hVar, false, true, str, null, false, false, 99);
        h1Var.getClass();
        h1Var.k(null, hVarA);
        ug.e0.D(androidx.lifecycle.t0.j(this), null, null, new cf.b7(this, serverId, z2, (ag.c) null), 3);
    }
}

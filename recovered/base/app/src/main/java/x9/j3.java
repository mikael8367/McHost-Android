package x9;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.gms.internal.ads.e6;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j3 extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f35601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f35602f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j3(Object obj, r1 r1Var, int i4) {
        super(r1Var);
        this.f35601e = i4;
        this.f35602f = obj;
    }

    @Override // x9.n
    public final void a() {
        switch (this.f35601e) {
            case 0:
                e6 e6Var = (e6) this.f35602f;
                k3 k3Var = (k3) e6Var.f7566d;
                k3Var.x();
                j1 j1Var = (j1) k3Var.f20791a;
                j1Var.G.getClass();
                e6Var.e(SystemClock.elapsedRealtime(), false, false);
                z zVar = j1Var.J;
                j1.g(zVar);
                j1Var.G.getClass();
                zVar.A(SystemClock.elapsedRealtime());
                break;
            case 1:
                p3 p3Var = (p3) this.f35602f;
                p3Var.D();
                t0 t0Var = ((j1) p3Var.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.J.e("Starting upload from DelayedRunnable");
                p3Var.f35702b.q();
                break;
            default:
                z3 z3Var = (z3) this.f35602f;
                z3Var.h().x();
                String str = (String) z3Var.M.pollFirst();
                if (str != null) {
                    z3Var.f().getClass();
                    z3Var.f35883e0 = SystemClock.elapsedRealtime();
                    z3Var.c().J.f(str, "Sending trigger URI notification to app");
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intent.setPackage(str);
                    Context context = z3Var.H.f35593a;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
                    }
                }
                z3Var.H();
                break;
        }
    }
}

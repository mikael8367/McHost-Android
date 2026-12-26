package h8;

import android.net.Uri;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.internal.measurement.ua;
import java.util.concurrent.Callable;
import x9.d1;
import x9.p1;
import x9.w0;
import x9.z3;
import z7.a0;
import z7.d0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23184b;

    public /* synthetic */ n(Object obj, int i4) {
        this.f23183a = i4;
        this.f23184b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i4 = this.f23183a;
        Object obj = this.f23184b;
        switch (i4) {
            case 0:
                return ((a) obj).getViewSignals();
            case 1:
                p4.a aVar = (p4.a) obj;
                aVar.f29631d.set(true);
                try {
                    Process.setThreadPriority(10);
                    aVar.f29632e.d();
                    Binder.flushPendingCommands();
                    aVar.a(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        aVar.f29630c.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        aVar.a(null);
                        throw th3;
                    }
                }
            case 2:
                return new ua(((d1) obj).H);
            case 3:
                p1 p1Var = (p1) obj;
                p1Var.f35676a.V();
                w0 w0Var = p1Var.f35676a.D;
                z3.T(w0Var);
                w0Var.x();
                throw new IllegalStateException("Unexpected call on client side");
            default:
                a0 a0Var = d0.f36977l;
                d0 d0Var = u7.k.C.f33309c;
                return d0.o((Uri) obj);
        }
    }

    public n(p1 p1Var, x9.u uVar, String str) {
        this.f23183a = 3;
        this.f23184b = p1Var;
    }
}

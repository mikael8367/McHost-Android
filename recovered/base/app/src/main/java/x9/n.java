package x9;

import android.os.Handler;
import com.google.android.gms.internal.ads.cr0;
import com.google.android.gms.internal.ads.tx0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile tx0 f35640d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r1 f35641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cr0 f35642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile long f35643c;

    public n(r1 r1Var) {
        w8.z.h(r1Var);
        this.f35641a = r1Var;
        this.f35642b = new cr0(28, this, r1Var, false);
    }

    public abstract void a();

    public final void b(long j) {
        c();
        if (j >= 0) {
            r1 r1Var = this.f35641a;
            r1Var.f().getClass();
            this.f35643c = System.currentTimeMillis();
            if (d().postDelayed(this.f35642b, j)) {
                return;
            }
            r1Var.c().f35750f.f(Long.valueOf(j), "Failed to schedule delayed post. time");
        }
    }

    public final void c() {
        this.f35643c = 0L;
        d().removeCallbacks(this.f35642b);
    }

    public final Handler d() {
        tx0 tx0Var;
        if (f35640d != null) {
            return f35640d;
        }
        synchronized (n.class) {
            try {
                if (f35640d == null) {
                    f35640d = new tx0(this.f35641a.i().getMainLooper(), 2);
                }
                tx0Var = f35640d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return tx0Var;
    }
}

package pa;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends h0 implements RunnableFuture {
    public volatile r0 E;

    public z0(Callable callable) {
        this.E = new y0(this, callable);
    }

    @Override // pa.r
    public final void d() {
        r0 r0Var;
        if (q() && (r0Var = this.E) != null) {
            r0Var.c();
        }
        this.E = null;
    }

    @Override // pa.r
    public final String l() {
        r0 r0Var = this.E;
        if (r0Var == null) {
            return super.l();
        }
        String strValueOf = String.valueOf(r0Var);
        return a4.a.h("task=[", strValueOf, strValueOf.length() + 7, "]");
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        r0 r0Var = this.E;
        if (r0Var != null) {
            r0Var.run();
        }
        this.E = null;
    }
}

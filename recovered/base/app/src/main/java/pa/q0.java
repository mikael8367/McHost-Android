package pa;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q0 extends AbstractOwnableSynchronizer implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r0 f29874a;

    public q0(r0 r0Var) {
        this.f29874a = r0Var;
    }

    public static void a(q0 q0Var, Thread thread) {
        q0Var.setExclusiveOwnerThread(thread);
    }

    public final String toString() {
        return this.f29874a.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
    }
}

package ug;

import com.google.android.gms.internal.ads.cr0;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends a1 implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f33517b;

    public b1(Executor executor) {
        Method method;
        this.f33517b = executor;
        Method method2 = zg.a.f37513a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = zg.a.f37513a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // ug.j0
    public final void I(long j, m mVar) {
        Executor executor = this.f33517b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            cr0 cr0Var = new cr0(27, this, mVar);
            ag.h hVar = mVar.f33575e;
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(cr0Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e10);
                i1 i1Var = (i1) hVar.get(h1.f33558a);
                if (i1Var != null) {
                    i1Var.cancel(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            mVar.v(new j(scheduledFutureSchedule, 0));
        } else {
            f0.E.I(j, mVar);
        }
    }

    @Override // ug.j0
    public final r0 Q(long j, g2 g2Var, ag.h hVar) {
        Executor executor = this.f33517b;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(g2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e10) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e10);
                i1 i1Var = (i1) hVar.get(h1.f33558a);
                if (i1Var != null) {
                    i1Var.cancel(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new q0(scheduledFutureSchedule) : f0.E.Q(j, g2Var, hVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f33517b;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b1) && ((b1) obj).f33517b == this.f33517b;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f33517b);
    }

    @Override // ug.y
    public final void l0(ag.h hVar, Runnable runnable) {
        try {
            this.f33517b.execute(runnable);
        } catch (RejectedExecutionException e10) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e10);
            i1 i1Var = (i1) hVar.get(h1.f33558a);
            if (i1Var != null) {
                i1Var.cancel(cancellationException);
            }
            bh.e eVar = p0.f33590a;
            bh.d.f2868b.l0(hVar, runnable);
        }
    }

    @Override // ug.a1
    public final Executor p0() {
        return this.f33517b;
    }

    @Override // ug.y
    public final String toString() {
        return this.f33517b.toString();
    }
}

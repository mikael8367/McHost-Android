package ug;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends y0 implements Runnable {
    public static final f0 E;
    public static final long F;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    static {
        Long l10;
        f0 f0Var = new f0();
        E = f0Var;
        f0Var.s0(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        F = timeUnit.toNanos(l10.longValue());
    }

    public final synchronized void B0() {
        int i4 = debugStatus;
        if (i4 == 2 || i4 == 3) {
            debugStatus = 3;
            y0.f33622f.set(this, null);
            y0.C.set(this, null);
            notifyAll();
        }
    }

    @Override // ug.y0, ug.j0
    public final r0 Q(long j, g2 g2Var, ag.h hVar) {
        long j10 = 0;
        if (j > 0) {
            j10 = j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j;
        }
        if (j10 >= 4611686018427387903L) {
            return y1.f33623a;
        }
        long jNanoTime = System.nanoTime();
        v0 v0Var = new v0(j10 + jNanoTime, g2Var);
        A0(jNanoTime, v0Var);
        return v0Var;
    }

    @Override // ug.z0
    public final Thread r0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(E.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d2.f33528a.set(this);
        try {
            synchronized (this) {
                int i4 = debugStatus;
                if (i4 == 2 || i4 == 3) {
                    _thread = null;
                    B0();
                    if (z0()) {
                        return;
                    }
                    r0();
                    return;
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jT0 = t0();
                    if (jT0 == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = F + jNanoTime;
                        }
                        long j10 = j - jNanoTime;
                        if (j10 <= 0) {
                            _thread = null;
                            B0();
                            if (z0()) {
                                return;
                            }
                            r0();
                            return;
                        }
                        if (jT0 > j10) {
                            jT0 = j10;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (jT0 > 0) {
                        int i10 = debugStatus;
                        if (i10 == 2 || i10 == 3) {
                            _thread = null;
                            B0();
                            if (z0()) {
                                return;
                            }
                            r0();
                            return;
                        }
                        LockSupport.parkNanos(this, jT0);
                    }
                }
            }
        } catch (Throwable th2) {
            _thread = null;
            B0();
            if (!z0()) {
                r0();
            }
            throw th2;
        }
    }

    @Override // ug.y0, ug.z0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // ug.y
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // ug.z0
    public final void v0(long j, w0 w0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // ug.y0
    public final void w0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.w0(runnable);
    }
}

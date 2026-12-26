package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ya1 implements Executor {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final qa1 f14817f = new qa1(ya1.class, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f14818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f14819b = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f14822e = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f14820c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final cr0 f14821d = new cr0(this);

    public ya1(ExecutorService executorService) {
        executorService.getClass();
        this.f14818a = executorService;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        ArrayDeque arrayDeque = this.f14819b;
        synchronized (arrayDeque) {
            int i4 = this.f14822e;
            if (i4 != 4 && i4 != 3) {
                long j = this.f14820c;
                wr0 wr0Var = new wr0(this, runnable);
                arrayDeque.add(wr0Var);
                this.f14822e = 2;
                try {
                    this.f14818a.execute(this.f14821d);
                    if (this.f14822e != 2) {
                        return;
                    }
                    synchronized (this.f14819b) {
                        try {
                            if (this.f14820c == j && this.f14822e == 2) {
                                this.f14822e = 3;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                } catch (Throwable th3) {
                    ArrayDeque arrayDeque2 = this.f14819b;
                    synchronized (arrayDeque2) {
                        try {
                            int i10 = this.f14822e;
                            boolean z2 = false;
                            if ((i10 == 1 || i10 == 2) && arrayDeque2.removeLastOccurrence(wr0Var)) {
                                z2 = true;
                            }
                            if (!(th3 instanceof RejectedExecutionException) || z2) {
                                throw th3;
                            }
                            return;
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
            }
            arrayDeque.add(runnable);
        }
    }

    public final String toString() {
        int iIdentityHashCode = System.identityHashCode(this);
        String strValueOf = String.valueOf(this.f14818a);
        StringBuilder sb2 = new StringBuilder(String.valueOf(iIdentityHashCode).length() + 20 + strValueOf.length() + 1);
        sb2.append("SequentialExecutor@");
        sb2.append(iIdentityHashCode);
        sb2.append("{");
        sb2.append(strValueOf);
        sb2.append("}");
        return sb2.toString();
    }
}

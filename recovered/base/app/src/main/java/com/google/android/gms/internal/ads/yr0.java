package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yr0 implements mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f15367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f15368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15369c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f15370d = false;

    public yr0(ScheduledExecutorService scheduledExecutorService, jy jyVar) {
        this.f15367a = scheduledExecutorService;
        this.f15368b = jyVar;
    }

    @Override // com.google.android.gms.internal.ads.mi
    public final void M(boolean z2) {
        if (z2) {
            this.f15368b.execute(new wr0(this, 0));
        }
    }

    public final synchronized void a(Runnable runnable, long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (!this.f15370d) {
                    u7.k.C.f33313g.i(this);
                    this.f15370d = true;
                }
                u7.k.C.f33316k.getClass();
                xr0 xr0Var = new xr0(this, runnable, System.currentTimeMillis() + timeUnit.toMillis(j));
                ScheduledFuture<?> scheduledFutureSchedule = this.f15367a.schedule(new g40(xr0Var, 29), j, timeUnit);
                xr0Var.f14632c = scheduledFutureSchedule;
                this.f15369c.put(scheduledFutureSchedule, xr0Var);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

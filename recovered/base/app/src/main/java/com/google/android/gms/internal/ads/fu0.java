package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fu0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final au0 f8088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f8089b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile ScheduledFuture f8090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final du0 f8091d;

    public fu0(au0 au0Var, ScheduledExecutorService scheduledExecutorService, long j, du0 du0Var) {
        this.f8091d = du0Var;
        this.f8088a = au0Var;
        if (j > 0) {
            this.f8090c = scheduledExecutorService.schedule(new s1(9, this, au0Var, du0Var), j, TimeUnit.MILLISECONDS);
        }
    }

    public final void a() {
        if (this.f8089b.compareAndSet(false, true)) {
            if (this.f8090c != null) {
                this.f8090c.cancel(false);
            }
            this.f8088a.c(this.f8091d, false);
        }
    }
}

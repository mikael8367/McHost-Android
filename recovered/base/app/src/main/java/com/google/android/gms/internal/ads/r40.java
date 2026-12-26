package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r40 implements mi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f12306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b9.a f12307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScheduledFuture f12308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f12309d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f12310e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ep0 f12311f = null;
    public boolean C = false;

    public r40(ScheduledExecutorService scheduledExecutorService, b9.a aVar) {
        this.f12306a = scheduledExecutorService;
        this.f12307b = aVar;
        u7.k.C.f33313g.i(this);
    }

    @Override // com.google.android.gms.internal.ads.mi
    public final void M(boolean z2) {
        ScheduledFuture scheduledFuture;
        if (z2) {
            synchronized (this) {
                try {
                    if (this.C) {
                        if (this.f12310e > 0 && (scheduledFuture = this.f12308c) != null && scheduledFuture.isCancelled()) {
                            this.f12308c = this.f12306a.schedule(this.f12311f, this.f12310e, TimeUnit.MILLISECONDS);
                        }
                        this.C = false;
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        synchronized (this) {
            try {
                if (this.C) {
                    return;
                }
                ScheduledFuture scheduledFuture2 = this.f12308c;
                if (scheduledFuture2 == null || scheduledFuture2.isDone()) {
                    this.f12310e = -1L;
                } else {
                    this.f12308c.cancel(true);
                    long j = this.f12309d;
                    this.f12307b.getClass();
                    this.f12310e = j - SystemClock.elapsedRealtime();
                }
                this.C = true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}

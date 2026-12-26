package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class fm0 implements ho0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8040a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f8043d;

    public fm0(b9.a aVar, rq0 rq0Var, long j) {
        this.f8042c = aVar;
        this.f8043d = rq0Var;
        this.f8041b = j;
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final ListenableFuture zza() {
        switch (this.f8040a) {
            case 0:
                b9.a aVar = (b9.a) this.f8042c;
                rq0 rq0Var = (rq0) this.f8043d;
                aVar.getClass();
                return r41.f(new gm0(rq0Var, System.currentTimeMillis(), this.f8041b));
            default:
                ListenableFuture listenableFutureZza = ((ho0) this.f8042c).zza();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15097m3)).booleanValue()) {
                    timeUnit = TimeUnit.MICROSECONDS;
                }
                long j = this.f8041b;
                if (j > 0) {
                    listenableFutureZza = r41.R(listenableFutureZza, j, timeUnit, (ScheduledExecutorService) this.f8043d);
                }
                return r41.Q(listenableFutureZza, Throwable.class, new mq(this, 8), ky.f9970h);
        }
    }

    @Override // com.google.android.gms.internal.ads.ho0
    public final int zzb() {
        switch (this.f8040a) {
            case 0:
                return 4;
            default:
                return ((ho0) this.f8042c).zzb();
        }
    }

    public fm0(ho0 ho0Var, long j, ScheduledExecutorService scheduledExecutorService) {
        this.f8042c = ho0Var;
        this.f8041b = j;
        this.f8043d = scheduledExecutorService;
    }
}

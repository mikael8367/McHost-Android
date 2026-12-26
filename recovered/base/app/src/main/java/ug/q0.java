package ug;

import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q0 implements r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ScheduledFuture f33594a;

    public q0(ScheduledFuture scheduledFuture) {
        this.f33594a = scheduledFuture;
    }

    @Override // ug.r0
    public final void a() {
        this.f33594a.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.f33594a + ']';
    }
}

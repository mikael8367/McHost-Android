package cb;

import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends r2.g implements ScheduledFuture {
    public final ScheduledFuture D;

    public i(h hVar) {
        this.D = hVar.b(new xc.c(this, 4));
    }

    @Override // r2.g
    public final void c() {
        ScheduledFuture scheduledFuture = this.D;
        Object obj = this.f31256a;
        scheduledFuture.cancel((obj instanceof r2.a) && ((r2.a) obj).f31238a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.D.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.D.getDelay(timeUnit);
    }
}

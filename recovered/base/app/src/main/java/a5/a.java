package a5;

import androidx.room.h0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f180b = new AtomicInteger(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f181c = new AtomicBoolean(false);

    public a(h0 h0Var) {
        this.f179a = h0Var;
    }

    public final boolean a() {
        synchronized (this) {
            if (this.f181c.get()) {
                return false;
            }
            this.f180b.incrementAndGet();
            return true;
        }
    }

    public final void b() {
        synchronized (this) {
            this.f180b.decrementAndGet();
            if (this.f180b.get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }
}

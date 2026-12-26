package ph;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i0 f30004d = new i0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f30006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f30007c;

    public j0 a() {
        this.f30005a = false;
        return this;
    }

    public j0 b() {
        this.f30007c = 0L;
        return this;
    }

    public long c() {
        if (this.f30005a) {
            return this.f30006b;
        }
        throw new IllegalStateException("No deadline");
    }

    public j0 d(long j) {
        this.f30005a = true;
        this.f30006b = j;
        return this;
    }

    public boolean e() {
        return this.f30005a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f30005a && this.f30006b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public j0 g(long j, TimeUnit unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        if (j < 0) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "timeout < 0: ").toString());
        }
        this.f30007c = unit.toNanos(j);
        return this;
    }

    public long h() {
        return this.f30007c;
    }
}

package ph;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends j0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j0 f30025e;

    public q(j0 delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f30025e = delegate;
    }

    @Override // ph.j0
    public final j0 a() {
        return this.f30025e.a();
    }

    @Override // ph.j0
    public final j0 b() {
        return this.f30025e.b();
    }

    @Override // ph.j0
    public final long c() {
        return this.f30025e.c();
    }

    @Override // ph.j0
    public final j0 d(long j) {
        return this.f30025e.d(j);
    }

    @Override // ph.j0
    public final boolean e() {
        return this.f30025e.e();
    }

    @Override // ph.j0
    public final void f() throws InterruptedIOException {
        this.f30025e.f();
    }

    @Override // ph.j0
    public final j0 g(long j, TimeUnit unit) {
        kotlin.jvm.internal.m.f(unit, "unit");
        return this.f30025e.g(j, unit);
    }

    @Override // ph.j0
    public final long h() {
        return this.f30025e.h();
    }
}

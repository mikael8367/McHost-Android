package b5;

import cf.sj;
import cf.x5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements g5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5.c f2125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f2126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f2127c;

    public x(d0 d0Var, g5.c delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f2127c = d0Var;
        this.f2125a = delegate;
        this.f2126b = x5.b();
    }

    @Override // g5.c
    public final String S(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.S(i4);
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final void b(int i4, double d10) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.b(i4, d10);
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final boolean c0() {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.c0();
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.close();
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final void e(int i4, long j) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.e(i4, j);
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final void f(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.f(i4);
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final int getColumnCount() {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.getColumnCount();
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final String getColumnName(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.getColumnName(i4);
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final double getDouble(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.getDouble(i4);
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final long getLong(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.getLong(i4);
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final void h() {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.h();
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final boolean isNull(int i4) {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            return this.f2125a.isNull(i4);
        }
        sj.u(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // g5.c
    public final void reset() {
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.reset();
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // g5.c
    public final void x(int i4, String value) {
        kotlin.jvm.internal.m.f(value, "value");
        if (this.f2127c.f2042e) {
            sj.u(21, "Statement is recycled");
            throw null;
        }
        if (this.f2126b == x5.b()) {
            this.f2125a.x(i4, value);
        } else {
            sj.u(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}

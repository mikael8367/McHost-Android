package b5;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g implements g5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5.c f2058a;

    public g(g5.c cVar) {
        this.f2058a = cVar;
    }

    @Override // g5.c
    public final boolean C() {
        return this.f2058a.C();
    }

    @Override // g5.c
    public final String S(int i4) {
        return this.f2058a.S(i4);
    }

    @Override // g5.c
    public final void b(int i4, double d10) {
        this.f2058a.b(i4, d10);
    }

    @Override // g5.c
    public final boolean c0() {
        return this.f2058a.c0();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        g5.c cVar = this.f2058a;
        cVar.reset();
        cVar.h();
    }

    @Override // g5.c
    public final void e(int i4, long j) {
        this.f2058a.e(i4, j);
    }

    @Override // g5.c
    public final void f(int i4) {
        this.f2058a.f(i4);
    }

    @Override // g5.c
    public final int getColumnCount() {
        return this.f2058a.getColumnCount();
    }

    @Override // g5.c
    public final String getColumnName(int i4) {
        return this.f2058a.getColumnName(i4);
    }

    @Override // g5.c
    public final double getDouble(int i4) {
        return this.f2058a.getDouble(i4);
    }

    @Override // g5.c
    public final long getLong(int i4) {
        return this.f2058a.getLong(i4);
    }

    @Override // g5.c
    public final void h() {
        this.f2058a.h();
    }

    @Override // g5.c
    public final boolean isNull(int i4) {
        return this.f2058a.isNull(i4);
    }

    @Override // g5.c
    public final void reset() {
        this.f2058a.reset();
    }

    @Override // g5.c
    public final void x(int i4, String value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.f2058a.x(i4, value);
    }
}

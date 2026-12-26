package ph;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f30023a;

    public o(f0 delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f30023a = delegate;
    }

    @Override // ph.f0
    public void Y(long j, h source) {
        kotlin.jvm.internal.m.f(source, "source");
        this.f30023a.Y(j, source);
    }

    @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f30023a.close();
    }

    @Override // ph.f0
    public final j0 d() {
        return this.f30023a.d();
    }

    @Override // ph.f0, java.io.Flushable
    public void flush() {
        this.f30023a.flush();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f30023a + ')';
    }
}

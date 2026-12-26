package ph;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class p implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h0 f30024a;

    public p(h0 delegate) {
        kotlin.jvm.internal.m.f(delegate, "delegate");
        this.f30024a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f30024a.close();
    }

    @Override // ph.h0
    public final j0 d() {
        return this.f30024a.d();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f30024a + ')';
    }

    @Override // ph.h0
    public long y(long j, h sink) {
        kotlin.jvm.internal.m.f(sink, "sink");
        return this.f30024a.y(j, sink);
    }
}

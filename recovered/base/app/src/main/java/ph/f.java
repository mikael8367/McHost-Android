package ph;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements f0 {
    @Override // ph.f0
    public final void Y(long j, h source) throws EOFException {
        kotlin.jvm.internal.m.f(source, "source");
        source.skip(j);
    }

    @Override // ph.f0
    public final j0 d() {
        return j0.f30004d;
    }

    @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // ph.f0, java.io.Flushable
    public final void flush() {
    }
}

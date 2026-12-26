package ph;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public interface f0 extends Closeable, Flushable {
    void Y(long j, h hVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    j0 d();

    void flush();
}

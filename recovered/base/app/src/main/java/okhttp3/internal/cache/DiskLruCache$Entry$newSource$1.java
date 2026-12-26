package okhttp3.internal.cache;

import java.io.IOException;
import ph.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DiskLruCache$Entry$newSource$1 extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29081b;

    @Override // ph.p, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        super.close();
        if (this.f29081b) {
            return;
        }
        this.f29081b = true;
        throw null;
    }
}

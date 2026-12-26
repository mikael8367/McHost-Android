package okhttp3.internal.ws;

import java.io.Closeable;
import java.util.zip.Deflater;
import ph.h;
import ph.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageDeflater implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f29455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Deflater f29456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f29457d;

    public MessageDeflater(boolean z2) {
        this.f29454a = z2;
        h hVar = new h();
        this.f29455b = hVar;
        Deflater deflater = new Deflater(-1, true);
        this.f29456c = deflater;
        this.f29457d = new l(hVar, deflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f29457d.close();
    }
}

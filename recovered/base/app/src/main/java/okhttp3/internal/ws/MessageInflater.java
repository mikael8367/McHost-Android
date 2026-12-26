package okhttp3.internal.ws;

import java.io.Closeable;
import java.util.zip.Inflater;
import ph.b;
import ph.h;
import ph.s;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MessageInflater implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f29460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f29461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f29462d;

    public MessageInflater(boolean z2) {
        this.f29459a = z2;
        h hVar = new h();
        this.f29460b = hVar;
        Inflater inflater = new Inflater(true);
        this.f29461c = inflater;
        this.f29462d = new s(b.c(hVar), inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f29462d.close();
    }
}

package okhttp3.internal.cache;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import ph.h;
import ph.h0;
import ph.j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheInterceptor$cacheWritingResponse$cacheWritingSource$1 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29078a;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zU;
        if (this.f29078a) {
            throw null;
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte[] bArr = Util.f29067a;
        m.f(timeUnit, "timeUnit");
        try {
            zU = Util.u(this, 100);
        } catch (IOException unused) {
            zU = false;
        }
        if (zU) {
            throw null;
        }
        this.f29078a = true;
        throw null;
    }

    @Override // ph.h0
    public final j0 d() {
        throw null;
    }

    @Override // ph.h0
    public final long y(long j, h sink) {
        m.f(sink, "sink");
        throw null;
    }
}

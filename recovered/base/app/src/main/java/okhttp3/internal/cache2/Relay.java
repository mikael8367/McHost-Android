package okhttp3.internal.cache2;

import kj.d;
import kotlin.jvm.internal.m;
import ph.h;
import ph.h0;
import ph.j0;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Relay {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
        k kVar = k.f30008d;
        d.i("OkHttp cache v1\n");
        d.i("OkHttp DIRTY :(\n");
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class RelaySource implements h0 {
        @Override // ph.h0
        public final j0 d() {
            return null;
        }

        @Override // ph.h0
        public final long y(long j, h sink) {
            m.f(sink, "sink");
            throw new IllegalStateException("Check failed.");
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }
    }
}

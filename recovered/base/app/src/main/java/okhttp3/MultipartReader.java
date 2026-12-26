package okhttp3;

import com.google.android.recaptcha.internal.a;
import java.io.Closeable;
import kj.d;
import kotlin.jvm.internal.m;
import ph.b;
import ph.h;
import ph.h0;
import ph.j0;
import ph.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class MultipartReader implements Closeable {

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Part implements Closeable {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class PartSource implements h0 {
        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            throw null;
        }

        @Override // ph.h0
        public final j0 d() {
            return null;
        }

        @Override // ph.h0
        public final long y(long j, h sink) {
            m.f(sink, "sink");
            if (j >= 0) {
                throw null;
            }
            throw new IllegalArgumentException(a.j(j, "byteCount < 0: ").toString());
        }
    }

    static {
        new Companion(0);
        k kVar = k.f30008d;
        b.g(d.i("\r\n"), d.i("--"), d.i(" "), d.i("\t"));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}

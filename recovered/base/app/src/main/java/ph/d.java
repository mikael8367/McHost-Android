package ph;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29980a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29981b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f29982c;

    public d(InputStream input, j0 j0Var) {
        kotlin.jvm.internal.m.f(input, "input");
        this.f29981b = input;
        this.f29982c = j0Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        switch (this.f29980a) {
            case 0:
                g0 g0Var = (g0) this.f29981b;
                d dVar = (d) this.f29982c;
                g0Var.i();
                try {
                    try {
                        dVar.close();
                        if (g0Var.j()) {
                            throw g0Var.l(null);
                        }
                        return;
                    } catch (IOException e10) {
                        if (!g0Var.j()) {
                            throw e10;
                        }
                        throw g0Var.l(e10);
                    }
                } catch (Throwable th2) {
                    g0Var.j();
                    throw th2;
                }
            default:
                ((InputStream) this.f29981b).close();
                return;
        }
    }

    @Override // ph.h0
    public final j0 d() {
        switch (this.f29980a) {
            case 0:
                return (g0) this.f29981b;
            default:
                return (j0) this.f29982c;
        }
    }

    public final String toString() {
        switch (this.f29980a) {
            case 0:
                return "AsyncTimeout.source(" + ((d) this.f29982c) + ')';
            default:
                return "source(" + ((InputStream) this.f29981b) + ')';
        }
    }

    @Override // ph.h0
    public final long y(long j, h sink) throws IOException {
        switch (this.f29980a) {
            case 0:
                kotlin.jvm.internal.m.f(sink, "sink");
                g0 g0Var = (g0) this.f29981b;
                d dVar = (d) this.f29982c;
                g0Var.i();
                try {
                    try {
                        long jY = dVar.y(j, sink);
                        if (g0Var.j()) {
                            throw g0Var.l(null);
                        }
                        return jY;
                    } catch (IOException e10) {
                        if (g0Var.j()) {
                            throw g0Var.l(e10);
                        }
                        throw e10;
                    }
                } catch (Throwable th2) {
                    g0Var.j();
                    throw th2;
                }
            default:
                kotlin.jvm.internal.m.f(sink, "sink");
                if (j == 0) {
                    return 0L;
                }
                if (j < 0) {
                    throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.j(j, "byteCount < 0: ").toString());
                }
                try {
                    ((j0) this.f29982c).f();
                    c0 c0VarW0 = sink.w0(1);
                    int i4 = ((InputStream) this.f29981b).read(c0VarW0.f29973a, c0VarW0.f29975c, (int) Math.min(j, 8192 - c0VarW0.f29975c));
                    if (i4 == -1) {
                        if (c0VarW0.f29974b == c0VarW0.f29975c) {
                            sink.f30002a = c0VarW0.a();
                            d0.a(c0VarW0);
                        }
                        return -1L;
                    }
                    c0VarW0.f29975c += i4;
                    long j10 = i4;
                    sink.f30003b += j10;
                    return j10;
                } catch (AssertionError e11) {
                    if (b.f(e11)) {
                        throw new IOException(e11);
                    }
                    throw e11;
                }
        }
    }

    public d(g0 g0Var, d dVar) {
        this.f29981b = g0Var;
        this.f29982c = dVar;
    }
}

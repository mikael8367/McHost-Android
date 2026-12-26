package okhttp3.internal.http2;

import com.google.android.recaptcha.internal.a;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import ph.e;
import ph.f0;
import ph.h;
import ph.h0;
import ph.j0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2Stream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Http2Connection f29341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f29344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayDeque f29346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final FramingSource f29348i;
    public final FramingSink j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final StreamTimeout f29349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final StreamTimeout f29350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ErrorCode f29351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public IOException f29352n;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class FramingSink implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f29353a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final h f29354b = new h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29355c;

        public FramingSink(boolean z2) {
            this.f29353a = z2;
        }

        @Override // ph.f0
        public final void Y(long j, h source) throws SocketTimeoutException {
            m.f(source, "source");
            byte[] bArr = Util.f29067a;
            h hVar = this.f29354b;
            hVar.Y(j, source);
            while (hVar.f30003b >= 16384) {
                k(false);
            }
        }

        @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean z2;
            Http2Stream http2Stream = Http2Stream.this;
            byte[] bArr = Util.f29067a;
            synchronized (http2Stream) {
                if (this.f29355c) {
                    return;
                }
                synchronized (http2Stream) {
                    z2 = http2Stream.f29351m == null;
                }
                Http2Stream http2Stream2 = Http2Stream.this;
                if (!http2Stream2.j.f29353a) {
                    if (this.f29354b.f30003b > 0) {
                        while (this.f29354b.f30003b > 0) {
                            k(true);
                        }
                    } else if (z2) {
                        http2Stream2.f29341b.n0(http2Stream2.f29340a, true, null, 0L);
                    }
                }
                synchronized (Http2Stream.this) {
                    this.f29355c = true;
                }
                Http2Stream.this.f29341b.flush();
                Http2Stream.this.a();
            }
        }

        @Override // ph.f0
        public final j0 d() {
            return Http2Stream.this.f29350l;
        }

        @Override // ph.f0, java.io.Flushable
        public final void flush() throws SocketTimeoutException {
            Http2Stream http2Stream = Http2Stream.this;
            byte[] bArr = Util.f29067a;
            synchronized (http2Stream) {
                http2Stream.b();
            }
            while (this.f29354b.f30003b > 0) {
                k(false);
                Http2Stream.this.f29341b.flush();
            }
        }

        public final void k(boolean z2) throws SocketTimeoutException {
            long jMin;
            boolean z8;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                http2Stream.f29350l.i();
                while (http2Stream.f29344e >= http2Stream.f29345f && !this.f29353a && !this.f29355c) {
                    try {
                        synchronized (http2Stream) {
                            ErrorCode errorCode = http2Stream.f29351m;
                            if (errorCode != null) {
                                break;
                            }
                            try {
                                http2Stream.wait();
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                                throw new InterruptedIOException();
                            }
                        }
                    } catch (Throwable th2) {
                        http2Stream.f29350l.l();
                        throw th2;
                    }
                }
                http2Stream.f29350l.l();
                http2Stream.b();
                jMin = Math.min(http2Stream.f29345f - http2Stream.f29344e, this.f29354b.f30003b);
                http2Stream.f29344e += jMin;
                z8 = z2 && jMin == this.f29354b.f30003b;
            }
            Http2Stream.this.f29350l.i();
            try {
                Http2Stream http2Stream2 = Http2Stream.this;
                http2Stream2.f29341b.n0(http2Stream2.f29340a, z8, this.f29354b, jMin);
            } finally {
                Http2Stream.this.f29350l.l();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class FramingSource implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f29357a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29358b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final h f29359c = new h();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final h f29360d = new h();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29361e;

        public FramingSource(long j, boolean z2) {
            this.f29357a = j;
            this.f29358b = z2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            long j;
            Http2Stream http2Stream = Http2Stream.this;
            synchronized (http2Stream) {
                this.f29361e = true;
                h hVar = this.f29360d;
                j = hVar.f30003b;
                hVar.skip(j);
                http2Stream.notifyAll();
            }
            if (j > 0) {
                Http2Stream http2Stream2 = Http2Stream.this;
                byte[] bArr = Util.f29067a;
                http2Stream2.f29341b.m0(j);
            }
            Http2Stream.this.a();
        }

        @Override // ph.h0
        public final j0 d() {
            return Http2Stream.this.f29349k;
        }

        /* JADX WARN: Code duplicated, block: B:47:0x0095 A[LOOP:0: B:4:0x000e->B:47:0x0095, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:50:0x009d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:51:0x009e A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:52:0x00a0 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
        /* JADX WARN: Code duplicated, block: B:76:0x0099 A[SYNTHETIC] */
        @Override // ph.h0
        public final long y(long j, h sink) throws Throwable {
            ErrorCode errorCode;
            Throwable streamResetException;
            boolean z2;
            long jY;
            m.f(sink, "sink");
            long j10 = 0;
            if (j < 0) {
                throw new IllegalArgumentException(a.j(j, "byteCount < 0: ").toString());
            }
            while (true) {
                Http2Stream http2Stream = Http2Stream.this;
                synchronized (http2Stream) {
                    http2Stream.f29349k.i();
                    try {
                        synchronized (http2Stream) {
                            errorCode = http2Stream.f29351m;
                        }
                        if (z2) {
                            if (jY != -1) {
                                return jY;
                            }
                            if (streamResetException == null) {
                                return -1L;
                            }
                            throw streamResetException;
                        }
                        j10 = 0;
                    } catch (Throwable th2) {
                        http2Stream.f29349k.l();
                        throw th2;
                    }
                }
                if (errorCode != null && !this.f29358b) {
                    streamResetException = http2Stream.f29352n;
                    if (streamResetException == null) {
                        synchronized (http2Stream) {
                            ErrorCode errorCode2 = http2Stream.f29351m;
                            m.c(errorCode2);
                            streamResetException = new StreamResetException(errorCode2);
                        }
                    }
                    throw th;
                }
                streamResetException = null;
                if (this.f29361e) {
                    throw new IOException("stream closed");
                }
                h hVar = this.f29360d;
                long j11 = hVar.f30003b;
                z2 = false;
                if (j11 > j10) {
                    jY = hVar.y(Math.min(j, j11), sink);
                    long j12 = http2Stream.f29342c + jY;
                    http2Stream.f29342c = j12;
                    long j13 = j12 - http2Stream.f29343d;
                    if (streamResetException == null && j13 >= http2Stream.f29341b.M.a() / 2) {
                        http2Stream.f29341b.p0(http2Stream.f29340a, j13);
                        http2Stream.f29343d = http2Stream.f29342c;
                    }
                } else {
                    if (!this.f29358b && streamResetException == null) {
                        try {
                            http2Stream.wait();
                            z2 = true;
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                    jY = -1;
                }
                http2Stream.f29349k.l();
                if (z2) {
                    if (jY != -1) {
                        return jY;
                    }
                    if (streamResetException == null) {
                        return -1L;
                    }
                    throw streamResetException;
                }
                j10 = 0;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class StreamTimeout extends e {
        public StreamTimeout() {
        }

        @Override // ph.e
        public final void k() {
            Http2Stream.this.e(ErrorCode.CANCEL);
            final Http2Connection http2Connection = Http2Stream.this.f29341b;
            synchronized (http2Connection) {
                long j = http2Connection.K;
                long j10 = http2Connection.J;
                if (j < j10) {
                    return;
                }
                http2Connection.J = j10 + 1;
                http2Connection.L = System.nanoTime() + ((long) 1000000000);
                TaskQueue taskQueue = http2Connection.D;
                final String strN = c.n(new StringBuilder(), http2Connection.f29278c, " ping");
                taskQueue.c(new Task(strN) { // from class: okhttp3.internal.http2.Http2Connection$sendDegradedPingLater$$inlined$execute$default$1
                    @Override // okhttp3.internal.concurrent.Task
                    public final long a() {
                        Http2Connection http2Connection2 = http2Connection;
                        http2Connection2.getClass();
                        try {
                            http2Connection2.T.m0(2, 0, false);
                            return -1L;
                        } catch (IOException e10) {
                            http2Connection2.I(e10);
                            return -1L;
                        }
                    }
                }, 0L);
            }
        }

        public final void l() throws SocketTimeoutException {
            if (j()) {
                throw new SocketTimeoutException("timeout");
            }
        }
    }

    static {
        new Companion(0);
    }

    public Http2Stream(int i4, Http2Connection connection, boolean z2, boolean z8, Headers headers) {
        m.f(connection, "connection");
        this.f29340a = i4;
        this.f29341b = connection;
        this.f29345f = connection.N.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f29346g = arrayDeque;
        this.f29348i = new FramingSource(connection.M.a(), z8);
        this.j = new FramingSink(z2);
        this.f29349k = new StreamTimeout();
        this.f29350l = new StreamTimeout();
        if (headers == null) {
            if (!g()) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            if (g()) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            }
            arrayDeque.add(headers);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001c  */
    public final void a() {
        boolean z2;
        boolean zH;
        byte[] bArr = Util.f29067a;
        synchronized (this) {
            try {
                FramingSource framingSource = this.f29348i;
                if (framingSource.f29358b || !framingSource.f29361e) {
                    z2 = false;
                } else {
                    FramingSink framingSink = this.j;
                    if (framingSink.f29353a || framingSink.f29355c) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                zH = h();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z2) {
            c(ErrorCode.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.f29341b.X(this.f29340a);
        }
    }

    public final void b() throws IOException {
        FramingSink framingSink = this.j;
        if (framingSink.f29355c) {
            throw new IOException("stream closed");
        }
        if (framingSink.f29353a) {
            throw new IOException("stream finished");
        }
        if (this.f29351m != null) {
            IOException iOException = this.f29352n;
            if (iOException != null) {
                throw iOException;
            }
            ErrorCode errorCode = this.f29351m;
            m.c(errorCode);
            throw new StreamResetException(errorCode);
        }
    }

    public final void c(ErrorCode errorCode, IOException iOException) {
        if (d(errorCode, iOException)) {
            this.f29341b.T.n0(this.f29340a, errorCode);
        }
    }

    public final boolean d(ErrorCode errorCode, IOException iOException) {
        byte[] bArr = Util.f29067a;
        synchronized (this) {
            if (this.f29351m != null) {
                return false;
            }
            this.f29351m = errorCode;
            this.f29352n = iOException;
            notifyAll();
            if (this.f29348i.f29358b && this.j.f29353a) {
                return false;
            }
            this.f29341b.X(this.f29340a);
            return true;
        }
    }

    public final void e(ErrorCode errorCode) {
        if (d(errorCode, null)) {
            this.f29341b.o0(this.f29340a, errorCode);
        }
    }

    public final FramingSink f() {
        synchronized (this) {
            if (!this.f29347h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z2 = (this.f29340a & 1) == 1;
        this.f29341b.getClass();
        return true == z2;
    }

    public final synchronized boolean h() {
        try {
            if (this.f29351m != null) {
                return false;
            }
            FramingSource framingSource = this.f29348i;
            if (framingSource.f29358b || framingSource.f29361e) {
                FramingSink framingSink = this.j;
                if ((framingSink.f29353a || framingSink.f29355c) && this.f29347h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void i(Headers headers, boolean z2) {
        boolean zH;
        m.f(headers, "headers");
        byte[] bArr = Util.f29067a;
        synchronized (this) {
            try {
                if (this.f29347h && z2) {
                    this.f29348i.getClass();
                } else {
                    this.f29347h = true;
                    this.f29346g.add(headers);
                }
                if (z2) {
                    this.f29348i.f29358b = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (zH) {
            return;
        }
        this.f29341b.X(this.f29340a);
    }

    public final synchronized void j(ErrorCode errorCode) {
        if (this.f29351m == null) {
            this.f29351m = errorCode;
            notifyAll();
        }
    }
}

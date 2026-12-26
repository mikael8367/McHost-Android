package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.SocketException;
import kotlin.jvm.internal.m;
import okhttp3.EventListener;
import okhttp3.EventListener$Companion$NONE$1;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okhttp3.internal.ws.RealWebSocket;
import ph.a0;
import ph.b0;
import ph.f0;
import ph.h;
import ph.h0;
import ph.o;
import ph.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Exchange {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealCall f29111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final EventListener f29112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ExchangeFinder f29113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ExchangeCodec f29114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29115e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final RealConnection f29116f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class RequestBodySink extends o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29118c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29119d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29120e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Exchange f29121f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestBodySink(Exchange exchange, f0 delegate, long j) {
            super(delegate);
            m.f(delegate, "delegate");
            this.f29121f = exchange;
            this.f29117b = j;
        }

        @Override // ph.o, ph.f0
        public final void Y(long j, h source) throws IOException {
            m.f(source, "source");
            if (this.f29120e) {
                throw new IllegalStateException("closed");
            }
            long j10 = this.f29117b;
            if (j10 == -1 || this.f29119d + j <= j10) {
                try {
                    super.Y(j, source);
                    this.f29119d += j;
                    return;
                } catch (IOException e10) {
                    throw k(e10);
                }
            }
            throw new ProtocolException("expected " + j10 + " bytes but received " + (this.f29119d + j));
        }

        @Override // ph.o, ph.f0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f29120e) {
                return;
            }
            this.f29120e = true;
            long j = this.f29117b;
            if (j != -1 && this.f29119d != j) {
                throw new ProtocolException("unexpected end of stream");
            }
            try {
                super.close();
                k(null);
            } catch (IOException e10) {
                throw k(e10);
            }
        }

        @Override // ph.o, ph.f0, java.io.Flushable
        public final void flush() throws IOException {
            try {
                super.flush();
            } catch (IOException e10) {
                throw k(e10);
            }
        }

        public final IOException k(IOException iOException) {
            if (this.f29118c) {
                return iOException;
            }
            this.f29118c = true;
            return this.f29121f.a(false, true, iOException);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class ResponseBodySource extends p {
        public final /* synthetic */ Exchange C;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f29122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f29123c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29124d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f29125e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29126f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ResponseBodySource(Exchange exchange, h0 delegate, long j) {
            super(delegate);
            m.f(delegate, "delegate");
            this.C = exchange;
            this.f29122b = j;
            this.f29124d = true;
            if (j == 0) {
                k(null);
            }
        }

        @Override // ph.p, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f29126f) {
                return;
            }
            this.f29126f = true;
            try {
                super.close();
                k(null);
            } catch (IOException e10) {
                throw k(e10);
            }
        }

        public final IOException k(IOException iOException) {
            if (this.f29125e) {
                return iOException;
            }
            this.f29125e = true;
            Exchange exchange = this.C;
            if (iOException == null && this.f29124d) {
                this.f29124d = false;
                exchange.f29112b.getClass();
                EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f28940a;
            }
            return exchange.a(true, false, iOException);
        }

        @Override // ph.p, ph.h0
        public final long y(long j, h sink) throws IOException {
            m.f(sink, "sink");
            if (this.f29126f) {
                throw new IllegalStateException("closed");
            }
            try {
                long jY = this.f30024a.y(j, sink);
                if (this.f29124d) {
                    this.f29124d = false;
                    this.C.f29112b.getClass();
                    EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f28940a;
                }
                if (jY == -1) {
                    k(null);
                    return -1L;
                }
                long j10 = this.f29123c + jY;
                long j11 = this.f29122b;
                if (j11 == -1 || j10 <= j11) {
                    this.f29123c = j10;
                    if (j10 == j11) {
                        k(null);
                    }
                    return jY;
                }
                throw new ProtocolException("expected " + j11 + " bytes but received " + j10);
            } catch (IOException e10) {
                throw k(e10);
            }
        }
    }

    public Exchange(RealCall realCall, EventListener eventListener, ExchangeFinder finder, ExchangeCodec exchangeCodec) {
        m.f(eventListener, "eventListener");
        m.f(finder, "finder");
        this.f29111a = realCall;
        this.f29112b = eventListener;
        this.f29113c = finder;
        this.f29114d = exchangeCodec;
        this.f29116f = exchangeCodec.e();
    }

    public final IOException a(boolean z2, boolean z8, IOException iOException) {
        if (iOException != null) {
            e(iOException);
        }
        EventListener eventListener = this.f29112b;
        if (z8) {
            if (iOException != null) {
                eventListener.getClass();
            } else {
                eventListener.getClass();
            }
        }
        if (z2) {
            if (iOException != null) {
                eventListener.getClass();
            } else {
                eventListener.getClass();
            }
        }
        return this.f29111a.g(this, z8, z2, iOException);
    }

    public final f0 b(Request request) {
        m.f(request, "request");
        RequestBody requestBody = request.f29018d;
        m.c(requestBody);
        long jA = requestBody.a();
        this.f29112b.getClass();
        return new RequestBodySink(this, this.f29114d.h(request, jA), jA);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [okhttp3.internal.connection.RealConnection$newWebSocketStreams$1] */
    public final RealConnection$newWebSocketStreams$1 c() throws SocketException {
        RealCall realCall = this.f29111a;
        if (realCall.G) {
            throw new IllegalStateException("Check failed.");
        }
        realCall.G = true;
        realCall.f29141f.j();
        RealConnection realConnectionE = this.f29114d.e();
        realConnectionE.getClass();
        Socket socket = realConnectionE.f29149d;
        m.c(socket);
        final b0 b0Var = realConnectionE.f29153h;
        m.c(b0Var);
        final a0 a0Var = realConnectionE.f29154i;
        m.c(a0Var);
        socket.setSoTimeout(0);
        realConnectionE.k();
        return new RealWebSocket.Streams(b0Var, a0Var) { // from class: okhttp3.internal.connection.RealConnection$newWebSocketStreams$1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                this.a(true, true, null);
            }
        };
    }

    public final Response.Builder d(boolean z2) throws IOException {
        try {
            Response.Builder builderD = this.f29114d.d(z2);
            if (builderD == null) {
                return builderD;
            }
            builderD.f29049m = this;
            return builderD;
        } catch (IOException e10) {
            this.f29112b.getClass();
            e(e10);
            throw e10;
        }
    }

    public final void e(IOException iOException) {
        this.f29115e = true;
        this.f29113c.c(iOException);
        RealConnection realConnectionE = this.f29114d.e();
        RealCall realCall = this.f29111a;
        synchronized (realConnectionE) {
            try {
                if (!(iOException instanceof StreamResetException)) {
                    if (!(realConnectionE.f29152g != null) || (iOException instanceof ConnectionShutdownException)) {
                        realConnectionE.j = true;
                        if (realConnectionE.f29157m == 0) {
                            RealConnection.d(realCall.f29136a, realConnectionE.f29147b, iOException);
                            realConnectionE.f29156l++;
                        }
                    }
                } else if (((StreamResetException) iOException).f29381a == ErrorCode.REFUSED_STREAM) {
                    int i4 = realConnectionE.f29158n + 1;
                    realConnectionE.f29158n = i4;
                    if (i4 > 1) {
                        realConnectionE.j = true;
                        realConnectionE.f29156l++;
                    }
                } else if (((StreamResetException) iOException).f29381a != ErrorCode.CANCEL || !realCall.L) {
                    realConnectionE.j = true;
                    realConnectionE.f29156l++;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

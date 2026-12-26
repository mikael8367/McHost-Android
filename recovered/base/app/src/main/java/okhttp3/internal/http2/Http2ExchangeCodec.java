package okhttp3.internal.http2;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import ph.f0;
import ph.h0;
import ph.k;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http2ExchangeCodec implements ExchangeCodec {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Companion f29320g = new Companion(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f29321h = Util.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final List f29322i = Util.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealConnection f29323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RealInterceptorChain f29324b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Http2Connection f29325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Http2Stream f29326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Protocol f29327e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f29328f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    public Http2ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, RealInterceptorChain realInterceptorChain, Http2Connection http2Connection) {
        m.f(http2Connection, "http2Connection");
        this.f29323a = realConnection;
        this.f29324b = realInterceptorChain;
        this.f29325c = http2Connection;
        List list = okHttpClient.N;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f29327e = list.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        Http2Stream http2Stream = this.f29326d;
        m.c(http2Stream);
        http2Stream.f().close();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(Request request) throws IOException {
        int i4;
        Http2Stream http2Stream;
        boolean z2;
        m.f(request, "request");
        if (this.f29326d != null) {
            return;
        }
        boolean z8 = request.f29018d != null;
        f29320g.getClass();
        Headers headers = request.f29017c;
        ArrayList arrayList = new ArrayList(headers.size() + 4);
        arrayList.add(new Header(Header.f29246f, request.f29016b));
        k kVar = Header.f29247g;
        RequestLine requestLine = RequestLine.f29207a;
        HttpUrl httpUrl = request.f29015a;
        requestLine.getClass();
        arrayList.add(new Header(kVar, RequestLine.a(httpUrl)));
        String strA = request.f29017c.a("Host");
        if (strA != null) {
            arrayList.add(new Header(Header.f29249i, strA));
        }
        arrayList.add(new Header(Header.f29248h, httpUrl.f28954a));
        int size = headers.size();
        for (int i10 = 0; i10 < size; i10++) {
            String strD = headers.d(i10);
            Locale locale = Locale.US;
            String strC = b.c(locale, "US", strD, locale, "this as java.lang.String).toLowerCase(locale)");
            if (!f29321h.contains(strC) || (strC.equals("te") && m.a(headers.g(i10), "trailers"))) {
                arrayList.add(new Header(strC, headers.g(i10)));
            }
        }
        Http2Connection http2Connection = this.f29325c;
        http2Connection.getClass();
        boolean z10 = !z8;
        synchronized (http2Connection.T) {
            synchronized (http2Connection) {
                try {
                    if (http2Connection.f29280e > 1073741823) {
                        http2Connection.l0(ErrorCode.REFUSED_STREAM);
                    }
                    if (http2Connection.f29281f) {
                        throw new ConnectionShutdownException();
                    }
                    i4 = http2Connection.f29280e;
                    http2Connection.f29280e = i4 + 2;
                    http2Stream = new Http2Stream(i4, http2Connection, z10, false, null);
                    z2 = !z8 || http2Connection.Q >= http2Connection.R || http2Stream.f29344e >= http2Stream.f29345f;
                    if (http2Stream.h()) {
                        http2Connection.f29277b.put(Integer.valueOf(i4), http2Stream);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            http2Connection.T.l0(z10, i4, arrayList);
        }
        if (z2) {
            http2Connection.T.flush();
        }
        this.f29326d = http2Stream;
        if (this.f29328f) {
            Http2Stream http2Stream2 = this.f29326d;
            m.c(http2Stream2);
            http2Stream2.e(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        Http2Stream http2Stream3 = this.f29326d;
        m.c(http2Stream3);
        Http2Stream.StreamTimeout streamTimeout = http2Stream3.f29349k;
        long j = this.f29324b.f29201g;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        streamTimeout.g(j, timeUnit);
        Http2Stream http2Stream4 = this.f29326d;
        m.c(http2Stream4);
        http2Stream4.f29350l.g(this.f29324b.f29202h, timeUnit);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final h0 c(Response response) {
        Http2Stream http2Stream = this.f29326d;
        m.c(http2Stream);
        return http2Stream.f29348i;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        this.f29328f = true;
        Http2Stream http2Stream = this.f29326d;
        if (http2Stream != null) {
            http2Stream.e(ErrorCode.CANCEL);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder d(boolean z2) throws IOException {
        Headers headers;
        Http2Stream http2Stream = this.f29326d;
        if (http2Stream == null) {
            throw new IOException("stream wasn't created");
        }
        synchronized (http2Stream) {
            http2Stream.f29349k.i();
            while (http2Stream.f29346g.isEmpty() && http2Stream.f29351m == null) {
                try {
                    try {
                        http2Stream.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th2) {
                    http2Stream.f29349k.l();
                    throw th2;
                }
            }
            http2Stream.f29349k.l();
            if (http2Stream.f29346g.isEmpty()) {
                IOException iOException = http2Stream.f29352n;
                if (iOException != null) {
                    throw iOException;
                }
                ErrorCode errorCode = http2Stream.f29351m;
                m.c(errorCode);
                throw new StreamResetException(errorCode);
            }
            Object objRemoveFirst = http2Stream.f29346g.removeFirst();
            m.e(objRemoveFirst, "headersQueue.removeFirst()");
            headers = (Headers) objRemoveFirst;
        }
        Companion companion = f29320g;
        Protocol protocol = this.f29327e;
        companion.getClass();
        m.f(protocol, "protocol");
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        StatusLine statusLineA = null;
        for (int i4 = 0; i4 < size; i4++) {
            String strD = headers.d(i4);
            String strG = headers.g(i4);
            if (m.a(strD, ":status")) {
                StatusLine.f29209d.getClass();
                statusLineA = StatusLine.Companion.a("HTTP/1.1 " + strG);
            } else if (!f29322i.contains(strD)) {
                builder.b(strD, strG);
            }
        }
        if (statusLineA == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        Response.Builder builder2 = new Response.Builder();
        builder2.f29039b = protocol;
        builder2.f29040c = statusLineA.f29211b;
        String message = statusLineA.f29212c;
        m.f(message, "message");
        builder2.f29041d = message;
        builder2.c(builder.d());
        if (z2 && builder2.f29040c == 100) {
            return null;
        }
        return builder2;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection e() {
        return this.f29323a;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void f() {
        this.f29325c.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long g(Response response) {
        if (HttpHeaders.a(response)) {
            return Util.j(response);
        }
        return 0L;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final f0 h(Request request, long j) {
        m.f(request, "request");
        Http2Stream http2Stream = this.f29326d;
        m.c(http2Stream);
        return http2Stream.f();
    }
}

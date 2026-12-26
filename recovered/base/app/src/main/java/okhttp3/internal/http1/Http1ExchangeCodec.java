package okhttp3.internal.http1;

import com.google.android.recaptcha.internal.a;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.m;
import okhttp3.CookieJar;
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
import okhttp3.internal.http.RequestLine;
import okhttp3.internal.http.StatusLine;
import ph.a0;
import ph.b0;
import ph.f0;
import ph.h;
import ph.h0;
import ph.i;
import ph.j;
import ph.j0;
import ph.q;
import sg.k;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Http1ExchangeCodec implements ExchangeCodec {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f29215h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f29216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RealConnection f29217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f29218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f29219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f29220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HeadersReader f29221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Headers f29222g;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public abstract class AbstractSource implements h0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f29223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29224b;

        public AbstractSource() {
            this.f29223a = new q(Http1ExchangeCodec.this.f29218c.d());
        }

        @Override // ph.h0
        public final j0 d() {
            return this.f29223a;
        }

        public final void k() {
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            int i4 = http1ExchangeCodec.f29220e;
            if (i4 == 6) {
                return;
            }
            if (i4 != 5) {
                throw new IllegalStateException("state: " + http1ExchangeCodec.f29220e);
            }
            q qVar = this.f29223a;
            j0 j0Var = qVar.f30025e;
            qVar.f30025e = j0.f30004d;
            j0Var.a();
            j0Var.b();
            http1ExchangeCodec.f29220e = 6;
        }

        @Override // ph.h0
        public long y(long j, h sink) throws IOException {
            Http1ExchangeCodec http1ExchangeCodec = Http1ExchangeCodec.this;
            m.f(sink, "sink");
            try {
                return http1ExchangeCodec.f29218c.y(j, sink);
            } catch (IOException e10) {
                http1ExchangeCodec.f29217b.k();
                k();
                throw e10;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class ChunkedSink implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f29226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29227b;

        public ChunkedSink() {
            this.f29226a = new q(Http1ExchangeCodec.this.f29219d.d());
        }

        @Override // ph.f0
        public final void Y(long j, h source) {
            i iVar = Http1ExchangeCodec.this.f29219d;
            m.f(source, "source");
            if (this.f29227b) {
                throw new IllegalStateException("closed");
            }
            if (j == 0) {
                return;
            }
            iVar.R(j);
            iVar.L("\r\n");
            iVar.Y(j, source);
            iVar.L("\r\n");
        }

        @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
        public final synchronized void close() {
            if (this.f29227b) {
                return;
            }
            this.f29227b = true;
            Http1ExchangeCodec.this.f29219d.L("0\r\n\r\n");
            q qVar = this.f29226a;
            j0 j0Var = qVar.f30025e;
            qVar.f30025e = j0.f30004d;
            j0Var.a();
            j0Var.b();
            Http1ExchangeCodec.this.f29220e = 3;
        }

        @Override // ph.f0
        public final j0 d() {
            return this.f29226a;
        }

        @Override // ph.f0, java.io.Flushable
        public final synchronized void flush() {
            if (this.f29227b) {
                return;
            }
            Http1ExchangeCodec.this.f29219d.flush();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class ChunkedSource extends AbstractSource {
        public final /* synthetic */ Http1ExchangeCodec C;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final HttpUrl f29229d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f29230e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29231f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChunkedSource(Http1ExchangeCodec http1ExchangeCodec, HttpUrl url) {
            super();
            m.f(url, "url");
            this.C = http1ExchangeCodec;
            this.f29229d = url;
            this.f29230e = -1L;
            this.f29231f = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zU;
            if (this.f29224b) {
                return;
            }
            if (this.f29231f) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                byte[] bArr = Util.f29067a;
                m.f(timeUnit, "timeUnit");
                try {
                    zU = Util.u(this, 100);
                } catch (IOException unused) {
                    zU = false;
                }
                if (!zU) {
                    this.C.f29217b.k();
                    k();
                }
            }
            this.f29224b = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, ph.h0
        public final long y(long j, h sink) throws IOException {
            long j10;
            Http1ExchangeCodec http1ExchangeCodec = this.C;
            j jVar = http1ExchangeCodec.f29218c;
            m.f(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(a.j(j, "byteCount < 0: ").toString());
            }
            if (this.f29224b) {
                throw new IllegalStateException("closed");
            }
            long j11 = -1;
            if (!this.f29231f) {
                return -1L;
            }
            long j12 = this.f29230e;
            if (j12 == 0 || j12 == -1) {
                if (j12 != -1) {
                    jVar.W();
                }
                try {
                    this.f29230e = jVar.i0();
                    String string = k.V0(jVar.W()).toString();
                    if (this.f29230e < 0 || (string.length() > 0 && !r.Y(string, ";", false))) {
                        throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f29230e + string + '\"');
                    }
                    if (this.f29230e == 0) {
                        this.f29231f = false;
                        HeadersReader headersReader = http1ExchangeCodec.f29221f;
                        headersReader.getClass();
                        Headers.Builder builder = new Headers.Builder();
                        while (true) {
                            String strA = headersReader.f29213a.A(headersReader.f29214b);
                            j10 = j11;
                            headersReader.f29214b -= (long) strA.length();
                            if (strA.length() == 0) {
                                break;
                            }
                            int iP0 = k.p0(strA, ':', 1, 4);
                            if (iP0 != -1) {
                                String strSubstring = strA.substring(0, iP0);
                                m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                                String strSubstring2 = strA.substring(iP0 + 1);
                                m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                                builder.b(strSubstring, strSubstring2);
                            } else if (strA.charAt(0) == ':') {
                                String strSubstring3 = strA.substring(1);
                                m.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                                builder.b("", strSubstring3);
                            } else {
                                builder.b("", strA);
                            }
                            j11 = j10;
                        }
                        http1ExchangeCodec.f29222g = builder.d();
                        OkHttpClient okHttpClient = http1ExchangeCodec.f29216a;
                        m.c(okHttpClient);
                        CookieJar cookieJar = okHttpClient.F;
                        Headers headers = http1ExchangeCodec.f29222g;
                        m.c(headers);
                        HttpHeaders.d(cookieJar, this.f29229d, headers);
                        k();
                    } else {
                        j10 = -1;
                    }
                    if (!this.f29231f) {
                        return j10;
                    }
                } catch (NumberFormatException e10) {
                    throw new ProtocolException(e10.getMessage());
                }
            } else {
                j10 = -1;
            }
            long jY = super.y(Math.min(j, this.f29230e), sink);
            if (jY != j10) {
                this.f29230e -= jY;
                return jY;
            }
            http1ExchangeCodec.f29217b.k();
            ProtocolException protocolException = new ProtocolException("unexpected end of stream");
            k();
            throw protocolException;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class FixedLengthSource extends AbstractSource {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f29232d;

        public FixedLengthSource(long j) {
            super();
            this.f29232d = j;
            if (j == 0) {
                k();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            boolean zU;
            if (this.f29224b) {
                return;
            }
            if (this.f29232d != 0) {
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                byte[] bArr = Util.f29067a;
                m.f(timeUnit, "timeUnit");
                try {
                    zU = Util.u(this, 100);
                } catch (IOException unused) {
                    zU = false;
                }
                if (!zU) {
                    Http1ExchangeCodec.this.f29217b.k();
                    k();
                }
            }
            this.f29224b = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, ph.h0
        public final long y(long j, h sink) throws IOException {
            m.f(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(a.j(j, "byteCount < 0: ").toString());
            }
            if (this.f29224b) {
                throw new IllegalStateException("closed");
            }
            long j10 = this.f29232d;
            if (j10 == 0) {
                return -1L;
            }
            long jY = super.y(Math.min(j10, j), sink);
            if (jY == -1) {
                Http1ExchangeCodec.this.f29217b.k();
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                k();
                throw protocolException;
            }
            long j11 = this.f29232d - jY;
            this.f29232d = j11;
            if (j11 == 0) {
                k();
            }
            return jY;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class KnownLengthSink implements f0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q f29234a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29235b;

        public KnownLengthSink() {
            this.f29234a = new q(Http1ExchangeCodec.this.f29219d.d());
        }

        @Override // ph.f0
        public final void Y(long j, h source) {
            m.f(source, "source");
            if (this.f29235b) {
                throw new IllegalStateException("closed");
            }
            long j10 = source.f30003b;
            byte[] bArr = Util.f29067a;
            if (j < 0 || 0 > j10 || j10 < j) {
                throw new ArrayIndexOutOfBoundsException();
            }
            Http1ExchangeCodec.this.f29219d.Y(j, source);
        }

        @Override // ph.f0, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f29235b) {
                return;
            }
            this.f29235b = true;
            int i4 = Http1ExchangeCodec.f29215h;
            q qVar = this.f29234a;
            j0 j0Var = qVar.f30025e;
            qVar.f30025e = j0.f30004d;
            j0Var.a();
            j0Var.b();
            Http1ExchangeCodec.this.f29220e = 3;
        }

        @Override // ph.f0
        public final j0 d() {
            return this.f29234a;
        }

        @Override // ph.f0, java.io.Flushable
        public final void flush() {
            if (this.f29235b) {
                return;
            }
            Http1ExchangeCodec.this.f29219d.flush();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public final class UnknownLengthSource extends AbstractSource {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f29237d;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f29224b) {
                return;
            }
            if (!this.f29237d) {
                k();
            }
            this.f29224b = true;
        }

        @Override // okhttp3.internal.http1.Http1ExchangeCodec.AbstractSource, ph.h0
        public final long y(long j, h sink) throws IOException {
            m.f(sink, "sink");
            if (j < 0) {
                throw new IllegalArgumentException(a.j(j, "byteCount < 0: ").toString());
            }
            if (this.f29224b) {
                throw new IllegalStateException("closed");
            }
            if (this.f29237d) {
                return -1L;
            }
            long jY = super.y(j, sink);
            if (jY != -1) {
                return jY;
            }
            this.f29237d = true;
            k();
            return -1L;
        }
    }

    static {
        new Companion(0);
    }

    public Http1ExchangeCodec(OkHttpClient okHttpClient, RealConnection realConnection, b0 source, a0 sink) {
        m.f(source, "source");
        m.f(sink, "sink");
        this.f29216a = okHttpClient;
        this.f29217b = realConnection;
        this.f29218c = source;
        this.f29219d = sink;
        this.f29221f = new HeadersReader(source);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void a() {
        this.f29219d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void b(Request request) {
        m.f(request, "request");
        RequestLine requestLine = RequestLine.f29207a;
        Proxy.Type type = this.f29217b.f29147b.f29059b.type();
        m.e(type, "connection.route().proxy.type()");
        requestLine.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(request.f29016b);
        sb2.append(' ');
        HttpUrl httpUrl = request.f29015a;
        if (httpUrl.j || type != Proxy.Type.HTTP) {
            sb2.append(RequestLine.a(httpUrl));
        } else {
            sb2.append(httpUrl);
        }
        sb2.append(" HTTP/1.1");
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        k(request.f29017c, string);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final h0 c(Response response) {
        if (!HttpHeaders.a(response)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(Response.k("Transfer-Encoding", response))) {
            HttpUrl httpUrl = response.f29032a.f29015a;
            if (this.f29220e == 4) {
                this.f29220e = 5;
                return new ChunkedSource(this, httpUrl);
            }
            throw new IllegalStateException(("state: " + this.f29220e).toString());
        }
        long j = Util.j(response);
        if (j != -1) {
            return i(j);
        }
        if (this.f29220e == 4) {
            this.f29220e = 5;
            this.f29217b.k();
            return new UnknownLengthSource();
        }
        throw new IllegalStateException(("state: " + this.f29220e).toString());
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void cancel() {
        Socket socket = this.f29217b.f29148c;
        if (socket != null) {
            Util.d(socket);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final Response.Builder d(boolean z2) {
        HeadersReader headersReader = this.f29221f;
        int i4 = this.f29220e;
        if (i4 != 1 && i4 != 2 && i4 != 3) {
            throw new IllegalStateException(("state: " + this.f29220e).toString());
        }
        try {
            StatusLine.Companion companion = StatusLine.f29209d;
            String strA = headersReader.f29213a.A(headersReader.f29214b);
            headersReader.f29214b -= (long) strA.length();
            companion.getClass();
            StatusLine statusLineA = StatusLine.Companion.a(strA);
            int i10 = statusLineA.f29211b;
            Response.Builder builder = new Response.Builder();
            Protocol protocol = statusLineA.f29210a;
            m.f(protocol, "protocol");
            builder.f29039b = protocol;
            builder.f29040c = i10;
            String message = statusLineA.f29212c;
            m.f(message, "message");
            builder.f29041d = message;
            Headers.Builder builder2 = new Headers.Builder();
            while (true) {
                String strA2 = headersReader.f29213a.A(headersReader.f29214b);
                headersReader.f29214b -= (long) strA2.length();
                if (strA2.length() == 0) {
                    break;
                }
                int iP0 = k.p0(strA2, ':', 1, 4);
                if (iP0 != -1) {
                    String strSubstring = strA2.substring(0, iP0);
                    m.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    String strSubstring2 = strA2.substring(iP0 + 1);
                    m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                    builder2.b(strSubstring, strSubstring2);
                } else if (strA2.charAt(0) == ':') {
                    String strSubstring3 = strA2.substring(1);
                    m.e(strSubstring3, "this as java.lang.String).substring(startIndex)");
                    builder2.b("", strSubstring3);
                } else {
                    builder2.b("", strA2);
                }
            }
            builder.c(builder2.d());
            if (z2 && i10 == 100) {
                return null;
            }
            if (i10 == 100) {
                this.f29220e = 3;
                return builder;
            }
            if (102 > i10 || i10 >= 200) {
                this.f29220e = 4;
                return builder;
            }
            this.f29220e = 3;
            return builder;
        } catch (EOFException e10) {
            throw new IOException("unexpected end of stream on ".concat(this.f29217b.f29147b.f29058a.f28854h.h()), e10);
        }
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final RealConnection e() {
        return this.f29217b;
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final void f() {
        this.f29219d.flush();
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final long g(Response response) {
        if (!HttpHeaders.a(response)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(Response.k("Transfer-Encoding", response))) {
            return -1L;
        }
        return Util.j(response);
    }

    @Override // okhttp3.internal.http.ExchangeCodec
    public final f0 h(Request request, long j) {
        m.f(request, "request");
        if ("chunked".equalsIgnoreCase(request.f29017c.a("Transfer-Encoding"))) {
            if (this.f29220e == 1) {
                this.f29220e = 2;
                return new ChunkedSink();
            }
            throw new IllegalStateException(("state: " + this.f29220e).toString());
        }
        if (j == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f29220e == 1) {
            this.f29220e = 2;
            return new KnownLengthSink();
        }
        throw new IllegalStateException(("state: " + this.f29220e).toString());
    }

    public final h0 i(long j) {
        if (this.f29220e == 4) {
            this.f29220e = 5;
            return new FixedLengthSource(j);
        }
        throw new IllegalStateException(("state: " + this.f29220e).toString());
    }

    public final void j(Response response) {
        long j = Util.j(response);
        if (j == -1) {
            return;
        }
        h0 h0VarI = i(j);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Util.u(h0VarI, Integer.MAX_VALUE);
        ((FixedLengthSource) h0VarI).close();
    }

    public final void k(Headers headers, String requestLine) {
        m.f(requestLine, "requestLine");
        if (this.f29220e != 0) {
            throw new IllegalStateException(("state: " + this.f29220e).toString());
        }
        i iVar = this.f29219d;
        iVar.L(requestLine).L("\r\n");
        int size = headers.size();
        for (int i4 = 0; i4 < size; i4++) {
            iVar.L(headers.d(i4)).L(": ").L(headers.g(i4)).L("\r\n");
        }
        iVar.L("\r\n");
        this.f29220e = 1;
    }
}

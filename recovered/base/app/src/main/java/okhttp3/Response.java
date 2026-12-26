package okhttp3;

import java.io.Closeable;
import kotlin.jvm.internal.m;
import okhttp3.internal.connection.Exchange;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Response implements Closeable {
    public final ResponseBody C;
    public final Response D;
    public final Response E;
    public final Response F;
    public final long G;
    public final long H;
    public final Exchange I;
    public CacheControl J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Request f29032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Protocol f29033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29035d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handshake f29036e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Headers f29037f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Request f29038a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Protocol f29039b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public String f29041d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Handshake f29042e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public ResponseBody f29044g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public Response f29045h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public Response f29046i;
        public Response j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f29047k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f29048l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Exchange f29049m;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29040c = -1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Headers.Builder f29043f = new Headers.Builder();

        public static void b(String str, Response response) {
            if (response != null) {
                if (response.C != null) {
                    throw new IllegalArgumentException(str.concat(".body != null").toString());
                }
                if (response.D != null) {
                    throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
                }
                if (response.E != null) {
                    throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
                }
                if (response.F != null) {
                    throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
                }
            }
        }

        public final Response a() {
            int i4 = this.f29040c;
            if (i4 < 0) {
                throw new IllegalStateException(("code < 0: " + this.f29040c).toString());
            }
            Request request = this.f29038a;
            if (request == null) {
                throw new IllegalStateException("request == null");
            }
            Protocol protocol = this.f29039b;
            if (protocol == null) {
                throw new IllegalStateException("protocol == null");
            }
            String str = this.f29041d;
            if (str != null) {
                return new Response(request, protocol, str, i4, this.f29042e, this.f29043f.d(), this.f29044g, this.f29045h, this.f29046i, this.j, this.f29047k, this.f29048l, this.f29049m);
            }
            throw new IllegalStateException("message == null");
        }

        public final void c(Headers headers) {
            m.f(headers, "headers");
            this.f29043f = headers.e();
        }
    }

    public Response(Request request, Protocol protocol, String message, int i4, Handshake handshake, Headers headers, ResponseBody responseBody, Response response, Response response2, Response response3, long j, long j10, Exchange exchange) {
        m.f(request, "request");
        m.f(protocol, "protocol");
        m.f(message, "message");
        this.f29032a = request;
        this.f29033b = protocol;
        this.f29034c = message;
        this.f29035d = i4;
        this.f29036e = handshake;
        this.f29037f = headers;
        this.C = responseBody;
        this.D = response;
        this.E = response2;
        this.F = response3;
        this.G = j;
        this.H = j10;
        this.I = exchange;
    }

    public static String k(String str, Response response) {
        response.getClass();
        String strA = response.f29037f.a(str);
        if (strA == null) {
            return null;
        }
        return strA;
    }

    public final boolean I() {
        int i4 = this.f29035d;
        return 200 <= i4 && i4 < 300;
    }

    public final Builder Q() {
        Builder builder = new Builder();
        builder.f29038a = this.f29032a;
        builder.f29039b = this.f29033b;
        builder.f29040c = this.f29035d;
        builder.f29041d = this.f29034c;
        builder.f29042e = this.f29036e;
        builder.f29043f = this.f29037f.e();
        builder.f29044g = this.C;
        builder.f29045h = this.D;
        builder.f29046i = this.E;
        builder.j = this.F;
        builder.f29047k = this.G;
        builder.f29048l = this.H;
        builder.f29049m = this.I;
        return builder;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ResponseBody responseBody = this.C;
        if (responseBody == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        responseBody.close();
    }

    public final String toString() {
        return "Response{protocol=" + this.f29033b + ", code=" + this.f29035d + ", message=" + this.f29034c + ", url=" + this.f29032a.f29015a + '}';
    }
}

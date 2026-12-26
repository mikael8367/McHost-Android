package okhttp3;

import cf.th;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import okhttp3.internal.http.HttpMethod;
import s.f0;
import sg.r;
import vf.g;
import wf.u;
import wf.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HttpUrl f29015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Headers f29017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RequestBody f29018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f29019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CacheControl f29020f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public HttpUrl f29021a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public RequestBody f29024d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public LinkedHashMap f29025e = new LinkedHashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f29022b = "GET";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Headers.Builder f29023c = new Headers.Builder();

        public static void c(Builder builder) {
            builder.e("DELETE", Util.f29070d);
        }

        public final Request a() {
            Map mapUnmodifiableMap;
            HttpUrl httpUrl = this.f29021a;
            if (httpUrl == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.f29022b;
            Headers headersD = this.f29023c.d();
            RequestBody requestBody = this.f29024d;
            LinkedHashMap linkedHashMap = this.f29025e;
            byte[] bArr = Util.f29067a;
            m.f(linkedHashMap, "<this>");
            if (linkedHashMap.isEmpty()) {
                mapUnmodifiableMap = u.f35061a;
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                m.e(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            return new Request(httpUrl, str, headersD, requestBody, mapUnmodifiableMap);
        }

        public final void b(CacheControl cacheControl) {
            m.f(cacheControl, "cacheControl");
            String string = cacheControl.toString();
            if (string.length() == 0) {
                this.f29023c.e("Cache-Control");
            } else {
                d("Cache-Control", string);
            }
        }

        public final void d(String name, String value) {
            m.f(name, "name");
            m.f(value, "value");
            Headers.Builder builder = this.f29023c;
            builder.getClass();
            Headers.f28949b.getClass();
            Headers.Companion.a(name);
            Headers.Companion.b(value, name);
            builder.e(name);
            builder.b(name, value);
        }

        public final void e(String method, RequestBody requestBody) {
            m.f(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (requestBody == null) {
                HttpMethod httpMethod = HttpMethod.f29194a;
                if (method.equals("POST") || method.equals("PUT") || method.equals("PATCH") || method.equals("PROPPATCH") || method.equals("REPORT")) {
                    throw new IllegalArgumentException(f0.o("method ", method, " must have a request body.").toString());
                }
            } else if (!HttpMethod.a(method)) {
                throw new IllegalArgumentException(f0.o("method ", method, " must not have a request body.").toString());
            }
            this.f29022b = method;
            this.f29024d = requestBody;
        }

        public final void f(RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2) {
            e("POST", requestBody$Companion$toRequestBody$2);
        }

        public final void g(String url) {
            m.f(url, "url");
            if (r.Y(url, "ws:", true)) {
                String strSubstring = url.substring(3);
                m.e(strSubstring, "this as java.lang.String).substring(startIndex)");
                url = "http:".concat(strSubstring);
            } else if (r.Y(url, "wss:", true)) {
                String strSubstring2 = url.substring(4);
                m.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
                url = "https:".concat(strSubstring2);
            }
            HttpUrl.f28952k.getClass();
            this.f29021a = HttpUrl.Companion.c(url);
        }
    }

    public Request(HttpUrl url, String method, Headers headers, RequestBody requestBody, Map map) {
        m.f(url, "url");
        m.f(method, "method");
        this.f29015a = url;
        this.f29016b = method;
        this.f29017c = headers;
        this.f29018d = requestBody;
        this.f29019e = map;
    }

    public final CacheControl a() {
        CacheControl cacheControl = this.f29020f;
        if (cacheControl != null) {
            return cacheControl;
        }
        CacheControl.f28859n.getClass();
        CacheControl cacheControlA = CacheControl.Companion.a(this.f29017c);
        this.f29020f = cacheControlA;
        return cacheControlA;
    }

    public final Builder b() {
        Builder builder = new Builder();
        builder.f29025e = new LinkedHashMap();
        builder.f29021a = this.f29015a;
        builder.f29022b = this.f29016b;
        builder.f29024d = this.f29018d;
        Map map = this.f29019e;
        builder.f29025e = map.isEmpty() ? new LinkedHashMap() : z.z0(map);
        builder.f29023c = this.f29017c.e();
        return builder;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Request{method=");
        sb2.append(this.f29016b);
        sb2.append(", url=");
        sb2.append(this.f29015a);
        Headers headers = this.f29017c;
        if (headers.size() != 0) {
            sb2.append(", headers=[");
            int i4 = 0;
            for (g gVar : headers) {
                int i10 = i4 + 1;
                if (i4 < 0) {
                    th.N();
                    throw null;
                }
                g gVar2 = gVar;
                String str = (String) gVar2.f34445a;
                String str2 = (String) gVar2.f34446b;
                if (i4 > 0) {
                    sb2.append(", ");
                }
                sb2.append(str);
                sb2.append(':');
                sb2.append(str2);
                i4 = i10;
            }
            sb2.append(']');
        }
        Map map = this.f29019e;
        if (!map.isEmpty()) {
            sb2.append(", tags=");
            sb2.append(map);
        }
        sb2.append('}');
        String string = sb2.toString();
        m.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}

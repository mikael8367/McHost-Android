package com.unity3d.ads.network.model;

import com.google.android.recaptcha.internal.a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpRequest {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_SCHEME = "https";
    private static final int DEFAULT_TIMEOUT = 30000;
    private final String baseURL;
    private final HttpBody body;
    private final int callTimeout;
    private final int connectTimeout;
    private final Map<String, List<String>> headers;
    private final RequestType method;
    private final Map<String, String> parameters;
    private final String path;
    private final Integer port;
    private final int readTimeout;
    private final String scheme;
    private final int writeTimeout;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL) {
        this(baseURL, null, null, null, null, null, null, null, 0, 0, 0, 0, 4094, null);
        m.f(baseURL, "baseURL");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpRequest copy$default(HttpRequest httpRequest, String str, String str2, RequestType requestType, HttpBody httpBody, Map map, Map map2, String str3, Integer num, int i4, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = httpRequest.baseURL;
        }
        if ((i13 & 2) != 0) {
            str2 = httpRequest.path;
        }
        if ((i13 & 4) != 0) {
            requestType = httpRequest.method;
        }
        if ((i13 & 8) != 0) {
            httpBody = httpRequest.body;
        }
        if ((i13 & 16) != 0) {
            map = httpRequest.headers;
        }
        if ((i13 & 32) != 0) {
            map2 = httpRequest.parameters;
        }
        if ((i13 & 64) != 0) {
            str3 = httpRequest.scheme;
        }
        if ((i13 & 128) != 0) {
            num = httpRequest.port;
        }
        if ((i13 & 256) != 0) {
            i4 = httpRequest.connectTimeout;
        }
        if ((i13 & 512) != 0) {
            i10 = httpRequest.readTimeout;
        }
        if ((i13 & 1024) != 0) {
            i11 = httpRequest.writeTimeout;
        }
        if ((i13 & 2048) != 0) {
            i12 = httpRequest.callTimeout;
        }
        int i14 = i11;
        int i15 = i12;
        int i16 = i4;
        int i17 = i10;
        String str4 = str3;
        Integer num2 = num;
        Map map3 = map;
        Map map4 = map2;
        return httpRequest.copy(str, str2, requestType, httpBody, map3, map4, str4, num2, i16, i17, i14, i15);
    }

    public final String component1() {
        return this.baseURL;
    }

    public final int component10() {
        return this.readTimeout;
    }

    public final int component11() {
        return this.writeTimeout;
    }

    public final int component12() {
        return this.callTimeout;
    }

    public final String component2() {
        return this.path;
    }

    public final RequestType component3() {
        return this.method;
    }

    public final HttpBody component4() {
        return this.body;
    }

    public final Map<String, List<String>> component5() {
        return this.headers;
    }

    public final Map<String, String> component6() {
        return this.parameters;
    }

    public final String component7() {
        return this.scheme;
    }

    public final Integer component8() {
        return this.port;
    }

    public final int component9() {
        return this.connectTimeout;
    }

    public final HttpRequest copy(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num, int i4, int i10, int i11, int i12) {
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
        return new HttpRequest(baseURL, path, method, body, headers, parameters, scheme, num, i4, i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpRequest)) {
            return false;
        }
        HttpRequest httpRequest = (HttpRequest) obj;
        return m.a(this.baseURL, httpRequest.baseURL) && m.a(this.path, httpRequest.path) && this.method == httpRequest.method && m.a(this.body, httpRequest.body) && m.a(this.headers, httpRequest.headers) && m.a(this.parameters, httpRequest.parameters) && m.a(this.scheme, httpRequest.scheme) && m.a(this.port, httpRequest.port) && this.connectTimeout == httpRequest.connectTimeout && this.readTimeout == httpRequest.readTimeout && this.writeTimeout == httpRequest.writeTimeout && this.callTimeout == httpRequest.callTimeout;
    }

    public final String getBaseURL() {
        return this.baseURL;
    }

    public final HttpBody getBody() {
        return this.body;
    }

    public final int getCallTimeout() {
        return this.callTimeout;
    }

    public final int getConnectTimeout() {
        return this.connectTimeout;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final RequestType getMethod() {
        return this.method;
    }

    public final Map<String, String> getParameters() {
        return this.parameters;
    }

    public final String getPath() {
        return this.path;
    }

    public final Integer getPort() {
        return this.port;
    }

    public final int getReadTimeout() {
        return this.readTimeout;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final int getWriteTimeout() {
        return this.writeTimeout;
    }

    public int hashCode() {
        int iD = a.d(c.c(c.c((this.body.hashCode() + ((this.method.hashCode() + a.d(this.baseURL.hashCode() * 31, 31, this.path)) * 31)) * 31, 31, this.headers), 31, this.parameters), 31, this.scheme);
        Integer num = this.port;
        return Integer.hashCode(this.callTimeout) + a.u(this.writeTimeout, a.u(this.readTimeout, a.u(this.connectTimeout, (iD + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpRequest(baseURL=");
        sb2.append(this.baseURL);
        sb2.append(", path=");
        sb2.append(this.path);
        sb2.append(", method=");
        sb2.append(this.method);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append(", parameters=");
        sb2.append(this.parameters);
        sb2.append(", scheme=");
        sb2.append(this.scheme);
        sb2.append(", port=");
        sb2.append(this.port);
        sb2.append(", connectTimeout=");
        sb2.append(this.connectTimeout);
        sb2.append(", readTimeout=");
        sb2.append(this.readTimeout);
        sb2.append(", writeTimeout=");
        sb2.append(this.writeTimeout);
        sb2.append(", callTimeout=");
        return a.n(sb2, this.callTimeout, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path) {
        this(baseURL, path, null, null, null, null, null, null, 0, 0, 0, 0, 4092, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method) {
        this(baseURL, path, method, null, null, null, null, null, 0, 0, 0, 0, 4088, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body) {
        this(baseURL, path, method, body, null, null, null, null, 0, 0, 0, 0, 4080, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers) {
        this(baseURL, path, method, body, headers, null, null, null, 0, 0, 0, 0, 4064, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters) {
        this(baseURL, path, method, body, headers, parameters, null, null, 0, 0, 0, 0, 4032, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme) {
        this(baseURL, path, method, body, headers, parameters, scheme, null, 0, 0, 0, 0, 3968, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num) {
        this(baseURL, path, method, body, headers, parameters, scheme, num, 0, 0, 0, 0, 3840, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num, int i4) {
        this(baseURL, path, method, body, headers, parameters, scheme, num, i4, 0, 0, 0, 3584, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num, int i4, int i10) {
        this(baseURL, path, method, body, headers, parameters, scheme, num, i4, i10, 0, 0, 3072, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num, int i4, int i10, int i11) {
        this(baseURL, path, method, body, headers, parameters, scheme, num, i4, i10, i11, 0, 2048, null);
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpRequest(String baseURL, String path, RequestType method, HttpBody body, Map<String, ? extends List<String>> headers, Map<String, String> parameters, String scheme, Integer num, int i4, int i10, int i11, int i12) {
        m.f(baseURL, "baseURL");
        m.f(path, "path");
        m.f(method, "method");
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(parameters, "parameters");
        m.f(scheme, "scheme");
        this.baseURL = baseURL;
        this.path = path;
        this.method = method;
        this.body = body;
        this.headers = headers;
        this.parameters = parameters;
        this.scheme = scheme;
        this.port = num;
        this.connectTimeout = i4;
        this.readTimeout = i10;
        this.writeTimeout = i11;
        this.callTimeout = i12;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HttpRequest(String str, String str2, RequestType requestType, HttpBody httpBody, Map map, Map map2, String str3, Integer num, int i4, int i10, int i11, int i12, int i13, g gVar) {
        String str4 = (i13 & 2) != 0 ? "" : str2;
        RequestType requestType2 = (i13 & 4) != 0 ? RequestType.GET : requestType;
        HttpBody httpBody2 = (i13 & 8) != 0 ? HttpBody.EmptyBody.INSTANCE : httpBody;
        int i14 = i13 & 16;
        Map map3 = u.f35061a;
        this(str, str4, requestType2, httpBody2, i14 != 0 ? map3 : map, (i13 & 32) == 0 ? map2 : map3, (i13 & 64) != 0 ? "https" : str3, (i13 & 128) != 0 ? null : num, (i13 & 256) != 0 ? 30000 : i4, (i13 & 512) != 0 ? 30000 : i10, (i13 & 1024) != 0 ? 30000 : i11, (i13 & 2048) != 0 ? 30000 : i12);
    }
}

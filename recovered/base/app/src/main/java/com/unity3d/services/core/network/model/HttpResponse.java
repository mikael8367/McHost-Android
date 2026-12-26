package com.unity3d.services.core.network.model;

import com.google.android.recaptcha.internal.a;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import s.f0;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpResponse {
    private final Object body;
    private final String client;
    private final long contentSize;
    private final Map<String, List<String>> headers;
    private final String protocol;
    private final int statusCode;
    private final String urlString;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body) {
        this(body, 0, null, null, null, null, 0L, 126, null);
        m.f(body, "body");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse httpResponse, Object obj, int i4, Map map, String str, String str2, String str3, long j, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = httpResponse.body;
        }
        if ((i10 & 2) != 0) {
            i4 = httpResponse.statusCode;
        }
        if ((i10 & 4) != 0) {
            map = httpResponse.headers;
        }
        if ((i10 & 8) != 0) {
            str = httpResponse.urlString;
        }
        if ((i10 & 16) != 0) {
            str2 = httpResponse.protocol;
        }
        if ((i10 & 32) != 0) {
            str3 = httpResponse.client;
        }
        if ((i10 & 64) != 0) {
            j = httpResponse.contentSize;
        }
        long j10 = j;
        String str4 = str2;
        String str5 = str3;
        return httpResponse.copy(obj, i4, map, str, str4, str5, j10);
    }

    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final Map<String, List<String>> component3() {
        return this.headers;
    }

    public final String component4() {
        return this.urlString;
    }

    public final String component5() {
        return this.protocol;
    }

    public final String component6() {
        return this.client;
    }

    public final long component7() {
        return this.contentSize;
    }

    public final HttpResponse copy(Object body, int i4, Map<String, ? extends List<String>> headers, String urlString, String protocol, String client, long j) {
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        m.f(protocol, "protocol");
        m.f(client, "client");
        return new HttpResponse(body, i4, headers, urlString, protocol, client, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        return m.a(this.body, httpResponse.body) && this.statusCode == httpResponse.statusCode && m.a(this.headers, httpResponse.headers) && m.a(this.urlString, httpResponse.urlString) && m.a(this.protocol, httpResponse.protocol) && m.a(this.client, httpResponse.client) && this.contentSize == httpResponse.contentSize;
    }

    public final Object getBody() {
        return this.body;
    }

    public final String getClient() {
        return this.client;
    }

    public final long getContentSize() {
        return this.contentSize;
    }

    public final Map<String, List<String>> getHeaders() {
        return this.headers;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrlString() {
        return this.urlString;
    }

    public int hashCode() {
        return Long.hashCode(this.contentSize) + a.d(a.d(a.d(c.c(a.u(this.statusCode, this.body.hashCode() * 31, 31), 31, this.headers), 31, this.urlString), 31, this.protocol), 31, this.client);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpResponse(body=");
        sb2.append(this.body);
        sb2.append(", statusCode=");
        sb2.append(this.statusCode);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append(", urlString=");
        sb2.append(this.urlString);
        sb2.append(", protocol=");
        sb2.append(this.protocol);
        sb2.append(", client=");
        sb2.append(this.client);
        sb2.append(", contentSize=");
        return f0.p(sb2, this.contentSize, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4) {
        this(body, i4, null, null, null, null, 0L, 124, null);
        m.f(body, "body");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4, Map<String, ? extends List<String>> headers) {
        this(body, i4, headers, null, null, null, 0L, 120, null);
        m.f(body, "body");
        m.f(headers, "headers");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4, Map<String, ? extends List<String>> headers, String urlString) {
        this(body, i4, headers, urlString, null, null, 0L, 112, null);
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4, Map<String, ? extends List<String>> headers, String urlString, String protocol) {
        this(body, i4, headers, urlString, protocol, null, 0L, 96, null);
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        m.f(protocol, "protocol");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4, Map<String, ? extends List<String>> headers, String urlString, String protocol, String client) {
        this(body, i4, headers, urlString, protocol, client, 0L, 64, null);
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        m.f(protocol, "protocol");
        m.f(client, "client");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpResponse(Object body, int i4, Map<String, ? extends List<String>> headers, String urlString, String protocol, String client, long j) {
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        m.f(protocol, "protocol");
        m.f(client, "client");
        this.body = body;
        this.statusCode = i4;
        this.headers = headers;
        this.urlString = urlString;
        this.protocol = protocol;
        this.client = client;
        this.contentSize = j;
    }

    public /* synthetic */ HttpResponse(Object obj, int i4, Map map, String str, String str2, String str3, long j, int i10, g gVar) {
        this(obj, (i10 & 2) != 0 ? 200 : i4, (i10 & 4) != 0 ? u.f35061a : map, (i10 & 8) != 0 ? "" : str, (i10 & 16) == 0 ? str2 : "", (i10 & 32) != 0 ? "unknown" : str3, (i10 & 64) != 0 ? -1L : j);
    }
}

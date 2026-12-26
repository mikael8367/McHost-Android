package com.unity3d.ads.network.model;

import com.google.android.recaptcha.internal.a;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import l.c;
import wf.u;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpResponse {
    private final Object body;
    private final Map<String, Object> headers;
    private final int statusCode;
    private final String urlString;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body) {
        this(body, 0, null, null, 14, null);
        m.f(body, "body");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HttpResponse copy$default(HttpResponse httpResponse, Object obj, int i4, Map map, String str, int i10, Object obj2) {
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
        return httpResponse.copy(obj, i4, map, str);
    }

    public final Object component1() {
        return this.body;
    }

    public final int component2() {
        return this.statusCode;
    }

    public final Map<String, Object> component3() {
        return this.headers;
    }

    public final String component4() {
        return this.urlString;
    }

    public final HttpResponse copy(Object body, int i4, Map<String, ? extends Object> headers, String urlString) {
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        return new HttpResponse(body, i4, headers, urlString);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HttpResponse)) {
            return false;
        }
        HttpResponse httpResponse = (HttpResponse) obj;
        return m.a(this.body, httpResponse.body) && this.statusCode == httpResponse.statusCode && m.a(this.headers, httpResponse.headers) && m.a(this.urlString, httpResponse.urlString);
    }

    public final Object getBody() {
        return this.body;
    }

    public final Map<String, Object> getHeaders() {
        return this.headers;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getUrlString() {
        return this.urlString;
    }

    public int hashCode() {
        return this.urlString.hashCode() + c.c(a.u(this.statusCode, this.body.hashCode() * 31, 31), 31, this.headers);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HttpResponse(body=");
        sb2.append(this.body);
        sb2.append(", statusCode=");
        sb2.append(this.statusCode);
        sb2.append(", headers=");
        sb2.append(this.headers);
        sb2.append(", urlString=");
        return c.m(sb2, this.urlString, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4) {
        this(body, i4, null, null, 12, null);
        m.f(body, "body");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HttpResponse(Object body, int i4, Map<String, ? extends Object> headers) {
        this(body, i4, headers, null, 8, null);
        m.f(body, "body");
        m.f(headers, "headers");
    }

    public HttpResponse(Object body, int i4, Map<String, ? extends Object> headers, String urlString) {
        m.f(body, "body");
        m.f(headers, "headers");
        m.f(urlString, "urlString");
        this.body = body;
        this.statusCode = i4;
        this.headers = headers;
        this.urlString = urlString;
    }

    public /* synthetic */ HttpResponse(Object obj, int i4, Map map, String str, int i10, g gVar) {
        this(obj, (i10 & 2) != 0 ? 200 : i4, (i10 & 4) != 0 ? u.f35061a : map, (i10 & 8) != 0 ? "" : str);
    }
}

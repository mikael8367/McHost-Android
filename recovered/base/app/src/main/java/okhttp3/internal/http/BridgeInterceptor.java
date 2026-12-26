package okhttp3.internal.http;

import kotlin.jvm.internal.m;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import ph.b;
import ph.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class BridgeInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CookieJar f29187a;

    public BridgeInterceptor(CookieJar cookieJar) {
        m.f(cookieJar, "cookieJar");
        this.f29187a = cookieJar;
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) {
        ResponseBody responseBody;
        Request request = realInterceptorChain.f29199e;
        Request.Builder builderB = request.b();
        Headers headers = request.f29017c;
        HttpUrl httpUrl = request.f29015a;
        RequestBody requestBody = request.f29018d;
        if (requestBody != null) {
            MediaType mediaTypeB = requestBody.b();
            if (mediaTypeB != null) {
                builderB.d("Content-Type", mediaTypeB.f28975a);
            }
            long jA = requestBody.a();
            if (jA != -1) {
                builderB.d("Content-Length", String.valueOf(jA));
                builderB.f29023c.e("Transfer-Encoding");
            } else {
                builderB.d("Transfer-Encoding", "chunked");
                builderB.f29023c.e("Content-Length");
            }
        }
        boolean z2 = false;
        if (headers.a("Host") == null) {
            builderB.d("Host", Util.w(httpUrl, false));
        }
        if (headers.a("Connection") == null) {
            builderB.d("Connection", "Keep-Alive");
        }
        if (headers.a("Accept-Encoding") == null && headers.a("Range") == null) {
            builderB.d("Accept-Encoding", "gzip");
            z2 = true;
        }
        CookieJar cookieJar = this.f29187a;
        cookieJar.b(httpUrl);
        if (headers.a("User-Agent") == null) {
            builderB.d("User-Agent", "okhttp/4.12.0");
        }
        Response responseB = realInterceptorChain.b(builderB.a());
        Headers headers2 = responseB.f29037f;
        HttpHeaders.d(cookieJar, httpUrl, headers2);
        Response.Builder builderQ = responseB.Q();
        builderQ.f29038a = request;
        if (z2 && "gzip".equalsIgnoreCase(Response.k("Content-Encoding", responseB)) && HttpHeaders.a(responseB) && (responseBody = responseB.C) != null) {
            r rVar = new r(responseBody.l0());
            Headers.Builder builderE = headers2.e();
            builderE.e("Content-Encoding");
            builderE.e("Content-Length");
            builderQ.c(builderE.d());
            builderQ.f29044g = new RealResponseBody(Response.k("Content-Type", responseB), -1L, b.c(rVar));
        }
        return builderQ.a();
    }
}

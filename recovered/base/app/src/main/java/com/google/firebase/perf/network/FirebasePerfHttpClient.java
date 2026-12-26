package com.google.firebase.perf.network;

import java.io.IOException;
import l.c;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;
import pc.f;
import vc.h;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfHttpClient {
    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        h hVar = new h();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpUriRequest.getURI().toString());
            fVar.c(httpUriRequest.getMethod());
            Long lA = rc.h.a(httpUriRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            hVar.d();
            fVar.f(hVar.f34281a);
            return (T) httpClient.execute(httpUriRequest, new rc.f(responseHandler, hVar, fVar));
        } catch (IOException e10) {
            c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        h.e();
        long jA = h.a();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            fVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = rc.h.a(httpRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            long jE = h.e();
            jA = h.a();
            fVar.f(jE);
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            h.e();
            fVar.i(h.a() - jA);
            fVar.d(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = rc.h.a(httpResponseExecute);
            if (lA2 != null) {
                fVar.h(lA2.longValue());
            }
            String strB = rc.h.b(httpResponseExecute);
            if (strB != null) {
                fVar.g(strB);
            }
            fVar.b();
            return httpResponseExecute;
        } catch (IOException e10) {
            h.e();
            fVar.i(h.a() - jA);
            rc.h.c(fVar);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        h.e();
        long jA = h.a();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            fVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = rc.h.a(httpRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            long jE = h.e();
            jA = h.a();
            fVar.f(jE);
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            h.e();
            fVar.i(h.a() - jA);
            fVar.d(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = rc.h.a(httpResponseExecute);
            if (lA2 != null) {
                fVar.h(lA2.longValue());
            }
            String strB = rc.h.b(httpResponseExecute);
            if (strB != null) {
                fVar.g(strB);
            }
            fVar.b();
            return httpResponseExecute;
        } catch (IOException e10) {
            h.e();
            fVar.i(h.a() - jA);
            rc.h.c(fVar);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        h.e();
        long jA = h.a();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpUriRequest.getURI().toString());
            fVar.c(httpUriRequest.getMethod());
            Long lA = rc.h.a(httpUriRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            long jE = h.e();
            jA = h.a();
            fVar.f(jE);
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            h.e();
            fVar.i(h.a() - jA);
            fVar.d(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = rc.h.a(httpResponseExecute);
            if (lA2 != null) {
                fVar.h(lA2.longValue());
            }
            String strB = rc.h.b(httpResponseExecute);
            if (strB != null) {
                fVar.g(strB);
            }
            fVar.b();
            return httpResponseExecute;
        } catch (IOException e10) {
            h.e();
            fVar.i(h.a() - jA);
            rc.h.c(fVar);
            throw e10;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        h.e();
        long jA = h.a();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpUriRequest.getURI().toString());
            fVar.c(httpUriRequest.getMethod());
            Long lA = rc.h.a(httpUriRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            long jE = h.e();
            jA = h.a();
            fVar.f(jE);
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            h.e();
            fVar.i(h.a() - jA);
            fVar.d(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = rc.h.a(httpResponseExecute);
            if (lA2 != null) {
                fVar.h(lA2.longValue());
            }
            String strB = rc.h.b(httpResponseExecute);
            if (strB != null) {
                fVar.g(strB);
            }
            fVar.b();
            return httpResponseExecute;
        } catch (IOException e10) {
            h.e();
            fVar.i(h.a() - jA);
            rc.h.c(fVar);
            throw e10;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        h hVar = new h();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpUriRequest.getURI().toString());
            fVar.c(httpUriRequest.getMethod());
            Long lA = rc.h.a(httpUriRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            hVar.d();
            fVar.f(hVar.f34281a);
            return (T) httpClient.execute(httpUriRequest, new rc.f(responseHandler, hVar, fVar), httpContext);
        } catch (IOException e10) {
            c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        h hVar = new h();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            fVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = rc.h.a(httpRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            hVar.d();
            fVar.f(hVar.f34281a);
            return (T) httpClient.execute(httpHost, httpRequest, new rc.f(responseHandler, hVar, fVar));
        } catch (IOException e10) {
            c.x(hVar, fVar, fVar);
            throw e10;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        h hVar = new h();
        f fVar = new f(uc.f.O);
        try {
            fVar.j(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            fVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = rc.h.a(httpRequest);
            if (lA != null) {
                fVar.e(lA.longValue());
            }
            hVar.d();
            fVar.f(hVar.f34281a);
            return (T) httpClient.execute(httpHost, httpRequest, new rc.f(responseHandler, hVar, fVar), httpContext);
        } catch (IOException e10) {
            c.x(hVar, fVar, fVar);
            throw e10;
        }
    }
}

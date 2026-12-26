package okhttp3.internal.cache;

import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.internal.m;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.http.RealInterceptorChain;
import sg.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CacheInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f29077a = new Companion(0);

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static final Response a(Companion companion, Response response) {
            companion.getClass();
            if ((response != null ? response.C : null) == null) {
                return response;
            }
            Response.Builder builderQ = response.Q();
            builderQ.f29044g = null;
            return builderQ.a();
        }

        public static boolean b(String str) {
            return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
        }

        private Companion() {
        }
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) {
        RealCall realCall = realInterceptorChain.f29195a;
        System.currentTimeMillis();
        Request request = realInterceptorChain.f29199e;
        m.f(request, "request");
        CacheStrategy cacheStrategy = new CacheStrategy(request, null);
        if (request.a().j) {
            cacheStrategy = new CacheStrategy(null, null);
        }
        Object obj = realCall.f29140e;
        if (obj == null) {
            obj = EventListener.f28940a;
        }
        Request request2 = cacheStrategy.f29079a;
        Response response = cacheStrategy.f29080b;
        if (request2 == null && response == null) {
            Response.Builder builder = new Response.Builder();
            Request request3 = realInterceptorChain.f29199e;
            m.f(request3, "request");
            builder.f29038a = request3;
            builder.f29039b = Protocol.HTTP_1_1;
            builder.f29040c = 504;
            builder.f29041d = "Unsatisfiable Request (only-if-cached)";
            builder.f29044g = Util.f29069c;
            builder.f29047k = -1L;
            builder.f29048l = System.currentTimeMillis();
            Response responseA = builder.a();
            obj.getClass();
            return responseA;
        }
        if (request2 == null) {
            m.c(response);
            Response.Builder builderQ = response.Q();
            Response responseA2 = Companion.a(f29077a, response);
            Response.Builder.b("cacheResponse", responseA2);
            builderQ.f29046i = responseA2;
            Response responseA3 = builderQ.a();
            obj.getClass();
            return responseA3;
        }
        if (response != null) {
            obj.getClass();
        }
        Response responseB = realInterceptorChain.b(request2);
        if (response != null) {
            if (responseB.f29035d == 304) {
                Response.Builder builderQ2 = response.Q();
                Headers headers = response.f29037f;
                Headers headers2 = responseB.f29037f;
                f29077a.getClass();
                Headers.Builder builder2 = new Headers.Builder();
                int size = headers.size();
                for (int i4 = 0; i4 < size; i4++) {
                    String strD = headers.d(i4);
                    String strG = headers.g(i4);
                    if ((!"Warning".equalsIgnoreCase(strD) || !r.Y(strG, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION, false)) && ("Content-Length".equalsIgnoreCase(strD) || "Content-Encoding".equalsIgnoreCase(strD) || "Content-Type".equalsIgnoreCase(strD) || !Companion.b(strD) || headers2.a(strD) == null)) {
                        builder2.b(strD, strG);
                    }
                }
                int size2 = headers2.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    String strD2 = headers2.d(i10);
                    if (!"Content-Length".equalsIgnoreCase(strD2) && !"Content-Encoding".equalsIgnoreCase(strD2) && !"Content-Type".equalsIgnoreCase(strD2) && Companion.b(strD2)) {
                        builder2.b(strD2, headers2.g(i10));
                    }
                }
                builderQ2.c(builder2.d());
                builderQ2.f29047k = responseB.G;
                builderQ2.f29048l = responseB.H;
                Companion companion = f29077a;
                Response responseA4 = Companion.a(companion, response);
                Response.Builder.b("cacheResponse", responseA4);
                builderQ2.f29046i = responseA4;
                Response responseA5 = Companion.a(companion, responseB);
                Response.Builder.b("networkResponse", responseA5);
                builderQ2.f29045h = responseA5;
                builderQ2.a();
                ResponseBody responseBody = responseB.C;
                m.c(responseBody);
                responseBody.close();
                m.c(null);
                throw null;
            }
            ResponseBody responseBody2 = response.C;
            if (responseBody2 != null) {
                Util.c(responseBody2);
            }
        }
        Response.Builder builderQ3 = responseB.Q();
        Companion companion2 = f29077a;
        Response responseA6 = Companion.a(companion2, response);
        Response.Builder.b("cacheResponse", responseA6);
        builderQ3.f29046i = responseA6;
        Response responseA7 = Companion.a(companion2, responseB);
        Response.Builder.b("networkResponse", responseA7);
        builderQ3.f29045h = responseA7;
        return builderQ3.a();
    }
}

package okhttp3.internal.http;

import cf.a5;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.m;
import okhttp3.Address;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.ExchangeFinder;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RealConnectionPool;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.RouteSelector;
import okhttp3.internal.http2.ConnectionShutdownException;
import wf.t;
import x8.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f29208a;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion(0);
    }

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient) {
        this.f29208a = okHttpClient;
    }

    public static int d(Response response, int i4) {
        String strK = Response.k(CommonGatewayClient.HEADER_RETRY_AFTER, response);
        if (strK == null) {
            return i4;
        }
        if (!b.f("\\d+", "compile(...)", strK)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strK);
        m.e(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    @Override // okhttp3.Interceptor
    public final Response a(RealInterceptorChain realInterceptorChain) {
        Response responseB;
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        Request request = realInterceptorChain.f29199e;
        RealCall realCall = realInterceptorChain.f29195a;
        List listB0 = t.f35060a;
        Response response = null;
        int i4 = 0;
        Request request2 = request;
        while (true) {
            boolean z2 = true;
            while (true) {
                m.f(request2, "request");
                if (realCall.H != null) {
                    throw new IllegalStateException("Check failed.");
                }
                synchronized (realCall) {
                    try {
                        if (realCall.J) {
                            throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                        }
                        if (realCall.I) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z2) {
                    RealConnectionPool realConnectionPool = realCall.f29139d;
                    HttpUrl httpUrl = request2.f29015a;
                    OkHttpClient okHttpClient = realCall.f29136a;
                    if (httpUrl.j) {
                        SSLSocketFactory sSLSocketFactory2 = okHttpClient.K;
                        if (sSLSocketFactory2 == null) {
                            throw new IllegalStateException("CLEARTEXT-only client");
                        }
                        HostnameVerifier hostnameVerifier2 = okHttpClient.O;
                        certificatePinner = okHttpClient.P;
                        sSLSocketFactory = sSLSocketFactory2;
                        hostnameVerifier = hostnameVerifier2;
                    } else {
                        sSLSocketFactory = null;
                        hostnameVerifier = null;
                        certificatePinner = null;
                    }
                    realCall.E = new ExchangeFinder(realConnectionPool, new Address(httpUrl.f28957d, httpUrl.f28958e, okHttpClient.G, okHttpClient.J, sSLSocketFactory, hostnameVerifier, certificatePinner, okHttpClient.I, okHttpClient.N, okHttpClient.M, okHttpClient.H), realCall, realCall.f29140e);
                }
                try {
                    if (realCall.L) {
                        throw new IOException("Canceled");
                    }
                    try {
                        try {
                            responseB = realInterceptorChain.b(request2);
                        } catch (RouteException e10) {
                            if (!c(e10.f29175b, realCall, request2, false)) {
                                IOException iOException = e10.f29174a;
                                m.f(iOException, "<this>");
                                Iterator it = listB0.iterator();
                                while (it.hasNext()) {
                                    a5.f(iOException, (Exception) it.next());
                                }
                                throw iOException;
                            }
                            listB0 = wf.m.B0(listB0, e10.f29174a);
                            realCall.e(true);
                            z2 = false;
                        }
                    } catch (IOException e11) {
                        if (!c(e11, realCall, request2, !(e11 instanceof ConnectionShutdownException))) {
                            Iterator it2 = listB0.iterator();
                            while (it2.hasNext()) {
                                a5.f(e11, (Exception) it2.next());
                            }
                            throw e11;
                        }
                        listB0 = wf.m.B0(listB0, e11);
                        realCall.e(true);
                        z2 = false;
                    }
                } catch (Throwable th3) {
                    realCall.e(true);
                    throw th3;
                }
            }
            if (response != null) {
                Response.Builder builderQ = responseB.Q();
                Response.Builder builderQ2 = response.Q();
                builderQ2.f29044g = null;
                Response responseA = builderQ2.a();
                if (responseA.C != null) {
                    throw new IllegalArgumentException("priorResponse.body != null");
                }
                builderQ.j = responseA;
                responseB = builderQ.a();
            }
            response = responseB;
            request2 = b(response, realCall.H);
            if (request2 == null) {
                realCall.e(false);
                return response;
            }
            ResponseBody responseBody = response.C;
            if (responseBody != null) {
                Util.c(responseBody);
            }
            i4++;
            if (i4 > 20) {
                throw new ProtocolException("Too many follow-up requests: " + i4);
            }
            realCall.e(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0110  */
    /* JADX WARN: Code duplicated, block: B:96:0x0117  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public final Request b(Response response, Exchange exchange) throws ProtocolException {
        OkHttpClient okHttpClient;
        String strK;
        Request request;
        HttpUrl httpUrlI;
        Request.Builder builderB;
        boolean z2;
        Response response2;
        RealConnection realConnection;
        Route route = (exchange == null || (realConnection = exchange.f29116f) == null) ? null : realConnection.f29147b;
        int i4 = response.f29035d;
        String str = response.f29032a.f29016b;
        if (i4 == 307 || i4 == 308) {
            okHttpClient = this.f29208a;
            if (okHttpClient.D) {
                strK = Response.k("Location", response);
                request = response.f29032a;
                if (strK != null && (httpUrlI = request.f29015a.i(strK)) != null && (m.a(httpUrlI.f28954a, request.f29015a.f28954a) || okHttpClient.E)) {
                    builderB = request.b();
                    if (HttpMethod.a(str)) {
                        int i10 = response.f29035d;
                        HttpMethod.f29194a.getClass();
                        z2 = !str.equals("PROPFIND") || i10 == 308 || i10 == 307;
                        if (!str.equals("PROPFIND") || i10 == 308 || i10 == 307) {
                            builderB.e(str, z2 ? request.f29018d : null);
                        } else {
                            builderB.e("GET", null);
                        }
                        if (!z2) {
                            builderB.f29023c.e("Transfer-Encoding");
                            builderB.f29023c.e("Content-Length");
                            builderB.f29023c.e("Content-Type");
                        }
                    }
                    if (!Util.a(request.f29015a, httpUrlI)) {
                        builderB.f29023c.e("Authorization");
                    }
                    builderB.f29021a = httpUrlI;
                    return builderB.a();
                }
            }
        } else {
            if (i4 == 401) {
                return this.f29208a.C.a(route, response);
            }
            if (i4 != 421) {
                if (i4 == 503) {
                    Response response3 = response.F;
                    if ((response3 == null || response3.f29035d != 503) && d(response, Integer.MAX_VALUE) == 0) {
                        return response.f29032a;
                    }
                } else {
                    if (i4 == 407) {
                        m.c(route);
                        if (route.f29059b.type() == Proxy.Type.HTTP) {
                            return this.f29208a.I.a(route, response);
                        }
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                    if (i4 != 408) {
                        switch (i4) {
                            case 300:
                            case 301:
                            case 302:
                            case 303:
                                okHttpClient = this.f29208a;
                                if (okHttpClient.D) {
                                    strK = Response.k("Location", response);
                                    request = response.f29032a;
                                    if (strK != null) {
                                        builderB = request.b();
                                        if (HttpMethod.a(str)) {
                                            int i11 = response.f29035d;
                                            HttpMethod.f29194a.getClass();
                                            if (str.equals("PROPFIND")) {
                                            }
                                            if (str.equals("PROPFIND")) {
                                                builderB.e(str, z2 ? request.f29018d : null);
                                            } else {
                                                builderB.e(str, z2 ? request.f29018d : null);
                                            }
                                            if (!z2) {
                                                builderB.f29023c.e("Transfer-Encoding");
                                                builderB.f29023c.e("Content-Length");
                                                builderB.f29023c.e("Content-Type");
                                            }
                                        }
                                        if (!Util.a(request.f29015a, httpUrlI)) {
                                            builderB.f29023c.e("Authorization");
                                        }
                                        builderB.f29021a = httpUrlI;
                                        return builderB.a();
                                    }
                                }
                            default:
                                return null;
                        }
                    } else if (this.f29208a.f28983f && (((response2 = response.F) == null || response2.f29035d != 408) && d(response, 0) <= 0)) {
                        return response.f29032a;
                    }
                }
            } else if (exchange != null && !m.a(exchange.f29113c.f29128b.f28854h.f28957d, exchange.f29116f.f29147b.f29058a.f28854h.f28957d)) {
                RealConnection realConnection2 = exchange.f29116f;
                synchronized (realConnection2) {
                    realConnection2.f29155k = true;
                }
                return response.f29032a;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0047  */
    /* JADX WARN: Code duplicated, block: B:36:0x004c  */
    /* JADX WARN: Code duplicated, block: B:38:0x004f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0064 A[ADDED_TO_REGION, DONT_GENERATE, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:51:0x0066 A[Catch: all -> 0x007c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:47:0x0060, B:51:0x0066, B:55:0x0078), top: B:76:0x0060 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x0081  */
    /* JADX WARN: Code duplicated, block: B:63:0x0083  */
    /* JADX WARN: Code duplicated, block: B:64:0x0085  */
    /* JADX WARN: Code duplicated, block: B:66:0x0089  */
    /* JADX WARN: Code duplicated, block: B:69:0x0090  */
    /* JADX WARN: Code duplicated, block: B:75:0x009c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:76:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean c(IOException iOException, RealCall realCall, Request request, boolean z2) {
        ExchangeFinder exchangeFinder;
        int i4;
        boolean zA;
        Route route;
        RouteSelector.Selection selection;
        RouteSelector routeSelector;
        RealConnection realConnection;
        if (!this.f29208a.f28983f || ((z2 && (iOException instanceof FileNotFoundException)) || (iOException instanceof ProtocolException))) {
            return false;
        }
        if (!(iOException instanceof InterruptedIOException)) {
            if (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
                return false;
            }
            exchangeFinder = realCall.E;
            m.c(exchangeFinder);
            i4 = exchangeFinder.f29133g;
            if (i4 != 0) {
                if (exchangeFinder.j != null) {
                    zA = true;
                } else {
                    route = null;
                    if (i4 <= 1) {
                        synchronized (realConnection) {
                            if (realConnection.f29156l != 0) {
                                route = realConnection.f29147b;
                            }
                        }
                    }
                    if (route != null) {
                        exchangeFinder.j = route;
                    } else {
                        selection = exchangeFinder.f29131e;
                        zA = selection != null ? routeSelector.a() : routeSelector.a();
                    }
                    zA = true;
                }
            } else if (exchangeFinder.j != null) {
                zA = true;
            } else {
                route = null;
                if (i4 <= 1) {
                    synchronized (realConnection) {
                        if (realConnection.f29156l != 0) {
                            route = realConnection.f29147b;
                        }
                    }
                }
                if (route != null) {
                    exchangeFinder.j = route;
                } else {
                    selection = exchangeFinder.f29131e;
                    if (selection != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        } else if ((iOException instanceof SocketTimeoutException) && !z2) {
            exchangeFinder = realCall.E;
            m.c(exchangeFinder);
            i4 = exchangeFinder.f29133g;
            if (i4 != 0 && exchangeFinder.f29134h == 0 && exchangeFinder.f29135i == 0) {
                zA = false;
            } else if (exchangeFinder.j != null) {
                zA = true;
            } else {
                route = null;
                if (i4 <= 1 && exchangeFinder.f29134h <= 1 && exchangeFinder.f29135i <= 0 && (realConnection = exchangeFinder.f29129c.F) != null) {
                    synchronized (realConnection) {
                        if (realConnection.f29156l != 0 && Util.a(realConnection.f29147b.f29058a.f28854h, exchangeFinder.f29128b.f28854h)) {
                            route = realConnection.f29147b;
                        }
                    }
                }
                if (route != null) {
                    exchangeFinder.j = route;
                } else {
                    selection = exchangeFinder.f29131e;
                    if ((selection != null || !selection.a()) && (routeSelector = exchangeFinder.f29132f) != null) {
                    }
                }
                zA = true;
            }
            if (!zA) {
                return true;
            }
        }
        return false;
    }
}

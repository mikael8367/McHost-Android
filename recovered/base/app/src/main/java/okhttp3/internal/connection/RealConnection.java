package okhttp3.internal.connection;

import cf.a5;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kj.d;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.Connection;
import okhttp3.ConnectionSpec;
import okhttp3.EventListener;
import okhttp3.EventListener$Companion$NONE$1;
import okhttp3.Handshake;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http1.Http1ExchangeCodec;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Http2ExchangeCodec;
import okhttp3.internal.http2.Http2Stream;
import okhttp3.internal.http2.Http2Writer;
import okhttp3.internal.http2.Settings;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.tls.OkHostnameVerifier;
import ph.a0;
import ph.b;
import ph.b0;
import ph.j0;
import ph.k;
import s.f0;
import sg.l;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Route f29147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Socket f29148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Socket f29149d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handshake f29150e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Protocol f29151f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Http2Connection f29152g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b0 f29153h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a0 f29154i;
    public boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29155k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f29156l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f29157m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f29158n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f29159o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final ArrayList f29160p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f29161q;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29162a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Proxy.Type.HTTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29162a = iArr;
        }
    }

    static {
        new Companion(0);
    }

    public RealConnection(RealConnectionPool connectionPool, Route route) {
        m.f(connectionPool, "connectionPool");
        m.f(route, "route");
        this.f29147b = route;
        this.f29159o = 1;
        this.f29160p = new ArrayList();
        this.f29161q = Long.MAX_VALUE;
    }

    public static void d(OkHttpClient okHttpClient, Route failedRoute, IOException failure) {
        m.f(failedRoute, "failedRoute");
        m.f(failure, "failure");
        if (failedRoute.f29059b.type() != Proxy.Type.DIRECT) {
            Address address = failedRoute.f29058a;
            address.f28853g.connectFailed(address.f28854h.j(), failedRoute.f29059b.address(), failure);
        }
        RouteDatabase routeDatabase = okHttpClient.W;
        synchronized (routeDatabase) {
            routeDatabase.f29173a.add(failedRoute);
        }
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final synchronized void a(Http2Connection http2Connection, Settings settings) {
        m.f(settings, "settings");
        this.f29159o = (settings.f29379a & 16) != 0 ? settings.f29380b[4] : Integer.MAX_VALUE;
    }

    @Override // okhttp3.internal.http2.Http2Connection.Listener
    public final void b(Http2Stream http2Stream) {
        http2Stream.c(ErrorCode.REFUSED_STREAM, null);
    }

    public final void c(int i4, int i10, int i11, boolean z2, Call call, EventListener eventListener) throws Throwable {
        Call call2;
        m.f(eventListener, "eventListener");
        if (this.f29151f != null) {
            throw new IllegalStateException("already connected");
        }
        List list = this.f29147b.f29058a.j;
        ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(list);
        Address address = this.f29147b.f29058a;
        if (address.f28849c == null) {
            if (!list.contains(ConnectionSpec.f28909f)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.f29147b.f29058a.f28854h.f28957d;
            Platform.f29412a.getClass();
            if (!Platform.f29413b.h(str)) {
                throw new RouteException(new UnknownServiceException(f0.o("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (address.f28855i.contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                Route route = this.f29147b;
                try {
                    if (route.f29058a.f28849c != null && route.f29059b.type() == Proxy.Type.HTTP) {
                        call2 = call;
                        f(i4, i10, i11, call2, eventListener);
                        if (this.f29148c != null) {
                            break;
                        } else {
                            break;
                        }
                    }
                    call2 = call;
                    e(i4, i10, call2, eventListener);
                    g(connectionSpecSelector, call2, eventListener);
                    InetSocketAddress inetSocketAddress = this.f29147b.f29060c;
                    EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f28940a;
                    m.f(inetSocketAddress, "inetSocketAddress");
                    break;
                } catch (IOException e10) {
                    e = e10;
                    Socket socket = this.f29149d;
                    if (socket != null) {
                        Util.d(socket);
                    }
                    Socket socket2 = this.f29148c;
                    if (socket2 != null) {
                        Util.d(socket2);
                    }
                    this.f29149d = null;
                    this.f29148c = null;
                    this.f29153h = null;
                    this.f29154i = null;
                    this.f29150e = null;
                    this.f29151f = null;
                    this.f29152g = null;
                    this.f29159o = 1;
                    InetSocketAddress inetSocketAddress2 = this.f29147b.f29060c;
                    m.f(inetSocketAddress2, "inetSocketAddress");
                    if (routeException == null) {
                        routeException = new RouteException(e);
                    } else {
                        a5.f(routeException.f29174a, e);
                        routeException.f29175b = e;
                    }
                    if (!z2) {
                        throw routeException;
                    }
                    connectionSpecSelector.f29110d = true;
                    if (!connectionSpecSelector.f29109c) {
                        throw routeException;
                    }
                    if (e instanceof ProtocolException) {
                        throw routeException;
                    }
                    if (e instanceof InterruptedIOException) {
                        throw routeException;
                    }
                    if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                        throw routeException;
                    }
                    if (e instanceof SSLPeerUnverifiedException) {
                        throw routeException;
                    }
                    if (!(e instanceof SSLException)) {
                        throw routeException;
                    }
                }
            } catch (IOException e11) {
                e = e11;
            }
        }
        Route route2 = this.f29147b;
        if (route2.f29058a.f28849c != null && route2.f29059b.type() == Proxy.Type.HTTP && this.f29148c == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        this.f29161q = System.nanoTime();
    }

    public final void e(int i4, int i10, Call call, EventListener eventListener) throws IOException {
        Socket socketCreateSocket;
        Route route = this.f29147b;
        Proxy proxy = route.f29059b;
        Address address = route.f29058a;
        Proxy.Type type = proxy.type();
        int i11 = type == null ? -1 : WhenMappings.f29162a[type.ordinal()];
        if (i11 == 1 || i11 == 2) {
            socketCreateSocket = address.f28848b.createSocket();
            m.c(socketCreateSocket);
        } else {
            socketCreateSocket = new Socket(proxy);
        }
        this.f29148c = socketCreateSocket;
        InetSocketAddress inetSocketAddress = this.f29147b.f29060c;
        eventListener.getClass();
        m.f(inetSocketAddress, "inetSocketAddress");
        socketCreateSocket.setSoTimeout(i10);
        try {
            Platform.f29412a.getClass();
            Platform.f29413b.e(socketCreateSocket, this.f29147b.f29060c, i4);
            try {
                this.f29153h = b.c(b.k(socketCreateSocket));
                this.f29154i = b.b(b.h(socketCreateSocket));
            } catch (NullPointerException e10) {
                if (m.a(e10.getMessage(), "throw with null exception")) {
                    throw new IOException(e10);
                }
            }
        } catch (ConnectException e11) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f29147b.f29060c);
            connectException.initCause(e11);
            throw connectException;
        }
    }

    public final void f(int i4, int i10, int i11, Call call, EventListener eventListener) throws IOException {
        int i12;
        Request.Builder builder = new Request.Builder();
        Route route = this.f29147b;
        HttpUrl url = route.f29058a.f28854h;
        m.f(url, "url");
        builder.f29021a = url;
        OkHttpClient okHttpClient = null;
        builder.e("CONNECT", null);
        Address address = route.f29058a;
        boolean z2 = true;
        builder.d("Host", Util.w(address.f28854h, true));
        builder.d("Proxy-Connection", "Keep-Alive");
        builder.d("User-Agent", "okhttp/4.12.0");
        Request requestA = builder.a();
        Response.Builder builder2 = new Response.Builder();
        builder2.f29038a = requestA;
        builder2.f29039b = Protocol.HTTP_1_1;
        builder2.f29040c = 407;
        builder2.f29041d = "Preemptive Authenticate";
        builder2.f29044g = Util.f29069c;
        builder2.f29047k = -1L;
        builder2.f29048l = -1L;
        Headers.Builder builder3 = builder2.f29043f;
        builder3.getClass();
        Headers.f28949b.getClass();
        Headers.Companion.a("Proxy-Authenticate");
        Headers.Companion.b("OkHttp-Preemptive", "Proxy-Authenticate");
        builder3.e("Proxy-Authenticate");
        builder3.b("Proxy-Authenticate", "OkHttp-Preemptive");
        Request requestA2 = address.f28852f.a(route, builder2.a());
        if (requestA2 != null) {
            requestA = requestA2;
        }
        HttpUrl httpUrl = requestA.f29015a;
        int i13 = 0;
        while (i13 < 21) {
            e(i4, i10, call, eventListener);
            String str = "CONNECT " + Util.w(httpUrl, z2) + " HTTP/1.1";
            while (true) {
                b0 b0Var = this.f29153h;
                m.c(b0Var);
                a0 a0Var = this.f29154i;
                m.c(a0Var);
                Http1ExchangeCodec http1ExchangeCodec = new Http1ExchangeCodec(okHttpClient, this, b0Var, a0Var);
                j0 j0VarD = b0Var.f29967a.d();
                i12 = i13;
                long j = i10;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                j0VarD.g(j, timeUnit);
                a0Var.f29963a.d().g(i11, timeUnit);
                http1ExchangeCodec.k(requestA.f29017c, str);
                http1ExchangeCodec.a();
                Response.Builder builderD = http1ExchangeCodec.d(false);
                m.c(builderD);
                builderD.f29038a = requestA;
                Response responseA = builderD.a();
                int i14 = responseA.f29035d;
                http1ExchangeCodec.j(responseA);
                if (i14 == 200) {
                    if (!b0Var.f29968b.m0() || !a0Var.f29964b.m0()) {
                        throw new IOException("TLS tunnel buffered too many bytes!");
                    }
                    requestA = null;
                    break;
                }
                if (i14 != 407) {
                    throw new IOException(c.e(i14, "Unexpected response code for CONNECT: "));
                }
                Request requestA3 = address.f28852f.a(route, responseA);
                if (requestA3 == null) {
                    throw new IOException("Failed to authenticate with proxy");
                }
                if ("close".equalsIgnoreCase(Response.k("Connection", responseA))) {
                    requestA = requestA3;
                    break;
                }
                i10 = i10;
                requestA = requestA3;
                i13 = i12;
                okHttpClient = null;
            }
            if (requestA == null) {
                return;
            }
            Socket socket = this.f29148c;
            if (socket != null) {
                Util.d(socket);
            }
            okHttpClient = null;
            this.f29148c = null;
            this.f29154i = null;
            this.f29153h = null;
            InetSocketAddress inetSocketAddress = route.f29060c;
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f28940a;
            m.f(inetSocketAddress, "inetSocketAddress");
            i13 = i12 + 1;
            z2 = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(ConnectionSpecSelector connectionSpecSelector, Call call, EventListener eventListener) throws Throwable {
        Protocol protocolA;
        Address address = this.f29147b.f29058a;
        if (address.f28849c == null) {
            List list = address.f28855i;
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!list.contains(protocol)) {
                this.f29149d = this.f29148c;
                this.f29151f = Protocol.HTTP_1_1;
                return;
            } else {
                this.f29149d = this.f29148c;
                this.f29151f = protocol;
                l();
                return;
            }
        }
        eventListener.getClass();
        Address address2 = this.f29147b.f29058a;
        SSLSocketFactory sSLSocketFactory = address2.f28849c;
        SSLSocket sSLSocket = null;
        String strF = null;
        try {
            m.c(sSLSocketFactory);
            Socket socket = this.f29148c;
            HttpUrl httpUrl = address2.f28854h;
            Socket socketCreateSocket = sSLSocketFactory.createSocket(socket, httpUrl.f28957d, httpUrl.f28958e, true);
            m.d(socketCreateSocket, "null cannot be cast to non-null type javax.net.ssl.SSLSocket");
            SSLSocket sSLSocket2 = (SSLSocket) socketCreateSocket;
            try {
                ConnectionSpec connectionSpecA = connectionSpecSelector.a(sSLSocket2);
                if (connectionSpecA.f28911b) {
                    Platform.f29412a.getClass();
                    Platform.f29413b.d(sSLSocket2, address2.f28854h.f28957d, address2.f28855i);
                }
                sSLSocket2.startHandshake();
                SSLSession sslSocketSession = sSLSocket2.getSession();
                Handshake.Companion companion = Handshake.f28942e;
                m.e(sslSocketSession, "sslSocketSession");
                companion.getClass();
                Handshake handshakeA = Handshake.Companion.a(sslSocketSession);
                HostnameVerifier hostnameVerifier = address2.f28850d;
                m.c(hostnameVerifier);
                if (hostnameVerifier.verify(address2.f28854h.f28957d, sslSocketSession)) {
                    CertificatePinner certificatePinner = address2.f28851e;
                    m.c(certificatePinner);
                    this.f29150e = new Handshake(handshakeA.f28943a, handshakeA.f28944b, handshakeA.f28945c, new RealConnection$connectTls$1(certificatePinner, handshakeA, address2));
                    certificatePinner.b(address2.f28854h.f28957d, new RealConnection$connectTls$2(this));
                    if (connectionSpecA.f28911b) {
                        Platform.f29412a.getClass();
                        strF = Platform.f29413b.f(sSLSocket2);
                    }
                    this.f29149d = sSLSocket2;
                    this.f29153h = b.c(b.k(sSLSocket2));
                    this.f29154i = b.b(b.h(sSLSocket2));
                    if (strF != null) {
                        Protocol.f29009b.getClass();
                        protocolA = Protocol.Companion.a(strF);
                    } else {
                        protocolA = Protocol.HTTP_1_1;
                    }
                    this.f29151f = protocolA;
                    Platform.f29412a.getClass();
                    Platform.f29413b.a(sSLSocket2);
                    if (this.f29151f == Protocol.HTTP_2) {
                        l();
                        return;
                    }
                    return;
                }
                List listA = handshakeA.a();
                if (listA.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + address2.f28854h.f28957d + " not verified (no certificates)");
                }
                Object obj = listA.get(0);
                m.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb2 = new StringBuilder("\n              |Hostname ");
                sb2.append(address2.f28854h.f28957d);
                sb2.append(" not verified:\n              |    certificate: ");
                CertificatePinner.f28878c.getClass();
                StringBuilder sb3 = new StringBuilder("sha256/");
                k kVar = k.f30008d;
                byte[] encoded = x509Certificate.getPublicKey().getEncoded();
                m.e(encoded, "publicKey.encoded");
                sb3.append(d.k(encoded).c("SHA-256").a());
                sb2.append(sb3.toString());
                sb2.append("\n              |    DN: ");
                sb2.append(x509Certificate.getSubjectDN().getName());
                sb2.append("\n              |    subjectAltNames: ");
                OkHostnameVerifier.f29453a.getClass();
                sb2.append(wf.m.A0(OkHostnameVerifier.a(x509Certificate, 2), OkHostnameVerifier.a(x509Certificate, 7)));
                sb2.append("\n              ");
                throw new SSLPeerUnverifiedException(l.J(sb2.toString()));
            } catch (Throwable th2) {
                th = th2;
                sSLSocket = sSLSocket2;
                if (sSLSocket != null) {
                    Platform.f29412a.getClass();
                    Platform.f29413b.a(sSLSocket);
                }
                if (sSLSocket != null) {
                    Util.d(sSLSocket);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final boolean h(Address address, List list) {
        Handshake handshake;
        HttpUrl httpUrl = address.f28854h;
        byte[] bArr = Util.f29067a;
        if (this.f29160p.size() < this.f29159o && !this.j) {
            Route route = this.f29147b;
            Address address2 = route.f29058a;
            Address address3 = route.f29058a;
            if (address2.a(address)) {
                String str = httpUrl.f28957d;
                String str2 = httpUrl.f28957d;
                if (!m.a(str, address3.f28854h.f28957d)) {
                    if (this.f29152g != null && list != null && !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            Route route2 = (Route) it.next();
                            Proxy.Type type = route2.f29059b.type();
                            Proxy.Type type2 = Proxy.Type.DIRECT;
                            if (type == type2 && route.f29059b.type() == type2 && m.a(route.f29060c, route2.f29060c)) {
                                HostnameVerifier hostnameVerifier = address.f28850d;
                                OkHostnameVerifier okHostnameVerifier = OkHostnameVerifier.f29453a;
                                if (hostnameVerifier != okHostnameVerifier) {
                                    break;
                                }
                                byte[] bArr2 = Util.f29067a;
                                HttpUrl httpUrl2 = address3.f28854h;
                                if (httpUrl.f28958e != httpUrl2.f28958e) {
                                    break;
                                }
                                if (!m.a(str2, httpUrl2.f28957d)) {
                                    if (!this.f29155k && (handshake = this.f29150e) != null) {
                                        List listA = handshake.a();
                                        if (!listA.isEmpty()) {
                                            Object obj = listA.get(0);
                                            m.d(obj, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                                            okHostnameVerifier.getClass();
                                            if (!OkHostnameVerifier.c(str2, (X509Certificate) obj)) {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    } else {
                                        break;
                                        break;
                                    }
                                }
                                try {
                                    CertificatePinner certificatePinner = address.f28851e;
                                    m.c(certificatePinner);
                                    Handshake handshake2 = this.f29150e;
                                    m.c(handshake2);
                                    certificatePinner.a(str2, handshake2.a());
                                    return true;
                                } catch (SSLPeerUnverifiedException unused) {
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean i(boolean z2) {
        long j;
        byte[] bArr = Util.f29067a;
        long jNanoTime = System.nanoTime();
        Socket socket = this.f29148c;
        m.c(socket);
        Socket socket2 = this.f29149d;
        m.c(socket2);
        b0 b0Var = this.f29153h;
        m.c(b0Var);
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f29152g;
        if (http2Connection != null) {
            synchronized (http2Connection) {
                if (http2Connection.f29281f) {
                    return false;
                }
                return http2Connection.K >= http2Connection.J || jNanoTime < http2Connection.L;
            }
        }
        synchronized (this) {
            j = jNanoTime - this.f29161q;
        }
        if (j < 10000000000L || !z2) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !b0Var.k();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final ExchangeCodec j(OkHttpClient okHttpClient, RealInterceptorChain realInterceptorChain) throws SocketException {
        int i4 = realInterceptorChain.f29201g;
        Socket socket = this.f29149d;
        m.c(socket);
        b0 b0Var = this.f29153h;
        m.c(b0Var);
        a0 a0Var = this.f29154i;
        m.c(a0Var);
        Http2Connection http2Connection = this.f29152g;
        if (http2Connection != null) {
            return new Http2ExchangeCodec(okHttpClient, this, realInterceptorChain, http2Connection);
        }
        socket.setSoTimeout(i4);
        j0 j0VarD = b0Var.f29967a.d();
        long j = i4;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        j0VarD.g(j, timeUnit);
        a0Var.f29963a.d().g(realInterceptorChain.f29202h, timeUnit);
        return new Http1ExchangeCodec(okHttpClient, this, b0Var, a0Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() throws SocketException {
        int i4;
        Socket socket = this.f29149d;
        m.c(socket);
        b0 b0Var = this.f29153h;
        m.c(b0Var);
        a0 a0Var = this.f29154i;
        m.c(a0Var);
        socket.setSoTimeout(0);
        TaskRunner taskRunner = TaskRunner.f29096i;
        Http2Connection.Builder builder = new Http2Connection.Builder(taskRunner);
        String peerName = this.f29147b.f29058a.f28854h.f28957d;
        m.f(peerName, "peerName");
        builder.f29283b = socket;
        String str = Util.f29074h + ' ' + peerName;
        m.f(str, "<set-?>");
        builder.f29284c = str;
        builder.f29285d = b0Var;
        builder.f29286e = a0Var;
        builder.f29287f = this;
        Http2Connection http2Connection = new Http2Connection(builder);
        this.f29152g = http2Connection;
        Http2Connection.W.getClass();
        Settings settings = Http2Connection.X;
        this.f29159o = (settings.f29379a & 16) != 0 ? settings.f29380b[4] : Integer.MAX_VALUE;
        Http2Writer http2Writer = http2Connection.T;
        synchronized (http2Writer) {
            try {
                if (http2Writer.f29368d) {
                    throw new IOException("closed");
                }
                Logger logger = Http2Writer.f29364f;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(Util.h(">> CONNECTION " + Http2.f29272b.e(), new Object[0]));
                }
                http2Writer.f29365a.f0(Http2.f29272b);
                http2Writer.f29365a.flush();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Http2Writer http2Writer2 = http2Connection.T;
        Settings settings2 = http2Connection.M;
        synchronized (http2Writer2) {
            try {
                m.f(settings2, "settings");
                if (http2Writer2.f29368d) {
                    throw new IOException("closed");
                }
                http2Writer2.Q(0, Integer.bitCount(settings2.f29379a) * 6, 4, 0);
                int i10 = 0;
                while (i10 < 10) {
                    boolean z2 = true;
                    if (((1 << i10) & settings2.f29379a) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        if (i10 != 4) {
                            i4 = i10 != 7 ? i10 : 4;
                        } else {
                            i4 = 3;
                        }
                        http2Writer2.f29365a.writeShort(i4);
                        http2Writer2.f29365a.writeInt(settings2.f29380b[i10]);
                    }
                    i10++;
                }
                http2Writer2.f29365a.flush();
            } catch (Throwable th3) {
                throw th3;
            }
        }
        int iA = http2Connection.M.a();
        if (iA != 65535) {
            http2Connection.T.o0(0, iA - 65535);
        }
        TaskQueue taskQueueE = taskRunner.e();
        final String str2 = http2Connection.f29278c;
        final Http2Connection.ReaderRunnable readerRunnable = http2Connection.U;
        taskQueueE.c(new Task(str2) { // from class: okhttp3.internal.concurrent.TaskQueue$execute$1
            @Override // okhttp3.internal.concurrent.Task
            public final long a() {
                readerRunnable.invoke();
                return -1L;
            }
        }, 0L);
    }

    public final String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder("Connection{");
        Route route = this.f29147b;
        sb2.append(route.f29058a.f28854h.f28957d);
        sb2.append(':');
        sb2.append(route.f29058a.f28854h.f28958e);
        sb2.append(", proxy=");
        sb2.append(route.f29059b);
        sb2.append(" hostAddress=");
        sb2.append(route.f29060c);
        sb2.append(" cipherSuite=");
        Handshake handshake = this.f29150e;
        if (handshake == null || (obj = handshake.f28944b) == null) {
            obj = "none";
        }
        sb2.append(obj);
        sb2.append(" protocol=");
        sb2.append(this.f29151f);
        sb2.append('}');
        return sb2.toString();
    }
}

package okhttp3;

import b7.b;
import com.unity3d.services.UnityAdsConstants;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.m;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.platform.Platform;
import okhttp3.internal.proxy.NullProxySelector;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.OkHostnameVerifier;
import wf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class OkHttpClient implements Cloneable, Call.Factory, WebSocket.Factory {
    public static final Companion X = new Companion(0);
    public static final List Y = Util.k(Protocol.HTTP_2, Protocol.HTTP_1_1);
    public static final List Z = Util.k(ConnectionSpec.f28908e, ConnectionSpec.f28909f);
    public final Authenticator C;
    public final boolean D;
    public final boolean E;
    public final CookieJar F;
    public final Dns G;
    public final ProxySelector H;
    public final Authenticator I;
    public final SocketFactory J;
    public final SSLSocketFactory K;
    public final X509TrustManager L;
    public final List M;
    public final List N;
    public final HostnameVerifier O;
    public final CertificatePinner P;
    public final CertificateChainCleaner Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final long V;
    public final RouteDatabase W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dispatcher f28978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectionPool f28979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f28980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f28981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f28982e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28983f;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Builder {
        public RouteDatabase A;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Dispatcher f28984a = new Dispatcher();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ConnectionPool f28985b = new ConnectionPool();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f28986c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final ArrayList f28987d = new ArrayList();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public b f28988e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f28989f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Authenticator f28990g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f28991h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f28992i;
        public CookieJar j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Dns f28993k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public ProxySelector f28994l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public Authenticator f28995m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public SocketFactory f28996n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public SSLSocketFactory f28997o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public X509TrustManager f28998p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public List f28999q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public List f29000r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public HostnameVerifier f29001s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public CertificatePinner f29002t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public CertificateChainCleaner f29003u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f29004v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f29005w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f29006x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public int f29007y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public long f29008z;

        public Builder() {
            EventListener$Companion$NONE$1 eventListener$Companion$NONE$1 = EventListener.f28940a;
            byte[] bArr = Util.f29067a;
            m.f(eventListener$Companion$NONE$1, "<this>");
            this.f28988e = new b(eventListener$Companion$NONE$1, 24);
            this.f28989f = true;
            Authenticator authenticator = Authenticator.f28856a;
            this.f28990g = authenticator;
            this.f28991h = true;
            this.f28992i = true;
            this.j = CookieJar.f28931a;
            this.f28993k = Dns.f28938a;
            this.f28995m = authenticator;
            SocketFactory socketFactory = SocketFactory.getDefault();
            m.e(socketFactory, "getDefault()");
            this.f28996n = socketFactory;
            OkHttpClient.X.getClass();
            this.f28999q = OkHttpClient.Z;
            this.f29000r = OkHttpClient.Y;
            this.f29001s = OkHostnameVerifier.f29453a;
            this.f29002t = CertificatePinner.f28879d;
            this.f29005w = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
            this.f29006x = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
            this.f29007y = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
            this.f29008z = 1024L;
        }

        public final OkHttpClient a() {
            return new OkHttpClient(this);
        }

        public final void b(long j, TimeUnit unit) {
            m.f(unit, "unit");
            this.f29004v = Util.b(j, unit);
        }

        public final void c(long j, TimeUnit unit) {
            m.f(unit, "unit");
            this.f29005w = Util.b(j, unit);
        }

        public final void d(long j, TimeUnit unit) {
            m.f(unit, "unit");
            this.f29006x = Util.b(j, unit);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    public OkHttpClient(Builder builder) throws NoSuchAlgorithmException, KeyStoreException {
        this.f28978a = builder.f28984a;
        this.f28979b = builder.f28985b;
        this.f28980c = Util.x(builder.f28986c);
        this.f28981d = Util.x(builder.f28987d);
        this.f28982e = builder.f28988e;
        this.f28983f = builder.f28989f;
        this.C = builder.f28990g;
        this.D = builder.f28991h;
        this.E = builder.f28992i;
        this.F = builder.j;
        this.G = builder.f28993k;
        ProxySelector proxySelector = builder.f28994l;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.H = proxySelector == null ? NullProxySelector.f29441a : proxySelector;
        this.I = builder.f28995m;
        this.J = builder.f28996n;
        List list = builder.f28999q;
        this.M = list;
        this.N = builder.f29000r;
        this.O = builder.f29001s;
        this.R = builder.f29004v;
        this.S = builder.f29005w;
        this.T = builder.f29006x;
        this.U = builder.f29007y;
        this.V = builder.f29008z;
        RouteDatabase routeDatabase = builder.A;
        this.W = routeDatabase == null ? new RouteDatabase() : routeDatabase;
        if (list != null && list.isEmpty()) {
            this.K = null;
            this.Q = null;
            this.L = null;
            this.P = CertificatePinner.f28879d;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.K = null;
                this.Q = null;
                this.L = null;
                this.P = CertificatePinner.f28879d;
                break;
            }
            if (((ConnectionSpec) it.next()).f28910a) {
                SSLSocketFactory sSLSocketFactory = builder.f28997o;
                if (sSLSocketFactory == null) {
                    Platform.f29412a.getClass();
                    X509TrustManager x509TrustManagerM = Platform.f29413b.m();
                    this.L = x509TrustManagerM;
                    this.K = Platform.f29413b.l(x509TrustManagerM);
                    CertificateChainCleaner.f29452a.getClass();
                    CertificateChainCleaner certificateChainCleanerB = Platform.f29413b.b(x509TrustManagerM);
                    this.Q = certificateChainCleanerB;
                    CertificatePinner certificatePinner = builder.f29002t;
                    certificatePinner.getClass();
                    this.P = m.a(certificatePinner.f28881b, certificateChainCleanerB) ? certificatePinner : new CertificatePinner(certificatePinner.f28880a, certificateChainCleanerB);
                    break;
                }
                this.K = sSLSocketFactory;
                CertificateChainCleaner certificateChainCleaner = builder.f29003u;
                m.c(certificateChainCleaner);
                this.Q = certificateChainCleaner;
                X509TrustManager x509TrustManager = builder.f28998p;
                m.c(x509TrustManager);
                this.L = x509TrustManager;
                CertificatePinner certificatePinner2 = builder.f29002t;
                certificatePinner2.getClass();
                this.P = m.a(certificatePinner2.f28881b, certificateChainCleaner) ? certificatePinner2 : new CertificatePinner(certificatePinner2.f28880a, certificateChainCleaner);
                break;
            }
        }
        X509TrustManager x509TrustManager2 = this.L;
        CertificateChainCleaner certificateChainCleaner2 = this.Q;
        SSLSocketFactory sSLSocketFactory2 = this.K;
        List list2 = this.f28981d;
        List list3 = this.f28980c;
        m.d(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        m.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list2).toString());
        }
        List list4 = this.M;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((ConnectionSpec) it2.next()).f28910a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (certificateChainCleaner2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (certificateChainCleaner2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!m.a(this.P, CertificatePinner.f28879d)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    @Override // okhttp3.Call.Factory
    public final RealCall b(Request request) {
        m.f(request, "request");
        return new RealCall(this, request, false);
    }

    public final Builder c() {
        Builder builder = new Builder();
        builder.f28984a = this.f28978a;
        builder.f28985b = this.f28979b;
        r.Y(this.f28980c, builder.f28986c);
        r.Y(this.f28981d, builder.f28987d);
        builder.f28988e = this.f28982e;
        builder.f28989f = this.f28983f;
        builder.f28990g = this.C;
        builder.f28991h = this.D;
        builder.f28992i = this.E;
        builder.j = this.F;
        builder.f28993k = this.G;
        builder.f28994l = this.H;
        builder.f28995m = this.I;
        builder.f28996n = this.J;
        builder.f28997o = this.K;
        builder.f28998p = this.L;
        builder.f28999q = this.M;
        builder.f29000r = this.N;
        builder.f29001s = this.O;
        builder.f29002t = this.P;
        builder.f29003u = this.Q;
        builder.f29004v = this.R;
        builder.f29005w = this.S;
        builder.f29006x = this.T;
        builder.f29007y = this.U;
        builder.f29008z = this.V;
        builder.A = this.W;
        return builder;
    }

    public final Object clone() {
        return super.clone();
    }

    public OkHttpClient() {
        this(new Builder());
    }
}

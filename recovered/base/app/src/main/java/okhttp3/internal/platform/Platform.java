package okhttp3.internal.platform;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.jvm.internal.m;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.platform.android.AndroidLogHandler;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import ph.h;
import wf.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Companion f29412a = new Companion(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Platform f29413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Logger f29414c;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        public static ArrayList a(List protocols) {
            m.f(protocols, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : protocols) {
                if (((Protocol) obj) != Protocol.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(n.T(arrayList, 10));
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                arrayList2.add(((Protocol) obj2).f29014a);
            }
            return arrayList2;
        }

        public static byte[] b(List protocols) {
            m.f(protocols, "protocols");
            h hVar = new h();
            ArrayList arrayListA = a(protocols);
            int size = arrayListA.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayListA.get(i4);
                i4++;
                String str = (String) obj;
                hVar.A0(str.length());
                hVar.F0(str);
            }
            return hVar.s0(hVar.f30003b);
        }

        private Companion() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x008f A[PHI: r2
      0x008f: PHI (r2v4 okhttp3.internal.platform.Platform) = (r2v2 okhttp3.internal.platform.Platform), (r2v5 okhttp3.internal.platform.Platform) binds: [B:65:0x018b, B:25:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0113  */
    /* JADX WARN: Code duplicated, block: B:57:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x018f  */
    static {
        Platform platform;
        String jvmVersion;
        Platform jdk8WithJettyBootPlatform = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            AndroidLog.f29419a.getClass();
            for (Map.Entry entry : AndroidLog.f29421c.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (AndroidLog.f29420b.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(AndroidLogHandler.f29422a);
                }
            }
            Android10Platform.f29382e.getClass();
            platform = Android10Platform.f29383f ? new Android10Platform() : null;
            if (platform == null) {
                AndroidPlatform.f29385f.getClass();
                jdk8WithJettyBootPlatform = AndroidPlatform.f29386g ? new AndroidPlatform() : null;
                m.c(jdk8WithJettyBootPlatform);
                platform = jdk8WithJettyBootPlatform;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            ConscryptPlatform.f29394e.getClass();
            platform = ConscryptPlatform.f29395f ? new ConscryptPlatform(0) : null;
            if (platform == null) {
                if ("BC".equals(Security.getProviders()[0].getName())) {
                    BouncyCastlePlatform.f29391e.getClass();
                    if (BouncyCastlePlatform.f29392f) {
                        platform = new BouncyCastlePlatform(0);
                    } else {
                        platform = null;
                    }
                    if (platform == null) {
                        if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                            OpenJSSEPlatform.f29409e.getClass();
                            if (OpenJSSEPlatform.f29410f) {
                                platform = new OpenJSSEPlatform(0);
                            } else {
                                platform = null;
                            }
                            if (platform == null) {
                                Jdk9Platform.f29407d.getClass();
                                if (Jdk9Platform.f29408e) {
                                    platform = new Jdk9Platform();
                                } else {
                                    platform = null;
                                }
                                if (platform == null) {
                                    Jdk8WithJettyBootPlatform.f29398i.getClass();
                                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                                    try {
                                        m.e(jvmVersion, "jvmVersion");
                                        if (Integer.parseInt(jvmVersion) < 9) {
                                            try {
                                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                                m.e(putMethod, "putMethod");
                                                m.e(getMethod, "getMethod");
                                                m.e(removeMethod, "removeMethod");
                                                m.e(clientProviderClass, "clientProviderClass");
                                                m.e(serverProviderClass, "serverProviderClass");
                                                jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                                            } catch (ClassNotFoundException | NoSuchMethodException unused) {
                                            }
                                        }
                                    } catch (NumberFormatException unused2) {
                                    }
                                    if (jdk8WithJettyBootPlatform != null) {
                                        platform = jdk8WithJettyBootPlatform;
                                    } else {
                                        platform = new Platform();
                                    }
                                }
                            }
                        } else {
                            Jdk9Platform.f29407d.getClass();
                            if (Jdk9Platform.f29408e) {
                                platform = new Jdk9Platform();
                            } else {
                                platform = null;
                            }
                            if (platform == null) {
                                Jdk8WithJettyBootPlatform.f29398i.getClass();
                                jvmVersion = System.getProperty("java.specification.version", "unknown");
                                m.e(jvmVersion, "jvmVersion");
                                if (Integer.parseInt(jvmVersion) < 9) {
                                    Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                    Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                    Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                    Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                    Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                                    Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                                    Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                                    m.e(putMethod2, "putMethod");
                                    m.e(getMethod2, "getMethod");
                                    m.e(removeMethod2, "removeMethod");
                                    m.e(clientProviderClass2, "clientProviderClass");
                                    m.e(serverProviderClass2, "serverProviderClass");
                                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                                }
                                if (jdk8WithJettyBootPlatform != null) {
                                    platform = jdk8WithJettyBootPlatform;
                                } else {
                                    platform = new Platform();
                                }
                            }
                        }
                    }
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    OpenJSSEPlatform.f29409e.getClass();
                    if (OpenJSSEPlatform.f29410f) {
                        platform = new OpenJSSEPlatform(0);
                    } else {
                        platform = null;
                    }
                    if (platform == null) {
                        Jdk9Platform.f29407d.getClass();
                        if (Jdk9Platform.f29408e) {
                            platform = new Jdk9Platform();
                        } else {
                            platform = null;
                        }
                        if (platform == null) {
                            Jdk8WithJettyBootPlatform.f29398i.getClass();
                            jvmVersion = System.getProperty("java.specification.version", "unknown");
                            m.e(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                                Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                                Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                                m.e(putMethod3, "putMethod");
                                m.e(getMethod3, "getMethod");
                                m.e(removeMethod3, "removeMethod");
                                m.e(clientProviderClass3, "clientProviderClass");
                                m.e(serverProviderClass3, "serverProviderClass");
                                jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                            }
                            if (jdk8WithJettyBootPlatform != null) {
                                platform = jdk8WithJettyBootPlatform;
                            } else {
                                platform = new Platform();
                            }
                        }
                    }
                } else {
                    Jdk9Platform.f29407d.getClass();
                    if (Jdk9Platform.f29408e) {
                        platform = new Jdk9Platform();
                    } else {
                        platform = null;
                    }
                    if (platform == null) {
                        Jdk8WithJettyBootPlatform.f29398i.getClass();
                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                        m.e(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            m.e(putMethod4, "putMethod");
                            m.e(getMethod4, "getMethod");
                            m.e(removeMethod4, "removeMethod");
                            m.e(clientProviderClass4, "clientProviderClass");
                            m.e(serverProviderClass4, "serverProviderClass");
                            jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (jdk8WithJettyBootPlatform != null) {
                            platform = jdk8WithJettyBootPlatform;
                        } else {
                            platform = new Platform();
                        }
                    }
                }
            }
        } else if ("BC".equals(Security.getProviders()[0].getName())) {
            BouncyCastlePlatform.f29391e.getClass();
            if (BouncyCastlePlatform.f29392f) {
                platform = new BouncyCastlePlatform(0);
            } else {
                platform = null;
            }
            if (platform == null) {
                if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    OpenJSSEPlatform.f29409e.getClass();
                    if (OpenJSSEPlatform.f29410f) {
                        platform = new OpenJSSEPlatform(0);
                    } else {
                        platform = null;
                    }
                    if (platform == null) {
                        Jdk9Platform.f29407d.getClass();
                        if (Jdk9Platform.f29408e) {
                            platform = new Jdk9Platform();
                        } else {
                            platform = null;
                        }
                        if (platform == null) {
                            Jdk8WithJettyBootPlatform.f29398i.getClass();
                            jvmVersion = System.getProperty("java.specification.version", "unknown");
                            m.e(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                                Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                                Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                                m.e(putMethod5, "putMethod");
                                m.e(getMethod5, "getMethod");
                                m.e(removeMethod5, "removeMethod");
                                m.e(clientProviderClass5, "clientProviderClass");
                                m.e(serverProviderClass5, "serverProviderClass");
                                jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                            }
                            if (jdk8WithJettyBootPlatform != null) {
                                platform = jdk8WithJettyBootPlatform;
                            } else {
                                platform = new Platform();
                            }
                        }
                    }
                } else {
                    Jdk9Platform.f29407d.getClass();
                    if (Jdk9Platform.f29408e) {
                        platform = new Jdk9Platform();
                    } else {
                        platform = null;
                    }
                    if (platform == null) {
                        Jdk8WithJettyBootPlatform.f29398i.getClass();
                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                        m.e(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            m.e(putMethod6, "putMethod");
                            m.e(getMethod6, "getMethod");
                            m.e(removeMethod6, "removeMethod");
                            m.e(clientProviderClass6, "clientProviderClass");
                            m.e(serverProviderClass6, "serverProviderClass");
                            jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (jdk8WithJettyBootPlatform != null) {
                            platform = jdk8WithJettyBootPlatform;
                        } else {
                            platform = new Platform();
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            OpenJSSEPlatform.f29409e.getClass();
            if (OpenJSSEPlatform.f29410f) {
                platform = new OpenJSSEPlatform(0);
            } else {
                platform = null;
            }
            if (platform == null) {
                Jdk9Platform.f29407d.getClass();
                if (Jdk9Platform.f29408e) {
                    platform = new Jdk9Platform();
                } else {
                    platform = null;
                }
                if (platform == null) {
                    Jdk8WithJettyBootPlatform.f29398i.getClass();
                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                    m.e(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                        Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                        Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                        m.e(putMethod7, "putMethod");
                        m.e(getMethod7, "getMethod");
                        m.e(removeMethod7, "removeMethod");
                        m.e(clientProviderClass7, "clientProviderClass");
                        m.e(serverProviderClass7, "serverProviderClass");
                        jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                    }
                    if (jdk8WithJettyBootPlatform != null) {
                        platform = jdk8WithJettyBootPlatform;
                    } else {
                        platform = new Platform();
                    }
                }
            }
        } else {
            Jdk9Platform.f29407d.getClass();
            if (Jdk9Platform.f29408e) {
                platform = new Jdk9Platform();
            } else {
                platform = null;
            }
            if (platform == null) {
                Jdk8WithJettyBootPlatform.f29398i.getClass();
                jvmVersion = System.getProperty("java.specification.version", "unknown");
                m.e(jvmVersion, "jvmVersion");
                if (Integer.parseInt(jvmVersion) < 9) {
                    Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                    Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                    Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                    Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                    Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                    Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                    Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                    m.e(putMethod8, "putMethod");
                    m.e(getMethod8, "getMethod");
                    m.e(removeMethod8, "removeMethod");
                    m.e(clientProviderClass8, "clientProviderClass");
                    m.e(serverProviderClass8, "serverProviderClass");
                    jdk8WithJettyBootPlatform = new Jdk8WithJettyBootPlatform(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                }
                if (jdk8WithJettyBootPlatform != null) {
                    platform = jdk8WithJettyBootPlatform;
                } else {
                    platform = new Platform();
                }
            }
        }
        f29413b = platform;
        f29414c = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static void i(int i4, String message, Throwable th2) {
        m.f(message, "message");
        f29414c.log(i4 == 5 ? Level.WARNING : Level.INFO, message, th2);
    }

    public CertificateChainCleaner b(X509TrustManager x509TrustManager) {
        return new BasicCertificateChainCleaner(c(x509TrustManager));
    }

    public TrustRootIndex c(X509TrustManager x509TrustManager) {
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        m.e(acceptedIssuers, "trustManager.acceptedIssuers");
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void d(SSLSocket sSLSocket, String str, List protocols) {
        m.f(protocols, "protocols");
    }

    public void e(Socket socket, InetSocketAddress address, int i4) throws IOException {
        m.f(address, "address");
        socket.connect(address, i4);
    }

    public String f(SSLSocket sSLSocket) {
        return null;
    }

    public Object g() {
        if (f29414c.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean h(String hostname) {
        m.f(hostname, "hostname");
        return true;
    }

    public void j(Object obj, String message) {
        m.f(message, "message");
        if (obj == null) {
            message = message.concat(" To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        i(5, message, (Throwable) obj);
    }

    public SSLContext k() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        m.e(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory l(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextK = k();
            sSLContextK.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextK.getSocketFactory();
            m.e(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e10) {
            throw new AssertionError("No System TLS: " + e10, e10);
        }
    }

    public X509TrustManager m() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        m.c(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                m.d(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        m.e(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }
}

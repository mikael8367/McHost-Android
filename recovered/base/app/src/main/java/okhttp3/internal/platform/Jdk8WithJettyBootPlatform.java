package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Jdk8WithJettyBootPlatform extends Platform {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f29398i = new Companion(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f29399d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f29400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f29401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f29402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f29403h;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class AlpnProvider implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f29404a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f29405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f29406c;

        public AlpnProvider(ArrayList arrayList) {
            this.f29404a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object proxy, Method method, Object[] objArr) {
            m.f(proxy, "proxy");
            m.f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (m.a(name, "supports") && m.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (m.a(name, "unsupported") && m.a(Void.TYPE, returnType)) {
                this.f29405b = true;
                return null;
            }
            boolean zA = m.a(name, "protocols");
            ArrayList arrayList = this.f29404a;
            if (zA && objArr.length == 0) {
                return arrayList;
            }
            if ((m.a(name, "selectProtocol") || m.a(name, "select")) && String.class.equals(returnType) && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof List) {
                    List list = (List) obj;
                    int size = list.size();
                    if (size >= 0) {
                        int i4 = 0;
                        while (true) {
                            Object obj2 = list.get(i4);
                            m.d(obj2, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj2;
                            if (arrayList.contains(str)) {
                                this.f29406c = str;
                                return str;
                            }
                            if (i4 != size) {
                                i4++;
                            }
                        }
                    }
                    String str2 = (String) arrayList.get(0);
                    this.f29406c = str2;
                    return str2;
                }
            }
            if ((!m.a(name, "protocolSelected") && !m.a(name, "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
            Object obj3 = objArr[0];
            m.d(obj3, "null cannot be cast to non-null type kotlin.String");
            this.f29406c = (String) obj3;
            return null;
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

    public Jdk8WithJettyBootPlatform(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f29399d = method;
        this.f29400e = method2;
        this.f29401f = method3;
        this.f29402g = cls;
        this.f29403h = cls2;
    }

    @Override // okhttp3.internal.platform.Platform
    public final void a(SSLSocket sSLSocket) {
        try {
            this.f29401f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to remove ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to remove ALPN", e11);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        m.f(protocols, "protocols");
        Platform.f29412a.getClass();
        try {
            this.f29399d.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f29402g, this.f29403h}, new AlpnProvider(Platform.Companion.a(protocols))));
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to set ALPN", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to set ALPN", e11);
        }
    }

    @Override // okhttp3.internal.platform.Platform
    public final String f(SSLSocket sSLSocket) {
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.f29400e.invoke(null, sSLSocket));
            m.d(invocationHandler, "null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
            AlpnProvider alpnProvider = (AlpnProvider) invocationHandler;
            boolean z2 = alpnProvider.f29405b;
            if (!z2 && alpnProvider.f29406c == null) {
                Platform.i(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z2) {
                return null;
            }
            return alpnProvider.f29406c;
        } catch (IllegalAccessException e10) {
            throw new AssertionError("failed to get ALPN selected protocol", e10);
        } catch (InvocationTargetException e11) {
            throw new AssertionError("failed to get ALPN selected protocol", e11);
        }
    }
}

package okhttp3.internal.authenticator;

import java.io.EOFException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Authenticator;
import okhttp3.Challenge;
import okhttp3.Credentials;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.http.HttpHeaders;
import okhttp3.internal.platform.Platform;
import ph.h;
import ph.k;
import wf.m;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class JavaNetAuthenticator implements Authenticator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Dns f29075b;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29076a;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f29076a = iArr;
        }
    }

    public JavaNetAuthenticator() {
        this(0);
    }

    public static InetAddress b(Proxy proxy, HttpUrl httpUrl, Dns dns) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : WhenMappings.f29076a[type.ordinal()]) == 1) {
            return (InetAddress) m.k0(dns.a(httpUrl.f28957d));
        }
        SocketAddress socketAddressAddress = proxy.address();
        kotlin.jvm.internal.m.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        kotlin.jvm.internal.m.e(address, "address() as InetSocketAddress).address");
        return address;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:25:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:50:0x012a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0120 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x0071 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0071 A[SYNTHETIC] */
    @Override // okhttp3.Authenticator
    public final Request a(Route route, Response response) {
        String str;
        List<Challenge> list;
        Request request;
        HttpUrl httpUrl;
        boolean z2;
        Proxy proxy;
        Dns dns;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        String str2;
        String str3;
        Charset ISO_8859_1;
        Dns dns2;
        kotlin.jvm.internal.m.f(response, "response");
        Headers headers = response.f29037f;
        int i4 = response.f29035d;
        if (i4 != 401) {
            if (i4 != 407) {
                list = t.f35060a;
            } else {
                str = "Proxy-Authenticate";
            }
            request = response.f29032a;
            httpUrl = request.f29015a;
            z2 = response.f29035d == 407;
            if (route != null) {
                proxy = route.f29059b;
            } else {
                proxy = Proxy.NO_PROXY;
            }
            for (Challenge challenge : list) {
                if ("Basic".equalsIgnoreCase(challenge.f28886a)) {
                    dns = (route != null || (dns2 = route.f29058a.f28847a) == null) ? this.f29075b : dns2;
                    if (z2) {
                        SocketAddress socketAddressAddress = proxy.address();
                        kotlin.jvm.internal.m.d(socketAddressAddress, "null cannot be cast to non-null type java.net.InetSocketAddress");
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), b(proxy, httpUrl, dns), inetSocketAddress.getPort(), httpUrl.f28954a, (String) challenge.f28887b.get("realm"), challenge.f28886a, httpUrl.k(), java.net.Authenticator.RequestorType.PROXY);
                    } else {
                        String str4 = httpUrl.f28957d;
                        kotlin.jvm.internal.m.e(proxy, "proxy");
                        passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str4, b(proxy, httpUrl, dns), httpUrl.f28958e, httpUrl.f28954a, (String) challenge.f28887b.get("realm"), challenge.f28886a, httpUrl.k(), java.net.Authenticator.RequestorType.SERVER);
                    }
                    if (passwordAuthenticationRequestPasswordAuthentication != null) {
                        if (z2) {
                            str2 = "Proxy-Authorization";
                        } else {
                            str2 = "Authorization";
                        }
                        String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                        kotlin.jvm.internal.m.e(userName, "auth.userName");
                        char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                        kotlin.jvm.internal.m.e(password, "auth.password");
                        String str5 = new String(password);
                        str3 = (String) challenge.f28887b.get("charset");
                        if (str3 != null) {
                            try {
                                ISO_8859_1 = Charset.forName(str3);
                                kotlin.jvm.internal.m.e(ISO_8859_1, "forName(charset)");
                            } catch (Exception unused) {
                                ISO_8859_1 = StandardCharsets.ISO_8859_1;
                                kotlin.jvm.internal.m.e(ISO_8859_1, "ISO_8859_1");
                            }
                        } else {
                            ISO_8859_1 = StandardCharsets.ISO_8859_1;
                            kotlin.jvm.internal.m.e(ISO_8859_1, "ISO_8859_1");
                        }
                        int i10 = Credentials.f28933a;
                        String str6 = userName + ':' + str5;
                        k kVar = k.f30008d;
                        kotlin.jvm.internal.m.f(str6, "<this>");
                        byte[] bytes = str6.getBytes(ISO_8859_1);
                        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
                        String strConcat = "Basic ".concat(new k(bytes).a());
                        Request.Builder builderB = request.b();
                        builderB.d(str2, strConcat);
                        return builderB.a();
                    }
                }
            }
            return null;
        }
        str = "WWW-Authenticate";
        String str7 = str;
        k kVar2 = HttpHeaders.f29192a;
        ArrayList arrayList = new ArrayList();
        int size = headers.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (str7.equalsIgnoreCase(headers.d(i11))) {
                h hVar = new h();
                hVar.F0(headers.g(i11));
                try {
                    HttpHeaders.b(hVar, arrayList);
                } catch (EOFException e10) {
                    Platform.f29412a.getClass();
                    Platform.f29413b.getClass();
                    Platform.i(5, "Unable to parse challenge", e10);
                }
            }
        }
        list = arrayList;
        request = response.f29032a;
        httpUrl = request.f29015a;
        if (response.f29035d == 407) {
        }
        if (route != null) {
            proxy = route.f29059b;
        } else {
            proxy = Proxy.NO_PROXY;
        }
        while (r0.hasNext()) {
            if ("Basic".equalsIgnoreCase(challenge.f28886a)) {
                if (route != null) {
                }
                if (z2) {
                    SocketAddress socketAddressAddress2 = proxy.address();
                    kotlin.jvm.internal.m.d(socketAddressAddress2, "null cannot be cast to non-null type java.net.InetSocketAddress");
                    InetSocketAddress inetSocketAddress2 = (InetSocketAddress) socketAddressAddress2;
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(inetSocketAddress2.getHostName(), b(proxy, httpUrl, dns), inetSocketAddress2.getPort(), httpUrl.f28954a, (String) challenge.f28887b.get("realm"), challenge.f28886a, httpUrl.k(), java.net.Authenticator.RequestorType.PROXY);
                } else {
                    String str8 = httpUrl.f28957d;
                    kotlin.jvm.internal.m.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = java.net.Authenticator.requestPasswordAuthentication(str8, b(proxy, httpUrl, dns), httpUrl.f28958e, httpUrl.f28954a, (String) challenge.f28887b.get("realm"), challenge.f28886a, httpUrl.k(), java.net.Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    if (z2) {
                        str2 = "Proxy-Authorization";
                    } else {
                        str2 = "Authorization";
                    }
                    String userName2 = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    kotlin.jvm.internal.m.e(userName2, "auth.userName");
                    char[] password2 = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    kotlin.jvm.internal.m.e(password2, "auth.password");
                    String str9 = new String(password2);
                    str3 = (String) challenge.f28887b.get("charset");
                    if (str3 != null) {
                        ISO_8859_1 = Charset.forName(str3);
                        kotlin.jvm.internal.m.e(ISO_8859_1, "forName(charset)");
                    } else {
                        ISO_8859_1 = StandardCharsets.ISO_8859_1;
                        kotlin.jvm.internal.m.e(ISO_8859_1, "ISO_8859_1");
                    }
                    int i12 = Credentials.f28933a;
                    String str10 = userName2 + ':' + str9;
                    k kVar3 = k.f30008d;
                    kotlin.jvm.internal.m.f(str10, "<this>");
                    byte[] bytes2 = str10.getBytes(ISO_8859_1);
                    kotlin.jvm.internal.m.e(bytes2, "getBytes(...)");
                    String strConcat2 = "Basic ".concat(new k(bytes2).a());
                    Request.Builder builderB2 = request.b();
                    builderB2.d(str2, strConcat2);
                    return builderB2.a();
                }
            }
        }
        return null;
    }

    public JavaNetAuthenticator(int i4) {
        Dns defaultDns = Dns.f28938a;
        kotlin.jvm.internal.m.f(defaultDns, "defaultDns");
        this.f29075b = defaultDns;
    }
}

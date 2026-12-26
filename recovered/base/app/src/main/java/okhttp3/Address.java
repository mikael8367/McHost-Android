package okhttp3;

import com.google.android.recaptcha.internal.a;
import com.unity3d.services.core.network.model.HttpRequest;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import kotlin.jvm.internal.m;
import l.c;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Address {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Dns f28847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SocketFactory f28848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SSLSocketFactory f28849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HostnameVerifier f28850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CertificatePinner f28851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Authenticator f28852f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ProxySelector f28853g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HttpUrl f28854h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f28855i;
    public final List j;

    public Address(String uriHost, int i4, Dns dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, CertificatePinner certificatePinner, Authenticator proxyAuthenticator, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        m.f(uriHost, "uriHost");
        m.f(dns, "dns");
        m.f(socketFactory, "socketFactory");
        m.f(proxyAuthenticator, "proxyAuthenticator");
        m.f(protocols, "protocols");
        m.f(connectionSpecs, "connectionSpecs");
        m.f(proxySelector, "proxySelector");
        this.f28847a = dns;
        this.f28848b = socketFactory;
        this.f28849c = sSLSocketFactory;
        this.f28850d = hostnameVerifier;
        this.f28851e = certificatePinner;
        this.f28852f = proxyAuthenticator;
        this.f28853g = proxySelector;
        HttpUrl.Builder builder = new HttpUrl.Builder();
        String str = sSLSocketFactory != null ? HttpRequest.DEFAULT_SCHEME : "http";
        if (str.equalsIgnoreCase("http")) {
            builder.f28964a = "http";
        } else {
            if (!str.equalsIgnoreCase(HttpRequest.DEFAULT_SCHEME)) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str));
            }
            builder.f28964a = HttpRequest.DEFAULT_SCHEME;
        }
        String strB = HostnamesKt.b(HttpUrl.Companion.f(HttpUrl.f28952k, uriHost, 0, 0, 7));
        if (strB == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(uriHost));
        }
        builder.f28967d = strB;
        if (1 > i4 || i4 >= 65536) {
            throw new IllegalArgumentException(c.e(i4, "unexpected port: ").toString());
        }
        builder.f28968e = i4;
        this.f28854h = builder.b();
        this.f28855i = Util.x(protocols);
        this.j = Util.x(connectionSpecs);
    }

    public final boolean a(Address that) {
        m.f(that, "that");
        return m.a(this.f28847a, that.f28847a) && m.a(this.f28852f, that.f28852f) && m.a(this.f28855i, that.f28855i) && m.a(this.j, that.j) && m.a(this.f28853g, that.f28853g) && m.a(this.f28849c, that.f28849c) && m.a(this.f28850d, that.f28850d) && m.a(this.f28851e, that.f28851e) && this.f28854h.f28958e == that.f28854h.f28958e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Address)) {
            return false;
        }
        Address address = (Address) obj;
        return m.a(this.f28854h, address.f28854h) && a(address);
    }

    public final int hashCode() {
        return Objects.hashCode(this.f28851e) + ((Objects.hashCode(this.f28850d) + ((Objects.hashCode(this.f28849c) + ((this.f28853g.hashCode() + a.e(this.j, a.e(this.f28855i, (this.f28852f.hashCode() + ((this.f28847a.hashCode() + a.d(527, 31, this.f28854h.f28962i)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Address{");
        HttpUrl httpUrl = this.f28854h;
        sb2.append(httpUrl.f28957d);
        sb2.append(':');
        sb2.append(httpUrl.f28958e);
        sb2.append(", ");
        sb2.append("proxySelector=" + this.f28853g);
        sb2.append('}');
        return sb2.toString();
    }
}

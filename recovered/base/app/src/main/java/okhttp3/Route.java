package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class Route {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f29058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Proxy f29059b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f29060c;

    public Route(Address address, Proxy proxy, InetSocketAddress socketAddress) {
        m.f(socketAddress, "socketAddress");
        this.f29058a = address;
        this.f29059b = proxy;
        this.f29060c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Route)) {
            return false;
        }
        Route route = (Route) obj;
        return m.a(route.f29058a, this.f29058a) && m.a(route.f29059b, this.f29059b) && m.a(route.f29060c, this.f29060c);
    }

    public final int hashCode() {
        return this.f29060c.hashCode() + ((this.f29059b.hashCode() + ((this.f29058a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f29060c + '}';
    }
}

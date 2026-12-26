package okhttp3.internal.connection;

import cf.th;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.m;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import wf.r;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class ExchangeFinder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RealConnectionPool f29127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Address f29128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RealCall f29129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EventListener f29130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RouteSelector.Selection f29131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RouteSelector f29132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29134h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29135i;
    public Route j;

    public ExchangeFinder(RealConnectionPool connectionPool, Address address, RealCall realCall, EventListener eventListener) {
        m.f(connectionPool, "connectionPool");
        m.f(eventListener, "eventListener");
        this.f29127a = connectionPool;
        this.f29128b = address;
        this.f29129c = realCall;
        this.f29130d = eventListener;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0242  */
    /* JADX WARN: Code duplicated, block: B:113:0x0259  */
    /* JADX WARN: Code duplicated, block: B:115:0x0265  */
    /* JADX WARN: Code duplicated, block: B:116:0x0273  */
    /* JADX WARN: Code duplicated, block: B:118:0x0279  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02da  */
    /* JADX WARN: Code duplicated, block: B:174:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x02ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x0347 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x021c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x033f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0071  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x014a  */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object, java.util.List] */
    public final RealConnection a(int i4, int i10, int i11, boolean z2, boolean z8) throws IOException {
        Route route;
        RouteSelector.Selection selection;
        RouteSelector routeSelector;
        ArrayList arrayList;
        RouteSelector.Selection selection2;
        Address address;
        Proxy proxy;
        String hostName;
        int port;
        List listE;
        boolean zContains;
        RealConnection realConnection;
        RouteDatabase routeDatabase;
        Route route2;
        Socket socketI;
        while (!this.f29129c.L) {
            RealConnection realConnection2 = this.f29129c.F;
            if (realConnection2 != null) {
                synchronized (realConnection2) {
                    try {
                        socketI = (realConnection2.j || !b(realConnection2.f29147b.f29058a.f28854h)) ? this.f29129c.i() : null;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (this.f29129c.F == null) {
                    if (socketI != null) {
                        Util.d(socketI);
                    }
                    this.f29130d.getClass();
                    this.f29133g = 0;
                    this.f29134h = 0;
                    this.f29135i = 0;
                    if (this.f29127a.a(this.f29128b, this.f29129c, null, false)) {
                        realConnection2 = this.f29129c.F;
                        m.c(realConnection2);
                        this.f29130d.getClass();
                    } else {
                        route = this.j;
                        try {
                            if (route != null) {
                                this.j = null;
                            } else {
                                selection = this.f29131e;
                                if (selection == null && selection.a()) {
                                    RouteSelector.Selection selection3 = this.f29131e;
                                    m.c(selection3);
                                    if (!selection3.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    ArrayList arrayList2 = selection3.f29185a;
                                    int i12 = selection3.f29186b;
                                    selection3.f29186b = i12 + 1;
                                    route = (Route) arrayList2.get(i12);
                                } else {
                                    routeSelector = this.f29132f;
                                    if (routeSelector == null) {
                                        Address address2 = this.f29128b;
                                        RealCall realCall = this.f29129c;
                                        routeSelector = new RouteSelector(address2, realCall.f29136a.W, realCall, this.f29130d);
                                        this.f29132f = routeSelector;
                                    }
                                    if (routeSelector.a()) {
                                        throw new NoSuchElementException();
                                    }
                                    arrayList = new ArrayList();
                                    while (routeSelector.f29182f < routeSelector.f29181e.size()) {
                                        address = routeSelector.f29177a;
                                        if (routeSelector.f29182f < routeSelector.f29181e.size()) {
                                            throw new SocketException("No route to " + address.f28854h.f28957d + "; exhausted proxy configurations: " + routeSelector.f29181e);
                                        }
                                        List list = routeSelector.f29181e;
                                        int i13 = routeSelector.f29182f;
                                        routeSelector.f29182f = i13 + 1;
                                        proxy = (Proxy) list.get(i13);
                                        EventListener eventListener = routeSelector.f29180d;
                                        ArrayList arrayList3 = new ArrayList();
                                        routeSelector.f29183g = arrayList3;
                                        if (proxy.type() != Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                                            HttpUrl httpUrl = address.f28854h;
                                            hostName = httpUrl.f28957d;
                                            port = httpUrl.f28958e;
                                        } else {
                                            SocketAddress socketAddressAddress = proxy.address();
                                            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                                                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
                                            }
                                            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                                            RouteSelector.f29176i.getClass();
                                            InetAddress address3 = inetSocketAddress.getAddress();
                                            if (address3 == null) {
                                                hostName = inetSocketAddress.getHostName();
                                                m.e(hostName, "hostName");
                                            } else {
                                                hostName = address3.getHostAddress();
                                                m.e(hostName, "address.hostAddress");
                                            }
                                            port = inetSocketAddress.getPort();
                                        }
                                        if (1 <= port || port >= 65536) {
                                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                                        }
                                        if (proxy.type() == Proxy.Type.SOCKS) {
                                            arrayList3.add(InetSocketAddress.createUnresolved(hostName, port));
                                        } else {
                                            byte[] bArr = Util.f29067a;
                                            m.f(hostName, "<this>");
                                            if (Util.f29073g.e(hostName)) {
                                                listE = th.E(InetAddress.getByName(hostName));
                                            } else {
                                                eventListener.getClass();
                                                List listA = address.f28847a.a(hostName);
                                                if (listA.isEmpty()) {
                                                    throw new UnknownHostException(address.f28847a + " returned no addresses for " + hostName);
                                                }
                                                listE = listA;
                                            }
                                            Iterator it = listE.iterator();
                                            while (it.hasNext()) {
                                                arrayList3.add(new InetSocketAddress((InetAddress) it.next(), port));
                                            }
                                        }
                                        Iterator it2 = routeSelector.f29183g.iterator();
                                        while (it2.hasNext()) {
                                            Route route3 = new Route(routeSelector.f29177a, proxy, (InetSocketAddress) it2.next());
                                            RouteDatabase routeDatabase2 = routeSelector.f29178b;
                                            synchronized (routeDatabase2) {
                                                zContains = routeDatabase2.f29173a.contains(route3);
                                            }
                                            if (zContains) {
                                                routeSelector.f29184h.add(route3);
                                            } else {
                                                arrayList.add(route3);
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            break;
                                        }
                                    }
                                    if (arrayList.isEmpty()) {
                                        r.Y(routeSelector.f29184h, arrayList);
                                        routeSelector.f29184h.clear();
                                    }
                                    selection2 = new RouteSelector.Selection(arrayList);
                                    this.f29131e = selection2;
                                    if (!this.f29129c.L) {
                                        throw new IOException("Canceled");
                                    }
                                    if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, false)) {
                                        realConnection2 = this.f29129c.F;
                                        m.c(realConnection2);
                                        this.f29130d.getClass();
                                    } else {
                                        if (selection2.a()) {
                                            throw new NoSuchElementException();
                                        }
                                        int i14 = selection2.f29186b;
                                        selection2.f29186b = i14 + 1;
                                        route = (Route) arrayList.get(i14);
                                        realConnection = new RealConnection(this.f29127a, route);
                                        this.f29129c.N = realConnection;
                                        realConnection.c(i4, i10, i11, z2, this.f29129c, this.f29130d);
                                        this.f29129c.N = null;
                                        routeDatabase = this.f29129c.f29136a.W;
                                        route2 = realConnection.f29147b;
                                        synchronized (routeDatabase) {
                                            m.f(route2, "route");
                                            routeDatabase.f29173a.remove(route2);
                                        }
                                        if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, true)) {
                                            realConnection2 = this.f29129c.F;
                                            m.c(realConnection2);
                                            this.j = route;
                                            Socket socket = realConnection.f29149d;
                                            m.c(socket);
                                            Util.d(socket);
                                            this.f29130d.getClass();
                                        } else {
                                            synchronized (realConnection) {
                                                RealConnectionPool realConnectionPool = this.f29127a;
                                                realConnectionPool.getClass();
                                                byte[] bArr2 = Util.f29067a;
                                                realConnectionPool.f29171d.add(realConnection);
                                                realConnectionPool.f29169b.c(realConnectionPool.f29170c, 0L);
                                                this.f29129c.c(realConnection);
                                            }
                                            this.f29130d.getClass();
                                            realConnection2 = realConnection;
                                        }
                                    }
                                }
                            }
                            realConnection.c(i4, i10, i11, z2, this.f29129c, this.f29130d);
                            this.f29129c.N = null;
                            routeDatabase = this.f29129c.f29136a.W;
                            route2 = realConnection.f29147b;
                            synchronized (routeDatabase) {
                                m.f(route2, "route");
                                routeDatabase.f29173a.remove(route2);
                                if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, true)) {
                                    realConnection2 = this.f29129c.F;
                                    m.c(realConnection2);
                                    this.j = route;
                                    Socket socket2 = realConnection.f29149d;
                                    m.c(socket2);
                                    Util.d(socket2);
                                    this.f29130d.getClass();
                                } else {
                                    synchronized (realConnection) {
                                        RealConnectionPool realConnectionPool2 = this.f29127a;
                                        realConnectionPool2.getClass();
                                        byte[] bArr3 = Util.f29067a;
                                        realConnectionPool2.f29171d.add(realConnection);
                                        realConnectionPool2.f29169b.c(realConnectionPool2.f29170c, 0L);
                                        this.f29129c.c(realConnection);
                                        this.f29130d.getClass();
                                        realConnection2 = realConnection;
                                    }
                                }
                            }
                        } catch (Throwable th3) {
                            this.f29129c.N = null;
                            throw th3;
                        }
                        arrayList = null;
                        realConnection = new RealConnection(this.f29127a, route);
                        this.f29129c.N = realConnection;
                    }
                } else if (socketI != null) {
                    throw new IllegalStateException("Check failed.");
                }
            } else {
                this.f29133g = 0;
                this.f29134h = 0;
                this.f29135i = 0;
                if (this.f29127a.a(this.f29128b, this.f29129c, null, false)) {
                    realConnection2 = this.f29129c.F;
                    m.c(realConnection2);
                    this.f29130d.getClass();
                } else {
                    route = this.j;
                    if (route != null) {
                        this.j = null;
                    } else {
                        selection = this.f29131e;
                        if (selection == null) {
                        }
                        routeSelector = this.f29132f;
                        if (routeSelector == null) {
                            Address address4 = this.f29128b;
                            RealCall realCall2 = this.f29129c;
                            routeSelector = new RouteSelector(address4, realCall2.f29136a.W, realCall2, this.f29130d);
                            this.f29132f = routeSelector;
                        }
                        if (routeSelector.a()) {
                            throw new NoSuchElementException();
                        }
                        arrayList = new ArrayList();
                        while (routeSelector.f29182f < routeSelector.f29181e.size()) {
                            address = routeSelector.f29177a;
                            if (routeSelector.f29182f < routeSelector.f29181e.size()) {
                                throw new SocketException("No route to " + address.f28854h.f28957d + "; exhausted proxy configurations: " + routeSelector.f29181e);
                            }
                            List list2 = routeSelector.f29181e;
                            int i15 = routeSelector.f29182f;
                            routeSelector.f29182f = i15 + 1;
                            proxy = (Proxy) list2.get(i15);
                            EventListener eventListener2 = routeSelector.f29180d;
                            ArrayList arrayList4 = new ArrayList();
                            routeSelector.f29183g = arrayList4;
                            if (proxy.type() != Proxy.Type.DIRECT) {
                                HttpUrl httpUrl2 = address.f28854h;
                                hostName = httpUrl2.f28957d;
                                port = httpUrl2.f28958e;
                            } else {
                                HttpUrl httpUrl3 = address.f28854h;
                                hostName = httpUrl3.f28957d;
                                port = httpUrl3.f28958e;
                            }
                            if (1 <= port) {
                            }
                            throw new SocketException("No route to " + hostName + ':' + port + "; port is out of range");
                        }
                        if (arrayList.isEmpty()) {
                            r.Y(routeSelector.f29184h, arrayList);
                            routeSelector.f29184h.clear();
                        }
                        selection2 = new RouteSelector.Selection(arrayList);
                        this.f29131e = selection2;
                        if (!this.f29129c.L) {
                            throw new IOException("Canceled");
                        }
                        if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, false)) {
                            realConnection2 = this.f29129c.F;
                            m.c(realConnection2);
                            this.f29130d.getClass();
                        } else {
                            if (selection2.a()) {
                                throw new NoSuchElementException();
                            }
                            int i16 = selection2.f29186b;
                            selection2.f29186b = i16 + 1;
                            route = (Route) arrayList.get(i16);
                            realConnection = new RealConnection(this.f29127a, route);
                            this.f29129c.N = realConnection;
                            realConnection.c(i4, i10, i11, z2, this.f29129c, this.f29130d);
                            this.f29129c.N = null;
                            routeDatabase = this.f29129c.f29136a.W;
                            route2 = realConnection.f29147b;
                            synchronized (routeDatabase) {
                                m.f(route2, "route");
                                routeDatabase.f29173a.remove(route2);
                                if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, true)) {
                                    realConnection2 = this.f29129c.F;
                                    m.c(realConnection2);
                                    this.j = route;
                                    Socket socket3 = realConnection.f29149d;
                                    m.c(socket3);
                                    Util.d(socket3);
                                    this.f29130d.getClass();
                                } else {
                                    synchronized (realConnection) {
                                        RealConnectionPool realConnectionPool3 = this.f29127a;
                                        realConnectionPool3.getClass();
                                        byte[] bArr4 = Util.f29067a;
                                        realConnectionPool3.f29171d.add(realConnection);
                                        realConnectionPool3.f29169b.c(realConnectionPool3.f29170c, 0L);
                                        this.f29129c.c(realConnection);
                                        this.f29130d.getClass();
                                        realConnection2 = realConnection;
                                    }
                                }
                            }
                        }
                    }
                    arrayList = null;
                    realConnection = new RealConnection(this.f29127a, route);
                    this.f29129c.N = realConnection;
                    realConnection.c(i4, i10, i11, z2, this.f29129c, this.f29130d);
                    this.f29129c.N = null;
                    routeDatabase = this.f29129c.f29136a.W;
                    route2 = realConnection.f29147b;
                    synchronized (routeDatabase) {
                        m.f(route2, "route");
                        routeDatabase.f29173a.remove(route2);
                        if (this.f29127a.a(this.f29128b, this.f29129c, arrayList, true)) {
                            realConnection2 = this.f29129c.F;
                            m.c(realConnection2);
                            this.j = route;
                            Socket socket4 = realConnection.f29149d;
                            m.c(socket4);
                            Util.d(socket4);
                            this.f29130d.getClass();
                        } else {
                            synchronized (realConnection) {
                                RealConnectionPool realConnectionPool4 = this.f29127a;
                                realConnectionPool4.getClass();
                                byte[] bArr5 = Util.f29067a;
                                realConnectionPool4.f29171d.add(realConnection);
                                realConnectionPool4.f29169b.c(realConnectionPool4.f29170c, 0L);
                                this.f29129c.c(realConnection);
                                this.f29130d.getClass();
                                realConnection2 = realConnection;
                            }
                        }
                    }
                }
            }
            if (realConnection2.i(z8)) {
                return realConnection2;
            }
            realConnection2.k();
            if (this.j == null) {
                RouteSelector.Selection selection4 = this.f29131e;
                if (selection4 != null ? selection4.a() : true) {
                    continue;
                } else {
                    RouteSelector routeSelector2 = this.f29132f;
                    if (!(routeSelector2 != null ? routeSelector2.a() : true)) {
                        throw new IOException("exhausted all routes");
                    }
                }
            }
        }
        throw new IOException("Canceled");
    }

    public final boolean b(HttpUrl url) {
        m.f(url, "url");
        HttpUrl httpUrl = this.f29128b.f28854h;
        return url.f28958e == httpUrl.f28958e && m.a(url.f28957d, httpUrl.f28957d);
    }

    public final void c(IOException e10) {
        m.f(e10, "e");
        this.j = null;
        if ((e10 instanceof StreamResetException) && ((StreamResetException) e10).f29381a == ErrorCode.REFUSED_STREAM) {
            this.f29133g++;
        } else if (e10 instanceof ConnectionShutdownException) {
            this.f29134h++;
        } else {
            this.f29135i++;
        }
    }
}

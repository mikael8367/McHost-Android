package okhttp3.internal.connection;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.internal.Util;
import wf.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class RouteSelector {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f29176i = new Companion(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Address f29177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RouteDatabase f29178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Call f29179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final EventListener f29180d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f29181e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29182f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f29183g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f29184h;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(int i4) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Selection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f29185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f29186b;

        public Selection(ArrayList arrayList) {
            this.f29185a = arrayList;
        }

        public final boolean a() {
            return this.f29186b < this.f29185a.size();
        }
    }

    public RouteSelector(Address address, RouteDatabase routeDatabase, Call call, EventListener eventListener) {
        List listK;
        m.f(routeDatabase, "routeDatabase");
        m.f(eventListener, "eventListener");
        this.f29177a = address;
        this.f29178b = routeDatabase;
        this.f29179c = call;
        this.f29180d = eventListener;
        t tVar = t.f35060a;
        this.f29181e = tVar;
        this.f29183g = tVar;
        this.f29184h = new ArrayList();
        HttpUrl url = address.f28854h;
        m.f(url, "url");
        URI uriJ = url.j();
        if (uriJ.getHost() == null) {
            listK = Util.k(Proxy.NO_PROXY);
        } else {
            List<Proxy> listSelect = address.f28853g.select(uriJ);
            listK = (listSelect == null || listSelect.isEmpty()) ? Util.k(Proxy.NO_PROXY) : Util.x(listSelect);
        }
        this.f29181e = listK;
        this.f29182f = 0;
    }

    public final boolean a() {
        return this.f29182f < this.f29181e.size() || !this.f29184h.isEmpty();
    }
}

package y5;

import android.content.Context;
import android.net.ConnectivityManager;
import com.google.android.gms.internal.ads.uf;
import kotlin.jvm.internal.m;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f36509f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final uf f36510g;

    public g(Context context, c6.c cVar) {
        super(context, cVar);
        Object systemService = this.f36504b.getSystemService("connectivity");
        m.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f36509f = (ConnectivityManager) systemService;
        this.f36510g = new uf(this, 7);
    }

    @Override // y5.e
    public final Object a() {
        return h.a(this.f36509f);
    }

    @Override // y5.e
    public final void c() {
        try {
            v.e().a(h.f36511a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f36509f;
            uf networkCallback = this.f36510g;
            m.f(connectivityManager, "<this>");
            m.f(networkCallback, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } catch (IllegalArgumentException e10) {
            v.e().d(h.f36511a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            v.e().d(h.f36511a, "Received exception while registering network callback", e11);
        }
    }

    @Override // y5.e
    public final void d() {
        try {
            v.e().a(h.f36511a, "Unregistering network callback");
            ConnectivityManager connectivityManager = this.f36509f;
            uf networkCallback = this.f36510g;
            m.f(connectivityManager, "<this>");
            m.f(networkCallback, "networkCallback");
            connectivityManager.unregisterNetworkCallback(networkCallback);
        } catch (IllegalArgumentException e10) {
            v.e().d(h.f36511a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            v.e().d(h.f36511a, "Received exception while unregistering network callback", e11);
        }
    }
}

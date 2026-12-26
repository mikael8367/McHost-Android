package w5;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.m;
import r5.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f34726a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f34727b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f34728c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static NetworkCapabilities f34729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f34730e;

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        m.f(network, "network");
        m.f(networkCapabilities, "networkCapabilities");
        v.e().a(i.f34732a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f34727b) {
            try {
                f34729d = networkCapabilities;
                for (Map.Entry entry : f34728c.entrySet()) {
                    ((kg.c) entry.getKey()).invoke(((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities) ? a.f34719a : new b(7));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        m.f(network, "network");
        v.e().a(i.f34732a, "NetworkRequestConstraintController onLost callback");
        synchronized (f34727b) {
            f34729d = null;
            Iterator it = f34728c.keySet().iterator();
            while (it.hasNext()) {
                ((kg.c) it.next()).invoke(new b(7));
            }
        }
    }
}

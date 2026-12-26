package qf;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f30699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ wg.u f30700c;

    public /* synthetic */ i(ConnectivityManager connectivityManager, wg.u uVar, int i4) {
        this.f30698a = i4;
        this.f30699b = connectivityManager;
        this.f30700c = uVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities capabilities) {
        switch (this.f30698a) {
            case 0:
                kotlin.jvm.internal.m.f(network, "network");
                kotlin.jvm.internal.m.f(capabilities, "capabilities");
                j.j(this.f30699b, this.f30700c);
                break;
            default:
                kotlin.jvm.internal.m.f(network, "network");
                kotlin.jvm.internal.m.f(capabilities, "capabilities");
                j.k(this.f30699b, this.f30700c);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f30698a) {
            case 0:
                kotlin.jvm.internal.m.f(network, "network");
                Boolean bool = Boolean.FALSE;
                ((wg.t) this.f30700c).f(new vf.g(bool, bool));
                break;
            default:
                kotlin.jvm.internal.m.f(network, "network");
                ((wg.t) this.f30700c).f(Boolean.FALSE);
                break;
        }
    }
}

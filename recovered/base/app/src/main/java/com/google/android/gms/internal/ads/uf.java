package com.google.android.gms.internal.ads;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class uf extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f13577c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f13579b;

    public /* synthetic */ uf(Object obj, int i4) {
        this.f13578a = i4;
        this.f13579b = obj;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f13578a) {
            case 1:
                ((ey) this.f13579b).f7778p.set(true);
                break;
            case 2:
                cu0 cu0Var = (cu0) this.f13579b;
                cu0Var.getClass();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.C)).booleanValue()) {
                    cu0Var.a(true);
                }
                break;
            case 3:
                ((iu0) this.f13579b).b(true);
                break;
            case 4:
            default:
                super.onAvailable(network);
                break;
            case 5:
                bf.x0.c((bf.x0) this.f13579b, network, true);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        switch (this.f13578a) {
            case 0:
                synchronized (vf.class) {
                    ((vf) this.f13579b).f13881b = networkCapabilities;
                    break;
                }
                return;
            case 4:
                u31 u31Var = (u31) this.f13579b;
                synchronized (u31Var) {
                    u31Var.f13472d = network;
                    u31Var.f13471c = networkCapabilities;
                    break;
                }
                return;
            case 6:
                kotlin.jvm.internal.m.f(network, "network");
                kotlin.jvm.internal.m.f(networkCapabilities, "networkCapabilities");
                r5.v.e().a(w5.i.f34732a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((v.a2) this.f13579b).invoke(w5.a.f34719a);
                return;
            case 7:
                kotlin.jvm.internal.m.f(network, "network");
                kotlin.jvm.internal.m.f(networkCapabilities, "capabilities");
                r5.v.e().a(y5.h.f36511a, "Network capabilities changed: " + networkCapabilities);
                y5.g gVar = (y5.g) this.f13579b;
                gVar.b(Build.VERSION.SDK_INT >= 28 ? new w5.e(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18)) : y5.h.a(gVar.f36509f));
                return;
            default:
                super.onCapabilitiesChanged(network, networkCapabilities);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        switch (this.f13578a) {
            case 0:
                synchronized (vf.class) {
                    ((vf) this.f13579b).f13881b = null;
                    break;
                }
                return;
            case 1:
                ((ey) this.f13579b).f7778p.set(false);
                return;
            case 2:
                cu0 cu0Var = (cu0) this.f13579b;
                cu0Var.getClass();
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.C)).booleanValue()) {
                    cu0Var.a(false);
                    return;
                }
                return;
            case 3:
                ((iu0) this.f13579b).b(false);
                return;
            case 4:
                u31 u31Var = (u31) this.f13579b;
                synchronized (u31Var) {
                    try {
                        if (network.equals(u31Var.f13472d)) {
                            u31Var.f13472d = null;
                            u31Var.f13471c = null;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 5:
                bf.x0.c((bf.x0) this.f13579b, network, false);
                return;
            case 6:
                kotlin.jvm.internal.m.f(network, "network");
                r5.v.e().a(w5.i.f34732a, "NetworkRequestConstraintController onLost callback");
                ((v.a2) this.f13579b).invoke(new w5.b(7));
                return;
            default:
                kotlin.jvm.internal.m.f(network, "network");
                r5.v.e().a(y5.h.f36511a, "Network connection lost");
                y5.g gVar = (y5.g) this.f13579b;
                gVar.b(y5.h.a(gVar.f36509f));
                return;
        }
    }

    public uf(ey eyVar) {
        this.f13578a = 1;
        Objects.requireNonNull(eyVar);
        this.f13579b = eyVar;
    }

    public uf(cu0 cu0Var) {
        this.f13578a = 2;
        Objects.requireNonNull(cu0Var);
        this.f13579b = cu0Var;
    }

    public uf(iu0 iu0Var) {
        this.f13578a = 3;
        Objects.requireNonNull(iu0Var);
        this.f13579b = iu0Var;
    }

    public uf(v.a2 a2Var) {
        this.f13578a = 6;
        this.f13579b = a2Var;
    }
}

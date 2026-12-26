package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oa implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11253a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11255c;

    public oa(w6.b bVar, w6.c cVar) {
        this.f11255c = bVar;
        this.f11254b = cVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i4 = this.f11253a;
        Object obj = this.f11254b;
        Object whVar = null;
        o7.c aVar = null;
        Object obj2 = this.f11255c;
        switch (i4) {
            case 0:
                yv0.h("Install Referrer service connected.");
                u uVar = (u) obj2;
                int i10 = xh.f14572a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    whVar = iInterfaceQueryLocalInterface instanceof yh ? (yh) iInterfaceQueryLocalInterface : new wh(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 0);
                }
                uVar.f13385d = whVar;
                uVar.f13382a = 2;
                ((wy0) obj).h(0);
                break;
            case 1:
                cf.c1.k("Install Referrer service connected.");
                w6.b bVar = (w6.b) obj2;
                int i11 = o7.b.f28571a;
                if (iBinder != null) {
                    IInterface iInterfaceQueryLocalInterface2 = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                    aVar = iInterfaceQueryLocalInterface2 instanceof o7.c ? (o7.c) iInterfaceQueryLocalInterface2 : new o7.a(iBinder);
                }
                bVar.f34735c = aVar;
                bVar.f34733a = 2;
                ((w6.c) obj).onInstallReferrerSetupFinished(0);
                break;
            default:
                x9.b1 b1Var = (x9.b1) obj2;
                if (iBinder == null) {
                    x9.t0 t0Var = b1Var.f35389a.f35599f;
                    x9.j1.l(t0Var);
                    t0Var.E.e("Install Referrer connection returned with null binder");
                } else {
                    try {
                        int i12 = com.google.android.gms.internal.measurement.k6.f17381a;
                        IInterface iInterfaceQueryLocalInterface3 = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
                        com.google.android.gms.internal.measurement.l6 j6Var = iInterfaceQueryLocalInterface3 instanceof com.google.android.gms.internal.measurement.l6 ? (com.google.android.gms.internal.measurement.l6) iInterfaceQueryLocalInterface3 : new com.google.android.gms.internal.measurement.j6(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService", 1);
                        x9.j1 j1Var = b1Var.f35389a;
                        x9.t0 t0Var2 = j1Var.f35599f;
                        x9.j1.l(t0Var2);
                        t0Var2.J.e("Install Referrer Service connected");
                        x9.h1 h1Var = j1Var.C;
                        x9.j1.l(h1Var);
                        h1Var.H(new u8.j(this, j6Var, this));
                    } catch (RuntimeException e10) {
                        x9.t0 t0Var3 = b1Var.f35389a.f35599f;
                        x9.j1.l(t0Var3);
                        t0Var3.E.f(e10, "Exception occurred while calling Install Referrer API");
                        return;
                    }
                }
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        switch (this.f11253a) {
            case 0:
                yv0.x("Install Referrer service disconnected.");
                u uVar = (u) this.f11255c;
                uVar.f13385d = null;
                uVar.f13382a = 0;
                break;
            case 1:
                cf.c1.l("Install Referrer service disconnected.");
                w6.b bVar = (w6.b) this.f11255c;
                bVar.f34735c = null;
                bVar.f34733a = 0;
                ((w6.c) this.f11254b).onInstallReferrerServiceDisconnected();
                break;
            default:
                x9.t0 t0Var = ((x9.b1) this.f11255c).f35389a.f35599f;
                x9.j1.l(t0Var);
                t0Var.J.e("Install Referrer Service disconnected");
                break;
        }
    }

    public /* synthetic */ oa(u uVar, wy0 wy0Var) {
        Objects.requireNonNull(uVar);
        this.f11255c = uVar;
        this.f11254b = wy0Var;
    }

    public oa(x9.b1 b1Var, String str) {
        Objects.requireNonNull(b1Var);
        this.f11255c = b1Var;
        this.f11254b = str;
    }
}

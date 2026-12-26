package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ws implements c8.j, c8.o, c8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ps f14291a;

    public ws(ps psVar) {
        this.f14291a = psVar;
    }

    @Override // c8.j, c8.o
    public final void a() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdLeftApplication.");
        try {
            this.f14291a.zzh();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.o, c8.t
    public final void b(u8.m mVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdFailedToShow.");
        int i4 = mVar.f33374b;
        String str = (String) mVar.f33375c;
        String str2 = (String) mVar.f33376d;
        int length = String.valueOf(i4).length();
        StringBuilder sb2 = new StringBuilder(length + 60 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
        sb2.append("Mediation ad failed to show: Error Code = ");
        sb2.append(i4);
        sb2.append(". Error Message = ");
        sb2.append(str);
        sb2.append(" Error Domain = ");
        sb2.append(str2);
        a8.m.f(sb2.toString());
        try {
            this.f14291a.V3(mVar.p());
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void e() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdOpened.");
        try {
            this.f14291a.zzi();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void g() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdClosed.");
        try {
            this.f14291a.zzf();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void h() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called reportAdImpression.");
        try {
            this.f14291a.zzk();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void i() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called reportAdClicked.");
        try {
            this.f14291a.zze();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}

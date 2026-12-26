package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vw implements c8.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ps f13994a;

    public vw(ps psVar) {
        this.f13994a = psVar;
    }

    @Override // c8.t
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
            this.f13994a.V3(mVar.p());
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.t
    public final void c() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onVideoComplete.");
        try {
            this.f13994a.s2();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.t
    public final void d() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onUserEarnedReward.");
        try {
            this.f13994a.d();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void e() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdOpened.");
        try {
            this.f13994a.zzi();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.t
    public final void f() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onVideoStart.");
        try {
            this.f13994a.k();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void g() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called onAdClosed.");
        try {
            this.f13994a.zzf();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void h() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called reportAdImpression.");
        try {
            this.f13994a.zzk();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }

    @Override // c8.c
    public final void i() {
        w8.z.d("#008 Must be called on the main UI thread.");
        a8.m.a("Adapter called reportAdClicked.");
        try {
            this.f13994a.zze();
        } catch (RemoteException e10) {
            a8.m.i("#007 Could not call remote method.", e10);
        }
    }
}

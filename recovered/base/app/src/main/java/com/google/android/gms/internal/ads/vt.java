package com.google.android.gms.internal.ads;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vt implements c8.j, c8.o, c8.t, c8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ps f13978a;

    public vt(ps psVar) {
        this.f13978a = psVar;
    }

    @Override // c8.j, c8.o
    public final void a() {
        try {
            this.f13978a.zzh();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.o, c8.t
    public final void b(u8.m mVar) {
        try {
            int i4 = mVar.f33374b;
            String str = (String) mVar.f33375c;
            String str2 = (String) mVar.f33376d;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i4).length() + 59 + String.valueOf(str).length() + 16 + String.valueOf(str2).length());
            sb2.append("Mediated ad failed to show: Error Code = ");
            sb2.append(i4);
            sb2.append(". Error Message = ");
            sb2.append(str);
            sb2.append(" Error Domain = ");
            sb2.append(str2);
            a8.m.f(sb2.toString());
            this.f13978a.V3(mVar.p());
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.t
    public final void c() {
        try {
            this.f13978a.zzn();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.t
    public final void d() {
        try {
            this.f13978a.d();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.c
    public final void e() {
        try {
            this.f13978a.zzi();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.t
    public final void f() {
        try {
            this.f13978a.k();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.c
    public final void g() {
        try {
            this.f13978a.zzf();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.c
    public final void h() {
        try {
            this.f13978a.zzk();
        } catch (RemoteException unused) {
        }
    }

    @Override // c8.c
    public final void i() {
        try {
            this.f13978a.zze();
        } catch (RemoteException unused) {
        }
    }
}

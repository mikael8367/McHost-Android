package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class eq0 extends iw {
    public final a8.a C;
    public final qf D;
    public final se0 E;
    public qd0 F;
    public boolean G;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final cq0 f7694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yp0 f7695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final oq0 f7697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Context f7698f;

    public eq0(String str, cq0 cq0Var, Context context, yp0 yp0Var, oq0 oq0Var, a8.a aVar, qf qfVar, se0 se0Var) {
        this.f7696d = str;
        this.f7694b = cq0Var;
        this.f7695c = yp0Var;
        this.f7697e = oq0Var;
        this.f7698f = context;
        this.C = aVar;
        ul ulVar = yl.f15292y1;
        v7.r rVar = v7.r.f34166e;
        if (!((Boolean) rVar.f34169c.a(ulVar)).booleanValue() || Build.VERSION.SDK_INT < 35) {
            this.G = ((Boolean) rVar.f34169c.a(yl.f15276x1)).booleanValue();
        } else {
            this.G = true;
        }
        this.D = qfVar;
        this.E = se0Var;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void E3(boolean z2) {
        w8.z.d("setImmersiveMode must be called on the main UI thread.");
        this.G = z2;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void G3(rw rwVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        this.f7695c.f15355f.set(rwVar);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void H3(uw uwVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        oq0 oq0Var = this.f7697e;
        oq0Var.f11383a = uwVar.f13702a;
        oq0Var.f11384b = uwVar.f13703b;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void J1(v7.p1 p1Var) {
        yp0 yp0Var = this.f7695c;
        if (p1Var == null) {
            yp0Var.f15351b.set(null);
        } else {
            yp0Var.f15351b.set(new dq0(this, p1Var, 0));
        }
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void T2(v7.r1 r1Var) {
        w8.z.d("setOnPaidEventListener must be called on the main UI thread.");
        try {
            if (!r1Var.zzf()) {
                this.E.b();
            }
        } catch (RemoteException e10) {
            int i4 = z7.z.f37050b;
            a8.m.b("Error in making CSI ping for reporting paid event callback", e10);
        }
        this.f7695c.D.set(r1Var);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void c2(v7.b3 b3Var, qw qwVar) {
        i4(b3Var, qwVar, 2);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void i2(long j) {
        u60 u60Var;
        qd0 qd0Var = this.F;
        if (qd0Var == null || (u60Var = qd0Var.j) == null) {
            return;
        }
        u60Var.a(j);
    }

    public final synchronized void i4(v7.b3 b3Var, qw qwVar, int i4) {
        try {
            if (!b3Var.f()) {
                boolean z2 = false;
                if (((Boolean) an.f6287k.o()).booleanValue()) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.Xc)).booleanValue()) {
                        z2 = true;
                    }
                }
                if (this.C.f276c < ((Integer) v7.r.f34166e.f34169c.a(yl.Yc)).intValue() || !z2) {
                    w8.z.d("#008 Must be called on the main UI thread.");
                }
            }
            yp0 yp0Var = this.f7695c;
            yp0Var.f15352c.set(qwVar);
            z7.d0 d0Var = u7.k.C.f33309c;
            if (z7.d0.h(this.f7698f) && b3Var.O == null) {
                int i10 = z7.z.f37050b;
                a8.m.c("Failed to load the ad because app ID is missing.");
                yp0Var.m(s80.M(4, null, null));
            } else {
                if (this.F != null) {
                    return;
                }
                zp0 zp0Var = new zp0();
                cq0 cq0Var = this.f7694b;
                cq0Var.f6974h.f12138o.f12355b = i4;
                cq0Var.a(b3Var, this.f7696d, zp0Var, new vf(this, 29));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void l0(mw mwVar) {
        w8.z.d("#008 Must be called on the main UI thread.");
        this.f7695c.f15353d.set(mwVar);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void r1(v7.b3 b3Var, qw qwVar) {
        i4(b3Var, qwVar, 3);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void v0(e9.a aVar) {
        z2(aVar, this.G);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized void z2(e9.a aVar, boolean z2) {
        w8.z.d("#008 Must be called on the main UI thread.");
        if (this.F == null) {
            int i4 = z7.z.f37050b;
            a8.m.f("Rewarded can not be shown before loaded");
            this.f7695c.e(s80.M(9, null, null));
        } else {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.P3)).booleanValue()) {
                this.D.f12042b.e(new Throwable().getStackTrace());
            }
            this.F.c((Activity) e9.b.G1(aVar), z2);
        }
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final Bundle zzf() {
        Bundle bundle;
        w8.z.d("#008 Must be called on the main UI thread.");
        qd0 qd0Var = this.F;
        if (qd0Var == null) {
            return new Bundle();
        }
        e80 e80Var = qd0Var.f12023q;
        synchronized (e80Var) {
            bundle = new Bundle(e80Var.f7590b);
        }
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final boolean zzh() {
        w8.z.d("#008 Must be called on the main UI thread.");
        qd0 qd0Var = this.F;
        return (qd0Var == null || qd0Var.f12029w) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized String zzi() {
        h70 h70Var;
        qd0 qd0Var = this.F;
        if (qd0Var == null || (h70Var = qd0Var.f11931f) == null) {
            return null;
        }
        return h70Var.f8581a;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final gw zzk() {
        w8.z.d("#008 Must be called on the main UI thread.");
        qd0 qd0Var = this.F;
        if (qd0Var != null) {
            return qd0Var.f12025s;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final v7.w1 zzl() {
        qd0 qd0Var;
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.V7)).booleanValue() && (qd0Var = this.F) != null) {
            return qd0Var.f11931f;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final String zzm() {
        return this.f7696d;
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final synchronized long zzp() {
        u60 u60Var;
        qd0 qd0Var = this.F;
        if (qd0Var == null || (u60Var = qd0Var.j) == null) {
            return 0L;
        }
        return u60Var.f13495a.get();
    }
}

package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.DeadObjectException;
import android.os.RemoteException;
import android.os.SystemClock;
import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class vf implements s0, xa1, rb, ww0, w8.b, w8.c, oy, ny, c8.e, zi1, ja1, f90, u7.g, qh0, u7.d, xl0, rp0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f13881b;

    public /* synthetic */ vf(int i4) {
        this.f13880a = i4;
    }

    public static vf r(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        vf vfVar = new vf(0);
        if (connectivityManager != null) {
            try {
                connectivityManager.registerDefaultNetworkCallback(new uf(vfVar, 0));
                return vfVar;
            } catch (RuntimeException unused) {
                synchronized (vf.class) {
                    vfVar.f13881b = null;
                }
            }
        }
        return vfVar;
    }

    @Override // w8.c
    public void M(v8.b bVar) {
        ((my) this.f13881b).c(new RuntimeException("Connection failed."));
    }

    @Override // com.google.android.gms.internal.ads.qh0
    public ListenableFuture b(qv qvVar) {
        jh0 jh0Var = (jh0) this.f13881b;
        synchronized (jh0Var.f8657b) {
            try {
                int i4 = jh0Var.D;
                if (i4 != 1 && i4 != 2) {
                    return r41.z(new oh0(2));
                }
                if (jh0Var.f8658c) {
                    return jh0Var.f8656a;
                }
                jh0Var.D = 2;
                jh0Var.f8658c = true;
                jh0Var.f8660e = qvVar;
                jh0Var.f8661f.c();
                my myVar = jh0Var.f8656a;
                myVar.f10714a.a(new ih0(jh0Var, 1), ky.f9970h);
                return myVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.xa1
    public /* synthetic */ void c(long j, bn0 bn0Var) {
        bp1.z(j, bn0Var, ((ca) this.f13881b).f6840c);
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* bridge */ /* synthetic */ ListenableFuture e(bc0 bc0Var, qp0 qp0Var) {
        return s(bc0Var, qp0Var, null);
    }

    @Override // com.google.android.gms.internal.ads.s0
    public void f(float f10) {
        z0 z0Var = (z0) this.f13881b;
        p1 p1Var = z0Var.f15478a1.f9598b;
        if (p1Var.f11478f != f10) {
            p1Var.f11478f = f10;
            p1Var.b(false);
        }
        z0Var.h0(z0Var.f15452j0);
    }

    @Override // com.google.android.gms.internal.ads.ja1
    public void g(Throwable th2) {
        switch (this.f13880a) {
            case 16:
                ((c60) this.f13881b).f6806f.n(false);
                return;
            case 20:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.F6)).booleanValue()) {
                    u7.k.C.f33314h.d("omid native display exp", th2);
                    return;
                }
                return;
            case 22:
                synchronized (this) {
                    sf0 sf0Var = (sf0) this.f13881b;
                    sf0Var.f12819c = true;
                    u7.k.C.f33316k.getClass();
                    sf0Var.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - sf0Var.f12820d), "Internal Error.", false);
                    sf0Var.f12821e.c(new Exception());
                    break;
                }
                return;
            default:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15231u7)).booleanValue()) {
                    Matcher matcher = bh0.f6573h.matcher(th2.getMessage());
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        bh0 bh0Var = (bh0) this.f13881b;
                        int i4 = Integer.parseInt(strGroup);
                        di0 di0Var = bh0Var.f6578e;
                        synchronized (di0Var.f7292g) {
                            di0Var.f7287b = i4;
                            break;
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override // c8.e
    public void h(u8.m mVar) {
        try {
            ((mt) this.f13881b).b(mVar.p());
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
    }

    @Override // com.google.android.gms.internal.ads.ww0
    public void i(String str, long j, int i4) {
        ((kw0) this.f13881b).e(i4, System.currentTimeMillis() - j, null, null, str);
    }

    @Override // com.google.android.gms.internal.ads.ww0
    public void j(int i4, long j) {
        ((kw0) this.f13881b).b(i4, System.currentTimeMillis() - j);
    }

    @Override // u7.g
    public void k() {
        o80 o80Var = ((yd0) this.f13881b).f14841g;
        synchronized (o80Var) {
            try {
                if (o80Var.E) {
                    return;
                }
                ScheduledFuture scheduledFuture = o80Var.F;
                if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                    o80Var.C = -1L;
                } else {
                    o80Var.F.cancel(false);
                    long j = o80Var.f11226e;
                    o80Var.f11224c.getClass();
                    o80Var.C = j - SystemClock.elapsedRealtime();
                }
                ScheduledFuture scheduledFuture2 = o80Var.G;
                if (scheduledFuture2 == null || scheduledFuture2.isCancelled()) {
                    o80Var.D = -1L;
                } else {
                    o80Var.G.cancel(false);
                    long j10 = o80Var.f11227f;
                    o80Var.f11224c.getClass();
                    o80Var.D = j10 - SystemClock.elapsedRealtime();
                }
                o80Var.E = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w8.b
    public void m(int i4) {
        fj fjVar = (fj) this.f13881b;
        synchronized (fjVar.f8023c) {
            fjVar.f8026f = null;
            fjVar.f8023c.notifyAll();
        }
    }

    @Override // u7.g
    public void n() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        o80 o80Var = ((yd0) this.f13881b).f14841g;
        synchronized (o80Var) {
            try {
                if (o80Var.E) {
                    if (o80Var.C > 0 && (scheduledFuture2 = o80Var.F) != null && scheduledFuture2.isCancelled()) {
                        o80Var.C1(o80Var.C);
                    }
                    if (o80Var.D > 0 && (scheduledFuture = o80Var.G) != null && scheduledFuture.isCancelled()) {
                        o80Var.D1(o80Var.D);
                    }
                    o80Var.E = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // w8.b
    public void onConnected() {
        fj fjVar = (fj) this.f13881b;
        synchronized (fjVar.f8023c) {
            try {
                ij ijVar = (ij) fjVar.f8024d;
                if (ijVar != null) {
                    fjVar.f8026f = (kj) ijVar.m();
                }
            } catch (DeadObjectException e10) {
                int i4 = z7.z.f37050b;
                a8.m.d("Unable to obtain a cache service instance.", e10);
                ((fj) this.f13881b).o();
            }
            ((fj) this.f13881b).f8023c.notifyAll();
        }
    }

    @Override // c8.e
    public Object onSuccess(Object obj) {
        throw new ClassCastException();
    }

    @Override // com.google.android.gms.internal.ads.xl0
    public void p(q50 q50Var) {
        switch (this.f13880a) {
            case 27:
                zq0 zq0Var = (zq0) this.f13881b;
                synchronized (zq0Var) {
                    zq0Var.f15754d = q50Var.f11931f;
                    q50Var.a();
                    break;
                }
                return;
            default:
                eq0 eq0Var = (eq0) this.f13881b;
                qd0 qd0Var = (qd0) q50Var;
                synchronized (eq0Var) {
                    try {
                        eq0Var.F = qd0Var;
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.I4)).booleanValue()) {
                            qd0Var.f12027u.f11731a = eq0Var.f7697e;
                        }
                        eq0Var.F.a();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }

    public ListenableFuture s(bc0 bc0Var, qp0 qp0Var, c70 c70Var) {
        s20 s20VarF = qp0Var.f((pp0) bc0Var.f6536c);
        tp0 tp0Var = new tp0();
        switch (s20VarF.f12592a) {
            case 0:
                s20VarF.f12594c = tp0Var;
                break;
            default:
                s20VarF.f12594c = tp0Var;
                break;
        }
        c70 c70Var2 = (c70) s20VarF.c();
        this.f13881b = c70Var2;
        c60 c60VarZza = c70Var2.zza();
        kr0 kr0Var = new kr0();
        ga1 ga1VarS = ga1.s(c60VarZza.b());
        bs bsVar = new bs(12, kr0Var, c60VarZza);
        da1 da1Var = da1.f7227a;
        return r41.V(r41.T(ga1VarS, bsVar, da1Var), new pv(kr0Var, 7), da1Var);
    }

    public void t(RemoteException remoteException) {
        ((zq0) this.f13881b).x();
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15010gg)).booleanValue()) {
            u7.k.C.f33314h.d("Preconnect Remote", remoteException);
        }
    }

    @Override // com.google.android.gms.internal.ads.rb
    /* JADX INFO: renamed from: zza */
    public File mo42zza() {
        return (File) this.f13881b;
    }

    @Override // u7.d
    public void zzb() {
        ((i70) ((x20) this.f13881b).A0.zzb()).u();
    }

    @Override // u7.d
    /* JADX INFO: renamed from: zzc */
    public void mo45zzc() {
        x20 x20Var = (x20) this.f13881b;
        ((s70) x20Var.f14401w0.zzb()).c();
        w90 w90Var = (w90) x20Var.C0.zzb();
        synchronized (w90Var) {
            w90Var.v1(o90.C);
        }
    }

    @Override // com.google.android.gms.internal.ads.rp0
    public /* synthetic */ Object zzd() {
        return (c70) this.f13881b;
    }

    public /* synthetic */ vf(int i4, Object obj, Object obj2) {
        this.f13880a = i4;
        this.f13881b = obj2;
    }

    @Override // com.google.android.gms.internal.ads.zi1
    /* JADX INFO: renamed from: zza */
    public /* synthetic */ yj1 mo47zza() {
        AtomicInteger atomicInteger = k00.Q;
        return new jg1((byte[]) this.f13881b);
    }

    public vf(q20 q20Var) {
        this.f13880a = 15;
        this.f13881b = new x30(q20Var.f11847g, q20Var.Y, new j30(q20Var.Z, 22), q20Var.f11836a0, q20Var.f11878x, q20Var.f11876w);
    }

    @Override // com.google.android.gms.internal.ads.ny
    public void zza() {
        switch (this.f13880a) {
            case 11:
                or orVar = (or) this.f13881b;
                z7.z.k("Rejecting reference for JS Engine.");
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.S8)).booleanValue()) {
                    orVar.r("SdkJavascriptFactory.createNewReference.FailureCallback", new IllegalStateException("Unable to create JS engine reference."));
                    return;
                } else {
                    orVar.q();
                    return;
                }
            case 25:
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14994fg)).booleanValue()) {
                    bc0 bc0VarA = ((se0) ((zq0) this.f13881b).f15754d).a();
                    bc0VarA.v(HandleInvocationsFromAdViewer.KEY_ACTION, "ptard");
                    bc0VarA.v("ptard", AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ);
                    bc0VarA.w();
                    return;
                }
                return;
            case 27:
                synchronized (((zq0) this.f13881b)) {
                    break;
                }
                return;
            default:
                eq0 eq0Var = (eq0) this.f13881b;
                synchronized (eq0Var) {
                    eq0Var.F = null;
                    break;
                }
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.ja1
    /* JADX INFO: renamed from: zzb */
    public void mo41zzb(Object obj) {
        switch (this.f13880a) {
            case 16:
                ((c60) this.f13881b).f6806f.n(true);
                return;
            case 20:
                try {
                    u00 u00Var = (u00) ((List) obj).get(0);
                    if (u00Var != null) {
                        fc0 fc0Var = (fc0) this.f13881b;
                        fc0Var.getClass();
                        fc0Var.f7981c.execute(new e10(u00Var, 5));
                        return;
                    }
                    return;
                } catch (ClassCastException | IndexOutOfBoundsException e10) {
                    if (((Boolean) v7.r.f34166e.f34169c.a(yl.F6)).booleanValue()) {
                        u7.k.C.f33314h.d("omid native display exp", e10);
                        return;
                    }
                    return;
                }
            case 22:
                String str = (String) obj;
                synchronized (this) {
                    sf0 sf0Var = (sf0) this.f13881b;
                    sf0Var.f12819c = true;
                    u7.k.C.f33316k.getClass();
                    sf0Var.d("com.google.android.gms.ads.MobileAds", (int) (SystemClock.elapsedRealtime() - sf0Var.f12820d), "", true);
                    sf0Var.f12825i.execute(new ka1(24, this, str));
                    break;
                }
                return;
            default:
                nq0 nq0Var = (nq0) obj;
                if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15231u7)).booleanValue()) {
                    bh0 bh0Var = (bh0) this.f13881b;
                    jq0 jq0Var = (jq0) nq0Var.f10971b.f8822c;
                    di0 di0Var = bh0Var.f6578e;
                    int i4 = jq0Var.f9471f;
                    synchronized (di0Var.f7292g) {
                        di0Var.f7287b = i4;
                        break;
                    }
                    di0 di0Var2 = bh0Var.f6578e;
                    long j = jq0Var.f9472g;
                    synchronized (di0Var2.f7293h) {
                        di0Var2.f7288c = j;
                        break;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vf(Object obj, int i4) {
        this.f13880a = i4;
        this.f13881b = obj;
    }

    public vf(go goVar) {
        this.f13880a = 13;
        this.f13881b = goVar;
        try {
            e9.a aVarZza = goVar.zza();
            if (aVarZza != null) {
            }
        } catch (RemoteException e10) {
            a8.m.d("", e10);
        }
        try {
            ((go) this.f13881b).zzb();
        } catch (RemoteException e11) {
            a8.m.d("", e11);
        }
        try {
            ((go) this.f13881b).zzc();
        } catch (RemoteException e12) {
            a8.m.d("", e12);
        }
        try {
            ((go) this.f13881b).zzd();
        } catch (RemoteException e13) {
            a8.m.d("", e13);
        }
        try {
            ((go) this.f13881b).zze();
        } catch (RemoteException e14) {
            a8.m.d("", e14);
        }
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14966e5)).booleanValue()) {
            try {
                ((go) this.f13881b).zzf();
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.oy, com.google.android.gms.internal.ads.f90
    /* JADX INFO: renamed from: zza */
    public void mo38zza(Object obj) {
        switch (this.f13880a) {
            case 10:
                qr qrVar = (qr) this.f13881b;
                qrVar.getClass();
                u00 u00Var = ((fr) obj).f8076a;
                if (u00Var == null || u00Var.V()) {
                    qrVar.f12160g = 1;
                }
                break;
            case 17:
                r70 r70Var = (r70) obj;
                String message = ((ia0) this.f13881b).getMessage();
                if (message == null) {
                    message = "Internal show error.";
                }
                r70Var.e(s80.M(12, message, null));
                break;
            default:
                ((k80) obj).b((v7.f3) this.f13881b);
                break;
        }
    }

    public vf(pr prVar, or orVar) {
        this.f13880a = 11;
        this.f13881b = orVar;
        Objects.requireNonNull(prVar);
    }

    public vf(ut utVar, mt mtVar, ps psVar) {
        this.f13880a = 12;
        this.f13881b = mtVar;
    }

    public vf(sf0 sf0Var) {
        this.f13880a = 22;
        Objects.requireNonNull(sf0Var);
        this.f13881b = sf0Var;
    }

    @Override // u7.d
    public void l(View view) {
    }

    public vf(zq0 zq0Var) {
        this.f13880a = 27;
        Objects.requireNonNull(zq0Var);
        this.f13881b = zq0Var;
    }
}

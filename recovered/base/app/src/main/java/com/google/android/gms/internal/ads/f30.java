package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.IOException;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f30 extends v7.f1 {
    public final kx C;
    public final ie0 D;
    public final gg0 E;
    public final pv0 F;
    public final rs0 G;
    public final zq0 H;
    public final k60 I;
    public final se0 J;
    public final sg0 K;
    public boolean L = false;
    public final Long M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a8.a f7844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ge0 f7845c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xi0 f7846d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final jl0 f7847e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final sf0 f7848f;

    public f30(Context context, a8.a aVar, ge0 ge0Var, xi0 xi0Var, jl0 jl0Var, sf0 sf0Var, kx kxVar, ie0 ie0Var, gg0 gg0Var, pv0 pv0Var, rs0 rs0Var, zq0 zq0Var, k60 k60Var, se0 se0Var, sg0 sg0Var) {
        this.f7843a = context;
        this.f7844b = aVar;
        this.f7845c = ge0Var;
        this.f7846d = xi0Var;
        this.f7847e = jl0Var;
        this.f7848f = sf0Var;
        this.C = kxVar;
        this.D = ie0Var;
        this.E = gg0Var;
        this.F = pv0Var;
        this.G = rs0Var;
        this.H = zq0Var;
        this.I = k60Var;
        this.J = se0Var;
        this.K = sg0Var;
        u7.k.C.f33316k.getClass();
        this.M = Long.valueOf(SystemClock.elapsedRealtime());
    }

    @Override // v7.g1
    public final void A(String str) {
        this.f7847e.b(str);
    }

    @Override // v7.g1
    public final synchronized void F(boolean z2) {
        z7.a aVar = u7.k.C.f33315i;
        synchronized (aVar) {
            aVar.f36937a = z2;
        }
    }

    @Override // v7.g1
    public final synchronized void M0(float f10) {
        z7.a aVar = u7.k.C.f33315i;
        synchronized (aVar) {
            aVar.f36938b = f10;
        }
    }

    @Override // v7.g1
    public final void S2(v7.o1 o1Var) {
        this.E.e(o1Var, fg0.f8003b);
    }

    @Override // v7.g1
    public final void U3(v7.w2 w2Var) {
        kx kxVar = this.C;
        Context context = this.f7843a;
        kxVar.getClass();
        hx hxVarM = hx.m(context);
        ex exVar = (ex) ((mt1) hxVarM.f8823d).zzb();
        ((b9.a) hxVarM.f8821b).getClass();
        exVar.a(-1, System.currentTimeMillis());
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15042j1)).booleanValue() && kxVar.a(context) && kx.g(context)) {
            synchronized (kxVar.j) {
            }
        }
    }

    @Override // v7.g1
    public final synchronized void X2(String str) {
        Context context = this.f7843a;
        yl.a(context);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15031i5)).booleanValue()) {
                u7.k.C.f33317l.g(context, this.f7844b, true, null, str, null, null, this.G, null, null, this.E.f());
            }
        }
    }

    @Override // v7.g1
    public final void Y1(ks ksVar) {
        this.H.u(ksVar);
    }

    @Override // v7.g1
    public final List a() {
        return this.f7848f.b();
    }

    @Override // v7.g1
    public final void f0(boolean z2) throws RemoteException {
        try {
            ry0.h(this.f7843a).m(z2);
        } catch (IOException e10) {
            throw new RemoteException(e10.getMessage());
        }
    }

    @Override // v7.g1
    public final void f4(rq rqVar) {
        sf0 sf0Var = this.f7848f;
        sf0Var.getClass();
        sf0Var.f12821e.f10714a.a(new ka1(25, sf0Var, rqVar), sf0Var.j);
    }

    @Override // v7.g1
    public final void i3(e9.a aVar, String str) {
        String strM;
        pa.k0 k0Var;
        Context context = this.f7843a;
        yl.a(context);
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15148p5)).booleanValue()) {
            try {
                z7.d0 d0Var = u7.k.C.f33309c;
                strM = z7.d0.M(context);
            } catch (RemoteException | RuntimeException e10) {
                u7.k.C.f33314h.d("NonagonMobileAdsSettingManager_AppId", e10);
                strM = "";
            }
        } else {
            strM = "";
        }
        boolean z2 = true;
        String str2 = true == TextUtils.isEmpty(strM) ? str : strM;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        ul ulVar = yl.f15031i5;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        boolean zBooleanValue = ((Boolean) wlVar.a(ulVar)).booleanValue();
        ul ulVar2 = yl.L1;
        boolean zBooleanValue2 = zBooleanValue | ((Boolean) wlVar2.a(ulVar2)).booleanValue();
        if (((Boolean) wlVar2.a(ulVar2)).booleanValue()) {
            k0Var = new pa.k0(15, this, (Runnable) e9.b.G1(aVar));
        } else {
            k0Var = null;
            z2 = zBooleanValue2;
        }
        pa.k0 k0Var2 = k0Var;
        if (z2) {
            u7.k.C.f33317l.g(this.f7843a, this.f7844b, true, null, str2, null, k0Var2, this.G, this.J, this.M, this.E.f());
        }
    }

    @Override // v7.g1
    public final void j2(e9.a aVar, String str) {
        if (aVar == null) {
            int i4 = z7.z.f37050b;
            a8.m.c("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) e9.b.G1(aVar);
        if (context == null) {
            int i10 = z7.z.f37050b;
            a8.m.c("Context is null. Failed to open debug menu.");
        } else {
            z7.g gVar = new z7.g(context);
            gVar.f37002d = str;
            gVar.f37003e = this.f7844b.f274a;
            gVar.b();
        }
    }

    @Override // v7.g1
    public final void y(String str) {
        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f14954db)).booleanValue()) {
            u7.k.C.f33314h.f7770g = str;
        }
    }

    @Override // v7.g1
    public final synchronized void z() {
        ul ulVar = yl.f15146p3;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            hx hxVar = u7.k.C.f33323r;
            synchronized (hxVar.f8821b) {
                try {
                    xr xrVar = (xr) hxVar.f8823d;
                    if (xrVar != null) {
                        qr qrVar = xrVar.f14629a;
                        pr prVar = qrVar.f12159f;
                        if (prVar != null) {
                            prVar.u();
                            qrVar.f12159f = null;
                        }
                        hxVar.f8823d = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (((Boolean) rVar.f34169c.a(yl.f15162q3)).booleanValue()) {
                v7.p.f34156g.f34159c = true;
            }
        }
    }

    @Override // v7.g1
    public final synchronized void zze() {
        if (this.L) {
            int i4 = z7.z.f37050b;
            a8.m.f("Mobile ads is initialized already.");
            return;
        }
        ul ulVar = yl.f15162q3;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            v7.p.a();
        }
        Context context = this.f7843a;
        yl.a(context);
        a8.a aVar = this.f7844b;
        se0 se0Var = this.J;
        u7.k kVar = u7.k.C;
        kVar.f33314h.b(context, aVar, se0Var);
        this.I.b();
        kVar.j.c(context);
        final int i10 = 1;
        this.L = true;
        this.f7848f.a();
        jl0 jl0Var = this.f7847e;
        jl0Var.getClass();
        z7.b0 b0VarG = kVar.f33314h.g();
        final int i11 = 2;
        b0VarG.f36947c.add(new il0(jl0Var, 2));
        final int i12 = 0;
        jl0Var.f9426f.execute(new il0(jl0Var, 0));
        if (((Boolean) rVar.f34169c.a(yl.f15063k5)).booleanValue()) {
            ie0 ie0Var = this.D;
            if (!ie0Var.f9029f.getAndSet(true)) {
                z7.b0 b0VarG2 = kVar.f33314h.g();
                b0VarG2.f36947c.add(new he0(ie0Var, 0));
            }
            ie0Var.f9026c.execute(new he0(ie0Var, 2));
        }
        this.E.a();
        if (((Boolean) rVar.f34169c.a(yl.Ra)).booleanValue()) {
            final int i13 = 3;
            ky.f9963a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.e30

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f30 f7533b;

                {
                    this.f7533b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String strA;
                    sn snVar;
                    boolean z2;
                    String str;
                    switch (i13) {
                        case 0:
                            hf1.h(this.f7533b.f7843a, true);
                            return;
                        case 1:
                            f30 f30Var = this.f7533b;
                            hm hmVar = u7.k.C.f33319n;
                            Context context2 = f30Var.f7843a;
                            se0 se0Var2 = f30Var.J;
                            if (hmVar.f8685b.getAndSet(true)) {
                                return;
                            }
                            hmVar.f8686c = context2;
                            hmVar.f8687d = se0Var2;
                            if (hmVar.f8689f != null || context2 == null || (strA = p.g.a(context2)) == null || strA.equals(context2.getPackageName())) {
                                return;
                            }
                            hmVar.f29539a = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(strA)) {
                                intent.setPackage(strA);
                            }
                            context2.bindService(intent, hmVar, 33);
                            return;
                        case 2:
                            f30 f30Var2 = this.f7533b;
                            f30Var2.getClass();
                            fv fvVar = new fv("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            pv0 pv0Var = f30Var2.F;
                            pv0Var.getClass();
                            try {
                                try {
                                    IBinder iBinderB = cf.th.S(pv0Var.f11753a).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (iBinderB == null) {
                                        snVar = null;
                                    } else {
                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        snVar = iInterfaceQueryLocalInterface instanceof sn ? (sn) iInterfaceQueryLocalInterface : new sn(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                    }
                                    Parcel parcelG1 = snVar.g1();
                                    vh.e(parcelG1, fvVar);
                                    snVar.G1(parcelG1, 1);
                                    return;
                                } catch (Exception e10) {
                                    throw new a8.n(e10);
                                }
                            } catch (a8.n e11) {
                                a8.m.f("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e11.getMessage())));
                                return;
                            } catch (RemoteException e12) {
                                a8.m.f("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e12.getMessage())));
                                return;
                            }
                        default:
                            f30 f30Var3 = this.f7533b;
                            u7.k kVar2 = u7.k.C;
                            z7.b0 b0VarG3 = kVar2.f33314h.g();
                            b0VarG3.i();
                            synchronized (b0VarG3.f36945a) {
                                z2 = b0VarG3.f36968y;
                                break;
                            }
                            if (z2) {
                                z7.b0 b0VarG4 = kVar2.f33314h.g();
                                b0VarG4.i();
                                synchronized (b0VarG4.f36945a) {
                                    str = b0VarG4.f36969z;
                                    break;
                                }
                                if (kVar2.f33320o.b(f30Var3.f7843a, str, f30Var3.f7844b.f274a)) {
                                    return;
                                }
                                kVar2.f33314h.g().e(false);
                                kVar2.f33314h.g().f("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) rVar.f34169c.a(yl.Kc)).booleanValue()) {
            ky.f9963a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.e30

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f30 f7533b;

                {
                    this.f7533b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String strA;
                    sn snVar;
                    boolean z2;
                    String str;
                    switch (i11) {
                        case 0:
                            hf1.h(this.f7533b.f7843a, true);
                            return;
                        case 1:
                            f30 f30Var = this.f7533b;
                            hm hmVar = u7.k.C.f33319n;
                            Context context2 = f30Var.f7843a;
                            se0 se0Var2 = f30Var.J;
                            if (hmVar.f8685b.getAndSet(true)) {
                                return;
                            }
                            hmVar.f8686c = context2;
                            hmVar.f8687d = se0Var2;
                            if (hmVar.f8689f != null || context2 == null || (strA = p.g.a(context2)) == null || strA.equals(context2.getPackageName())) {
                                return;
                            }
                            hmVar.f29539a = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(strA)) {
                                intent.setPackage(strA);
                            }
                            context2.bindService(intent, hmVar, 33);
                            return;
                        case 2:
                            f30 f30Var2 = this.f7533b;
                            f30Var2.getClass();
                            fv fvVar = new fv("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            pv0 pv0Var = f30Var2.F;
                            pv0Var.getClass();
                            try {
                                try {
                                    IBinder iBinderB = cf.th.S(pv0Var.f11753a).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (iBinderB == null) {
                                        snVar = null;
                                    } else {
                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        snVar = iInterfaceQueryLocalInterface instanceof sn ? (sn) iInterfaceQueryLocalInterface : new sn(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                    }
                                    Parcel parcelG1 = snVar.g1();
                                    vh.e(parcelG1, fvVar);
                                    snVar.G1(parcelG1, 1);
                                    return;
                                } catch (Exception e10) {
                                    throw new a8.n(e10);
                                }
                            } catch (a8.n e11) {
                                a8.m.f("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e11.getMessage())));
                                return;
                            } catch (RemoteException e12) {
                                a8.m.f("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e12.getMessage())));
                                return;
                            }
                        default:
                            f30 f30Var3 = this.f7533b;
                            u7.k kVar2 = u7.k.C;
                            z7.b0 b0VarG3 = kVar2.f33314h.g();
                            b0VarG3.i();
                            synchronized (b0VarG3.f36945a) {
                                z2 = b0VarG3.f36968y;
                                break;
                            }
                            if (z2) {
                                z7.b0 b0VarG4 = kVar2.f33314h.g();
                                b0VarG4.i();
                                synchronized (b0VarG4.f36945a) {
                                    str = b0VarG4.f36969z;
                                    break;
                                }
                                if (kVar2.f33320o.b(f30Var3.f7843a, str, f30Var3.f7844b.f274a)) {
                                    return;
                                }
                                kVar2.f33314h.g().e(false);
                                kVar2.f33314h.g().f("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) rVar.f34169c.a(yl.f14983f4)).booleanValue()) {
            ky.f9963a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.e30

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ f30 f7533b;

                {
                    this.f7533b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    String strA;
                    sn snVar;
                    boolean z2;
                    String str;
                    switch (i12) {
                        case 0:
                            hf1.h(this.f7533b.f7843a, true);
                            return;
                        case 1:
                            f30 f30Var = this.f7533b;
                            hm hmVar = u7.k.C.f33319n;
                            Context context2 = f30Var.f7843a;
                            se0 se0Var2 = f30Var.J;
                            if (hmVar.f8685b.getAndSet(true)) {
                                return;
                            }
                            hmVar.f8686c = context2;
                            hmVar.f8687d = se0Var2;
                            if (hmVar.f8689f != null || context2 == null || (strA = p.g.a(context2)) == null || strA.equals(context2.getPackageName())) {
                                return;
                            }
                            hmVar.f29539a = context2.getApplicationContext();
                            Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                            if (!TextUtils.isEmpty(strA)) {
                                intent.setPackage(strA);
                            }
                            context2.bindService(intent, hmVar, 33);
                            return;
                        case 2:
                            f30 f30Var2 = this.f7533b;
                            f30Var2.getClass();
                            fv fvVar = new fv("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                            pv0 pv0Var = f30Var2.F;
                            pv0Var.getClass();
                            try {
                                try {
                                    IBinder iBinderB = cf.th.S(pv0Var.f11753a).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                    if (iBinderB == null) {
                                        snVar = null;
                                    } else {
                                        IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                        snVar = iInterfaceQueryLocalInterface instanceof sn ? (sn) iInterfaceQueryLocalInterface : new sn(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                    }
                                    Parcel parcelG1 = snVar.g1();
                                    vh.e(parcelG1, fvVar);
                                    snVar.G1(parcelG1, 1);
                                    return;
                                } catch (Exception e10) {
                                    throw new a8.n(e10);
                                }
                            } catch (a8.n e11) {
                                a8.m.f("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e11.getMessage())));
                                return;
                            } catch (RemoteException e12) {
                                a8.m.f("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e12.getMessage())));
                                return;
                            }
                        default:
                            f30 f30Var3 = this.f7533b;
                            u7.k kVar2 = u7.k.C;
                            z7.b0 b0VarG3 = kVar2.f33314h.g();
                            b0VarG3.i();
                            synchronized (b0VarG3.f36945a) {
                                z2 = b0VarG3.f36968y;
                                break;
                            }
                            if (z2) {
                                z7.b0 b0VarG4 = kVar2.f33314h.g();
                                b0VarG4.i();
                                synchronized (b0VarG4.f36945a) {
                                    str = b0VarG4.f36969z;
                                    break;
                                }
                                if (kVar2.f33320o.b(f30Var3.f7843a, str, f30Var3.f7844b.f274a)) {
                                    return;
                                }
                                kVar2.f33314h.g().e(false);
                                kVar2.f33314h.g().f("");
                                return;
                            }
                            return;
                    }
                }
            });
        }
        if (((Boolean) rVar.f34169c.a(yl.P5)).booleanValue()) {
            if (((Boolean) rVar.f34169c.a(yl.Q5)).booleanValue()) {
                ky.f9963a.execute(new Runnable(this) { // from class: com.google.android.gms.internal.ads.e30

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final /* synthetic */ f30 f7533b;

                    {
                        this.f7533b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strA;
                        sn snVar;
                        boolean z2;
                        String str;
                        switch (i10) {
                            case 0:
                                hf1.h(this.f7533b.f7843a, true);
                                return;
                            case 1:
                                f30 f30Var = this.f7533b;
                                hm hmVar = u7.k.C.f33319n;
                                Context context2 = f30Var.f7843a;
                                se0 se0Var2 = f30Var.J;
                                if (hmVar.f8685b.getAndSet(true)) {
                                    return;
                                }
                                hmVar.f8686c = context2;
                                hmVar.f8687d = se0Var2;
                                if (hmVar.f8689f != null || context2 == null || (strA = p.g.a(context2)) == null || strA.equals(context2.getPackageName())) {
                                    return;
                                }
                                hmVar.f29539a = context2.getApplicationContext();
                                Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                                if (!TextUtils.isEmpty(strA)) {
                                    intent.setPackage(strA);
                                }
                                context2.bindService(intent, hmVar, 33);
                                return;
                            case 2:
                                f30 f30Var2 = this.f7533b;
                                f30Var2.getClass();
                                fv fvVar = new fv("com.google.android.gms.ads.internal.report.IDynamiteErrorEventListener");
                                pv0 pv0Var = f30Var2.F;
                                pv0Var.getClass();
                                try {
                                    try {
                                        IBinder iBinderB = cf.th.S(pv0Var.f11753a).b("com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy");
                                        if (iBinderB == null) {
                                            snVar = null;
                                        } else {
                                            IInterface iInterfaceQueryLocalInterface = iBinderB.queryLocalInterface("com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy");
                                            snVar = iInterfaceQueryLocalInterface instanceof sn ? (sn) iInterfaceQueryLocalInterface : new sn(iBinderB, "com.google.android.gms.ads.internal.flags.IFlagRetrieverSupplierProxy", 0);
                                        }
                                        Parcel parcelG1 = snVar.g1();
                                        vh.e(parcelG1, fvVar);
                                        snVar.G1(parcelG1, 1);
                                        return;
                                    } catch (Exception e10) {
                                        throw new a8.n(e10);
                                    }
                                } catch (a8.n e11) {
                                    a8.m.f("Could not load com.google.android.gms.ads.flags.FlagRetrieverSupplierProxy:".concat(String.valueOf(e11.getMessage())));
                                    return;
                                } catch (RemoteException e12) {
                                    a8.m.f("Error calling setFlagsAccessedBeforeInitializedListener: ".concat(String.valueOf(e12.getMessage())));
                                    return;
                                }
                            default:
                                f30 f30Var3 = this.f7533b;
                                u7.k kVar2 = u7.k.C;
                                z7.b0 b0VarG3 = kVar2.f33314h.g();
                                b0VarG3.i();
                                synchronized (b0VarG3.f36945a) {
                                    z2 = b0VarG3.f36968y;
                                    break;
                                }
                                if (z2) {
                                    z7.b0 b0VarG4 = kVar2.f33314h.g();
                                    b0VarG4.i();
                                    synchronized (b0VarG4.f36945a) {
                                        str = b0VarG4.f36969z;
                                        break;
                                    }
                                    if (kVar2.f33320o.b(f30Var3.f7843a, str, f30Var3.f7844b.f274a)) {
                                        return;
                                    }
                                    kVar2.f33314h.g().e(false);
                                    kVar2.f33314h.g().f("");
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
        if (((Boolean) rVar.f34169c.a(yl.f14967e6)).booleanValue()) {
            sg0 sg0Var = this.K;
            jy jyVar = ky.f9968f;
            Objects.requireNonNull(sg0Var);
            jyVar.execute(new g(sg0Var, 29));
        }
    }

    @Override // v7.g1
    public final synchronized float zzk() {
        return u7.k.C.f33315i.a();
    }

    @Override // v7.g1
    public final synchronized boolean zzl() {
        boolean z2;
        z7.a aVar = u7.k.C.f33315i;
        synchronized (aVar) {
            z2 = aVar.f36937a;
        }
        return z2;
    }

    @Override // v7.g1
    public final String zzm() {
        return this.f7844b.f274a;
    }

    @Override // v7.g1
    public final void zzs() {
        this.f7848f.f12832q = false;
    }
}

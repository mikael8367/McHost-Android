package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import cf.nh;
import com.google.android.gms.internal.ads.ew1;
import com.google.android.gms.internal.play_billing.a4;
import com.google.android.gms.internal.play_billing.b4;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.d4;
import com.google.android.gms.internal.play_billing.e4;
import com.google.android.gms.internal.play_billing.s4;
import com.google.android.gms.internal.play_billing.t4;
import com.google.android.gms.internal.play_billing.u4;
import com.google.android.gms.internal.play_billing.v4;
import com.google.android.gms.internal.play_billing.w3;
import com.google.android.gms.internal.play_billing.w4;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.y3;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BillingClientStateListener f5773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ew1 f5774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ew1 f5775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f5777e;

    public e(a aVar, BillingClientStateListener billingClientStateListener, int i4) {
        this.f5777e = aVar;
        nh nhVar = aVar.K;
        this.f5774b = new ew1(nhVar);
        this.f5775c = new ew1(nhVar);
        this.f5773a = billingClientStateListener;
        this.f5776d = i4;
    }

    public final Long a(boolean z2) {
        try {
            if (z2) {
                synchronized (this.f5777e.f5742a) {
                    try {
                        ew1 ew1Var = this.f5774b;
                        if (!ew1Var.f7752b) {
                            return null;
                        }
                        long jO = ((nh) ew1Var.f7755e).o();
                        if (!ew1Var.f7752b) {
                            throw new IllegalStateException("This stopwatch is already stopped.");
                        }
                        ew1Var.f7752b = false;
                        long j = (jO - ew1Var.f7754d) + ew1Var.f7753c;
                        ew1Var.f7753c = j;
                        return Long.valueOf(TimeUnit.MILLISECONDS.convert(j, TimeUnit.NANOSECONDS));
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            synchronized (this.f5777e.f5742a) {
                try {
                    ew1 ew1Var2 = this.f5775c;
                    if (!ew1Var2.f7752b) {
                        return null;
                    }
                    long jO2 = ((nh) ew1Var2.f7755e).o();
                    if (!ew1Var2.f7752b) {
                        throw new IllegalStateException("This stopwatch is already stopped.");
                    }
                    ew1Var2.f7752b = false;
                    long j10 = (jO2 - ew1Var2.f7754d) + ew1Var2.f7753c;
                    ew1Var2.f7753c = j10;
                    return Long.valueOf(TimeUnit.MILLISECONDS.convert(j10, TimeUnit.NANOSECONDS));
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            x.i("BillingClient", "Exception getting connection establishment duration.", th4);
            return null;
        }
        x.i("BillingClient", "Exception getting connection establishment duration.", th4);
        return null;
    }

    public final void b(BillingResult billingResult, c4 c4Var, String str, boolean z2) {
        try {
            b4 b4VarR = d4.r();
            b4VarR.g(billingResult.getResponseCode());
            String debugMessage = billingResult.getDebugMessage();
            b4VarR.d();
            d4.t((d4) b4VarR.f17894b, debugMessage);
            b4VarR.f(c4Var);
            b4VarR.d();
            d4.u((d4) b4VarR.f17894b);
            if (str != null) {
                b4VarR.d();
                d4.s((d4) b4VarR.f17894b, str);
            }
            Long lA = a(z2);
            a aVar = this.f5777e;
            if (!z2) {
                s4 s4VarQ = t4.q();
                s4VarQ.d();
                t4.r((t4) s4VarQ.f17894b, (d4) b4VarR.b());
                if (lA != null) {
                    long jLongValue = lA.longValue();
                    s4VarQ.d();
                    t4.s((t4) s4VarQ.f17894b, jLongValue);
                }
                aVar.f5749h.t((t4) s4VarQ.b());
                return;
            }
            v4 v4VarQ = w4.q();
            int i4 = this.f5776d;
            v4VarQ.f(i4 > 0);
            v4VarQ.g(i4);
            v4VarQ.d();
            w4.u((w4) v4VarQ.f17894b);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                v4VarQ.d();
                w4.t((w4) v4VarQ.f17894b, jLongValue2);
            }
            w3 w3VarT = x3.t();
            w3VarT.f(b4VarR);
            w3VarT.h(6);
            w3VarT.g(v4VarQ);
            aVar.z((x3) w3VarT.b());
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void c(BillingResult billingResult) {
        a aVar = this.f5777e;
        synchronized (aVar.f5742a) {
            try {
                if (aVar.f5743b == 3) {
                    return;
                }
                try {
                    this.f5773a.onBillingSetupFinished(billingResult);
                } catch (Throwable th2) {
                    x.i("BillingClient", "Exception while calling onBillingSetupFinished.", th2);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        boolean z2;
        boolean z8;
        x.h("BillingClient", "Billing service died.");
        try {
            a aVar = this.f5777e;
            synchronized (aVar.f5742a) {
                z2 = true;
                z8 = aVar.f5743b == 1;
            }
            if (z8) {
                v vVar = aVar.f5749h;
                w3 w3VarT = x3.t();
                w3VarT.h(6);
                b4 b4VarR = d4.r();
                b4VarR.f(c4.BINDING_DIED);
                w3VarT.f(b4VarR);
                v4 v4VarQ = w4.q();
                int i4 = this.f5776d;
                if (i4 <= 0) {
                    z2 = false;
                }
                v4VarQ.f(z2);
                v4VarQ.g(i4);
                w3VarT.g(v4VarQ);
                vVar.m((x3) w3VarT.b());
            } else {
                aVar.f5749h.s(e4.q());
            }
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
        a aVar2 = this.f5777e;
        synchronized (aVar2.f5742a) {
            if (aVar2.f5743b != 3 && aVar2.f5743b != 0) {
                aVar2.C(0);
                aVar2.E();
                try {
                    this.f5773a.onBillingServiceDisconnected();
                } catch (Throwable th3) {
                    x.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.g eVar;
        x.g("BillingClient", "Billing service connected.");
        a aVar = this.f5777e;
        synchronized (aVar.f5742a) {
            try {
                if (aVar.f5743b == 3) {
                    return;
                }
                int i4 = com.google.android.gms.internal.play_billing.f.f17987b;
                if (iBinder == null) {
                    eVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.vending.billing.IInAppBillingService");
                    eVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.play_billing.g ? (com.google.android.gms.internal.play_billing.g) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.play_billing.e(iBinder, "com.android.vending.billing.IInAppBillingService", 2);
                }
                aVar.f5750i = eVar;
                if (a.b(new Callable() { // from class: com.android.billingclient.api.zzbu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundle;
                        com.google.android.gms.internal.play_billing.g gVar;
                        c4 c4Var;
                        e eVar2 = this.zza;
                        a aVar2 = eVar2.f5777e;
                        synchronized (aVar2.f5742a) {
                            try {
                                if (aVar2.f5743b == 3) {
                                    return null;
                                }
                                boolean z2 = true;
                                boolean z8 = aVar2.f5743b == 1;
                                if (TextUtils.isEmpty(null)) {
                                    bundle = null;
                                } else {
                                    bundle = new Bundle();
                                    bundle.putString("accountName", null);
                                    x.b(aVar2.J.longValue(), bundle, aVar2.f5744c, aVar2.f5745d);
                                }
                                c4 c4Var2 = c4.REASON_UNSPECIFIED;
                                synchronized (aVar2.f5742a) {
                                    gVar = aVar2.f5750i;
                                }
                                if (gVar == null) {
                                    a aVar3 = eVar2.f5777e;
                                    aVar3.C(0);
                                    int i10 = eVar2.f5776d;
                                    c4 c4Var3 = c4.SERVICE_RESET_TO_NULL;
                                    BillingResult billingResult = m.j;
                                    aVar3.B(i10, billingResult, c4Var3);
                                    eVar2.c(billingResult);
                                    return null;
                                }
                                a aVar4 = eVar2.f5777e;
                                String packageName = aVar4.f5748g.getPackageName();
                                int iI4 = 3;
                                int i11 = 27;
                                while (true) {
                                    if (i11 < 3) {
                                        i11 = 0;
                                        break;
                                    }
                                    try {
                                        x.g("BillingClient", "trying subs apiVersion: " + i11);
                                        if (bundle == null) {
                                            com.google.android.gms.internal.play_billing.e eVar3 = (com.google.android.gms.internal.play_billing.e) gVar;
                                            Parcel parcelN2 = eVar3.n2();
                                            parcelN2.writeInt(i11);
                                            parcelN2.writeString(packageName);
                                            parcelN2.writeString("subs");
                                            Parcel parcelT2 = eVar3.t2(parcelN2, 1);
                                            iI4 = parcelT2.readInt();
                                            parcelT2.recycle();
                                        } else {
                                            iI4 = ((com.google.android.gms.internal.play_billing.e) gVar).i4(i11, packageName, "subs", bundle);
                                        }
                                        if (iI4 == 0) {
                                            x.g("BillingClient", "highestLevelSupportedForSubs: " + i11);
                                            break;
                                        }
                                        i11--;
                                    } catch (Exception e10) {
                                        x.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e10);
                                        boolean z10 = e10 instanceof DeadObjectException;
                                        if (z10) {
                                            c4Var = c4.IS_BILLING_SUPPORTED_DEAD_OBJECT_EXCEPTION;
                                        } else if (e10 instanceof RemoteException) {
                                            c4Var = c4.IS_BILLING_SUPPORTED_REMOTE_EXCEPTION;
                                        } else {
                                            c4Var = e10 instanceof SecurityException ? c4.IS_BILLING_SUPPORTED_SECURITY_EXCEPTION : c4.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION;
                                        }
                                        String strZza = c4Var.equals(c4.IS_BILLING_SUPPORTED_SERVICE_CALL_EXCEPTION) ? zzcy.zza(e10) : null;
                                        eVar2.f5777e.C(0);
                                        eVar2.b(z10 ? m.j : m.f5798h, c4Var, strZza, z8);
                                        eVar2.c(z10 ? m.j : m.f5798h);
                                    }
                                }
                                aVar4.f5752l = i11 >= 5;
                                aVar4.f5751k = i11 >= 3;
                                if (i11 < 3) {
                                    c4Var2 = c4.SUBSCRIPTIONS_NOT_SUPPORTED;
                                    x.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                }
                                for (int i12 = 27; i12 >= 3; i12--) {
                                    x.g("BillingClient", "trying inapp apiVersion: " + i12);
                                    if (bundle == null) {
                                        com.google.android.gms.internal.play_billing.e eVar4 = (com.google.android.gms.internal.play_billing.e) gVar;
                                        Parcel parcelN3 = eVar4.n2();
                                        parcelN3.writeInt(i12);
                                        parcelN3.writeString(packageName);
                                        parcelN3.writeString("inapp");
                                        Parcel parcelT3 = eVar4.t2(parcelN3, 1);
                                        int i13 = parcelT3.readInt();
                                        parcelT3.recycle();
                                        iI4 = i13;
                                    } else {
                                        iI4 = ((com.google.android.gms.internal.play_billing.e) gVar).i4(i12, packageName, "inapp", bundle);
                                    }
                                    if (iI4 == 0) {
                                        aVar4.f5753m = i12;
                                        x.g("BillingClient", "mHighestLevelSupportedForInApp: " + i12);
                                        break;
                                    }
                                }
                                a.q(aVar4, aVar4.f5753m);
                                if (aVar4.f5753m < 3) {
                                    c4Var2 = c4.ONE_TIME_PRODUCT_NOT_SUPPORTED;
                                    x.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                }
                                a.r(aVar4, iI4);
                                if (iI4 != 0) {
                                    BillingResult billingResult2 = m.f5792b;
                                    eVar2.b(billingResult2, c4Var2, null, z8);
                                    eVar2.c(billingResult2);
                                    return null;
                                }
                                try {
                                    Long lA = eVar2.a(z8);
                                    if (z8) {
                                        y3 y3VarR = a4.r();
                                        y3VarR.d();
                                        a4.q((a4) y3VarR.f17894b, 6);
                                        v4 v4VarQ = w4.q();
                                        int i14 = eVar2.f5776d;
                                        if (i14 <= 0) {
                                            z2 = false;
                                        }
                                        v4VarQ.f(z2);
                                        v4VarQ.g(i14);
                                        v4VarQ.d();
                                        w4.u((w4) v4VarQ.f17894b);
                                        if (lA != null) {
                                            long jLongValue = lA.longValue();
                                            v4VarQ.d();
                                            w4.t((w4) v4VarQ.f17894b, jLongValue);
                                        }
                                        a aVar5 = eVar2.f5777e;
                                        y3VarR.d();
                                        a4.w((a4) y3VarR.f17894b, (w4) v4VarQ.b());
                                        aVar5.A((a4) y3VarR.b());
                                    } else {
                                        s4 s4VarQ = t4.q();
                                        b4 b4VarR = d4.r();
                                        b4VarR.g(0);
                                        b4VarR.d();
                                        d4.u((d4) b4VarR.f17894b);
                                        s4VarQ.d();
                                        t4.r((t4) s4VarQ.f17894b, (d4) b4VarR.b());
                                        if (lA != null) {
                                            long jLongValue2 = lA.longValue();
                                            s4VarQ.d();
                                            t4.s((t4) s4VarQ.f17894b, jLongValue2);
                                        }
                                        eVar2.f5777e.f5749h.t((t4) s4VarQ.b());
                                    }
                                } catch (Throwable th2) {
                                    x.i("BillingClient", "Unable to log.", th2);
                                }
                                eVar2.c(m.f5799i);
                                return null;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbv
                    @Override // java.lang.Runnable
                    public final void run() {
                        e eVar2 = this.zza;
                        a aVar2 = eVar2.f5777e;
                        aVar2.C(0);
                        BillingResult billingResult = m.f5800k;
                        aVar2.B(eVar2.f5776d, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                        eVar2.c(billingResult);
                    }
                }, aVar.s(), aVar.a()) == null) {
                    int i10 = this.f5776d;
                    BillingResult billingResultV = aVar.v();
                    aVar.B(i10, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
                    c(billingResultV);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        boolean z2;
        boolean z8;
        x.h("BillingClient", "Billing service disconnected.");
        try {
            a aVar = this.f5777e;
            synchronized (aVar.f5742a) {
                z2 = true;
                z8 = aVar.f5743b == 1;
            }
            if (z8) {
                v vVar = aVar.f5749h;
                w3 w3VarT = x3.t();
                w3VarT.h(6);
                b4 b4VarR = d4.r();
                b4VarR.f(c4.SERVICE_DISCONNECTED);
                w3VarT.f(b4VarR);
                v4 v4VarQ = w4.q();
                int i4 = this.f5776d;
                if (i4 <= 0) {
                    z2 = false;
                }
                v4VarQ.f(z2);
                v4VarQ.g(i4);
                w3VarT.g(v4VarQ);
                vVar.m((x3) w3VarT.b());
            } else {
                aVar.f5749h.u(u4.q());
            }
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
        a aVar2 = this.f5777e;
        synchronized (aVar2.f5742a) {
            try {
                ew1 ew1Var = this.f5775c;
                ew1Var.f7753c = 0L;
                ew1Var.f7752b = false;
                ew1Var.c();
                if (aVar2.f5743b == 3) {
                    return;
                }
                aVar2.C(0);
                try {
                    this.f5773a.onBillingServiceDisconnected();
                } catch (Throwable th3) {
                    x.i("BillingClient", "Exception while calling onBillingServiceDisconnected.", th3);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}

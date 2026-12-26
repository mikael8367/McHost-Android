package com.android.billingclient.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Parcel;
import com.google.android.gms.internal.play_billing.a4;
import com.google.android.gms.internal.play_billing.a5;
import com.google.android.gms.internal.play_billing.b5;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.i4;
import com.google.android.gms.internal.play_billing.t0;
import com.google.android.gms.internal.play_billing.u0;
import com.google.android.gms.internal.play_billing.v0;
import com.google.android.gms.internal.play_billing.w0;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.internal.play_billing.x0;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends a {
    public final Context L;
    public volatile int M;
    public volatile com.google.android.gms.internal.play_billing.l N;
    public volatile k O;
    public volatile ScheduledExecutorService P;

    public l(Context context, BillingClient.Builder builder) {
        super(context, builder);
        this.M = 0;
        this.L = context;
    }

    public final synchronized boolean R() {
        return (this.M != 2 || this.N == null || this.O == null) ? false : true;
    }

    public final w0 S(final int i4) {
        if (R()) {
            return we.c.p(new b5() { // from class: com.android.billingclient.api.zzcn
                @Override // com.google.android.gms.internal.play_billing.b5
                public final Object zza(a5 a5Var) {
                    String str;
                    l lVar = this.zza;
                    int i10 = i4;
                    try {
                        if (lVar.N == null) {
                            throw null;
                        }
                        com.google.android.gms.internal.play_billing.l lVar2 = lVar.N;
                        String packageName = lVar.L.getPackageName();
                        if (i10 == 2) {
                            str = "LAUNCH_BILLING_FLOW";
                        } else if (i10 == 3) {
                            str = "ACKNOWLEDGE_PURCHASE";
                        } else if (i10 == 4) {
                            str = "CONSUME_ASYNC";
                        } else if (i10 != 5) {
                            str = i10 != 6 ? "QUERY_PRODUCT_DETAILS_ASYNC" : "START_CONNECTION";
                        } else {
                            str = "IS_FEATURE_SUPPORTED";
                        }
                        u6.f fVar = new u6.f(a5Var);
                        com.google.android.gms.internal.play_billing.j jVar = (com.google.android.gms.internal.play_billing.j) lVar2;
                        Parcel parcelN2 = jVar.n2();
                        parcelN2.writeString(packageName);
                        parcelN2.writeString(str);
                        int i11 = com.google.android.gms.internal.play_billing.i.f18006a;
                        parcelN2.writeStrongBinder(fVar);
                        jVar.h4(parcelN2, 1);
                        return "billingOverrideService.getBillingOverride";
                    } catch (Exception e10) {
                        lVar.T(28, m.E, c4.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
                        x.i("BillingClientTesting", "An error occurred while retrieving billing override.", e10);
                        a5Var.a(0);
                        return "billingOverrideService.getBillingOverride";
                    }
                }
            });
        }
        x.h("BillingClientTesting", "Billing Override Service is not ready.");
        T(28, m.a(-1, "Billing Override Service connection is disconnected."), c4.BILLING_OVERRIDE_SERVICE_CONNECTION_NOT_READY);
        return new v0(0);
    }

    public final void T(int i4, BillingResult billingResult, c4 c4Var) {
        int i10 = zzcy.zza;
        x3 x3VarZzb = zzcy.zzb(c4Var, i4, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(x3VarZzb, "ApiFailure should not be null");
        this.f5749h.m(x3VarZzb);
    }

    public final void U(int i4) {
        int i10 = zzcy.zza;
        a4 a4VarZzc = zzcy.zzc(i4, f4.BROADCAST_ACTION_UNSPECIFIED);
        Objects.requireNonNull(a4VarZzc, "ApiSuccess should not be null");
        v vVar = this.f5749h;
        vVar.getClass();
        try {
            vVar.w(a4VarZzc, (i4) vVar.f31915b);
        } catch (Throwable th2) {
            x.i("BillingLogger", "Unable to log.", th2);
        }
    }

    public final void V(int i4, d3.a aVar, Runnable runnable) {
        ScheduledExecutorService scheduledExecutorService;
        w0 w0VarS = S(i4);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        synchronized (this) {
            try {
                if (this.P == null) {
                    this.P = Executors.newSingleThreadScheduledExecutor();
                }
                scheduledExecutorService = this.P;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!w0VarS.isDone()) {
            y0 y0Var = new y0();
            y0Var.D = w0VarS;
            x0 x0Var = new x0();
            x0Var.f18144a = y0Var;
            y0Var.E = scheduledExecutorService.schedule(x0Var, 28500L, timeUnit);
            w0VarS.e(x0Var, t0.f18096a);
            w0VarS = y0Var;
        }
        u8.m mVar = new u8.m(this, i4, aVar, runnable);
        w0VarS.e(new u0(w0VarS, mVar), a());
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        Objects.requireNonNull(acknowledgePurchaseResponseListener);
        V(3, new d3.a() { // from class: com.android.billingclient.api.zzco
            @Override // d3.a
            public final void accept(Object obj) {
                acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse((BillingResult) obj);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzcp
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.acknowledgePurchase(acknowledgePurchaseParams, acknowledgePurchaseResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        V(4, new d3.a() { // from class: com.android.billingclient.api.zzcl
            @Override // d3.a
            public final void accept(Object obj) {
                consumeResponseListener.onConsumeResponse((BillingResult) obj, consumeParams.getPurchaseToken());
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzcm
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.consumeAsync(consumeParams, consumeResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void endConnection() {
        synchronized (this) {
            U(27);
            try {
                try {
                    if (this.O != null && this.N != null) {
                        x.g("BillingClientTesting", "Unbinding from Billing Override Service.");
                        this.L.unbindService(this.O);
                        this.O = new k(this);
                    }
                    this.N = null;
                    if (this.P != null) {
                        this.P.shutdownNow();
                        this.P = null;
                    }
                } catch (RuntimeException e10) {
                    x.i("BillingClientTesting", "There was an exception while ending Billing Override Service connection!", e10);
                }
                this.M = 3;
            } catch (Throwable th2) {
                this.M = 3;
                throw th2;
            }
        }
        super.endConnection();
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final BillingResult launchBillingFlow(final Activity activity, final BillingFlowParams billingFlowParams) {
        d3.a aVar = new d3.a() { // from class: com.android.billingclient.api.zzcq
            @Override // d3.a
            public final void accept(Object obj) {
                this.zza.Q((BillingResult) obj);
            }
        };
        Callable callable = new Callable() { // from class: com.android.billingclient.api.zzcr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return super/*com.android.billingclient.api.a*/.launchBillingFlow(activity, billingFlowParams);
            }
        };
        int iIntValue = 0;
        try {
            iIntValue = ((Integer) S(2).get(28500L, TimeUnit.MILLISECONDS)).intValue();
        } catch (TimeoutException e10) {
            T(28, m.E, c4.BILLING_OVERRIDE_SERVICE_CALL_TIMEOUT);
            x.i("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", e10);
        } catch (Exception e11) {
            if (e11 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            T(28, m.E, c4.BILLING_OVERRIDE_SERVICE_CALL_EXCEPTION);
            x.i("BillingClientTesting", "An error occurred while retrieving billing override.", e11);
        }
        if (iIntValue > 0) {
            BillingResult billingResultA = m.a(iIntValue, "Billing override value was set by a license tester.");
            T(2, billingResultA, c4.LICENSE_TESTER_BILLING_OVERRIDE);
            aVar.accept(billingResultA);
            return billingResultA;
        }
        try {
            return (BillingResult) callable.call();
        } catch (Exception e12) {
            BillingResult billingResult = m.f5798h;
            T(2, billingResult, c4.BILLING_OVERRIDE_SERVICE_FALLBACK_ERROR);
            x.i("BillingClientTesting", "An internal error occurred.", e12);
            return billingResult;
        }
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        V(7, new d3.a() { // from class: com.android.billingclient.api.zzcj
            @Override // d3.a
            public final void accept(Object obj) {
                QueryProductDetailsResult queryProductDetailsResult = new QueryProductDetailsResult(new ArrayList(), new ArrayList());
                productDetailsResponseListener.onProductDetailsResponse((BillingResult) obj, queryProductDetailsResult);
            }
        }, new Runnable() { // from class: com.android.billingclient.api.zzck
            @Override // java.lang.Runnable
            public final void run() {
                super/*com.android.billingclient.api.a*/.queryProductDetailsAsync(queryProductDetailsParams, productDetailsResponseListener);
            }
        });
    }

    @Override // com.android.billingclient.api.a, com.android.billingclient.api.BillingClient
    public final void startConnection(BillingClientStateListener billingClientStateListener) {
        synchronized (this) {
            if (R()) {
                x.g("BillingClientTesting", "Billing Override Service connection is valid. No need to re-initialize.");
                U(26);
            } else if (this.M == 1) {
                x.h("BillingClientTesting", "Client is already in the process of connecting to Billing Override Service.");
            } else if (this.M == 3) {
                x.h("BillingClientTesting", "Billing Override Service Client was already closed and can't be reused. Please create another instance.");
                T(26, m.a(-1, "Billing Override Service connection is disconnected."), c4.BILLING_CLIENT_CLOSED);
            } else {
                this.M = 1;
                x.g("BillingClientTesting", "Starting Billing Override Service setup.");
                this.O = new k(this);
                Intent intent = new Intent("com.google.android.apps.play.billingtestcompanion.BillingOverrideService.BIND");
                intent.setPackage("com.google.android.apps.play.billingtestcompanion");
                Context context = this.L;
                List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
                c4 c4Var = c4.REASON_UNSPECIFIED;
                if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                    c4Var = c4.INTENT_SERVICE_NOT_FOUND;
                } else {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                    if (serviceInfo != null) {
                        String str = serviceInfo.packageName;
                        String str2 = serviceInfo.name;
                        if (!Objects.equals(str, "com.google.android.apps.play.billingtestcompanion") || str2 == null) {
                            c4Var = c4.BILLING_SERVICE_BLOCKED;
                            x.h("BillingClientTesting", "The device doesn't have valid Play Billing Lab.");
                        } else {
                            ComponentName componentName = new ComponentName(str, str2);
                            Intent intent2 = new Intent(intent);
                            intent2.setComponent(componentName);
                            if (context.bindService(intent2, this.O, 1)) {
                                x.g("BillingClientTesting", "Billing Override Service was bonded successfully.");
                            } else {
                                c4Var = c4.BILLING_SERVICE_BLOCKED;
                                x.h("BillingClientTesting", "Connection to Billing Override Service is blocked.");
                            }
                        }
                    }
                }
                this.M = 0;
                x.g("BillingClientTesting", "Billing Override Service unavailable on device.");
                T(26, m.a(2, "Billing Override Service unavailable on device."), c4Var);
            }
        }
        D(billingClientStateListener, 0);
    }

    public l(PendingPurchasesParams pendingPurchasesParams, Context context, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, builder);
        this.M = 0;
        this.L = context;
    }

    public l(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, purchasesUpdatedListener, builder);
        this.M = 0;
        this.L = context;
    }

    public l(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, BillingClient.Builder builder) {
        super(pendingPurchasesParams, context, purchasesUpdatedListener, userChoiceBillingListener, developerProvidedBillingListener, builder);
        this.M = 0;
        this.L = context;
    }
}

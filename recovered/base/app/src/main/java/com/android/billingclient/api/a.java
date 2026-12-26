package com.android.billingclient.api;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import cf.nh;
import com.google.android.gms.internal.ads.ew1;
import com.google.android.gms.internal.ads.fg;
import com.google.android.gms.internal.measurement.hc;
import com.google.android.gms.internal.play_billing.a4;
import com.google.android.gms.internal.play_billing.a5;
import com.google.android.gms.internal.play_billing.b4;
import com.google.android.gms.internal.play_billing.b5;
import com.google.android.gms.internal.play_billing.c4;
import com.google.android.gms.internal.play_billing.d1;
import com.google.android.gms.internal.play_billing.d4;
import com.google.android.gms.internal.play_billing.e1;
import com.google.android.gms.internal.play_billing.f1;
import com.google.android.gms.internal.play_billing.f4;
import com.google.android.gms.internal.play_billing.g3;
import com.google.android.gms.internal.play_billing.h4;
import com.google.android.gms.internal.play_billing.i3;
import com.google.android.gms.internal.play_billing.i4;
import com.google.android.gms.internal.play_billing.j1;
import com.google.android.gms.internal.play_billing.k4;
import com.google.android.gms.internal.play_billing.l1;
import com.google.android.gms.internal.play_billing.l4;
import com.google.android.gms.internal.play_billing.m1;
import com.google.android.gms.internal.play_billing.o;
import com.google.android.gms.internal.play_billing.s3;
import com.google.android.gms.internal.play_billing.t;
import com.google.android.gms.internal.play_billing.t3;
import com.google.android.gms.internal.play_billing.v0;
import com.google.android.gms.internal.play_billing.v4;
import com.google.android.gms.internal.play_billing.w0;
import com.google.android.gms.internal.play_billing.w3;
import com.google.android.gms.internal.play_billing.w4;
import com.google.android.gms.internal.play_billing.x;
import com.google.android.gms.internal.play_billing.x3;
import com.google.android.gms.internal.play_billing.y3;
import com.google.android.gms.internal.play_billing.z;
import com.unity3d.ads.adplayer.DisplayRecoverer;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import d0.g1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;
import s1.v;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class a extends BillingClient {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final PendingPurchasesParams E;
    public final boolean F;
    public final boolean G;
    public volatile BillingClientStateListener H;
    public ExecutorService I;
    public final Long J;
    public final nh K;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5745d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile g1 f5747f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f5748g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v f5749h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile com.google.android.gms.internal.play_billing.g f5750i;
    public volatile e j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5751k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f5752l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f5754n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5755o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f5756p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5757q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f5758r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f5759s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f5760t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f5761u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f5762v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f5763w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5764x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f5765y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f5766z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5742a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile int f5743b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Handler f5746e = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f5753m = 0;

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, UserChoiceBillingListener userChoiceBillingListener, DeveloperProvidedBillingListener developerProvidedBillingListener, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = o.f18057a;
        this.f5744c = "8.3.0";
        String strD = d();
        this.f5745d = strD;
        this.f5748g = context.getApplicationContext();
        h4 h4VarA = i4.A();
        h4VarA.d();
        i4.y((i4) h4VarA.f17894b);
        if (strD != null) {
            h4VarA.d();
            i4.z((i4) h4VarA.f17894b, strD);
        }
        String packageName = this.f5748g.getPackageName();
        h4VarA.d();
        i4.r((i4) h4VarA.f17894b, packageName);
        h4VarA.d();
        i4.E((i4) h4VarA.f17894b, jNextLong);
        boolean z2 = builder.f5550k;
        h4VarA.d();
        i4.x((i4) h4VarA.f17894b, z2);
        int i4 = Build.VERSION.SDK_INT;
        h4VarA.d();
        i4.B((i4) h4VarA.f17894b, i4);
        h4VarA.f();
        I(h4VarA, context);
        try {
            int i10 = this.f5748g.getPackageManager().getPackageInfo(this.f5748g.getPackageName(), 0).versionCode;
            h4VarA.d();
            i4.C((i4) h4VarA.f17894b, i10);
        } catch (Throwable th2) {
            x.i("BillingClient", "Error getting app version code.", th2);
        }
        this.f5749h = new v(this.f5748g, (i4) h4VarA.b());
        if (purchasesUpdatedListener == null) {
            x.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f5747f = new g1(this.f5748g, purchasesUpdatedListener, userChoiceBillingListener, developerProvidedBillingListener, this.f5749h);
        this.E = pendingPurchasesParams;
        this.G = userChoiceBillingListener != null;
        this.F = builder.f5550k;
    }

    public static final void I(h4 h4Var, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i4 = (int) (memoryInfo.totalMem / 1048576);
                h4Var.d();
                i4.w((i4) h4Var.f17894b, i4);
                String str = Build.BRAND;
                h4Var.d();
                i4.s((i4) h4Var.f17894b);
                String str2 = Build.MODEL;
                h4Var.d();
                i4.v((i4) h4Var.f17894b);
                String str3 = Build.MANUFACTURER;
                h4Var.d();
                i4.u((i4) h4Var.f17894b);
                String str4 = Build.FINGERPRINT;
                h4Var.d();
                i4.t((i4) h4Var.f17894b);
            }
        } catch (RuntimeException e10) {
            x.i("BillingClient", "Runtime error while populating device info.", e10);
        }
    }

    public static Future b(Callable callable, long j, final Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            final Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzaz
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    x.h("BillingClient", "Async task is taking too long, cancel it!");
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }, (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e10) {
            x.i("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    public static String d() {
        try {
            return (String) v6.a.class.getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void q(a aVar, int i4) {
        aVar.f5753m = i4;
        aVar.D = i4 >= 27;
        aVar.C = i4 >= 26;
        aVar.B = i4 >= 24;
        aVar.A = i4 >= 23;
        aVar.f5766z = i4 >= 22;
        aVar.f5765y = i4 >= 21;
        aVar.f5764x = i4 >= 20;
        aVar.f5763w = i4 >= 19;
        aVar.f5762v = i4 >= 18;
        aVar.f5761u = i4 >= 17;
        aVar.f5760t = i4 >= 16;
        aVar.f5759s = i4 >= 15;
        aVar.f5758r = i4 >= 14;
        aVar.f5757q = i4 >= 12;
        aVar.f5756p = i4 >= 9;
        aVar.f5755o = i4 >= 8;
        aVar.f5754n = i4 >= 6;
    }

    public static void r(a aVar, int i4) {
        if (i4 != 0) {
            aVar.C(0);
            return;
        }
        synchronized (aVar.f5742a) {
            try {
                if (aVar.f5743b == 3) {
                    return;
                }
                aVar.C(2);
                g1 g1Var = aVar.f5747f != null ? aVar.f5747f : null;
                if (g1Var != null) {
                    boolean z2 = aVar.f5765y;
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                    IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                    intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                    g1Var.f19064a = z2;
                    u6.b bVar = (u6.b) g1Var.f19071h;
                    Context context = (Context) g1Var.f19065b;
                    bVar.a(context, intentFilter2);
                    if (!g1Var.f19064a) {
                        ((u6.b) g1Var.f19070g).a(context, intentFilter);
                        return;
                    }
                    u6.b bVar2 = (u6.b) g1Var.f19070g;
                    synchronized (bVar2) {
                        try {
                            if (bVar2.f33265b) {
                                return;
                            }
                            if (Build.VERSION.SDK_INT >= 33) {
                                context.registerReceiver(bVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null, true != bVar2.f33266c ? 4 : 2);
                            } else {
                                context.registerReceiver(bVar2, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", null);
                            }
                            bVar2.f33265b = true;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void A(a4 a4Var) {
        try {
            v vVar = this.f5749h;
            int i4 = this.f5753m;
            vVar.getClass();
            try {
                h4 h4Var = (h4) ((i4) vVar.f31915b).l();
                h4Var.d();
                i4.D((i4) h4Var.f17894b, i4);
                i4 i4Var = (i4) h4Var.b();
                vVar.f31915b = i4Var;
                try {
                    vVar.w(a4Var, i4Var);
                } catch (Throwable th2) {
                    x.i("BillingLogger", "Unable to log.", th2);
                }
            } catch (Throwable th3) {
                x.i("BillingLogger", "Unable to log.", th3);
            }
        } catch (Throwable th4) {
            x.i("BillingClient", "Unable to log.", th4);
        }
    }

    public final void B(int i4, BillingResult billingResult, c4 c4Var) {
        try {
            int i10 = zzcy.zza;
            w3 w3Var = (w3) zzcy.zzb(c4Var, 6, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED).l();
            v4 v4VarQ = w4.q();
            v4VarQ.f(i4 > 0);
            v4VarQ.g(i4);
            w3Var.g(v4VarQ);
            z((x3) w3Var.b());
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void C(int i4) {
        String str;
        String str2;
        synchronized (this.f5742a) {
            try {
                if (this.f5743b == 3) {
                    return;
                }
                int i10 = this.f5743b;
                if (i10 == 0) {
                    str = "DISCONNECTED";
                } else if (i10 != 1) {
                    str = i10 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str = "CONNECTING";
                }
                if (i4 == 0) {
                    str2 = "DISCONNECTED";
                } else if (i4 != 1) {
                    str2 = i4 != 2 ? "CLOSED" : "CONNECTED";
                } else {
                    str2 = "CONNECTING";
                }
                x.g("BillingClient", "Setting clientState from " + str + " to " + str2);
                this.f5743b = i4;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void D(BillingClientStateListener billingClientStateListener, int i4) {
        c4 c4Var;
        BillingResult billingResultU;
        BillingResult billingResult;
        synchronized (this.f5742a) {
            try {
                if (H()) {
                    billingResultU = u(i4);
                } else {
                    if (this.f5743b == 1) {
                        x.h("BillingClient", "Client is already in the process of connecting to billing service.");
                        c4 c4Var2 = c4.BILLING_CLIENT_CONNECTING;
                        billingResult = m.f5794d;
                        B(i4, billingResult, c4Var2);
                    } else if (this.f5743b == 3) {
                        x.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                        c4 c4Var3 = c4.BILLING_CLIENT_CLOSED;
                        billingResult = m.j;
                        B(i4, billingResult, c4Var3);
                    } else {
                        C(1);
                        if (i4 == 0) {
                            this.H = billingClientStateListener;
                            i4 = 0;
                        }
                        E();
                        x.g("BillingClient", "Starting in-app billing setup.");
                        this.j = new e(this, billingClientStateListener, i4);
                        e eVar = this.j;
                        synchronized (eVar.f5777e.f5742a) {
                            ew1 ew1Var = eVar.f5774b;
                            ew1Var.f7753c = 0L;
                            ew1Var.f7752b = false;
                            ew1Var.c();
                        }
                        Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                        intent.setPackage("com.android.vending");
                        List<ResolveInfo> listQueryIntentServices = this.f5748g.getPackageManager().queryIntentServices(intent, 0);
                        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                            c4Var = c4.INTENT_SERVICE_NOT_FOUND;
                        } else {
                            ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                            if (serviceInfo != null) {
                                String str = serviceInfo.packageName;
                                String str2 = serviceInfo.name;
                                if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                    c4Var = c4.INVALID_PHONESKY_PACKAGE;
                                    x.h("BillingClient", "The device doesn't have valid Play Store.");
                                } else {
                                    ComponentName componentName = new ComponentName(str, str2);
                                    Intent intent2 = new Intent(intent);
                                    intent2.setComponent(componentName);
                                    intent2.putExtra("playBillingLibraryVersion", this.f5744c);
                                    synchronized (this.f5742a) {
                                        try {
                                            if (this.f5743b == 2) {
                                                billingResultU = u(i4);
                                            } else if (this.f5743b != 1) {
                                                x.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                                c4 c4Var4 = c4.BILLING_CLIENT_TRANSITIONED_OUT_OF_CONNECTING;
                                                billingResult = m.j;
                                                B(i4, billingResult, c4Var4);
                                            } else {
                                                e eVar2 = this.j;
                                                if ((i4 <= 0 || Build.VERSION.SDK_INT < 29) ? this.f5748g.bindService(intent2, eVar2, 1) : this.f5748g.bindService(intent2, 1, a(), eVar2)) {
                                                    x.g("BillingClient", "Service was bonded successfully.");
                                                    billingResultU = null;
                                                } else {
                                                    c4Var = c4.BILLING_SERVICE_BLOCKED;
                                                    x.h("BillingClient", "Connection to Billing service is blocked.");
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                    }
                                }
                            } else {
                                c4Var = c4.INVALID_PHONESKY_PACKAGE;
                                x.h("BillingClient", "The device doesn't have valid Play Store.");
                            }
                        }
                        C(0);
                        x.g("BillingClient", "Billing service unavailable on device.");
                        BillingResult billingResult2 = m.f5792b;
                        B(i4, billingResult2, c4Var);
                        billingResultU = billingResult2;
                    }
                    billingResultU = billingResult;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (billingResultU != null) {
            billingClientStateListener.onBillingSetupFinished(billingResultU);
        }
    }

    public final void E() {
        synchronized (this.f5742a) {
            if (this.j != null) {
                try {
                    this.f5748g.unbindService(this.j);
                    this.f5750i = null;
                    this.j = null;
                } catch (Throwable th2) {
                    try {
                        x.i("BillingClient", "There was an exception while unbinding service!", th2);
                        this.f5750i = null;
                        this.j = null;
                    } catch (Throwable th3) {
                        this.f5750i = null;
                        this.j = null;
                        throw th3;
                    }
                }
            }
        }
    }

    public final boolean F() {
        try {
            BillingResult billingResult = (BillingResult) w(1).get(Build.VERSION.SDK_INT < 29 ? 0L : 3000L, TimeUnit.MILLISECONDS);
            if (billingResult.getResponseCode() == 0) {
                x.g("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
            } else {
                x.h("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
            }
        } catch (Exception e10) {
            if (e10 instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            x.i("BillingClient", "Error during reconnection attempt: ", e10);
        }
        return H();
    }

    public final boolean G() {
        nh nhVar = this.K;
        if (nhVar == null) {
            throw new NullPointerException("ticker");
        }
        long jO = nhVar.o();
        long j = DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS;
        int i4 = 1;
        long jConvert = 30000;
        while (i4 <= 3) {
            try {
                long jMax = Math.max(0L, jConvert);
                if (jMax <= 0) {
                    x.h("BillingClient", "No time remaining for reconnection attempt.");
                    return H();
                }
                BillingResult billingResult = (BillingResult) w(i4).get(jMax, TimeUnit.MILLISECONDS);
                if (billingResult.getResponseCode() == 0) {
                    x.g("BillingClient", "Reconnection succeeded with result: " + billingResult.getResponseCode());
                    return H();
                }
                x.h("BillingClient", "Reconnection failed with result: " + billingResult.getResponseCode());
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                long jO2 = (nhVar.o() - jO) + 0;
                TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                jConvert = j - timeUnit.convert(jO2, timeUnit2);
                long j10 = j;
                long jPow = ((long) Math.pow(2.0d, i4 - 1)) * 1000;
                if (jConvert < jPow) {
                    x.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return H();
                }
                if (i4 < 3 && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jConvert = j10 - timeUnit.convert((nhVar.o() - jO) + 0, timeUnit2);
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        x.i("BillingClient", "Error sleeping during reconnection attempt: ", e10);
                    }
                }
                i4++;
                j = j10;
            } catch (Exception e11) {
                if (e11 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                x.i("BillingClient", "Error during reconnection attempt: ", e11);
            }
        }
        x.h("BillingClient", "Max retries reached.");
        return H();
    }

    public final boolean H() {
        boolean z2;
        synchronized (this.f5742a) {
            try {
                z2 = false;
                if (this.f5743b == 2 && this.f5750i != null && this.j != null) {
                    z2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z2;
    }

    public final zzdz J(BillingResult billingResult, c4 c4Var, String str, Exception exc) {
        N(c4Var, 9, billingResult, zzcy.zza(exc));
        x.i("BillingClient", str, exc);
        return new zzdz(billingResult, null);
    }

    public final void K(int i4, BillingResult billingResult, c4 c4Var) {
        a4 a4Var = null;
        x3 x3Var = null;
        if (billingResult.getResponseCode() == 0) {
            int i10 = zzcy.zza;
            try {
                y3 y3VarR = a4.r();
                y3VarR.d();
                a4.q((a4) y3VarR.f17894b, 5);
                k4 k4VarQ = l4.q();
                k4VarQ.d();
                l4.r((l4) k4VarQ.f17894b, i4);
                l4 l4Var = (l4) k4VarQ.b();
                y3VarR.d();
                a4.u((a4) y3VarR.f17894b, l4Var);
                a4Var = (a4) y3VarR.b();
            } catch (Exception e10) {
                x.i("BillingLogger", "Unable to create logging payload", e10);
            }
            A(a4Var);
            return;
        }
        int i11 = zzcy.zza;
        try {
            w3 w3VarT = x3.t();
            b4 b4VarR = d4.r();
            b4VarR.g(billingResult.getResponseCode());
            String debugMessage = billingResult.getDebugMessage();
            b4VarR.d();
            d4.t((d4) b4VarR.f17894b, debugMessage);
            b4VarR.f(c4Var);
            w3VarT.f(b4VarR);
            w3VarT.h(5);
            k4 k4VarQ2 = l4.q();
            k4VarQ2.d();
            l4.r((l4) k4VarQ2.f17894b, i4);
            l4 l4Var2 = (l4) k4VarQ2.b();
            w3VarT.d();
            x3.y((x3) w3VarT.f17894b, l4Var2);
            x3Var = (x3) w3VarT.b();
        } catch (Exception e11) {
            x.i("BillingLogger", "Unable to create logging payload", e11);
        }
        z(x3Var);
    }

    public final void L(int i4, BillingResult billingResult, c4 c4Var) {
        try {
            int i10 = zzcy.zza;
            z(zzcy.zzb(c4Var, i4, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void M(c4 c4Var, BillingResult billingResult, long j) {
        try {
            int i4 = zzcy.zza;
            try {
                this.f5749h.o(zzcy.zzb(c4Var, 2, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED), this.f5753m, j);
            } catch (Throwable th2) {
                x.i("BillingClient", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            x.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void N(c4 c4Var, int i4, BillingResult billingResult, String str) {
        try {
            int i10 = zzcy.zza;
            z(zzcy.zzb(c4Var, i4, billingResult, str, f4.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void O(c4 c4Var, BillingResult billingResult, long j, boolean z2) {
        try {
            int i4 = zzcy.zza;
            try {
                this.f5749h.q(zzcy.zzb(c4Var, 2, billingResult, null, f4.BROADCAST_ACTION_UNSPECIFIED), this.f5753m, j, z2);
            } catch (Throwable th2) {
                x.i("BillingClient", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            x.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void P(c4 c4Var, BillingResult billingResult, String str, long j, boolean z2) {
        try {
            int i4 = zzcy.zza;
            try {
                this.f5749h.q(zzcy.zzb(c4Var, 2, billingResult, str, f4.BROADCAST_ACTION_UNSPECIFIED), this.f5753m, j, z2);
            } catch (Throwable th2) {
                x.i("BillingClient", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            x.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void Q(final BillingResult billingResult) {
        if (Thread.interrupted()) {
            return;
        }
        this.f5746e.post(new Runnable() { // from class: com.android.billingclient.api.zzan
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingResult billingResult2 = billingResult;
                if (((PurchasesUpdatedListener) aVar.f5747f.f19066c) != null) {
                    ((PurchasesUpdatedListener) aVar.f5747f.f19066c).onPurchasesUpdated(billingResult2, null);
                } else {
                    x.h("BillingClient", "No valid listener is set in BroadcastManager");
                }
            }
        });
    }

    public final synchronized ExecutorService a() {
        try {
            if (this.I == null) {
                this.I = Executors.newFixedThreadPool(x.f18143a, new fg(this));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.I;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void acknowledgePurchase(final AcknowledgePurchaseParams acknowledgePurchaseParams, final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaj
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                AcknowledgePurchaseParams acknowledgePurchaseParams2 = acknowledgePurchaseParams;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        c4 c4Var = c4.SERVICE_CONNECTION_NOT_READY;
                        BillingResult billingResult = m.j;
                        aVar.L(3, billingResult, c4Var);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult);
                        return null;
                    }
                    if (TextUtils.isEmpty(acknowledgePurchaseParams2.getPurchaseToken())) {
                        x.h("BillingClient", "Please provide a valid purchase token.");
                        c4 c4Var2 = c4.EMPTY_PURCHASE_TOKEN;
                        BillingResult billingResult2 = m.f5797g;
                        aVar.L(3, billingResult2, c4Var2);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult2);
                        return null;
                    }
                    if (!aVar.f5756p) {
                        c4 c4Var3 = c4.API_VERSION_NOT_V9;
                        BillingResult billingResult3 = m.f5791a;
                        aVar.L(3, billingResult3, c4Var3);
                        acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult3);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.f(acknowledgePurchaseResponseListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String purchaseToken = acknowledgePurchaseParams2.getPurchaseToken();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    Bundle bundleJ4 = ((com.google.android.gms.internal.play_billing.e) gVar).j4(packageName, bundle, purchaseToken);
                    acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(m.a(x.a(bundleJ4, "BillingClient"), x.f(bundleJ4, "BillingClient")));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.f(acknowledgePurchaseResponseListener2, m.j, c4.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.f(acknowledgePurchaseResponseListener2, m.f5798h, c4.ACKNOWLEDGE_PURCHASE_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzak
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener2 = acknowledgePurchaseResponseListener;
                BillingResult billingResult = m.f5800k;
                aVar.L(3, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                acknowledgePurchaseResponseListener2.onAcknowledgePurchaseResponse(billingResult);
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(3, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResultV);
        }
    }

    public final void c() {
        if (TextUtils.isEmpty(null)) {
            this.f5748g.getPackageName();
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public void consumeAsync(final ConsumeParams consumeParams, final ConsumeResponseListener consumeResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzba
            /* JADX WARN: Bottom block not found for handler: all -> 0x00f7 */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 278
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.zzba.call():java.lang.Object");
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbb
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ConsumeResponseListener consumeResponseListener2 = consumeResponseListener;
                ConsumeParams consumeParams2 = consumeParams;
                BillingResult billingResult = m.f5800k;
                aVar.L(4, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                consumeResponseListener2.onConsumeResponse(billingResult, consumeParams2.getPurchaseToken());
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(4, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            consumeResponseListener.onConsumeResponse(billingResultV, consumeParams.getPurchaseToken());
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createAlternativeBillingOnlyReportingDetailsAsync(final AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzau
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener2 = alternativeBillingOnlyReportingDetailsListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.f5765y) {
                        x.h("BillingClient", "Current client doesn't support alternative billing only.");
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, m.C, c4.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.j(alternativeBillingOnlyReportingDetailsListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    ((com.google.android.gms.internal.play_billing.e) gVar).q4(packageName, bundle, new u6.e(alternativeBillingOnlyReportingDetailsListener2, aVar.f5749h, aVar.f5753m));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.j(alternativeBillingOnlyReportingDetailsListener2, m.j, c4.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.j(alternativeBillingOnlyReportingDetailsListener2, m.f5798h, c4.CREATE_ALTERNATIVE_BILLING_ONLY_TOKEN_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzav
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.j(alternativeBillingOnlyReportingDetailsListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            j(alternativeBillingOnlyReportingDetailsListener, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createBillingProgramReportingDetailsAsync(final BillingProgramReportingDetailsParams billingProgramReportingDetailsParams, final BillingProgramReportingDetailsListener billingProgramReportingDetailsListener) {
        try {
            e(new Callable() { // from class: com.android.billingclient.api.zzao
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.android.gms.internal.play_billing.g gVar;
                    a aVar = this.zza;
                    BillingProgramReportingDetailsListener billingProgramReportingDetailsListener2 = billingProgramReportingDetailsListener;
                    BillingProgramReportingDetailsParams billingProgramReportingDetailsParams2 = billingProgramReportingDetailsParams;
                    aVar.getClass();
                    try {
                        if (!aVar.G()) {
                            aVar.k(billingProgramReportingDetailsListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                            return null;
                        }
                        if (!aVar.D) {
                            x.h("BillingClient", "Current client doesn't support the provided billing program.");
                            aVar.k(billingProgramReportingDetailsListener2, m.F, c4.BILLING_PROGRAM_NOT_SUPPORTED, null);
                            return null;
                        }
                        synchronized (aVar.f5742a) {
                            gVar = aVar.f5750i;
                        }
                        if (gVar == null) {
                            aVar.k(billingProgramReportingDetailsListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        String str = aVar.f5744c;
                        j1 j1VarN = a.a.n(aVar.f5748g, str, "createIndirectBillingReportingDetails");
                        g3 g3VarQ = i3.q();
                        s3 s3VarQ = t3.q();
                        s3VarQ.f(str);
                        g3VarQ.f((t3) s3VarQ.b(), "PLAY_BILLING_LIBRARY_VERSION");
                        s3 s3VarQ2 = t3.q();
                        s3VarQ2.f(aVar.f5748g.getPackageName());
                        g3VarQ.f((t3) s3VarQ2.b(), "CALLING_PACKAGE");
                        s3 s3VarQ3 = t3.q();
                        s3VarQ3.f(String.valueOf(billingProgramReportingDetailsParams2.getBillingProgram()));
                        g3VarQ.f((t3) s3VarQ3.b(), "BILLING_PROGRAM");
                        s3 s3VarQ4 = t3.q();
                        s3VarQ4.f("RESPONSE_FORMAT_PROTO");
                        g3VarQ.f((t3) s3VarQ4.b(), "RESPONSE_FORMAT");
                        if (billingProgramReportingDetailsParams2.getBillingProgram() == 3) {
                            s3 s3VarQ5 = t3.q();
                            s3VarQ5.f(String.valueOf(aVar.f5748g.getPackageManager().getPackageInfo(aVar.f5748g.getPackageName(), 0).firstInstallTime));
                            g3VarQ.f((t3) s3VarQ5.b(), "APP_INSTALL_TIME_MILLIS");
                        }
                        i3 i3Var = (i3) g3VarQ.b();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("REQUEST_METADATA", j1VarN.b());
                        bundle.putByteArray("REQUEST_PARAMS", i3Var.b());
                        int billingProgram = billingProgramReportingDetailsParams2.getBillingProgram();
                        v vVar = aVar.f5749h;
                        int i4 = aVar.f5753m;
                        aVar.s();
                        u6.a aVar2 = new u6.a(billingProgramReportingDetailsListener2, billingProgram, vVar, i4, aVar.a());
                        com.google.android.gms.internal.play_billing.e eVar = (com.google.android.gms.internal.play_billing.e) gVar;
                        Parcel parcelN2 = eVar.n2();
                        int i10 = com.google.android.gms.internal.play_billing.i.f18006a;
                        parcelN2.writeInt(1);
                        bundle.writeToParcel(parcelN2, 0);
                        parcelN2.writeStrongBinder(aVar2);
                        eVar.h4(parcelN2, 2001);
                        return null;
                    } catch (DeadObjectException e10) {
                        aVar.k(billingProgramReportingDetailsListener2, m.j, c4.SERVICE_CALL_EXCEPTION, e10);
                        return null;
                    } catch (RuntimeException e11) {
                        aVar.k(billingProgramReportingDetailsListener2, m.f5798h, c4.SERVICE_CALL_EXCEPTION, e11);
                        return null;
                    }
                }
            }, new Runnable() { // from class: com.android.billingclient.api.zzap
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.k(billingProgramReportingDetailsListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, s());
        } catch (Exception e10) {
            k(billingProgramReportingDetailsListener, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, e10);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void createExternalOfferReportingDetailsAsync(final ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener2 = externalOfferReportingDetailsListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.l(externalOfferReportingDetailsListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.f5766z) {
                        x.h("BillingClient", "Current client doesn't support external offer.");
                        aVar.l(externalOfferReportingDetailsListener2, m.f5809t, c4.EXTERNAL_OFFER_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.l(externalOfferReportingDetailsListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    long j = aVar.f5748g.getPackageManager().getPackageInfo(aVar.f5748g.getPackageName(), 0).firstInstallTime;
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    bundle.putLong("appInstallTimeMillis", j);
                    ((com.google.android.gms.internal.play_billing.e) gVar).r4(packageName, bundle, new u6.e(externalOfferReportingDetailsListener2, aVar.f5749h, aVar.f5753m));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.l(externalOfferReportingDetailsListener2, m.j, c4.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.l(externalOfferReportingDetailsListener2, m.f5798h, c4.CREATE_EXTERNAL_PAYMENT_REPORTING_DETAILS_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbe
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.l(externalOfferReportingDetailsListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            l(externalOfferReportingDetailsListener, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    public final void e(Callable callable, final Runnable runnable, Handler handler) throws Exception {
        try {
            final Future futureSubmit = a().submit(callable);
            handler.postDelayed(new Runnable() { // from class: com.android.billingclient.api.zzbi
                @Override // java.lang.Runnable
                public final void run() {
                    Future future = futureSubmit;
                    if (future.isDone() || future.isCancelled()) {
                        return;
                    }
                    Runnable runnable2 = runnable;
                    future.cancel(true);
                    x.h("BillingClient", "Async task is taking too long, cancel it!");
                    runnable2.run();
                }
            }, 28500L);
        } catch (Exception e10) {
            x.i("BillingClient", "Async task throws exception!", e10);
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #5 {, blocks: (B:20:0x0050, B:22:0x0054), top: B:50:0x0050, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0050 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.android.billingclient.api.BillingClient
    public void endConnection() {
        ExecutorService executorService;
        try {
            int i4 = zzcy.zza;
            A(zzcy.zzc(12, f4.BROADCAST_ACTION_UNSPECIFIED));
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
        synchronized (this.f5742a) {
            try {
                if (this.f5747f != null) {
                    g1 g1Var = this.f5747f;
                    u6.b bVar = (u6.b) g1Var.f19070g;
                    Context context = (Context) g1Var.f19065b;
                    bVar.c(context);
                    ((u6.b) g1Var.f19071h).c(context);
                    try {
                        x.g("BillingClient", "Unbinding from service.");
                        E();
                    } catch (Throwable th3) {
                        x.i("BillingClient", "There was an exception while unbinding from the service while ending connection!", th3);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.I;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.I = null;
                            }
                        }
                    } catch (Throwable th4) {
                        try {
                            x.i("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th4);
                        } catch (Throwable th5) {
                            C(3);
                            this.H = null;
                            throw th5;
                        }
                    }
                    C(3);
                    this.H = null;
                } else {
                    x.g("BillingClient", "Unbinding from service.");
                    E();
                    synchronized (this) {
                        executorService = this.I;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.I = null;
                        }
                        C(3);
                        this.H = null;
                    }
                }
            } catch (Throwable th6) {
                x.i("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th6);
            }
            throw th;
        }
    }

    public final void f(AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        x.i("BillingClient", "Error in acknowledge purchase!", exc);
        N(c4Var, 3, billingResult, zzcy.zza(exc));
        acknowledgePurchaseResponseListener.onAcknowledgePurchaseResponse(billingResult);
    }

    public final void g(AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 14, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyAvailabilityListener.onAlternativeBillingOnlyAvailabilityResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void getBillingConfigAsync(GetBillingConfigParams getBillingConfigParams, final BillingConfigResponseListener billingConfigResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzaq
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        x.h("BillingClient", "Service disconnected.");
                        c4 c4Var = c4.SERVICE_CONNECTION_NOT_READY;
                        BillingResult billingResult = m.j;
                        aVar.L(13, billingResult, c4Var);
                        billingConfigResponseListener2.onBillingConfigResponse(billingResult, null);
                        return null;
                    }
                    if (!aVar.f5762v) {
                        x.h("BillingClient", "Current client doesn't support get billing config.");
                        c4 c4Var2 = c4.GET_BILLING_CONFIG_NOT_SUPPORTED;
                        BillingResult billingResult2 = m.f5814y;
                        aVar.L(13, billingResult2, c4Var2);
                        billingConfigResponseListener2.onBillingConfigResponse(billingResult2, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.o(billingConfigResponseListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    ((com.google.android.gms.internal.play_billing.e) gVar).t4(packageName, bundle, new g(billingConfigResponseListener2, aVar.f5749h, aVar.f5753m));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.o(billingConfigResponseListener2, m.j, c4.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.o(billingConfigResponseListener2, m.f5798h, c4.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzar
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                BillingConfigResponseListener billingConfigResponseListener2 = billingConfigResponseListener;
                BillingResult billingResult = m.f5800k;
                aVar.L(13, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                billingConfigResponseListener2.onBillingConfigResponse(billingResult, null);
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(13, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            billingConfigResponseListener.onBillingConfigResponse(billingResultV, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final int getConnectionState() {
        int i4;
        synchronized (this.f5742a) {
            i4 = this.f5743b;
        }
        return i4;
    }

    public final void h(BillingProgramAvailabilityListener billingProgramAvailabilityListener, int i4, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 33, billingResult, zzcy.zza(exc));
        billingProgramAvailabilityListener.onBillingProgramAvailabilityResponse(billingResult, new BillingProgramAvailabilityDetails(i4));
    }

    public final void i(ConsumeResponseListener consumeResponseListener, String str, BillingResult billingResult, c4 c4Var, String str2, Exception exc) {
        x.i("BillingClient", str2, exc);
        N(c4Var, 4, billingResult, zzcy.zza(exc));
        consumeResponseListener.onConsumeResponse(billingResult, str);
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isAlternativeBillingOnlyAvailableAsync(final AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzax
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                AlternativeBillingOnlyAvailabilityListener alternativeBillingOnlyAvailabilityListener2 = alternativeBillingOnlyAvailabilityListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.f5765y) {
                        x.h("BillingClient", "Current client doesn't support alternative billing only.");
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, m.C, c4.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.g(alternativeBillingOnlyAvailabilityListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    ((com.google.android.gms.internal.play_billing.e) gVar).u4(packageName, bundle, new u6.e(alternativeBillingOnlyAvailabilityListener2, aVar.f5749h, aVar.f5753m));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.g(alternativeBillingOnlyAvailabilityListener2, m.j, c4.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.g(alternativeBillingOnlyAvailabilityListener2, m.f5798h, c4.IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzay
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.g(alternativeBillingOnlyAvailabilityListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            g(alternativeBillingOnlyAvailabilityListener, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isBillingProgramAvailableAsync(final int i4, final BillingProgramAvailabilityListener billingProgramAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzal
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                BillingProgramAvailabilityListener billingProgramAvailabilityListener2 = billingProgramAvailabilityListener;
                int i10 = i4;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.h(billingProgramAvailabilityListener2, i10, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.D) {
                        x.h("BillingClient", "Current client doesn't support the provided billing program.");
                        aVar.h(billingProgramAvailabilityListener2, i10, m.F, c4.BILLING_PROGRAM_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.h(billingProgramAvailabilityListener2, i10, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String str = aVar.f5744c;
                    j1 j1VarN = a.a.n(aVar.f5748g, str, "isIndirectBillingProgramAvailable");
                    g3 g3VarQ = i3.q();
                    s3 s3VarQ = t3.q();
                    s3VarQ.f(str);
                    g3VarQ.f((t3) s3VarQ.b(), "PLAY_BILLING_LIBRARY_VERSION");
                    s3 s3VarQ2 = t3.q();
                    s3VarQ2.f(aVar.f5748g.getPackageName());
                    g3VarQ.f((t3) s3VarQ2.b(), "CALLING_PACKAGE");
                    s3 s3VarQ3 = t3.q();
                    s3VarQ3.f(String.valueOf(i10));
                    g3VarQ.f((t3) s3VarQ3.b(), "BILLING_PROGRAM");
                    i3 i3Var = (i3) g3VarQ.b();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("REQUEST_METADATA", j1VarN.b());
                    bundle.putByteArray("REQUEST_PARAMS", i3Var.b());
                    try {
                        v vVar = aVar.f5749h;
                        int i11 = aVar.f5753m;
                        aVar.s();
                        u6.a aVar2 = new u6.a(billingProgramAvailabilityListener2, i10, vVar, i11, aVar.a());
                        com.google.android.gms.internal.play_billing.e eVar = (com.google.android.gms.internal.play_billing.e) gVar;
                        Parcel parcelN2 = eVar.n2();
                        int i12 = com.google.android.gms.internal.play_billing.i.f18006a;
                        parcelN2.writeInt(1);
                        bundle.writeToParcel(parcelN2, 0);
                        parcelN2.writeStrongBinder(aVar2);
                        eVar.h4(parcelN2, 2001);
                        return null;
                    } catch (DeadObjectException e10) {
                        e = e10;
                        billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                        i10 = i10;
                        aVar.h(billingProgramAvailabilityListener2, i10, m.j, c4.GET_BILLING_CONFIG_SERVICE_CALL_EXCEPTION, e);
                        return null;
                    } catch (Exception e11) {
                        e = e11;
                        billingProgramAvailabilityListener2 = billingProgramAvailabilityListener2;
                        i10 = i10;
                        aVar.h(billingProgramAvailabilityListener2, i10, m.f5798h, c4.SERVICE_CALL_EXCEPTION, e);
                        return null;
                    }
                } catch (DeadObjectException e12) {
                    e = e12;
                } catch (Exception e13) {
                    e = e13;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzam
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.h(billingProgramAvailabilityListener, i4, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            h(billingProgramAvailabilityListener, i4, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void isExternalOfferAvailableAsync(final ExternalOfferAvailabilityListener externalOfferAvailabilityListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbk
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                ExternalOfferAvailabilityListener externalOfferAvailabilityListener2 = externalOfferAvailabilityListener;
                aVar.getClass();
                try {
                    if (!aVar.G()) {
                        aVar.m(externalOfferAvailabilityListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                        return null;
                    }
                    if (!aVar.B) {
                        x.h("BillingClient", "Current client doesn't support external offer.");
                        aVar.m(externalOfferAvailabilityListener2, m.f5809t, c4.EXTERNAL_OFFER_NOT_SUPPORTED, null);
                        return null;
                    }
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.m(externalOfferAvailabilityListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    ((com.google.android.gms.internal.play_billing.e) gVar).v4(packageName, bundle, new u6.e(externalOfferAvailabilityListener2, aVar.f5749h, aVar.f5753m));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.m(externalOfferAvailabilityListener2, m.j, c4.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.m(externalOfferAvailabilityListener2, m.f5798h, c4.IS_EXTERNAL_PAYMENT_AVAILABLE_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzae
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.m(externalOfferAvailabilityListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, s(), a()) == null) {
            m(externalOfferAvailabilityListener, v(), c4.MISSING_RESULT_FROM_EXECUTE_ASYNC, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult isFeatureSupported(String str) {
        if (!F()) {
            BillingResult billingResult = m.j;
            if (billingResult.getResponseCode() != 0) {
                L(5, billingResult, c4.SERVICE_CONNECTION_NOT_READY);
                return billingResult;
            }
            try {
                int i4 = zzcy.zza;
                A(zzcy.zzc(5, f4.BROADCAST_ACTION_UNSPECIFIED));
                return billingResult;
            } catch (Throwable th2) {
                x.i("BillingClient", "Unable to log.", th2);
                return billingResult;
            }
        }
        BillingResult billingResult2 = m.f5791a;
        switch (str.hashCode()) {
            case -422092961:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS_UPDATE)) {
                    BillingResult billingResult3 = this.f5752l ? m.f5799i : m.f5802m;
                    K(3, billingResult3, c4.SUBSCRIPTIONS_UPDATE_NOT_SUPPORTED);
                    return billingResult3;
                }
                break;
            case 96321:
                if (str.equals("aaa")) {
                    BillingResult billingResult4 = this.f5759s ? m.f5799i : m.f5804o;
                    K(6, billingResult4, c4.CROSS_APP_NOT_SUPPORTED);
                    return billingResult4;
                }
                break;
            case 97314:
                if (str.equals(BillingClient.FeatureType.IN_APP_MESSAGING)) {
                    BillingResult billingResult5 = this.f5757q ? m.f5799i : m.f5808s;
                    K(5, billingResult5, c4.IN_APP_MESSAGE_NOT_SUPPORTED);
                    return billingResult5;
                }
                break;
            case 98307:
                if (str.equals("ccc")) {
                    BillingResult billingResult6 = this.f5760t ? m.f5799i : m.f5805p;
                    K(8, billingResult6, c4.MULTI_ITEM_NOT_SUPPORTED);
                    return billingResult6;
                }
                break;
            case 99300:
                if (str.equals("ddd")) {
                    BillingResult billingResult7 = this.f5758r ? m.f5799i : m.f5806q;
                    K(7, billingResult7, c4.OFFER_ID_TOKEN_NOT_SUPPORTED);
                    return billingResult7;
                }
                break;
            case 100293:
                if (str.equals("eee")) {
                    BillingResult billingResult8 = this.f5760t ? m.f5799i : m.f5805p;
                    K(9, billingResult8, c4.PBL_FOR_PAYMENTS_GATEWAY_BUYFLOW_NOT_SUPPORTED);
                    return billingResult8;
                }
                break;
            case 101286:
                if (str.equals(BillingClient.FeatureType.PRODUCT_DETAILS)) {
                    BillingResult billingResult9 = this.f5761u ? m.f5799i : m.f5807r;
                    K(10, billingResult9, c4.PRODUCT_DETAILS_NOT_SUPPORTED);
                    return billingResult9;
                }
                break;
            case 102279:
                if (str.equals(BillingClient.FeatureType.BILLING_CONFIG)) {
                    BillingResult billingResult10 = this.f5762v ? m.f5799i : m.f5814y;
                    K(11, billingResult10, c4.GET_BILLING_CONFIG_NOT_SUPPORTED);
                    return billingResult10;
                }
                break;
            case 103272:
                if (str.equals("hhh")) {
                    BillingResult billingResult11 = this.f5762v ? m.f5799i : m.f5815z;
                    K(12, billingResult11, c4.QUERY_PRODUCT_DETAILS_WITH_SERIALIZED_DOCID_NOT_SUPPORTED);
                    return billingResult11;
                }
                break;
            case 104265:
                if (str.equals("iii")) {
                    BillingResult billingResult12 = this.f5764x ? m.f5799i : m.B;
                    K(13, billingResult12, c4.QUERY_PRODUCT_DETAILS_WITH_DEVELOPER_SPECIFIED_ACCOUNT_NOT_SUPPORTED);
                    return billingResult12;
                }
                break;
            case 105258:
                if (str.equals(BillingClient.FeatureType.ALTERNATIVE_BILLING_ONLY)) {
                    BillingResult billingResult13 = this.f5765y ? m.f5799i : m.C;
                    K(14, billingResult13, c4.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED);
                    return billingResult13;
                }
                break;
            case 106251:
                if (str.equals(BillingClient.FeatureType.EXTERNAL_OFFER)) {
                    BillingResult billingResult14 = this.B ? m.f5799i : m.f5809t;
                    K(18, billingResult14, c4.EXTERNAL_OFFER_NOT_SUPPORTED);
                    return billingResult14;
                }
                break;
            case 107244:
                if (str.equals("lll")) {
                    BillingResult billingResult15 = this.A ? m.f5799i : m.f5810u;
                    K(19, billingResult15, c4.MULTI_ITEM_WITH_SEASON_PASS_NOT_SUPPORTED);
                    return billingResult15;
                }
                break;
            case 108237:
                if (str.equals("mmm")) {
                    BillingResult billingResult16 = this.B ? m.f5799i : m.f5811v;
                    K(20, billingResult16, c4.AUTO_PAY_NOT_SUPPORTED);
                    return billingResult16;
                }
                break;
            case 109230:
                if (str.equals(BillingClient.FeatureType.INCLUDE_SUSPENDED_SUBSCRIPTIONS)) {
                    BillingResult billingResult17 = this.C ? m.f5799i : m.f5812w;
                    K(21, billingResult17, c4.INCLUDE_SUSPENDED_SUBSCRIPTIONS_NOT_SUPPORTED);
                    return billingResult17;
                }
                break;
            case 207616302:
                if (str.equals(BillingClient.FeatureType.PRICE_CHANGE_CONFIRMATION)) {
                    BillingResult billingResult18 = this.f5755o ? m.f5799i : m.f5803n;
                    K(4, billingResult18, c4.PRICE_CHANGE_CONFIRMATION_NOT_SUPPORTED);
                    return billingResult18;
                }
                break;
            case 1987365622:
                if (str.equals(BillingClient.FeatureType.SUBSCRIPTIONS)) {
                    BillingResult billingResult19 = this.f5751k ? m.f5799i : m.f5801l;
                    K(2, billingResult19, c4.SUBSCRIPTIONS_NOT_SUPPORTED);
                    return billingResult19;
                }
                break;
        }
        x.h("BillingClient", "Unsupported feature: ".concat(str));
        BillingResult billingResult20 = m.f5813x;
        K(1, billingResult20, c4.UNKNOWN_FEATURE);
        return billingResult20;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final boolean isReady() {
        if (this.F) {
            return true;
        }
        return H();
    }

    public final void j(AlternativeBillingOnlyReportingDetailsListener alternativeBillingOnlyReportingDetailsListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 15, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyReportingDetailsListener.onAlternativeBillingOnlyTokenResponse(billingResult, null);
    }

    public final void k(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 35, billingResult, zzcy.zza(exc));
        billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
    }

    public final void l(ExternalOfferReportingDetailsListener externalOfferReportingDetailsListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 24, billingResult, zzcy.zza(exc));
        externalOfferReportingDetailsListener.onExternalOfferReportingDetailsResponse(billingResult, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:102:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:104:0x0209  */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:107:0x0230  */
    /* JADX WARN: Code duplicated, block: B:108:0x024c  */
    /* JADX WARN: Code duplicated, block: B:114:0x025a  */
    /* JADX WARN: Code duplicated, block: B:118:0x027c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0291  */
    /* JADX WARN: Code duplicated, block: B:125:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:127:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:128:0x02db  */
    /* JADX WARN: Code duplicated, block: B:142:0x031a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0349  */
    /* JADX WARN: Code duplicated, block: B:148:0x0356  */
    /* JADX WARN: Code duplicated, block: B:151:0x037c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0385 A[PHI: r23
      0x0385: PHI (r23v2 boolean) = (r23v1 boolean), (r23v3 boolean) binds: [B:147:0x0354, B:151:0x037c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:154:0x0393  */
    /* JADX WARN: Code duplicated, block: B:164:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:176:0x041f  */
    /* JADX WARN: Code duplicated, block: B:178:0x042d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:190:0x045d A[EDGE_INSN: B:190:0x045d->B:87:0x0167 BREAK  A[LOOP:8: B:162:0x03ce->B:496:0x03ce]] */
    /* JADX WARN: Code duplicated, block: B:193:0x0465  */
    /* JADX WARN: Code duplicated, block: B:195:0x0474  */
    /* JADX WARN: Code duplicated, block: B:197:0x047e  */
    /* JADX WARN: Code duplicated, block: B:199:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:202:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:205:0x04da  */
    /* JADX WARN: Code duplicated, block: B:208:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:211:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:214:0x0511  */
    /* JADX WARN: Code duplicated, block: B:217:0x0523  */
    /* JADX WARN: Code duplicated, block: B:218:0x052e  */
    /* JADX WARN: Code duplicated, block: B:221:0x053a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0549  */
    /* JADX WARN: Code duplicated, block: B:226:0x0550  */
    /* JADX WARN: Code duplicated, block: B:227:0x0557  */
    /* JADX WARN: Code duplicated, block: B:229:0x055a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:232:0x0563  */
    /* JADX WARN: Code duplicated, block: B:234:0x0569  */
    /* JADX WARN: Code duplicated, block: B:237:0x057a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0584  */
    /* JADX WARN: Code duplicated, block: B:242:0x059f  */
    /* JADX WARN: Code duplicated, block: B:247:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:251:0x065d  */
    /* JADX WARN: Code duplicated, block: B:252:0x065f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0662  */
    /* JADX WARN: Code duplicated, block: B:254:0x0665  */
    /* JADX WARN: Code duplicated, block: B:255:0x0667  */
    /* JADX WARN: Code duplicated, block: B:256:0x0669  */
    /* JADX WARN: Code duplicated, block: B:257:0x066b  */
    /* JADX WARN: Code duplicated, block: B:258:0x066d  */
    /* JADX WARN: Code duplicated, block: B:262:0x068d  */
    /* JADX WARN: Code duplicated, block: B:265:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:267:0x06d5  */
    /* JADX WARN: Code duplicated, block: B:269:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:272:0x072f  */
    /* JADX WARN: Code duplicated, block: B:273:0x0732  */
    /* JADX WARN: Code duplicated, block: B:277:0x074b  */
    /* JADX WARN: Code duplicated, block: B:279:0x0752  */
    /* JADX WARN: Code duplicated, block: B:281:0x0759  */
    /* JADX WARN: Code duplicated, block: B:283:0x0760  */
    /* JADX WARN: Code duplicated, block: B:285:0x0767  */
    /* JADX WARN: Code duplicated, block: B:288:0x0773  */
    /* JADX WARN: Code duplicated, block: B:291:0x0790 A[LOOP:3: B:289:0x078a->B:291:0x0790, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:294:0x07bb  */
    /* JADX WARN: Code duplicated, block: B:297:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:299:0x07ff  */
    /* JADX WARN: Code duplicated, block: B:302:0x0811  */
    /* JADX WARN: Code duplicated, block: B:314:0x084c  */
    /* JADX WARN: Code duplicated, block: B:318:0x0856  */
    /* JADX WARN: Code duplicated, block: B:320:0x085b  */
    /* JADX WARN: Code duplicated, block: B:324:0x0891  */
    /* JADX WARN: Code duplicated, block: B:327:0x089c  */
    /* JADX WARN: Code duplicated, block: B:330:0x08a7  */
    /* JADX WARN: Code duplicated, block: B:333:0x08b2  */
    /* JADX WARN: Code duplicated, block: B:336:0x08c4  */
    /* JADX WARN: Code duplicated, block: B:341:0x08d9  */
    /* JADX WARN: Code duplicated, block: B:346:0x08ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:347:0x08f1  */
    /* JADX WARN: Code duplicated, block: B:353:0x0915  */
    /* JADX WARN: Code duplicated, block: B:356:0x0920  */
    /* JADX WARN: Code duplicated, block: B:357:0x0928  */
    /* JADX WARN: Code duplicated, block: B:359:0x0934  */
    /* JADX WARN: Code duplicated, block: B:365:0x095d  */
    /* JADX WARN: Code duplicated, block: B:369:0x0967  */
    /* JADX WARN: Code duplicated, block: B:371:0x096b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:375:0x0974  */
    /* JADX WARN: Code duplicated, block: B:376:0x0977  */
    /* JADX WARN: Code duplicated, block: B:378:0x0993  */
    /* JADX WARN: Code duplicated, block: B:396:0x09d8 A[Catch: Exception -> 0x09bf, CancellationException -> 0x09c2, TimeoutException -> 0x09c5, TryCatch #10 {CancellationException -> 0x09c2, TimeoutException -> 0x09c5, Exception -> 0x09bf, blocks: (B:382:0x09b8, B:396:0x09d8, B:398:0x09f5, B:412:0x0a64, B:414:0x0a68, B:425:0x0a97, B:421:0x0a80, B:411:0x0a51, B:433:0x0aa5), top: B:453:0x09ae }] */
    /* JADX WARN: Code duplicated, block: B:398:0x09f5 A[Catch: Exception -> 0x09bf, CancellationException -> 0x09c2, TimeoutException -> 0x09c5, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x09c2, TimeoutException -> 0x09c5, Exception -> 0x09bf, blocks: (B:382:0x09b8, B:396:0x09d8, B:398:0x09f5, B:412:0x0a64, B:414:0x0a68, B:425:0x0a97, B:421:0x0a80, B:411:0x0a51, B:433:0x0aa5), top: B:453:0x09ae }] */
    /* JADX WARN: Code duplicated, block: B:400:0x0a13 A[ADDED_TO_REGION, Catch: all -> 0x0a16, REMOVE, TRY_ENTER, TryCatch #8 {all -> 0x0a16, blocks: (B:400:0x0a13, B:403:0x0a18, B:405:0x0a20, B:406:0x0a23, B:408:0x0a27, B:409:0x0a32), top: B:447:0x0a11 }] */
    /* JADX WARN: Code duplicated, block: B:403:0x0a18 A[Catch: all -> 0x0a16, TryCatch #8 {all -> 0x0a16, blocks: (B:400:0x0a13, B:403:0x0a18, B:405:0x0a20, B:406:0x0a23, B:408:0x0a27, B:409:0x0a32), top: B:447:0x0a11 }] */
    /* JADX WARN: Code duplicated, block: B:408:0x0a27 A[Catch: all -> 0x0a16, TryCatch #8 {all -> 0x0a16, blocks: (B:400:0x0a13, B:403:0x0a18, B:405:0x0a20, B:406:0x0a23, B:408:0x0a27, B:409:0x0a32), top: B:447:0x0a11 }] */
    /* JADX WARN: Code duplicated, block: B:409:0x0a32 A[Catch: all -> 0x0a16, TRY_LEAVE, TryCatch #8 {all -> 0x0a16, blocks: (B:400:0x0a13, B:403:0x0a18, B:405:0x0a20, B:406:0x0a23, B:408:0x0a27, B:409:0x0a32), top: B:447:0x0a11 }] */
    /* JADX WARN: Code duplicated, block: B:414:0x0a68 A[Catch: Exception -> 0x09bf, CancellationException -> 0x09c2, TimeoutException -> 0x09c5, TryCatch #10 {CancellationException -> 0x09c2, TimeoutException -> 0x09c5, Exception -> 0x09bf, blocks: (B:382:0x09b8, B:396:0x09d8, B:398:0x09f5, B:412:0x0a64, B:414:0x0a68, B:425:0x0a97, B:421:0x0a80, B:411:0x0a51, B:433:0x0aa5), top: B:453:0x09ae }] */
    /* JADX WARN: Code duplicated, block: B:417:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:433:0x0aa5 A[Catch: Exception -> 0x09bf, CancellationException -> 0x09c2, TimeoutException -> 0x09c5, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x09c2, TimeoutException -> 0x09c5, Exception -> 0x09bf, blocks: (B:382:0x09b8, B:396:0x09d8, B:398:0x09f5, B:412:0x0a64, B:414:0x0a68, B:425:0x0a97, B:421:0x0a80, B:411:0x0a51, B:433:0x0aa5), top: B:453:0x09ae }] */
    /* JADX WARN: Code duplicated, block: B:451:0x0a74 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:456:0x09b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:462:0x05d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:464:0x05c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:472:0x087d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:477:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:481:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x0329 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:0x0360 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x03c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:488:0x0279 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:489:0x03b9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x015a  */
    /* JADX WARN: Code duplicated, block: B:88:0x016a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Instruction removed from duplicated block: B:104:0x0209, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:107:0x0230, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x025a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:124:0x0291, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:127:0x02bf, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:398:0x09f5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:409:0x0a32, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.android.billingclient.api.ProductDetails$OneTimePurchaseOfferDetails] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.android.billingclient.api.ProductDetails$OneTimePurchaseOfferDetails] */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.android.billingclient.api.a] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v43 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v1, types: [long] */
    /* JADX WARN: Type inference failed for: r5v2, types: [long] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX WARN: Type inference failed for: r6v74 */
    /* JADX WARN: Type inference failed for: r6v75 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    @Override // com.android.billingclient.api.BillingClient
    public BillingResult launchBillingFlow(Activity activity, final BillingFlowParams billingFlowParams) {
        boolean z2;
        int i4;
        String productId;
        String productType;
        String str;
        BillingFlowParams.ProductDetailsParams productDetailsParams;
        int i10;
        long j;
        HashMap map;
        HashSet hashSet;
        com.google.android.gms.internal.play_billing.v vVar;
        boolean z8;
        int size;
        SkuDetails skuDetails;
        int i11;
        boolean z10;
        BillingFlowParams.ProductDetailsParams productDetailsParams2;
        String str2;
        Iterator it;
        String strZzb;
        BillingResult billingResultA;
        ProductDetails.OneTimePurchaseOfferDetails next;
        String str3;
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams;
        int i12;
        BillingFlowParams.ProductDetailsParams productDetailsParams3;
        com.google.android.gms.internal.play_billing.v vVar2;
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams2;
        BillingResult billingResultA2;
        BillingResult billingResultA3;
        String str4;
        BillingFlowParams.ProductDetailsParams productDetailsParams4;
        long j10;
        boolean z11;
        long j11;
        boolean z12;
        String str5;
        Future futureB;
        ?? r7;
        String str6;
        ?? r10;
        ?? r11;
        ?? r12;
        ?? r13;
        boolean z13;
        long j12;
        Bundle bundle;
        int iA;
        String strF;
        c4 c4VarA;
        String string;
        Object obj;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        String packageName;
        Bundle bundle2;
        String str7;
        boolean z18;
        ArrayList arrayList;
        ArrayList<String> arrayList2;
        ArrayList<String> arrayList3;
        ArrayList<String> arrayList4;
        ArrayList<String> arrayList5;
        ArrayList<String> arrayList6;
        ArrayList<Integer> arrayList7;
        int i13;
        String str8;
        ProductDetails productDetailsZza;
        String strZzb2;
        String str9;
        String str10;
        ArrayList arrayList8;
        boolean z19;
        Intent intent;
        final int i14;
        int i15;
        ArrayList<String> arrayList9;
        ArrayList<String> arrayList10;
        ArrayList<String> arrayList11;
        ArrayList<Integer> arrayList12;
        ArrayList<String> arrayList13;
        int size2;
        int i16;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        ArrayList<String> arrayList14;
        ArrayList<String> arrayList15;
        int i17;
        SkuDetails skuDetails2;
        int iZza;
        boolean z25;
        BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams3;
        int i18;
        long jNextLong = new Random().nextLong();
        if (this.f5747f == null || ((PurchasesUpdatedListener) this.f5747f.f19066c) == null) {
            c4 c4Var = c4.MISSING_LISTENER;
            BillingResult billingResult = m.D;
            M(c4Var, billingResult, jNextLong);
            return billingResult;
        }
        if (billingFlowParams.getDeveloperBillingOptionParams() != null && ((DeveloperProvidedBillingListener) this.f5747f.f19068e) == null) {
            c4 c4Var2 = c4.MISSING_DEVELOPER_PROVIDED_BILLING_LISTENER;
            BillingResult billingResult2 = m.H;
            M(c4Var2, billingResult2, jNextLong);
            return billingResult2;
        }
        if (!F()) {
            c4 c4Var3 = c4.SERVICE_CONNECTION_NOT_READY;
            BillingResult billingResult3 = m.j;
            M(c4Var3, billingResult3, jNextLong);
            Q(billingResult3);
            return billingResult3;
        }
        synchronized (this.f5742a) {
            try {
                z2 = false;
                if (this.j != null) {
                    z2 = this.j.f5776d > 0;
                    i4 = 0;
                } else {
                    i4 = 0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayListZzj = billingFlowParams.zzj();
        List listZzk = billingFlowParams.zzk();
        Iterator it2 = arrayListZzj.iterator();
        SkuDetails skuDetails3 = (SkuDetails) (it2.hasNext() ? it2.next() : null);
        Iterator it3 = listZzk.iterator();
        BillingFlowParams.ProductDetailsParams productDetailsParams5 = (BillingFlowParams.ProductDetailsParams) (it3.hasNext() ? it3.next() : null);
        if (skuDetails3 != null) {
            productId = skuDetails3.getSku();
            productType = skuDetails3.getType();
        } else {
            productId = productDetailsParams5.zza().getProductId();
            productType = productDetailsParams5.zza().getProductType();
        }
        if (productType.equals("subs") && !this.f5751k) {
            x.h("BillingClient", "Current client doesn't support subscriptions.");
            c4 c4Var4 = c4.SUBSCRIPTIONS_NOT_SUPPORTED;
            BillingResult billingResult4 = m.f5801l;
            O(c4Var4, billingResult4, jNextLong, z2);
            Q(billingResult4);
            return billingResult4;
        }
        if (billingFlowParams.f5553b == null && billingFlowParams.f5554c == null) {
            BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams = billingFlowParams.f5555d;
            str = null;
            if (subscriptionUpdateParams.f5578b == null && subscriptionUpdateParams.f5579c == 0 && !billingFlowParams.f5552a && !billingFlowParams.f5558g) {
                com.google.android.gms.internal.play_billing.v vVar3 = billingFlowParams.f5556e;
                if (vVar3 != null) {
                    int size3 = vVar3.size();
                    while (true) {
                        if (i4 < size3) {
                            BillingFlowParams.ProductDetailsParams.SubscriptionProductReplacementParams subscriptionProductReplacementParams4 = ((BillingFlowParams.ProductDetailsParams) vVar3.get(i4)).getSubscriptionProductReplacementParams();
                            i4++;
                            if (subscriptionProductReplacementParams4 != null) {
                            }
                        }
                    }
                }
            }
            if (arrayListZzj.size() <= 1 && !this.f5760t) {
                x.h("BillingClient", "Current client doesn't support multi-item purchases.");
                c4 c4Var5 = c4.MULTI_ITEM_NOT_SUPPORTED;
                BillingResult billingResult5 = m.f5805p;
                O(c4Var5, billingResult5, jNextLong, z2);
                Q(billingResult5);
                return billingResult5;
            }
            if (listZzk.isEmpty() && !this.f5761u) {
                x.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
                c4 c4Var6 = c4.PRODUCT_DETAILS_NOT_SUPPORTED;
                BillingResult billingResult6 = m.f5807r;
                O(c4Var6, billingResult6, jNextLong, z2);
                Q(billingResult6);
                return billingResult6;
            }
            if (!billingFlowParams.f5556e.isEmpty()) {
                billingResultA = m.f5799i;
                j = jNextLong;
                z8 = z2;
                skuDetails = skuDetails3;
                productDetailsParams2 = productDetailsParams5;
                str2 = productId;
            } else {
                productDetailsParams = (BillingFlowParams.ProductDetailsParams) billingFlowParams.f5556e.get(0);
                i10 = 1;
                while (true) {
                    j = jNextLong;
                    if (i10 < billingFlowParams.f5556e.size()) {
                        String strZza = productDetailsParams.zza().zza();
                        map = new HashMap();
                        hashSet = new HashSet();
                        vVar = billingFlowParams.f5556e;
                        z8 = z2;
                        size = vVar.size();
                        skuDetails = skuDetails3;
                        i11 = 0;
                        z10 = false;
                        while (true) {
                            if (i11 < size) {
                                productDetailsParams2 = productDetailsParams5;
                                str2 = productId;
                                it = hashSet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (z10 && billingFlowParams.f5555d.f5579c != 0) {
                                            billingResultA = m.a(5, "SubscriptionUpdateParams.setSubscriptionReplaceMode and  ProductDetailsParams.setSubscriptionProductReplacementParams cannot be called at the same time.");
                                            break;
                                        }
                                        List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList = productDetailsParams.zza().getOneTimePurchaseOfferDetailsList();
                                        strZzb = productDetailsParams.zzb();
                                        if (strZzb == null && oneTimePurchaseOfferDetailsList != null) {
                                            Iterator<ProductDetails.OneTimePurchaseOfferDetails> it4 = oneTimePurchaseOfferDetailsList.iterator();
                                            do {
                                                if (!it4.hasNext()) {
                                                    next = str;
                                                    break;
                                                }
                                                next = it4.next();
                                            } while (!strZzb.equals(next.getOfferToken()));
                                            if (next != 0 && next.zza() != null) {
                                                billingResultA = m.a(5, "Both autoPayDetails and autoPayBalanceThreshold is required for constructing ProductDetailsParams for autopay.");
                                                break;
                                            }
                                            billingResultA = m.f5799i;
                                            break;
                                        }
                                        billingResultA = m.f5799i;
                                        break;
                                    }
                                    str3 = (String) it.next();
                                    if (!map.containsKey(str3) && ((subscriptionProductReplacementParams = ((BillingFlowParams.ProductDetailsParams) map.get(str3)).getSubscriptionProductReplacementParams()) == null || !subscriptionProductReplacementParams.getOldProductId().equals(str3))) {
                                        billingResultA = m.a(5, "OldProductId must not be one of the products to be purchased. Invalid old product id: " + str3 + ".");
                                        break;
                                    }
                                }
                            } else {
                                i12 = size;
                                productDetailsParams3 = (BillingFlowParams.ProductDetailsParams) vVar.get(i11);
                                vVar2 = vVar;
                                subscriptionProductReplacementParams2 = productDetailsParams3.getSubscriptionProductReplacementParams();
                                if (subscriptionProductReplacementParams2 != null) {
                                    productDetailsParams2 = productDetailsParams5;
                                    if (productDetailsParams3.zza().getProductType().equals("subs")) {
                                        str2 = productId;
                                        if (subscriptionProductReplacementParams2.getReplacementMode() <= 0) {
                                            billingResultA2 = m.a(5, "replacementMode is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams3.zza().getProductId());
                                        } else {
                                            str4 = subscriptionProductReplacementParams2.f5573a;
                                            if (str4 != null || str4.isEmpty()) {
                                                billingResultA2 = m.a(5, "oldProductId is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams3.zza().getProductId());
                                            } else {
                                                billingResultA2 = m.f5799i;
                                            }
                                        }
                                    } else {
                                        str2 = productId;
                                        billingResultA2 = m.a(5, "Non-subscription product cannot have SubscriptionProductReplacementParams. Invalid product id: " + productDetailsParams3.zza().getProductId());
                                    }
                                    if (billingResultA2 != m.f5799i) {
                                    }
                                    billingResultA3 = billingResultA2;
                                } else {
                                    productDetailsParams2 = productDetailsParams5;
                                    str2 = productId;
                                }
                                if (subscriptionProductReplacementParams2 != null && subscriptionProductReplacementParams2.getReplacementMode() == 6) {
                                    if (productDetailsParams3.zzb() != null) {
                                        billingResultA2 = m.a(5, "When using KEEP_EXISTING mode, offerToken in ProductDetailsParams should not be set. Offer token is set for product id: " + productDetailsParams3.zza().getProductId());
                                    } else if (subscriptionProductReplacementParams2.getOldProductId().equals(productDetailsParams3.zza().getProductId())) {
                                        billingResultA2 = m.f5799i;
                                    } else {
                                        billingResultA2 = m.a(5, "When using KEEP_EXISTING mode, oldProductId in SubscriptionProductReplacementParams should be the same as the product id in ProductDetails. Value is invalid for product id: " + productDetailsParams3.zza().getProductId());
                                    }
                                    if (billingResultA2 != m.f5799i) {
                                        billingResultA3 = billingResultA2;
                                    }
                                }
                                if (productDetailsParams3.zza().getSubscriptionOfferDetails() == null && productDetailsParams3.zzb() == null) {
                                    if (subscriptionProductReplacementParams2 == null || subscriptionProductReplacementParams2.getReplacementMode() != 6) {
                                        billingResultA = m.a(5, "offerToken is required for constructing ProductDetailsParams for subscriptions. Missing value for product id: " + productDetailsParams3.zza().getProductId());
                                    }
                                }
                                if (map.containsKey(productDetailsParams3.zza().getProductId())) {
                                    billingResultA = m.a(5, "ProductId can not be duplicated. Invalid product id: " + productDetailsParams3.zza().getProductId() + ".");
                                } else {
                                    map.put(productDetailsParams3.zza().getProductId(), productDetailsParams3);
                                    if (subscriptionProductReplacementParams2 == null) {
                                        if (!productDetailsParams.zza().getProductType().equals("play_pass_subs") || productDetailsParams3.zza().getProductType().equals("play_pass_subs") || strZza.equals(productDetailsParams3.zza().zza())) {
                                            i11++;
                                            vVar = vVar2;
                                            size = i12;
                                            productDetailsParams5 = productDetailsParams2;
                                            productId = str2;
                                        } else {
                                            billingResultA = m.a(5, "All products must have the same package name.");
                                        }
                                    } else if (hashSet.contains(subscriptionProductReplacementParams2.getOldProductId())) {
                                        billingResultA = m.a(5, "OldProductId can not be duplicated. Invalid old product id: " + subscriptionProductReplacementParams2.getOldProductId() + ".");
                                    } else {
                                        hashSet.add(subscriptionProductReplacementParams2.getOldProductId());
                                        z10 = true;
                                        if (productDetailsParams.zza().getProductType().equals("play_pass_subs")) {
                                        }
                                        i11++;
                                        vVar = vVar2;
                                        size = i12;
                                        productDetailsParams5 = productDetailsParams2;
                                        productId = str2;
                                    }
                                }
                            }
                        }
                    } else {
                        productDetailsParams4 = (BillingFlowParams.ProductDetailsParams) billingFlowParams.f5556e.get(i10);
                        if (!productDetailsParams4.zza().getProductType().equals(productDetailsParams.zza().getProductType()) || productDetailsParams4.zza().getProductType().equals("play_pass_subs")) {
                            i10++;
                            jNextLong = j;
                        } else {
                            billingResultA3 = m.a(5, "All products should have same ProductType.");
                            z8 = z2;
                            skuDetails = skuDetails3;
                            productDetailsParams2 = productDetailsParams5;
                            str2 = productId;
                        }
                    }
                    if (billingResultA3 != m.f5799i) {
                        O(c4.INVALID_BILLING_FLOW_PARAMS, billingResultA3, j, z8);
                        Q(billingResultA3);
                        return billingResultA3;
                    }
                    j10 = j;
                    z11 = z8;
                    if (this.f5754n) {
                        z14 = this.f5756p;
                        z15 = this.f5763w;
                        PendingPurchasesParams pendingPurchasesParams = this.E;
                        pendingPurchasesParams.getClass();
                        boolean z26 = pendingPurchasesParams.f5635a;
                        z16 = this.G;
                        String str11 = this.f5744c;
                        String str12 = this.f5745d;
                        z17 = z11;
                        long jLongValue = this.J.longValue();
                        packageName = this.f5748g.getPackageName();
                        int i19 = x.f18143a;
                        bundle2 = new Bundle();
                        x.b(jLongValue, bundle2, str11, str12);
                        bundle2.putLong("billingClientTransactionId", j10);
                        if (billingFlowParams.zzb() != 0) {
                            bundle2.putInt("prorationMode", billingFlowParams.zzb());
                        }
                        if (!TextUtils.isEmpty(billingFlowParams.zze())) {
                            bundle2.putString("accountId", billingFlowParams.zze());
                        }
                        if (!TextUtils.isEmpty(billingFlowParams.zzf())) {
                            bundle2.putString("obfuscatedProfileId", billingFlowParams.zzf());
                        }
                        if (billingFlowParams.zzt()) {
                            bundle2.putBoolean("isOfferPersonalizedByDeveloper", true);
                        }
                        if (!TextUtils.isEmpty(str)) {
                            bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str)));
                        }
                        if (!TextUtils.isEmpty(billingFlowParams.zzh())) {
                            bundle2.putString("oldSkuPurchaseToken", billingFlowParams.zzh());
                        }
                        billingFlowParams.zzg();
                        if (TextUtils.isEmpty(str)) {
                            str7 = str;
                        } else {
                            billingFlowParams.zzg();
                            str7 = str;
                            bundle2.putString("oldSkuPurchaseId", str7);
                        }
                        if (!TextUtils.isEmpty(billingFlowParams.zzi())) {
                            bundle2.putString("originalExternalTransactionId", billingFlowParams.zzi());
                        }
                        if (!TextUtils.isEmpty(str7)) {
                            bundle2.putString("paymentsPurchaseParams", str7);
                        }
                        if (z14) {
                            z18 = true;
                            bundle2.putBoolean("enablePendingPurchases", true);
                        } else {
                            z18 = true;
                        }
                        if (z15 && z26) {
                            bundle2.putBoolean("enablePendingPurchaseForSubscriptions", z18);
                        }
                        if (z16 || billingFlowParams.getDeveloperBillingOptionParams() != null) {
                            bundle2.putBoolean("enableAlternativeBilling", z18);
                        }
                        billingFlowParams.zzc();
                        billingFlowParams.zza();
                        if (billingFlowParams.getDeveloperBillingOptionParams() != null) {
                            if (billingFlowParams.getDeveloperBillingOptionParams().getLinkUri() != null) {
                                bundle2.putString("developerBillingLinkUri", billingFlowParams.getDeveloperBillingOptionParams().getLinkUri().toString());
                            }
                            if (billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode() != 0) {
                                bundle2.putInt("developerBillingLaunchMode", billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode());
                            }
                            bundle2.putInt("developerBillingProgram", billingFlowParams.getDeveloperBillingOptionParams().getBillingProgram());
                        }
                        arrayList = new ArrayList();
                        for (BillingFlowParams.ProductDetailsParams productDetailsParams6 : billingFlowParams.zzk()) {
                            if (productDetailsParams6.getSubscriptionProductReplacementParams() != null) {
                                String productId2 = productDetailsParams6.zza().getProductId();
                                subscriptionProductReplacementParams3 = productDetailsParams6.getSubscriptionProductReplacementParams();
                                d1 d1VarQ = e1.q();
                                l1 l1VarQ = m1.q();
                                long j13 = j10;
                                l1VarQ.d();
                                m1.r((m1) l1VarQ.f17894b, "subs:" + packageName + ":" + productId2);
                                d1VarQ.d();
                                e1.r((e1) d1VarQ.f17894b, (m1) l1VarQ.b());
                                l1 l1VarQ2 = m1.q();
                                String str13 = "subs:" + packageName + ":" + subscriptionProductReplacementParams3.getOldProductId();
                                l1VarQ2.d();
                                m1.r((m1) l1VarQ2.f17894b, str13);
                                d1VarQ.d();
                                e1.s((e1) d1VarQ.f17894b, (m1) l1VarQ2.b());
                                switch (subscriptionProductReplacementParams3.getReplacementMode()) {
                                    case 1:
                                        i18 = 2;
                                        break;
                                    case 2:
                                        i18 = 3;
                                        break;
                                    case 3:
                                        i18 = 4;
                                        break;
                                    case 4:
                                        i18 = 6;
                                        break;
                                    case 5:
                                        i18 = 7;
                                        break;
                                    case 6:
                                        i18 = 8;
                                        break;
                                    case 7:
                                        i18 = 9;
                                        break;
                                    default:
                                        i18 = 1;
                                        break;
                                }
                                d1VarQ.d();
                                e1.t((e1) d1VarQ.f17894b, i18);
                                arrayList.add((e1) d1VarQ.b());
                                j10 = j13;
                            }
                        }
                        j11 = j10;
                        if (!arrayList.isEmpty()) {
                            f1 f1VarQ = com.google.android.gms.internal.play_billing.g1.q();
                            f1VarQ.d();
                            com.google.android.gms.internal.play_billing.g1.r((com.google.android.gms.internal.play_billing.g1) f1VarQ.f17894b, arrayList);
                            bundle2.putByteArray("subscriptionProductReplacementParamsList", ((com.google.android.gms.internal.play_billing.g1) f1VarQ.b()).b());
                        }
                        if (arrayListZzj.isEmpty()) {
                            arrayList2 = new ArrayList<>(listZzk.size() - 1);
                            arrayList3 = new ArrayList<>(listZzk.size() - 1);
                            arrayList4 = new ArrayList<>();
                            arrayList5 = new ArrayList<>();
                            arrayList6 = new ArrayList<>();
                            arrayList7 = new ArrayList<>();
                            i13 = 0;
                            while (i13 < listZzk.size()) {
                                BillingFlowParams.ProductDetailsParams productDetailsParams7 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i13);
                                productDetailsZza = productDetailsParams7.zza();
                                if (!productDetailsZza.f5645h.isEmpty()) {
                                    arrayList4.add(productDetailsZza.f5645h);
                                }
                                strZzb2 = productDetailsParams7.zzb();
                                arrayList5.add(strZzb2);
                                if (!TextUtils.isEmpty(strZzb2) || (arrayList8 = productDetailsZza.f5647k) == null || arrayList8.isEmpty()) {
                                    str9 = productType;
                                } else {
                                    int size4 = arrayList8.size();
                                    str9 = productType;
                                    int i20 = 0;
                                    while (true) {
                                        if (i20 < size4) {
                                            Object obj2 = arrayList8.get(i20);
                                            int i21 = i20 + 1;
                                            int i22 = size4;
                                            ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = (ProductDetails.OneTimePurchaseOfferDetails) obj2;
                                            if (TextUtils.isEmpty(oneTimePurchaseOfferDetails.f5660l) || !Objects.equals(oneTimePurchaseOfferDetails.getOfferToken(), strZzb2)) {
                                                i20 = i21;
                                                size4 = i22;
                                            } else {
                                                str10 = oneTimePurchaseOfferDetails.f5660l;
                                            }
                                        }
                                    }
                                    if (!TextUtils.isEmpty(str10)) {
                                        arrayList6.add(str10);
                                    }
                                    if (i13 > 0) {
                                        arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductId());
                                        arrayList3.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductType());
                                    }
                                    i13++;
                                    productType = str9;
                                }
                                str10 = productDetailsZza.f5646i;
                                if (!TextUtils.isEmpty(str10)) {
                                    arrayList6.add(str10);
                                }
                                if (i13 > 0) {
                                    arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductId());
                                    arrayList3.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductType());
                                }
                                i13++;
                                productType = str9;
                            }
                            str8 = productType;
                            bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                            if (!arrayList7.isEmpty()) {
                                bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                            }
                            if (!arrayList4.isEmpty()) {
                                bundle2.putStringArrayList("skuDetailsTokens", arrayList4);
                            }
                            if (!arrayList6.isEmpty()) {
                                bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                            }
                            if (!arrayList2.isEmpty()) {
                                bundle2.putStringArrayList("additionalSkus", arrayList2);
                                bundle2.putStringArrayList("additionalSkuTypes", arrayList3);
                            }
                        } else {
                            arrayList9 = new ArrayList<>();
                            arrayList10 = new ArrayList<>();
                            arrayList11 = new ArrayList<>();
                            arrayList12 = new ArrayList<>();
                            arrayList13 = new ArrayList<>();
                            size2 = arrayListZzj.size();
                            i16 = 0;
                            z20 = false;
                            z21 = false;
                            z22 = false;
                            z23 = false;
                            while (i16 < size2) {
                                Object obj3 = arrayListZzj.get(i16);
                                int i23 = i16 + 1;
                                int i24 = size2;
                                skuDetails2 = (SkuDetails) obj3;
                                boolean z27 = z20;
                                if (!skuDetails2.f5727b.optString("skuDetailsToken").isEmpty()) {
                                    arrayList9.add(skuDetails2.f5727b.optString("skuDetailsToken"));
                                }
                                String strZzc = skuDetails2.zzc();
                                String strZzb3 = skuDetails2.zzb();
                                iZza = skuDetails2.zza();
                                String strZze = skuDetails2.zze();
                                arrayList10.add(strZzc);
                                z23 |= !TextUtils.isEmpty(strZzc);
                                arrayList11.add(strZzb3);
                                z20 = z27 | (!TextUtils.isEmpty(strZzb3));
                                arrayList12.add(Integer.valueOf(iZza));
                                if (iZza != 0) {
                                    z25 = true;
                                } else {
                                    z25 = false;
                                }
                                z21 |= z25;
                                z22 |= !TextUtils.isEmpty(strZze);
                                arrayList13.add(strZze);
                                i16 = i23;
                                size2 = i24;
                            }
                            z24 = z20;
                            if (!arrayList9.isEmpty()) {
                                bundle2.putStringArrayList("skuDetailsTokens", arrayList9);
                            }
                            if (z23) {
                                bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList10);
                            }
                            if (z24) {
                                bundle2.putStringArrayList("SKU_OFFER_ID_LIST", arrayList11);
                            }
                            if (z21) {
                                bundle2.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList12);
                            }
                            if (z22) {
                                bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList13);
                            }
                            if (arrayListZzj.size() > 1) {
                                arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                                arrayList15 = new ArrayList<>(arrayListZzj.size() - 1);
                                for (i17 = 1; i17 < arrayListZzj.size(); i17++) {
                                    arrayList14.add(((SkuDetails) arrayListZzj.get(i17)).getSku());
                                    arrayList15.add(((SkuDetails) arrayListZzj.get(i17)).getType());
                                }
                                bundle2.putStringArrayList("additionalSkus", arrayList14);
                                bundle2.putStringArrayList("additionalSkuTypes", arrayList15);
                            }
                            str8 = productType;
                        }
                        if (!bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.f5758r) {
                            c4 c4Var7 = c4.OFFER_ID_TOKEN_NOT_SUPPORTED;
                            BillingResult billingResult7 = m.f5806q;
                            O(c4Var7, billingResult7, j11, z17);
                            Q(billingResult7);
                            return billingResult7;
                        }
                        if (skuDetails != null || TextUtils.isEmpty(skuDetails.zzd())) {
                            if (productDetailsParams2 != null || TextUtils.isEmpty(productDetailsParams2.zza().zza())) {
                                z19 = false;
                            } else {
                                bundle2.putString("skuPackageName", productDetailsParams2.zza().zza());
                            }
                            str5 = null;
                            if (!TextUtils.isEmpty(null)) {
                                bundle2.putString("accountName", null);
                            }
                            intent = activity.getIntent();
                            if (intent == null) {
                                x.h("BillingClient", "Activity's intent is null.");
                            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                                String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                                bundle2.putString("proxyPackage", stringExtra);
                                try {
                                    bundle2.putString("proxyPackageVersion", this.f5748g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                                } catch (PackageManager.NameNotFoundException unused) {
                                    bundle2.putString("proxyPackageVersion", "package not found");
                                }
                            }
                            if (this.f5761u || listZzk.isEmpty()) {
                                if (!this.f5759s && z19) {
                                    i15 = 15;
                                } else if (this.f5756p) {
                                    i14 = 9;
                                } else {
                                    i14 = 6;
                                }
                                final Bundle bundle3 = bundle2;
                                final String str14 = str8;
                                final String str15 = str2;
                                futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        Bundle bundleC;
                                        com.google.android.gms.internal.play_billing.g gVar;
                                        a aVar = this.zza;
                                        int i25 = i14;
                                        String str16 = str15;
                                        String str17 = str14;
                                        Bundle bundle4 = bundle3;
                                        aVar.getClass();
                                        try {
                                            synchronized (aVar.f5742a) {
                                                gVar = aVar.f5750i;
                                            }
                                            if (gVar == null) {
                                                return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                            }
                                            return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i25, aVar.f5748g.getPackageName(), str16, str17, bundle4);
                                        } catch (DeadObjectException e10) {
                                            BillingResult billingResult8 = m.j;
                                            String strZza2 = zzcy.zza(e10);
                                            bundleC = x.c(billingResult8, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                            if (strZza2 != null) {
                                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                                            }
                                            return bundleC;
                                        } catch (Exception e11) {
                                            BillingResult billingResult9 = m.f5798h;
                                            String strZza3 = zzcy.zza(e11);
                                            bundleC = x.c(billingResult9, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                            if (strZza3 != null) {
                                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                            }
                                            return bundleC;
                                        }
                                    }
                                }, 5000L, null, this.f5746e, a());
                                str6 = str14;
                                r7 = bundle3;
                                z12 = z17;
                            } else {
                                i15 = 17;
                            }
                            i14 = i15;
                            final Bundle bundle4 = bundle2;
                            final String str16 = str8;
                            final String str17 = str2;
                            futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    Bundle bundleC;
                                    com.google.android.gms.internal.play_billing.g gVar;
                                    a aVar = this.zza;
                                    int i25 = i14;
                                    String str18 = str17;
                                    String str19 = str16;
                                    Bundle bundle5 = bundle4;
                                    aVar.getClass();
                                    try {
                                        synchronized (aVar.f5742a) {
                                            gVar = aVar.f5750i;
                                        }
                                        if (gVar == null) {
                                            return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                        }
                                        return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i25, aVar.f5748g.getPackageName(), str18, str19, bundle5);
                                    } catch (DeadObjectException e10) {
                                        BillingResult billingResult8 = m.j;
                                        String strZza2 = zzcy.zza(e10);
                                        bundleC = x.c(billingResult8, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                        if (strZza2 != null) {
                                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                                        }
                                        return bundleC;
                                    } catch (Exception e11) {
                                        BillingResult billingResult9 = m.f5798h;
                                        String strZza3 = zzcy.zza(e11);
                                        bundleC = x.c(billingResult9, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                        if (strZza3 != null) {
                                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                        }
                                        return bundleC;
                                    }
                                }
                            }, 5000L, null, this.f5746e, a());
                            str6 = str16;
                            r7 = bundle4;
                            z12 = z17;
                        } else {
                            bundle2.putString("skuPackageName", skuDetails.zzd());
                        }
                        z19 = true;
                        str5 = null;
                        if (!TextUtils.isEmpty(null)) {
                            bundle2.putString("accountName", null);
                        }
                        intent = activity.getIntent();
                        if (intent == null) {
                            x.h("BillingClient", "Activity's intent is null.");
                        } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                            String stringExtra2 = intent.getStringExtra("PROXY_PACKAGE");
                            bundle2.putString("proxyPackage", stringExtra2);
                            bundle2.putString("proxyPackageVersion", this.f5748g.getPackageManager().getPackageInfo(stringExtra2, 0).versionName);
                        }
                        if (this.f5761u) {
                            if (!this.f5759s) {
                            }
                            if (this.f5756p) {
                                i14 = 9;
                            } else {
                                i14 = 6;
                            }
                        } else {
                            if (!this.f5759s) {
                            }
                            if (this.f5756p) {
                                i14 = 9;
                            } else {
                                i14 = 6;
                            }
                        }
                        final Bundle bundle5 = bundle2;
                        final String str18 = str8;
                        final String str19 = str2;
                        futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Bundle bundleC;
                                com.google.android.gms.internal.play_billing.g gVar;
                                a aVar = this.zza;
                                int i25 = i14;
                                String str110 = str19;
                                String str111 = str18;
                                Bundle bundle6 = bundle5;
                                aVar.getClass();
                                try {
                                    synchronized (aVar.f5742a) {
                                        gVar = aVar.f5750i;
                                    }
                                    if (gVar == null) {
                                        return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                    }
                                    return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i25, aVar.f5748g.getPackageName(), str110, str111, bundle6);
                                } catch (DeadObjectException e10) {
                                    BillingResult billingResult8 = m.j;
                                    String strZza2 = zzcy.zza(e10);
                                    bundleC = x.c(billingResult8, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                    if (strZza2 != null) {
                                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                                    }
                                    return bundleC;
                                } catch (Exception e11) {
                                    BillingResult billingResult9 = m.f5798h;
                                    String strZza3 = zzcy.zza(e11);
                                    bundleC = x.c(billingResult9, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                    if (strZza3 != null) {
                                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                    }
                                    return bundleC;
                                }
                            }
                        }, 5000L, null, this.f5746e, a());
                        str6 = str18;
                        r7 = bundle5;
                        z12 = z17;
                    } else {
                        j11 = j10;
                        z12 = z11;
                        final String str20 = productType;
                        str5 = str;
                        final String str21 = str2;
                        futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                Bundle bundleC;
                                com.google.android.gms.internal.play_billing.g gVar;
                                a aVar = this.zza;
                                String str22 = str21;
                                String str23 = str20;
                                aVar.getClass();
                                try {
                                    synchronized (aVar.f5742a) {
                                        gVar = aVar.f5750i;
                                    }
                                    if (gVar == null) {
                                        return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                    }
                                    return ((com.google.android.gms.internal.play_billing.e) gVar).l4(aVar.f5748g.getPackageName(), str22, str23);
                                } catch (DeadObjectException e10) {
                                    BillingResult billingResult8 = m.j;
                                    String strZza2 = zzcy.zza(e10);
                                    bundleC = x.c(billingResult8, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                    if (strZza2 != null) {
                                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                                    }
                                    return bundleC;
                                } catch (Exception e11) {
                                    BillingResult billingResult9 = m.f5798h;
                                    String strZza3 = zzcy.zza(e11);
                                    bundleC = x.c(billingResult9, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                    if (strZza3 != null) {
                                        bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                    }
                                    return bundleC;
                                }
                            }
                        }, 5000L, null, this.f5746e, a());
                        str6 = str20;
                        r7 = z11;
                    }
                    try {
                        if (futureB == null) {
                            try {
                                c4 c4Var8 = c4.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                                BillingResult billingResult8 = m.f5793c;
                                O(c4Var8, billingResult8, j11, z12);
                                Q(billingResult8);
                                return billingResult8;
                            } catch (CancellationException e10) {
                                e = e10;
                                r12 = z12;
                                r13 = j11;
                                x.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                c4 c4Var9 = c4.LAUNCH_BILLING_FLOW_TIMEOUT;
                                BillingResult billingResult9 = m.f5800k;
                                P(c4Var9, billingResult9, zzcy.zza(e), r13, r12);
                                Q(billingResult9);
                                return billingResult9;
                            } catch (TimeoutException e11) {
                                e = e11;
                                r12 = z12;
                                r13 = j11;
                                x.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                                c4 c4Var10 = c4.LAUNCH_BILLING_FLOW_TIMEOUT;
                                BillingResult billingResult10 = m.f5800k;
                                P(c4Var10, billingResult10, zzcy.zza(e), r13, r12);
                                Q(billingResult10);
                                return billingResult10;
                            } catch (Exception e12) {
                                e = e12;
                                r10 = z12;
                                r11 = j11;
                                x.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                                c4 c4Var11 = c4.LAUNCH_BILLING_FLOW_EXCEPTION;
                                BillingResult billingResult11 = m.j;
                                P(c4Var11, billingResult11, zzcy.zza(e), r11, r10);
                                Q(billingResult11);
                                return billingResult11;
                            }
                        }
                        z13 = z12;
                        j12 = j11;
                        bundle = (Bundle) futureB.get(5000L, TimeUnit.MILLISECONDS);
                        iA = x.a(bundle, "BillingClient");
                        strF = x.f(bundle, "BillingClient");
                        if (iA != 0) {
                            Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                            intent2.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                            intent2.putExtra("billingClientTransactionId", j12);
                            intent2.putExtra("wasServiceAutoReconnected", z13);
                            activity.startActivity(intent2);
                            return m.f5799i;
                        }
                        x.h("BillingClient", "Unable to buy item, Error response code: " + iA);
                        BillingResult billingResultA4 = m.a(iA, strF);
                        try {
                            if (bundle != null || (obj = bundle.get("LOG_REASON")) == null) {
                                c4VarA = c4.REASON_UNSPECIFIED;
                            } else if (obj instanceof Integer) {
                                c4VarA = c4.a(((Integer) obj).intValue());
                            } else {
                                x.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                c4VarA = c4.REASON_UNSPECIFIED;
                            }
                        } catch (Throwable th3) {
                            x.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th3.getMessage())));
                            c4VarA = c4.REASON_UNSPECIFIED;
                        }
                        if (c4VarA == c4.REASON_UNSPECIFIED) {
                            c4VarA = c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                        }
                        c4 c4Var12 = c4VarA;
                        if (bundle == null) {
                            string = str5;
                        } else {
                            try {
                                string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                            } catch (Throwable th4) {
                                x.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th4.getMessage())));
                                string = str5;
                            }
                        }
                        try {
                            P(c4Var12, billingResultA4, string, j12, z13);
                            Q(billingResultA4);
                            return billingResultA4;
                        } catch (CancellationException e13) {
                            e = e13;
                            r13 = j12;
                            r12 = z13;
                            x.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            c4 c4Var13 = c4.LAUNCH_BILLING_FLOW_TIMEOUT;
                            BillingResult billingResult12 = m.f5800k;
                            P(c4Var13, billingResult12, zzcy.zza(e), r13, r12);
                            Q(billingResult12);
                            return billingResult12;
                        } catch (TimeoutException e14) {
                            e = e14;
                            r13 = j12;
                            r12 = z13;
                            x.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            c4 c4Var14 = c4.LAUNCH_BILLING_FLOW_TIMEOUT;
                            BillingResult billingResult13 = m.f5800k;
                            P(c4Var14, billingResult13, zzcy.zza(e), r13, r12);
                            Q(billingResult13);
                            return billingResult13;
                        } catch (Exception e15) {
                            e = e15;
                            r11 = j12;
                            r10 = z13;
                            x.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            c4 c4Var15 = c4.LAUNCH_BILLING_FLOW_EXCEPTION;
                            BillingResult billingResult14 = m.j;
                            P(c4Var15, billingResult14, zzcy.zza(e), r11, r10);
                            Q(billingResult14);
                            return billingResult14;
                        }
                    } catch (CancellationException e16) {
                        e = e16;
                        r13 = str6;
                        r12 = r7;
                    } catch (TimeoutException e17) {
                        e = e17;
                        r13 = str6;
                        r12 = r7;
                    } catch (Exception e18) {
                        e = e18;
                        r11 = str6;
                        r10 = r7;
                    }
                }
            }
            billingResultA3 = billingResultA;
            if (billingResultA3 != m.f5799i) {
                O(c4.INVALID_BILLING_FLOW_PARAMS, billingResultA3, j, z8);
                Q(billingResultA3);
                return billingResultA3;
            }
            j10 = j;
            z11 = z8;
            if (this.f5754n) {
                z14 = this.f5756p;
                z15 = this.f5763w;
                PendingPurchasesParams pendingPurchasesParams2 = this.E;
                pendingPurchasesParams2.getClass();
                boolean z28 = pendingPurchasesParams2.f5635a;
                z16 = this.G;
                String str110 = this.f5744c;
                String str111 = this.f5745d;
                z17 = z11;
                long jLongValue2 = this.J.longValue();
                packageName = this.f5748g.getPackageName();
                int i110 = x.f18143a;
                bundle2 = new Bundle();
                x.b(jLongValue2, bundle2, str110, str111);
                bundle2.putLong("billingClientTransactionId", j10);
                if (billingFlowParams.zzb() != 0) {
                    bundle2.putInt("prorationMode", billingFlowParams.zzb());
                }
                if (!TextUtils.isEmpty(billingFlowParams.zze())) {
                    bundle2.putString("accountId", billingFlowParams.zze());
                }
                if (!TextUtils.isEmpty(billingFlowParams.zzf())) {
                    bundle2.putString("obfuscatedProfileId", billingFlowParams.zzf());
                }
                if (billingFlowParams.zzt()) {
                    bundle2.putBoolean("isOfferPersonalizedByDeveloper", true);
                }
                if (!TextUtils.isEmpty(str)) {
                    bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str)));
                }
                if (!TextUtils.isEmpty(billingFlowParams.zzh())) {
                    bundle2.putString("oldSkuPurchaseToken", billingFlowParams.zzh());
                }
                billingFlowParams.zzg();
                if (TextUtils.isEmpty(str)) {
                    billingFlowParams.zzg();
                    str7 = str;
                    bundle2.putString("oldSkuPurchaseId", str7);
                } else {
                    str7 = str;
                }
                if (!TextUtils.isEmpty(billingFlowParams.zzi())) {
                    bundle2.putString("originalExternalTransactionId", billingFlowParams.zzi());
                }
                if (!TextUtils.isEmpty(str7)) {
                    bundle2.putString("paymentsPurchaseParams", str7);
                }
                if (z14) {
                    z18 = true;
                    bundle2.putBoolean("enablePendingPurchases", true);
                } else {
                    z18 = true;
                }
                if (z15) {
                    bundle2.putBoolean("enablePendingPurchaseForSubscriptions", z18);
                }
                if (z16) {
                    bundle2.putBoolean("enableAlternativeBilling", z18);
                } else {
                    bundle2.putBoolean("enableAlternativeBilling", z18);
                }
                billingFlowParams.zzc();
                billingFlowParams.zza();
                if (billingFlowParams.getDeveloperBillingOptionParams() != null) {
                    if (billingFlowParams.getDeveloperBillingOptionParams().getLinkUri() != null) {
                        bundle2.putString("developerBillingLinkUri", billingFlowParams.getDeveloperBillingOptionParams().getLinkUri().toString());
                    }
                    if (billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode() != 0) {
                        bundle2.putInt("developerBillingLaunchMode", billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode());
                    }
                    bundle2.putInt("developerBillingProgram", billingFlowParams.getDeveloperBillingOptionParams().getBillingProgram());
                }
                arrayList = new ArrayList();
                while (r6.hasNext()) {
                    if (productDetailsParams6.getSubscriptionProductReplacementParams() != null) {
                        String productId3 = productDetailsParams6.zza().getProductId();
                        subscriptionProductReplacementParams3 = productDetailsParams6.getSubscriptionProductReplacementParams();
                        d1 d1VarQ2 = e1.q();
                        l1 l1VarQ3 = m1.q();
                        long j14 = j10;
                        l1VarQ3.d();
                        m1.r((m1) l1VarQ3.f17894b, "subs:" + packageName + ":" + productId3);
                        d1VarQ2.d();
                        e1.r((e1) d1VarQ2.f17894b, (m1) l1VarQ3.b());
                        l1 l1VarQ4 = m1.q();
                        String str112 = "subs:" + packageName + ":" + subscriptionProductReplacementParams3.getOldProductId();
                        l1VarQ4.d();
                        m1.r((m1) l1VarQ4.f17894b, str112);
                        d1VarQ2.d();
                        e1.s((e1) d1VarQ2.f17894b, (m1) l1VarQ4.b());
                        switch (subscriptionProductReplacementParams3.getReplacementMode()) {
                            case 1:
                                i18 = 2;
                                break;
                            case 2:
                                i18 = 3;
                                break;
                            case 3:
                                i18 = 4;
                                break;
                            case 4:
                                i18 = 6;
                                break;
                            case 5:
                                i18 = 7;
                                break;
                            case 6:
                                i18 = 8;
                                break;
                            case 7:
                                i18 = 9;
                                break;
                            default:
                                i18 = 1;
                                break;
                        }
                        d1VarQ2.d();
                        e1.t((e1) d1VarQ2.f17894b, i18);
                        arrayList.add((e1) d1VarQ2.b());
                        j10 = j14;
                    }
                }
                j11 = j10;
                if (!arrayList.isEmpty()) {
                    f1 f1VarQ2 = com.google.android.gms.internal.play_billing.g1.q();
                    f1VarQ2.d();
                    com.google.android.gms.internal.play_billing.g1.r((com.google.android.gms.internal.play_billing.g1) f1VarQ2.f17894b, arrayList);
                    bundle2.putByteArray("subscriptionProductReplacementParamsList", ((com.google.android.gms.internal.play_billing.g1) f1VarQ2.b()).b());
                }
                if (arrayListZzj.isEmpty()) {
                    arrayList9 = new ArrayList<>();
                    arrayList10 = new ArrayList<>();
                    arrayList11 = new ArrayList<>();
                    arrayList12 = new ArrayList<>();
                    arrayList13 = new ArrayList<>();
                    size2 = arrayListZzj.size();
                    i16 = 0;
                    z20 = false;
                    z21 = false;
                    z22 = false;
                    z23 = false;
                    while (i16 < size2) {
                        Object obj4 = arrayListZzj.get(i16);
                        int i25 = i16 + 1;
                        int i26 = size2;
                        skuDetails2 = (SkuDetails) obj4;
                        boolean z29 = z20;
                        if (!skuDetails2.f5727b.optString("skuDetailsToken").isEmpty()) {
                            arrayList9.add(skuDetails2.f5727b.optString("skuDetailsToken"));
                        }
                        String strZzc2 = skuDetails2.zzc();
                        String strZzb4 = skuDetails2.zzb();
                        iZza = skuDetails2.zza();
                        String strZze2 = skuDetails2.zze();
                        arrayList10.add(strZzc2);
                        z23 |= !TextUtils.isEmpty(strZzc2);
                        arrayList11.add(strZzb4);
                        z20 = z29 | (!TextUtils.isEmpty(strZzb4));
                        arrayList12.add(Integer.valueOf(iZza));
                        if (iZza != 0) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        z21 |= z25;
                        z22 |= !TextUtils.isEmpty(strZze2);
                        arrayList13.add(strZze2);
                        i16 = i25;
                        size2 = i26;
                    }
                    z24 = z20;
                    if (!arrayList9.isEmpty()) {
                        bundle2.putStringArrayList("skuDetailsTokens", arrayList9);
                    }
                    if (z23) {
                        bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList10);
                    }
                    if (z24) {
                        bundle2.putStringArrayList("SKU_OFFER_ID_LIST", arrayList11);
                    }
                    if (z21) {
                        bundle2.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList12);
                    }
                    if (z22) {
                        bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList13);
                    }
                    if (arrayListZzj.size() > 1) {
                        arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                        arrayList15 = new ArrayList<>(arrayListZzj.size() - 1);
                        while (i17 < arrayListZzj.size()) {
                            arrayList14.add(((SkuDetails) arrayListZzj.get(i17)).getSku());
                            arrayList15.add(((SkuDetails) arrayListZzj.get(i17)).getType());
                        }
                        bundle2.putStringArrayList("additionalSkus", arrayList14);
                        bundle2.putStringArrayList("additionalSkuTypes", arrayList15);
                    }
                    str8 = productType;
                } else {
                    arrayList2 = new ArrayList<>(listZzk.size() - 1);
                    arrayList3 = new ArrayList<>(listZzk.size() - 1);
                    arrayList4 = new ArrayList<>();
                    arrayList5 = new ArrayList<>();
                    arrayList6 = new ArrayList<>();
                    arrayList7 = new ArrayList<>();
                    i13 = 0;
                    while (i13 < listZzk.size()) {
                        BillingFlowParams.ProductDetailsParams productDetailsParams8 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i13);
                        productDetailsZza = productDetailsParams8.zza();
                        if (!productDetailsZza.f5645h.isEmpty()) {
                            arrayList4.add(productDetailsZza.f5645h);
                        }
                        strZzb2 = productDetailsParams8.zzb();
                        arrayList5.add(strZzb2);
                        if (TextUtils.isEmpty(strZzb2)) {
                            str9 = productType;
                            str10 = productDetailsZza.f5646i;
                        } else {
                            str9 = productType;
                            str10 = productDetailsZza.f5646i;
                        }
                        if (!TextUtils.isEmpty(str10)) {
                            arrayList6.add(str10);
                        }
                        if (i13 > 0) {
                            arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductId());
                            arrayList3.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductType());
                        }
                        i13++;
                        productType = str9;
                    }
                    str8 = productType;
                    bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                    if (!arrayList7.isEmpty()) {
                        bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                    }
                    if (!arrayList4.isEmpty()) {
                        bundle2.putStringArrayList("skuDetailsTokens", arrayList4);
                    }
                    if (!arrayList6.isEmpty()) {
                        bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                    }
                    if (!arrayList2.isEmpty()) {
                        bundle2.putStringArrayList("additionalSkus", arrayList2);
                        bundle2.putStringArrayList("additionalSkuTypes", arrayList3);
                    }
                }
                if (!bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
                }
                if (skuDetails != null) {
                    if (productDetailsParams2 != null) {
                    }
                    z19 = false;
                } else {
                    if (productDetailsParams2 != null) {
                    }
                    z19 = false;
                }
                str5 = null;
                if (!TextUtils.isEmpty(null)) {
                    bundle2.putString("accountName", null);
                }
                intent = activity.getIntent();
                if (intent == null) {
                    x.h("BillingClient", "Activity's intent is null.");
                } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                    String stringExtra3 = intent.getStringExtra("PROXY_PACKAGE");
                    bundle2.putString("proxyPackage", stringExtra3);
                    bundle2.putString("proxyPackageVersion", this.f5748g.getPackageManager().getPackageInfo(stringExtra3, 0).versionName);
                }
                if (this.f5761u) {
                    if (!this.f5759s) {
                    }
                    if (this.f5756p) {
                        i14 = 9;
                    } else {
                        i14 = 6;
                    }
                } else {
                    if (!this.f5759s) {
                    }
                    if (this.f5756p) {
                        i14 = 9;
                    } else {
                        i14 = 6;
                    }
                }
                final Bundle bundle6 = bundle2;
                final String str113 = str8;
                final String str114 = str2;
                futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleC;
                        com.google.android.gms.internal.play_billing.g gVar;
                        a aVar = this.zza;
                        int i27 = i14;
                        String str115 = str114;
                        String str116 = str113;
                        Bundle bundle7 = bundle6;
                        aVar.getClass();
                        try {
                            synchronized (aVar.f5742a) {
                                gVar = aVar.f5750i;
                            }
                            if (gVar == null) {
                                return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                            }
                            return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i27, aVar.f5748g.getPackageName(), str115, str116, bundle7);
                        } catch (DeadObjectException e19) {
                            BillingResult billingResult15 = m.j;
                            String strZza2 = zzcy.zza(e19);
                            bundleC = x.c(billingResult15, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                            if (strZza2 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                            }
                            return bundleC;
                        } catch (Exception e110) {
                            BillingResult billingResult16 = m.f5798h;
                            String strZza3 = zzcy.zza(e110);
                            bundleC = x.c(billingResult16, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                            if (strZza3 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                            }
                            return bundleC;
                        }
                    }
                }, 5000L, null, this.f5746e, a());
                str6 = str113;
                r7 = bundle6;
                z12 = z17;
            } else {
                j11 = j10;
                z12 = z11;
                final String str22 = productType;
                str5 = str;
                final String str23 = str2;
                futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Bundle bundleC;
                        com.google.android.gms.internal.play_billing.g gVar;
                        a aVar = this.zza;
                        String str24 = str23;
                        String str25 = str22;
                        aVar.getClass();
                        try {
                            synchronized (aVar.f5742a) {
                                gVar = aVar.f5750i;
                            }
                            if (gVar == null) {
                                return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                            }
                            return ((com.google.android.gms.internal.play_billing.e) gVar).l4(aVar.f5748g.getPackageName(), str24, str25);
                        } catch (DeadObjectException e19) {
                            BillingResult billingResult15 = m.j;
                            String strZza2 = zzcy.zza(e19);
                            bundleC = x.c(billingResult15, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                            if (strZza2 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza2);
                            }
                            return bundleC;
                        } catch (Exception e110) {
                            BillingResult billingResult16 = m.f5798h;
                            String strZza3 = zzcy.zza(e110);
                            bundleC = x.c(billingResult16, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                            if (strZza3 != null) {
                                bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                            }
                            return bundleC;
                        }
                    }
                }, 5000L, null, this.f5746e, a());
                str6 = str22;
                r7 = z11;
            }
            if (futureB == null) {
                c4 c4Var16 = c4.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                BillingResult billingResult15 = m.f5793c;
                O(c4Var16, billingResult15, j11, z12);
                Q(billingResult15);
                return billingResult15;
            }
            z13 = z12;
            j12 = j11;
            bundle = (Bundle) futureB.get(5000L, TimeUnit.MILLISECONDS);
            iA = x.a(bundle, "BillingClient");
            strF = x.f(bundle, "BillingClient");
            if (iA != 0) {
                Intent intent3 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                intent3.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                intent3.putExtra("billingClientTransactionId", j12);
                intent3.putExtra("wasServiceAutoReconnected", z13);
                activity.startActivity(intent3);
                return m.f5799i;
            }
            x.h("BillingClient", "Unable to buy item, Error response code: " + iA);
            BillingResult billingResultA5 = m.a(iA, strF);
            if (bundle != null) {
                c4VarA = c4.REASON_UNSPECIFIED;
            } else if (obj instanceof Integer) {
                c4VarA = c4.a(((Integer) obj).intValue());
            } else {
                x.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                c4VarA = c4.REASON_UNSPECIFIED;
            }
            if (c4VarA == c4.REASON_UNSPECIFIED) {
                c4VarA = c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
            }
            c4 c4Var17 = c4VarA;
            if (bundle == null) {
                string = str5;
            } else {
                string = bundle.getString("ADDITIONAL_LOG_DETAILS");
            }
            P(c4Var17, billingResultA5, string, j12, z13);
            Q(billingResultA5);
            return billingResultA5;
        }
        str = null;
        if (!this.f5754n) {
            x.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            c4 c4Var18 = c4.EXTRA_PARAMS_NOT_SUPPORTED;
            BillingResult billingResult16 = m.f5796f;
            O(c4Var18, billingResult16, jNextLong, z2);
            Q(billingResult16);
            return billingResult16;
        }
        if (arrayListZzj.size() <= 1) {
        }
        if (listZzk.isEmpty()) {
        }
        if (!billingFlowParams.f5556e.isEmpty()) {
            productDetailsParams = (BillingFlowParams.ProductDetailsParams) billingFlowParams.f5556e.get(0);
            i10 = 1;
            while (true) {
                j = jNextLong;
                if (i10 < billingFlowParams.f5556e.size()) {
                    String strZza2 = productDetailsParams.zza().zza();
                    map = new HashMap();
                    hashSet = new HashSet();
                    vVar = billingFlowParams.f5556e;
                    z8 = z2;
                    size = vVar.size();
                    skuDetails = skuDetails3;
                    i11 = 0;
                    z10 = false;
                    while (true) {
                        if (i11 < size) {
                            productDetailsParams2 = productDetailsParams5;
                            str2 = productId;
                            it = hashSet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (z10) {
                                        List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList2 = productDetailsParams.zza().getOneTimePurchaseOfferDetailsList();
                                        strZzb = productDetailsParams.zzb();
                                        if (strZzb == null) {
                                            billingResultA = m.f5799i;
                                            break;
                                        }
                                        billingResultA = m.f5799i;
                                        break;
                                    }
                                    List<ProductDetails.OneTimePurchaseOfferDetails> oneTimePurchaseOfferDetailsList3 = productDetailsParams.zza().getOneTimePurchaseOfferDetailsList();
                                    strZzb = productDetailsParams.zzb();
                                    if (strZzb == null) {
                                        billingResultA = m.f5799i;
                                        break;
                                    }
                                    billingResultA = m.f5799i;
                                    break;
                                }
                                str3 = (String) it.next();
                                if (!map.containsKey(str3)) {
                                }
                            }
                        } else {
                            i12 = size;
                            productDetailsParams3 = (BillingFlowParams.ProductDetailsParams) vVar.get(i11);
                            vVar2 = vVar;
                            subscriptionProductReplacementParams2 = productDetailsParams3.getSubscriptionProductReplacementParams();
                            if (subscriptionProductReplacementParams2 != null) {
                                productDetailsParams2 = productDetailsParams5;
                                if (productDetailsParams3.zza().getProductType().equals("subs")) {
                                    str2 = productId;
                                    billingResultA2 = m.a(5, "Non-subscription product cannot have SubscriptionProductReplacementParams. Invalid product id: " + productDetailsParams3.zza().getProductId());
                                } else {
                                    str2 = productId;
                                    if (subscriptionProductReplacementParams2.getReplacementMode() <= 0) {
                                        billingResultA2 = m.a(5, "replacementMode is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams3.zza().getProductId());
                                    } else {
                                        str4 = subscriptionProductReplacementParams2.f5573a;
                                        if (str4 != null) {
                                            billingResultA2 = m.a(5, "oldProductId is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams3.zza().getProductId());
                                        } else {
                                            billingResultA2 = m.a(5, "oldProductId is required for constructing SubscriptionProductReplacementParams. Not correctly set for product id: " + productDetailsParams3.zza().getProductId());
                                        }
                                    }
                                }
                                if (billingResultA2 != m.f5799i) {
                                }
                                billingResultA3 = billingResultA2;
                            } else {
                                productDetailsParams2 = productDetailsParams5;
                                str2 = productId;
                            }
                            if (subscriptionProductReplacementParams2 != null) {
                                if (productDetailsParams3.zzb() != null) {
                                    billingResultA2 = m.a(5, "When using KEEP_EXISTING mode, offerToken in ProductDetailsParams should not be set. Offer token is set for product id: " + productDetailsParams3.zza().getProductId());
                                } else if (subscriptionProductReplacementParams2.getOldProductId().equals(productDetailsParams3.zza().getProductId())) {
                                    billingResultA2 = m.a(5, "When using KEEP_EXISTING mode, oldProductId in SubscriptionProductReplacementParams should be the same as the product id in ProductDetails. Value is invalid for product id: " + productDetailsParams3.zza().getProductId());
                                } else {
                                    billingResultA2 = m.f5799i;
                                }
                                if (billingResultA2 != m.f5799i) {
                                    billingResultA3 = billingResultA2;
                                }
                            }
                            if (productDetailsParams3.zza().getSubscriptionOfferDetails() == null) {
                                if (map.containsKey(productDetailsParams3.zza().getProductId())) {
                                    billingResultA = m.a(5, "ProductId can not be duplicated. Invalid product id: " + productDetailsParams3.zza().getProductId() + ".");
                                } else {
                                    map.put(productDetailsParams3.zza().getProductId(), productDetailsParams3);
                                    if (subscriptionProductReplacementParams2 == null) {
                                        if (productDetailsParams.zza().getProductType().equals("play_pass_subs")) {
                                        }
                                        i11++;
                                        vVar = vVar2;
                                        size = i12;
                                        productDetailsParams5 = productDetailsParams2;
                                        productId = str2;
                                    } else if (hashSet.contains(subscriptionProductReplacementParams2.getOldProductId())) {
                                        billingResultA = m.a(5, "OldProductId can not be duplicated. Invalid old product id: " + subscriptionProductReplacementParams2.getOldProductId() + ".");
                                    } else {
                                        hashSet.add(subscriptionProductReplacementParams2.getOldProductId());
                                        z10 = true;
                                        if (productDetailsParams.zza().getProductType().equals("play_pass_subs")) {
                                        }
                                        i11++;
                                        vVar = vVar2;
                                        size = i12;
                                        productDetailsParams5 = productDetailsParams2;
                                        productId = str2;
                                    }
                                }
                            } else if (map.containsKey(productDetailsParams3.zza().getProductId())) {
                                billingResultA = m.a(5, "ProductId can not be duplicated. Invalid product id: " + productDetailsParams3.zza().getProductId() + ".");
                            } else {
                                map.put(productDetailsParams3.zza().getProductId(), productDetailsParams3);
                                if (subscriptionProductReplacementParams2 == null) {
                                    if (productDetailsParams.zza().getProductType().equals("play_pass_subs")) {
                                    }
                                    i11++;
                                    vVar = vVar2;
                                    size = i12;
                                    productDetailsParams5 = productDetailsParams2;
                                    productId = str2;
                                } else if (hashSet.contains(subscriptionProductReplacementParams2.getOldProductId())) {
                                    billingResultA = m.a(5, "OldProductId can not be duplicated. Invalid old product id: " + subscriptionProductReplacementParams2.getOldProductId() + ".");
                                } else {
                                    hashSet.add(subscriptionProductReplacementParams2.getOldProductId());
                                    z10 = true;
                                    if (productDetailsParams.zza().getProductType().equals("play_pass_subs")) {
                                    }
                                    i11++;
                                    vVar = vVar2;
                                    size = i12;
                                    productDetailsParams5 = productDetailsParams2;
                                    productId = str2;
                                }
                            }
                        }
                    }
                } else {
                    productDetailsParams4 = (BillingFlowParams.ProductDetailsParams) billingFlowParams.f5556e.get(i10);
                    if (productDetailsParams4.zza().getProductType().equals(productDetailsParams.zza().getProductType())) {
                    }
                    i10++;
                    jNextLong = j;
                }
                if (billingResultA3 != m.f5799i) {
                    O(c4.INVALID_BILLING_FLOW_PARAMS, billingResultA3, j, z8);
                    Q(billingResultA3);
                    return billingResultA3;
                }
                j10 = j;
                z11 = z8;
                if (this.f5754n) {
                    z14 = this.f5756p;
                    z15 = this.f5763w;
                    PendingPurchasesParams pendingPurchasesParams3 = this.E;
                    pendingPurchasesParams3.getClass();
                    boolean z210 = pendingPurchasesParams3.f5635a;
                    z16 = this.G;
                    String str115 = this.f5744c;
                    String str116 = this.f5745d;
                    z17 = z11;
                    long jLongValue3 = this.J.longValue();
                    packageName = this.f5748g.getPackageName();
                    int i111 = x.f18143a;
                    bundle2 = new Bundle();
                    x.b(jLongValue3, bundle2, str115, str116);
                    bundle2.putLong("billingClientTransactionId", j10);
                    if (billingFlowParams.zzb() != 0) {
                        bundle2.putInt("prorationMode", billingFlowParams.zzb());
                    }
                    if (!TextUtils.isEmpty(billingFlowParams.zze())) {
                        bundle2.putString("accountId", billingFlowParams.zze());
                    }
                    if (!TextUtils.isEmpty(billingFlowParams.zzf())) {
                        bundle2.putString("obfuscatedProfileId", billingFlowParams.zzf());
                    }
                    if (billingFlowParams.zzt()) {
                        bundle2.putBoolean("isOfferPersonalizedByDeveloper", true);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str)));
                    }
                    if (!TextUtils.isEmpty(billingFlowParams.zzh())) {
                        bundle2.putString("oldSkuPurchaseToken", billingFlowParams.zzh());
                    }
                    billingFlowParams.zzg();
                    if (TextUtils.isEmpty(str)) {
                        billingFlowParams.zzg();
                        str7 = str;
                        bundle2.putString("oldSkuPurchaseId", str7);
                    } else {
                        str7 = str;
                    }
                    if (!TextUtils.isEmpty(billingFlowParams.zzi())) {
                        bundle2.putString("originalExternalTransactionId", billingFlowParams.zzi());
                    }
                    if (!TextUtils.isEmpty(str7)) {
                        bundle2.putString("paymentsPurchaseParams", str7);
                    }
                    if (z14) {
                        z18 = true;
                        bundle2.putBoolean("enablePendingPurchases", true);
                    } else {
                        z18 = true;
                    }
                    if (z15) {
                        bundle2.putBoolean("enablePendingPurchaseForSubscriptions", z18);
                    }
                    if (z16) {
                        bundle2.putBoolean("enableAlternativeBilling", z18);
                    } else {
                        bundle2.putBoolean("enableAlternativeBilling", z18);
                    }
                    billingFlowParams.zzc();
                    billingFlowParams.zza();
                    if (billingFlowParams.getDeveloperBillingOptionParams() != null) {
                        if (billingFlowParams.getDeveloperBillingOptionParams().getLinkUri() != null) {
                            bundle2.putString("developerBillingLinkUri", billingFlowParams.getDeveloperBillingOptionParams().getLinkUri().toString());
                        }
                        if (billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode() != 0) {
                            bundle2.putInt("developerBillingLaunchMode", billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode());
                        }
                        bundle2.putInt("developerBillingProgram", billingFlowParams.getDeveloperBillingOptionParams().getBillingProgram());
                    }
                    arrayList = new ArrayList();
                    while (r6.hasNext()) {
                        if (productDetailsParams6.getSubscriptionProductReplacementParams() != null) {
                            String productId4 = productDetailsParams6.zza().getProductId();
                            subscriptionProductReplacementParams3 = productDetailsParams6.getSubscriptionProductReplacementParams();
                            d1 d1VarQ3 = e1.q();
                            l1 l1VarQ5 = m1.q();
                            long j15 = j10;
                            l1VarQ5.d();
                            m1.r((m1) l1VarQ5.f17894b, "subs:" + packageName + ":" + productId4);
                            d1VarQ3.d();
                            e1.r((e1) d1VarQ3.f17894b, (m1) l1VarQ5.b());
                            l1 l1VarQ6 = m1.q();
                            String str117 = "subs:" + packageName + ":" + subscriptionProductReplacementParams3.getOldProductId();
                            l1VarQ6.d();
                            m1.r((m1) l1VarQ6.f17894b, str117);
                            d1VarQ3.d();
                            e1.s((e1) d1VarQ3.f17894b, (m1) l1VarQ6.b());
                            switch (subscriptionProductReplacementParams3.getReplacementMode()) {
                                case 1:
                                    i18 = 2;
                                    break;
                                case 2:
                                    i18 = 3;
                                    break;
                                case 3:
                                    i18 = 4;
                                    break;
                                case 4:
                                    i18 = 6;
                                    break;
                                case 5:
                                    i18 = 7;
                                    break;
                                case 6:
                                    i18 = 8;
                                    break;
                                case 7:
                                    i18 = 9;
                                    break;
                                default:
                                    i18 = 1;
                                    break;
                            }
                            d1VarQ3.d();
                            e1.t((e1) d1VarQ3.f17894b, i18);
                            arrayList.add((e1) d1VarQ3.b());
                            j10 = j15;
                        }
                    }
                    j11 = j10;
                    if (!arrayList.isEmpty()) {
                        f1 f1VarQ3 = com.google.android.gms.internal.play_billing.g1.q();
                        f1VarQ3.d();
                        com.google.android.gms.internal.play_billing.g1.r((com.google.android.gms.internal.play_billing.g1) f1VarQ3.f17894b, arrayList);
                        bundle2.putByteArray("subscriptionProductReplacementParamsList", ((com.google.android.gms.internal.play_billing.g1) f1VarQ3.b()).b());
                    }
                    if (arrayListZzj.isEmpty()) {
                        arrayList9 = new ArrayList<>();
                        arrayList10 = new ArrayList<>();
                        arrayList11 = new ArrayList<>();
                        arrayList12 = new ArrayList<>();
                        arrayList13 = new ArrayList<>();
                        size2 = arrayListZzj.size();
                        i16 = 0;
                        z20 = false;
                        z21 = false;
                        z22 = false;
                        z23 = false;
                        while (i16 < size2) {
                            Object obj5 = arrayListZzj.get(i16);
                            int i27 = i16 + 1;
                            int i28 = size2;
                            skuDetails2 = (SkuDetails) obj5;
                            boolean z211 = z20;
                            if (!skuDetails2.f5727b.optString("skuDetailsToken").isEmpty()) {
                                arrayList9.add(skuDetails2.f5727b.optString("skuDetailsToken"));
                            }
                            String strZzc3 = skuDetails2.zzc();
                            String strZzb5 = skuDetails2.zzb();
                            iZza = skuDetails2.zza();
                            String strZze3 = skuDetails2.zze();
                            arrayList10.add(strZzc3);
                            z23 |= !TextUtils.isEmpty(strZzc3);
                            arrayList11.add(strZzb5);
                            z20 = z211 | (!TextUtils.isEmpty(strZzb5));
                            arrayList12.add(Integer.valueOf(iZza));
                            if (iZza != 0) {
                                z25 = true;
                            } else {
                                z25 = false;
                            }
                            z21 |= z25;
                            z22 |= !TextUtils.isEmpty(strZze3);
                            arrayList13.add(strZze3);
                            i16 = i27;
                            size2 = i28;
                        }
                        z24 = z20;
                        if (!arrayList9.isEmpty()) {
                            bundle2.putStringArrayList("skuDetailsTokens", arrayList9);
                        }
                        if (z23) {
                            bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList10);
                        }
                        if (z24) {
                            bundle2.putStringArrayList("SKU_OFFER_ID_LIST", arrayList11);
                        }
                        if (z21) {
                            bundle2.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList12);
                        }
                        if (z22) {
                            bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList13);
                        }
                        if (arrayListZzj.size() > 1) {
                            arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                            arrayList15 = new ArrayList<>(arrayListZzj.size() - 1);
                            while (i17 < arrayListZzj.size()) {
                                arrayList14.add(((SkuDetails) arrayListZzj.get(i17)).getSku());
                                arrayList15.add(((SkuDetails) arrayListZzj.get(i17)).getType());
                            }
                            bundle2.putStringArrayList("additionalSkus", arrayList14);
                            bundle2.putStringArrayList("additionalSkuTypes", arrayList15);
                        }
                        str8 = productType;
                    } else {
                        arrayList2 = new ArrayList<>(listZzk.size() - 1);
                        arrayList3 = new ArrayList<>(listZzk.size() - 1);
                        arrayList4 = new ArrayList<>();
                        arrayList5 = new ArrayList<>();
                        arrayList6 = new ArrayList<>();
                        arrayList7 = new ArrayList<>();
                        i13 = 0;
                        while (i13 < listZzk.size()) {
                            BillingFlowParams.ProductDetailsParams productDetailsParams9 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i13);
                            productDetailsZza = productDetailsParams9.zza();
                            if (!productDetailsZza.f5645h.isEmpty()) {
                                arrayList4.add(productDetailsZza.f5645h);
                            }
                            strZzb2 = productDetailsParams9.zzb();
                            arrayList5.add(strZzb2);
                            if (TextUtils.isEmpty(strZzb2)) {
                                str9 = productType;
                                str10 = productDetailsZza.f5646i;
                            } else {
                                str9 = productType;
                                str10 = productDetailsZza.f5646i;
                            }
                            if (!TextUtils.isEmpty(str10)) {
                                arrayList6.add(str10);
                            }
                            if (i13 > 0) {
                                arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductId());
                                arrayList3.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductType());
                            }
                            i13++;
                            productType = str9;
                        }
                        str8 = productType;
                        bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                        if (!arrayList7.isEmpty()) {
                            bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                        }
                        if (!arrayList4.isEmpty()) {
                            bundle2.putStringArrayList("skuDetailsTokens", arrayList4);
                        }
                        if (!arrayList6.isEmpty()) {
                            bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                        }
                        if (!arrayList2.isEmpty()) {
                            bundle2.putStringArrayList("additionalSkus", arrayList2);
                            bundle2.putStringArrayList("additionalSkuTypes", arrayList3);
                        }
                    }
                    if (!bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
                    }
                    if (skuDetails != null) {
                        if (productDetailsParams2 != null) {
                        }
                        z19 = false;
                    } else {
                        if (productDetailsParams2 != null) {
                        }
                        z19 = false;
                    }
                    str5 = null;
                    if (!TextUtils.isEmpty(null)) {
                        bundle2.putString("accountName", null);
                    }
                    intent = activity.getIntent();
                    if (intent == null) {
                        x.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra4 = intent.getStringExtra("PROXY_PACKAGE");
                        bundle2.putString("proxyPackage", stringExtra4);
                        bundle2.putString("proxyPackageVersion", this.f5748g.getPackageManager().getPackageInfo(stringExtra4, 0).versionName);
                    }
                    if (this.f5761u) {
                        if (!this.f5759s) {
                        }
                        if (this.f5756p) {
                            i14 = 9;
                        } else {
                            i14 = 6;
                        }
                    } else {
                        if (!this.f5759s) {
                        }
                        if (this.f5756p) {
                            i14 = 9;
                        } else {
                            i14 = 6;
                        }
                    }
                    final Bundle bundle7 = bundle2;
                    final String str118 = str8;
                    final String str119 = str2;
                    futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle bundleC;
                            com.google.android.gms.internal.play_billing.g gVar;
                            a aVar = this.zza;
                            int i29 = i14;
                            String str1110 = str119;
                            String str1111 = str118;
                            Bundle bundle8 = bundle7;
                            aVar.getClass();
                            try {
                                synchronized (aVar.f5742a) {
                                    gVar = aVar.f5750i;
                                }
                                if (gVar == null) {
                                    return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                }
                                return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i29, aVar.f5748g.getPackageName(), str1110, str1111, bundle8);
                            } catch (DeadObjectException e19) {
                                BillingResult billingResult17 = m.j;
                                String strZza3 = zzcy.zza(e19);
                                bundleC = x.c(billingResult17, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                if (strZza3 != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                }
                                return bundleC;
                            } catch (Exception e110) {
                                BillingResult billingResult18 = m.f5798h;
                                String strZza4 = zzcy.zza(e110);
                                bundleC = x.c(billingResult18, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                if (strZza4 != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza4);
                                }
                                return bundleC;
                            }
                        }
                    }, 5000L, null, this.f5746e, a());
                    str6 = str118;
                    r7 = bundle7;
                    z12 = z17;
                } else {
                    j11 = j10;
                    z12 = z11;
                    final String str24 = productType;
                    str5 = str;
                    final String str25 = str2;
                    futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle bundleC;
                            com.google.android.gms.internal.play_billing.g gVar;
                            a aVar = this.zza;
                            String str26 = str25;
                            String str27 = str24;
                            aVar.getClass();
                            try {
                                synchronized (aVar.f5742a) {
                                    gVar = aVar.f5750i;
                                }
                                if (gVar == null) {
                                    return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                                }
                                return ((com.google.android.gms.internal.play_billing.e) gVar).l4(aVar.f5748g.getPackageName(), str26, str27);
                            } catch (DeadObjectException e19) {
                                BillingResult billingResult17 = m.j;
                                String strZza3 = zzcy.zza(e19);
                                bundleC = x.c(billingResult17, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                if (strZza3 != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                                }
                                return bundleC;
                            } catch (Exception e110) {
                                BillingResult billingResult18 = m.f5798h;
                                String strZza4 = zzcy.zza(e110);
                                bundleC = x.c(billingResult18, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                                if (strZza4 != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza4);
                                }
                                return bundleC;
                            }
                        }
                    }, 5000L, null, this.f5746e, a());
                    str6 = str24;
                    r7 = z11;
                }
                if (futureB == null) {
                    c4 c4Var19 = c4.MISSING_RESULT_FROM_EXECUTE_ASYNC;
                    BillingResult billingResult17 = m.f5793c;
                    O(c4Var19, billingResult17, j11, z12);
                    Q(billingResult17);
                    return billingResult17;
                }
                z13 = z12;
                j12 = j11;
                bundle = (Bundle) futureB.get(5000L, TimeUnit.MILLISECONDS);
                iA = x.a(bundle, "BillingClient");
                strF = x.f(bundle, "BillingClient");
                if (iA != 0) {
                    Intent intent4 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                    intent4.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
                    intent4.putExtra("billingClientTransactionId", j12);
                    intent4.putExtra("wasServiceAutoReconnected", z13);
                    activity.startActivity(intent4);
                    return m.f5799i;
                }
                x.h("BillingClient", "Unable to buy item, Error response code: " + iA);
                BillingResult billingResultA6 = m.a(iA, strF);
                if (bundle != null) {
                    c4VarA = c4.REASON_UNSPECIFIED;
                } else if (obj instanceof Integer) {
                    c4VarA = c4.a(((Integer) obj).intValue());
                } else {
                    x.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                    c4VarA = c4.REASON_UNSPECIFIED;
                }
                if (c4VarA == c4.REASON_UNSPECIFIED) {
                    c4VarA = c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
                }
                c4 c4Var110 = c4VarA;
                if (bundle == null) {
                    string = str5;
                } else {
                    string = bundle.getString("ADDITIONAL_LOG_DETAILS");
                }
                P(c4Var110, billingResultA6, string, j12, z13);
                Q(billingResultA6);
                return billingResultA6;
            }
        }
        billingResultA = m.f5799i;
        j = jNextLong;
        z8 = z2;
        skuDetails = skuDetails3;
        productDetailsParams2 = productDetailsParams5;
        str2 = productId;
        billingResultA3 = billingResultA;
        if (billingResultA3 != m.f5799i) {
            O(c4.INVALID_BILLING_FLOW_PARAMS, billingResultA3, j, z8);
            Q(billingResultA3);
            return billingResultA3;
        }
        j10 = j;
        z11 = z8;
        if (this.f5754n) {
            z14 = this.f5756p;
            z15 = this.f5763w;
            PendingPurchasesParams pendingPurchasesParams4 = this.E;
            pendingPurchasesParams4.getClass();
            boolean z212 = pendingPurchasesParams4.f5635a;
            z16 = this.G;
            String str1110 = this.f5744c;
            String str1111 = this.f5745d;
            z17 = z11;
            long jLongValue4 = this.J.longValue();
            packageName = this.f5748g.getPackageName();
            int i112 = x.f18143a;
            bundle2 = new Bundle();
            x.b(jLongValue4, bundle2, str1110, str1111);
            bundle2.putLong("billingClientTransactionId", j10);
            if (billingFlowParams.zzb() != 0) {
                bundle2.putInt("prorationMode", billingFlowParams.zzb());
            }
            if (!TextUtils.isEmpty(billingFlowParams.zze())) {
                bundle2.putString("accountId", billingFlowParams.zze());
            }
            if (!TextUtils.isEmpty(billingFlowParams.zzf())) {
                bundle2.putString("obfuscatedProfileId", billingFlowParams.zzf());
            }
            if (billingFlowParams.zzt()) {
                bundle2.putBoolean("isOfferPersonalizedByDeveloper", true);
            }
            if (!TextUtils.isEmpty(str)) {
                bundle2.putStringArrayList("skusToReplace", new ArrayList<>(Arrays.asList(str)));
            }
            if (!TextUtils.isEmpty(billingFlowParams.zzh())) {
                bundle2.putString("oldSkuPurchaseToken", billingFlowParams.zzh());
            }
            billingFlowParams.zzg();
            if (TextUtils.isEmpty(str)) {
                billingFlowParams.zzg();
                str7 = str;
                bundle2.putString("oldSkuPurchaseId", str7);
            } else {
                str7 = str;
            }
            if (!TextUtils.isEmpty(billingFlowParams.zzi())) {
                bundle2.putString("originalExternalTransactionId", billingFlowParams.zzi());
            }
            if (!TextUtils.isEmpty(str7)) {
                bundle2.putString("paymentsPurchaseParams", str7);
            }
            if (z14) {
                z18 = true;
                bundle2.putBoolean("enablePendingPurchases", true);
            } else {
                z18 = true;
            }
            if (z15) {
                bundle2.putBoolean("enablePendingPurchaseForSubscriptions", z18);
            }
            if (z16) {
                bundle2.putBoolean("enableAlternativeBilling", z18);
            } else {
                bundle2.putBoolean("enableAlternativeBilling", z18);
            }
            billingFlowParams.zzc();
            billingFlowParams.zza();
            if (billingFlowParams.getDeveloperBillingOptionParams() != null) {
                if (billingFlowParams.getDeveloperBillingOptionParams().getLinkUri() != null) {
                    bundle2.putString("developerBillingLinkUri", billingFlowParams.getDeveloperBillingOptionParams().getLinkUri().toString());
                }
                if (billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode() != 0) {
                    bundle2.putInt("developerBillingLaunchMode", billingFlowParams.getDeveloperBillingOptionParams().getLaunchMode());
                }
                bundle2.putInt("developerBillingProgram", billingFlowParams.getDeveloperBillingOptionParams().getBillingProgram());
            }
            arrayList = new ArrayList();
            while (r6.hasNext()) {
                if (productDetailsParams6.getSubscriptionProductReplacementParams() != null) {
                    String productId5 = productDetailsParams6.zza().getProductId();
                    subscriptionProductReplacementParams3 = productDetailsParams6.getSubscriptionProductReplacementParams();
                    d1 d1VarQ4 = e1.q();
                    l1 l1VarQ7 = m1.q();
                    long j16 = j10;
                    l1VarQ7.d();
                    m1.r((m1) l1VarQ7.f17894b, "subs:" + packageName + ":" + productId5);
                    d1VarQ4.d();
                    e1.r((e1) d1VarQ4.f17894b, (m1) l1VarQ7.b());
                    l1 l1VarQ8 = m1.q();
                    String str1112 = "subs:" + packageName + ":" + subscriptionProductReplacementParams3.getOldProductId();
                    l1VarQ8.d();
                    m1.r((m1) l1VarQ8.f17894b, str1112);
                    d1VarQ4.d();
                    e1.s((e1) d1VarQ4.f17894b, (m1) l1VarQ8.b());
                    switch (subscriptionProductReplacementParams3.getReplacementMode()) {
                        case 1:
                            i18 = 2;
                            break;
                        case 2:
                            i18 = 3;
                            break;
                        case 3:
                            i18 = 4;
                            break;
                        case 4:
                            i18 = 6;
                            break;
                        case 5:
                            i18 = 7;
                            break;
                        case 6:
                            i18 = 8;
                            break;
                        case 7:
                            i18 = 9;
                            break;
                        default:
                            i18 = 1;
                            break;
                    }
                    d1VarQ4.d();
                    e1.t((e1) d1VarQ4.f17894b, i18);
                    arrayList.add((e1) d1VarQ4.b());
                    j10 = j16;
                }
            }
            j11 = j10;
            if (!arrayList.isEmpty()) {
                f1 f1VarQ4 = com.google.android.gms.internal.play_billing.g1.q();
                f1VarQ4.d();
                com.google.android.gms.internal.play_billing.g1.r((com.google.android.gms.internal.play_billing.g1) f1VarQ4.f17894b, arrayList);
                bundle2.putByteArray("subscriptionProductReplacementParamsList", ((com.google.android.gms.internal.play_billing.g1) f1VarQ4.b()).b());
            }
            if (arrayListZzj.isEmpty()) {
                arrayList9 = new ArrayList<>();
                arrayList10 = new ArrayList<>();
                arrayList11 = new ArrayList<>();
                arrayList12 = new ArrayList<>();
                arrayList13 = new ArrayList<>();
                size2 = arrayListZzj.size();
                i16 = 0;
                z20 = false;
                z21 = false;
                z22 = false;
                z23 = false;
                while (i16 < size2) {
                    Object obj6 = arrayListZzj.get(i16);
                    int i29 = i16 + 1;
                    int i210 = size2;
                    skuDetails2 = (SkuDetails) obj6;
                    boolean z213 = z20;
                    if (!skuDetails2.f5727b.optString("skuDetailsToken").isEmpty()) {
                        arrayList9.add(skuDetails2.f5727b.optString("skuDetailsToken"));
                    }
                    String strZzc4 = skuDetails2.zzc();
                    String strZzb6 = skuDetails2.zzb();
                    iZza = skuDetails2.zza();
                    String strZze4 = skuDetails2.zze();
                    arrayList10.add(strZzc4);
                    z23 |= !TextUtils.isEmpty(strZzc4);
                    arrayList11.add(strZzb6);
                    z20 = z213 | (!TextUtils.isEmpty(strZzb6));
                    arrayList12.add(Integer.valueOf(iZza));
                    if (iZza != 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    z21 |= z25;
                    z22 |= !TextUtils.isEmpty(strZze4);
                    arrayList13.add(strZze4);
                    i16 = i29;
                    size2 = i210;
                }
                z24 = z20;
                if (!arrayList9.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList9);
                }
                if (z23) {
                    bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList10);
                }
                if (z24) {
                    bundle2.putStringArrayList("SKU_OFFER_ID_LIST", arrayList11);
                }
                if (z21) {
                    bundle2.putIntegerArrayList("SKU_OFFER_TYPE_LIST", arrayList12);
                }
                if (z22) {
                    bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList13);
                }
                if (arrayListZzj.size() > 1) {
                    arrayList14 = new ArrayList<>(arrayListZzj.size() - 1);
                    arrayList15 = new ArrayList<>(arrayListZzj.size() - 1);
                    while (i17 < arrayListZzj.size()) {
                        arrayList14.add(((SkuDetails) arrayListZzj.get(i17)).getSku());
                        arrayList15.add(((SkuDetails) arrayListZzj.get(i17)).getType());
                    }
                    bundle2.putStringArrayList("additionalSkus", arrayList14);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList15);
                }
                str8 = productType;
            } else {
                arrayList2 = new ArrayList<>(listZzk.size() - 1);
                arrayList3 = new ArrayList<>(listZzk.size() - 1);
                arrayList4 = new ArrayList<>();
                arrayList5 = new ArrayList<>();
                arrayList6 = new ArrayList<>();
                arrayList7 = new ArrayList<>();
                i13 = 0;
                while (i13 < listZzk.size()) {
                    BillingFlowParams.ProductDetailsParams productDetailsParams10 = (BillingFlowParams.ProductDetailsParams) listZzk.get(i13);
                    productDetailsZza = productDetailsParams10.zza();
                    if (!productDetailsZza.f5645h.isEmpty()) {
                        arrayList4.add(productDetailsZza.f5645h);
                    }
                    strZzb2 = productDetailsParams10.zzb();
                    arrayList5.add(strZzb2);
                    if (TextUtils.isEmpty(strZzb2)) {
                        str9 = productType;
                        str10 = productDetailsZza.f5646i;
                    } else {
                        str9 = productType;
                        str10 = productDetailsZza.f5646i;
                    }
                    if (!TextUtils.isEmpty(str10)) {
                        arrayList6.add(str10);
                    }
                    if (i13 > 0) {
                        arrayList2.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductId());
                        arrayList3.add(((BillingFlowParams.ProductDetailsParams) listZzk.get(i13)).zza().getProductType());
                    }
                    i13++;
                    productType = str9;
                }
                str8 = productType;
                bundle2.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                if (!arrayList7.isEmpty()) {
                    bundle2.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                }
                if (!arrayList4.isEmpty()) {
                    bundle2.putStringArrayList("skuDetailsTokens", arrayList4);
                }
                if (!arrayList6.isEmpty()) {
                    bundle2.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                }
                if (!arrayList2.isEmpty()) {
                    bundle2.putStringArrayList("additionalSkus", arrayList2);
                    bundle2.putStringArrayList("additionalSkuTypes", arrayList3);
                }
            }
            if (!bundle2.containsKey("SKU_OFFER_ID_TOKEN_LIST")) {
            }
            if (skuDetails != null) {
                if (productDetailsParams2 != null) {
                }
                z19 = false;
            } else {
                if (productDetailsParams2 != null) {
                }
                z19 = false;
            }
            str5 = null;
            if (!TextUtils.isEmpty(null)) {
                bundle2.putString("accountName", null);
            }
            intent = activity.getIntent();
            if (intent == null) {
                x.h("BillingClient", "Activity's intent is null.");
            } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                String stringExtra5 = intent.getStringExtra("PROXY_PACKAGE");
                bundle2.putString("proxyPackage", stringExtra5);
                bundle2.putString("proxyPackageVersion", this.f5748g.getPackageManager().getPackageInfo(stringExtra5, 0).versionName);
            }
            if (this.f5761u) {
                if (!this.f5759s) {
                }
                if (this.f5756p) {
                    i14 = 9;
                } else {
                    i14 = 6;
                }
            } else {
                if (!this.f5759s) {
                }
                if (this.f5756p) {
                    i14 = 9;
                } else {
                    i14 = 6;
                }
            }
            final Bundle bundle8 = bundle2;
            final String str1113 = str8;
            final String str1114 = str2;
            futureB = b(new Callable() { // from class: com.android.billingclient.api.zzaf
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    com.google.android.gms.internal.play_billing.g gVar;
                    a aVar = this.zza;
                    int i211 = i14;
                    String str1115 = str1114;
                    String str1116 = str1113;
                    Bundle bundle9 = bundle8;
                    aVar.getClass();
                    try {
                        synchronized (aVar.f5742a) {
                            gVar = aVar.f5750i;
                        }
                        if (gVar == null) {
                            return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                        }
                        return ((com.google.android.gms.internal.play_billing.e) gVar).m4(i211, aVar.f5748g.getPackageName(), str1115, str1116, bundle9);
                    } catch (DeadObjectException e19) {
                        BillingResult billingResult18 = m.j;
                        String strZza3 = zzcy.zza(e19);
                        bundleC = x.c(billingResult18, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                        if (strZza3 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                        }
                        return bundleC;
                    } catch (Exception e110) {
                        BillingResult billingResult19 = m.f5798h;
                        String strZza4 = zzcy.zza(e110);
                        bundleC = x.c(billingResult19, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                        if (strZza4 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza4);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.f5746e, a());
            str6 = str1113;
            r7 = bundle8;
            z12 = z17;
        } else {
            j11 = j10;
            z12 = z11;
            final String str26 = productType;
            str5 = str;
            final String str27 = str2;
            futureB = b(new Callable() { // from class: com.android.billingclient.api.zzag
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Bundle bundleC;
                    com.google.android.gms.internal.play_billing.g gVar;
                    a aVar = this.zza;
                    String str28 = str27;
                    String str29 = str26;
                    aVar.getClass();
                    try {
                        synchronized (aVar.f5742a) {
                            gVar = aVar.f5750i;
                        }
                        if (gVar == null) {
                            return x.c(m.j, c4.SERVICE_RESET_TO_NULL);
                        }
                        return ((com.google.android.gms.internal.play_billing.e) gVar).l4(aVar.f5748g.getPackageName(), str28, str29);
                    } catch (DeadObjectException e19) {
                        BillingResult billingResult18 = m.j;
                        String strZza3 = zzcy.zza(e19);
                        bundleC = x.c(billingResult18, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                        if (strZza3 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza3);
                        }
                        return bundleC;
                    } catch (Exception e110) {
                        BillingResult billingResult19 = m.f5798h;
                        String strZza4 = zzcy.zza(e110);
                        bundleC = x.c(billingResult19, c4.LAUNCH_BILLING_FLOW_EXCEPTION);
                        if (strZza4 != null) {
                            bundleC.putString("ADDITIONAL_LOG_DETAILS", strZza4);
                        }
                        return bundleC;
                    }
                }
            }, 5000L, null, this.f5746e, a());
            str6 = str26;
            r7 = z11;
        }
        if (futureB == null) {
            c4 c4Var111 = c4.MISSING_RESULT_FROM_EXECUTE_ASYNC;
            BillingResult billingResult18 = m.f5793c;
            O(c4Var111, billingResult18, j11, z12);
            Q(billingResult18);
            return billingResult18;
        }
        z13 = z12;
        j12 = j11;
        bundle = (Bundle) futureB.get(5000L, TimeUnit.MILLISECONDS);
        iA = x.a(bundle, "BillingClient");
        strF = x.f(bundle, "BillingClient");
        if (iA != 0) {
            Intent intent5 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
            intent5.putExtra("BUY_INTENT", (PendingIntent) bundle.getParcelable("BUY_INTENT"));
            intent5.putExtra("billingClientTransactionId", j12);
            intent5.putExtra("wasServiceAutoReconnected", z13);
            activity.startActivity(intent5);
            return m.f5799i;
        }
        x.h("BillingClient", "Unable to buy item, Error response code: " + iA);
        BillingResult billingResultA7 = m.a(iA, strF);
        if (bundle != null) {
            c4VarA = c4.REASON_UNSPECIFIED;
        } else if (obj instanceof Integer) {
            c4VarA = c4.a(((Integer) obj).intValue());
        } else {
            x.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
            c4VarA = c4.REASON_UNSPECIFIED;
        }
        if (c4VarA == c4.REASON_UNSPECIFIED) {
            c4VarA = c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY;
        }
        c4 c4Var112 = c4VarA;
        if (bundle == null) {
            string = str5;
        } else {
            string = bundle.getString("ADDITIONAL_LOG_DETAILS");
        }
        P(c4Var112, billingResultA7, string, j12, z13);
        Q(billingResultA7);
        return billingResultA7;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void launchExternalLink(final Activity activity, final LaunchExternalLinkParams launchExternalLinkParams, final LaunchExternalLinkResponseListener launchExternalLinkResponseListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        try {
            e(new Callable() { // from class: com.android.billingclient.api.zzas
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    com.google.android.gms.internal.play_billing.g gVar;
                    a aVar = this.zza;
                    LaunchExternalLinkResponseListener launchExternalLinkResponseListener2 = launchExternalLinkResponseListener;
                    LaunchExternalLinkParams launchExternalLinkParams2 = launchExternalLinkParams;
                    Activity activity2 = activity;
                    try {
                        if (!aVar.G()) {
                            aVar.p(launchExternalLinkResponseListener2, m.j, c4.SERVICE_CONNECTION_NOT_READY, null);
                            return null;
                        }
                        if (!aVar.D) {
                            x.h("BillingClient", "Current client doesn't support launch external link.");
                            aVar.p(launchExternalLinkResponseListener2, m.G, c4.LAUNCH_EXTERNAL_LINK_NOT_SUPPORTED, null);
                            return null;
                        }
                        synchronized (aVar.f5742a) {
                            gVar = aVar.f5750i;
                        }
                        if (gVar == null) {
                            aVar.p(launchExternalLinkResponseListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                            return null;
                        }
                        String packageName = aVar.f5748g.getPackageName();
                        String str = aVar.f5744c;
                        String str2 = aVar.f5745d;
                        long jLongValue = aVar.J.longValue();
                        int i4 = x.f18143a;
                        Bundle bundle = new Bundle();
                        x.b(jLongValue, bundle, str, str2);
                        g3 g3VarQ = i3.q();
                        s3 s3VarQ = t3.q();
                        s3VarQ.f(launchExternalLinkParams2.getLinkUri().toString());
                        g3VarQ.f((t3) s3VarQ.b(), "externalOfferUri");
                        s3 s3VarQ2 = t3.q();
                        s3VarQ2.f(String.valueOf(launchExternalLinkParams2.getLaunchMode()));
                        g3VarQ.f((t3) s3VarQ2.b(), "externalOfferLaunchMode");
                        s3 s3VarQ3 = t3.q();
                        s3VarQ3.f(String.valueOf(launchExternalLinkParams2.getLinkType()));
                        g3VarQ.f((t3) s3VarQ3.b(), "externalOfferLinkType");
                        s3 s3VarQ4 = t3.q();
                        s3VarQ4.f(String.valueOf(launchExternalLinkParams2.getBillingProgram()));
                        g3VarQ.f((t3) s3VarQ4.b(), "externalOfferBillingProgram");
                        bundle.putByteArray("REQUEST_PARAMS", ((i3) g3VarQ.b()).b());
                        i iVar = new i(aVar, new WeakReference(activity2), launchExternalLinkResponseListener2);
                        com.google.android.gms.internal.play_billing.e eVar = (com.google.android.gms.internal.play_billing.e) gVar;
                        Parcel parcelN2 = eVar.n2();
                        parcelN2.writeInt(27);
                        parcelN2.writeString(packageName);
                        int i10 = com.google.android.gms.internal.play_billing.i.f18006a;
                        parcelN2.writeInt(1);
                        bundle.writeToParcel(parcelN2, 0);
                        parcelN2.writeStrongBinder(iVar);
                        eVar.h4(parcelN2, 1901);
                        return null;
                    } catch (RuntimeException e10) {
                        aVar.p(launchExternalLinkResponseListener2, m.f5798h, c4.SERVICE_CALL_EXCEPTION, e10);
                        return null;
                    }
                }
            }, new Runnable() { // from class: com.android.billingclient.api.zzat
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.p(launchExternalLinkResponseListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
                }
            }, s());
        } catch (Exception e10) {
            p(launchExternalLinkResponseListener, v(), c4.SERVICE_CALL_EXCEPTION, e10);
        }
    }

    public final void m(ExternalOfferAvailabilityListener externalOfferAvailabilityListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 23, billingResult, zzcy.zza(exc));
        externalOfferAvailabilityListener.onExternalOfferAvailabilityResponse(billingResult);
    }

    public final void n(ExternalOfferInformationDialogListener externalOfferInformationDialogListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 25, billingResult, zzcy.zza(exc));
        externalOfferInformationDialogListener.onExternalOfferInformationDialogResponse(billingResult);
    }

    public final void o(BillingConfigResponseListener billingConfigResponseListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        x.i("BillingClient", "getBillingConfig got an exception.", exc);
        N(c4Var, 13, billingResult, zzcy.zza(exc));
        billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
    }

    public final void p(LaunchExternalLinkResponseListener launchExternalLinkResponseListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 37, billingResult, zzcy.zza(exc));
        launchExternalLinkResponseListener.onLaunchExternalLinkResponse(billingResult);
    }

    @Override // com.android.billingclient.api.BillingClient
    public void queryProductDetailsAsync(final QueryProductDetailsParams queryProductDetailsParams, final ProductDetailsResponseListener productDetailsResponseListener) {
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbf
            @Override // java.util.concurrent.Callable
            public final Object call() {
                u8.m mVar;
                com.google.android.gms.internal.play_billing.g gVar;
                int i4;
                ArrayList arrayList;
                a aVar = this.zza;
                ProductDetailsResponseListener productDetailsResponseListener2 = productDetailsResponseListener;
                QueryProductDetailsParams queryProductDetailsParams2 = queryProductDetailsParams;
                Exception exc = null;
                if (!aVar.G()) {
                    c4 c4Var = c4.SERVICE_CONNECTION_NOT_READY;
                    BillingResult billingResult = m.j;
                    aVar.L(7, billingResult, c4Var);
                    t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
                    z zVar = z.f18156e;
                    productDetailsResponseListener2.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zVar, zVar));
                    return null;
                }
                if (!aVar.f5761u) {
                    x.h("BillingClient", "Querying product details is not supported.");
                    c4 c4Var2 = c4.PRODUCT_DETAILS_NOT_SUPPORTED;
                    BillingResult billingResult2 = m.f5807r;
                    aVar.L(7, billingResult2, c4Var2);
                    t tVar2 = com.google.android.gms.internal.play_billing.v.f18118b;
                    z zVar2 = z.f18156e;
                    productDetailsResponseListener2.onProductDetailsResponse(billingResult2, new QueryProductDetailsResult(zVar2, zVar2));
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                String strZzb = queryProductDetailsParams2.zzb();
                com.google.android.gms.internal.play_billing.v vVarZza = queryProductDetailsParams2.zza();
                int size = vVarZza.size();
                int i10 = 0;
                while (i10 < size) {
                    int i11 = i10 + 20;
                    ArrayList arrayList4 = new ArrayList(vVarZza.subList(i10, i11 > size ? size : i11));
                    ArrayList<String> arrayList5 = new ArrayList<>();
                    int size2 = arrayList4.size();
                    for (int i12 = 0; i12 < size2; i12++) {
                        arrayList5.add(((QueryProductDetailsParams.Product) arrayList4.get(i12)).zza());
                    }
                    Bundle bundle = new Bundle();
                    bundle.putStringArrayList("ITEM_ID_LIST", arrayList5);
                    String str = aVar.f5744c;
                    bundle.putString("playBillingLibraryVersion", str);
                    try {
                        synchronized (aVar.f5742a) {
                            gVar = aVar.f5750i;
                        }
                        if (gVar == null) {
                            mVar = aVar.t(m.j, c4.SERVICE_RESET_TO_NULL, "Service has been reset to null.", exc);
                        } else {
                            boolean z2 = aVar.f5763w && aVar.E.f5635a;
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            aVar.c();
                            hc hcVar = new hc(z2);
                            int i13 = true != aVar.f5764x ? 17 : 20;
                            String packageName = aVar.f5748g.getPackageName();
                            com.google.android.gms.internal.play_billing.v vVar = vVarZza;
                            Bundle bundleD = x.d(str, aVar.f5745d, arrayList4, hcVar, aVar.J.longValue());
                            ArrayList arrayList6 = arrayList4;
                            Bundle bundleP4 = ((com.google.android.gms.internal.play_billing.e) gVar).p4(i13, packageName, strZzb, bundle, bundleD);
                            if (bundleP4 == null) {
                                mVar = aVar.t(m.A, c4.NULL_BUNDLE_FROM_GET_SKU_DETAILS_SERVICE_CALL, "queryProductDetailsAsync got empty product details response.", null);
                            } else if (bundleP4.containsKey("DETAILS_LIST")) {
                                ArrayList<String> stringArrayList = bundleP4.getStringArrayList("DETAILS_LIST");
                                if (stringArrayList == null) {
                                    mVar = aVar.t(m.A, c4.NULL_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "queryProductDetailsAsync got null response list", null);
                                } else {
                                    ArrayList arrayList7 = new ArrayList();
                                    int size3 = stringArrayList.size();
                                    for (int i14 = 0; i14 < size3; i14++) {
                                        try {
                                            ProductDetails productDetails = new ProductDetails(stringArrayList.get(i14));
                                            x.g("BillingClient", "Got product details: ".concat(productDetails.toString()));
                                            arrayList7.add(productDetails);
                                        } catch (JSONException e10) {
                                            mVar = aVar.t(m.a(6, "Error trying to decode SkuDetails."), c4.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode ProductDetails. \n Exception: ", e10);
                                        }
                                    }
                                    ArrayList<String> stringArrayList2 = bundleP4.getStringArrayList("UNFETCHED_PRODUCT_LIST");
                                    new ArrayList();
                                    try {
                                        ArrayList arrayList8 = new ArrayList();
                                        if (stringArrayList2 != null) {
                                            int size4 = stringArrayList2.size();
                                            int i15 = 0;
                                            while (i15 < size4) {
                                                String str2 = stringArrayList2.get(i15);
                                                i15++;
                                                UnfetchedProduct unfetchedProduct = new UnfetchedProduct(str2);
                                                x.g("BillingClient", "Got unfetchedProduct: ".concat(unfetchedProduct.toString()));
                                                arrayList8.add(unfetchedProduct);
                                            }
                                        } else {
                                            int size5 = arrayList6.size();
                                            int i16 = 0;
                                            while (i16 < size5) {
                                                Object obj = arrayList6.get(i16);
                                                i16++;
                                                QueryProductDetailsParams.Product product = (QueryProductDetailsParams.Product) obj;
                                                int size6 = arrayList7.size();
                                                int i17 = 0;
                                                while (true) {
                                                    if (i17 >= size6) {
                                                        i4 = size5;
                                                        arrayList = arrayList6;
                                                        arrayList8.add(new UnfetchedProduct(new JSONObject().put(InAppPurchaseMetaData.KEY_PRODUCT_ID, product.zza()).put(HandleInvocationsFromAdViewer.KEY_AD_TYPE, product.zzb()).put("statusCode", 0).toString()));
                                                        break;
                                                    }
                                                    Object obj2 = arrayList7.get(i17);
                                                    i17++;
                                                    ProductDetails productDetails2 = (ProductDetails) obj2;
                                                    i4 = size5;
                                                    arrayList = arrayList6;
                                                    if (product.zza().equals(productDetails2.getProductId()) && product.zzb().equals(productDetails2.getProductType())) {
                                                        break;
                                                    }
                                                    size5 = i4;
                                                    arrayList6 = arrayList;
                                                }
                                                size5 = i4;
                                                arrayList6 = arrayList;
                                            }
                                        }
                                        arrayList2.addAll(arrayList7);
                                        arrayList3.addAll(arrayList8);
                                        i10 = i11;
                                        vVarZza = vVar;
                                        exc = null;
                                    } catch (JSONException e11) {
                                        mVar = aVar.t(m.a(6, "Error trying to decode SkuDetails."), c4.ERROR_DECODING_SKU_DETAILS, "Got a JSON exception trying to decode UnfetchedProduct. \n Exception: ", e11);
                                    }
                                }
                            } else {
                                int iA = x.a(bundleP4, "BillingClient");
                                String strF = x.f(bundleP4, "BillingClient");
                                mVar = iA != 0 ? aVar.t(m.a(iA, strF), c4.BILLING_RESULT_RECEIVED_FROM_PHONESKY, l.c.e(iA, "getSkuDetails() failed for queryProductDetailsAsync. Response code: "), null) : aVar.t(m.a(6, strF), c4.MISSING_DETAILS_LIST_IN_GET_SKU_DETAILS_RESPONSE, "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync.", null);
                            }
                        }
                    } catch (DeadObjectException e12) {
                        mVar = aVar.t(m.j, c4.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e12);
                    } catch (Exception e13) {
                        mVar = aVar.t(m.f5798h, c4.GET_SKU_DETAILS_SERVICE_CALL_EXCEPTION, "queryProductDetailsAsync got a remote exception (try to reconnect).", e13);
                    }
                    productDetailsResponseListener2.onProductDetailsResponse(m.a(mVar.f33374b, (String) mVar.f33377e), new QueryProductDetailsResult((ArrayList) mVar.f33375c, (ArrayList) mVar.f33376d));
                    return null;
                }
                mVar = new u8.m(0, "", arrayList2, arrayList3);
                productDetailsResponseListener2.onProductDetailsResponse(m.a(mVar.f33374b, (String) mVar.f33377e), new QueryProductDetailsResult((ArrayList) mVar.f33375c, (ArrayList) mVar.f33376d));
                return null;
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                ProductDetailsResponseListener productDetailsResponseListener2 = productDetailsResponseListener;
                BillingResult billingResult = m.f5800k;
                aVar.L(7, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
                z zVar = z.f18156e;
                productDetailsResponseListener2.onProductDetailsResponse(billingResult, new QueryProductDetailsResult(zVar, zVar));
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(7, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
            z zVar = z.f18156e;
            productDetailsResponseListener.onProductDetailsResponse(billingResultV, new QueryProductDetailsResult(zVar, zVar));
        }
    }

    @Override // com.android.billingclient.api.BillingClient
    public final void queryPurchasesAsync(QueryPurchasesParams queryPurchasesParams, final PurchasesResponseListener purchasesResponseListener) {
        if (b(new u6.c(this, purchasesResponseListener, queryPurchasesParams.zza(), queryPurchasesParams.getIncludeSuspendedSubscriptions()), DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbj
            @Override // java.lang.Runnable
            public final void run() {
                a aVar = this.zza;
                PurchasesResponseListener purchasesResponseListener2 = purchasesResponseListener;
                BillingResult billingResult = m.f5800k;
                aVar.L(9, billingResult, c4.EXECUTE_ASYNC_TIMEOUT);
                t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
                purchasesResponseListener2.onQueryPurchasesResponse(billingResult, z.f18156e);
            }
        }, s(), a()) == null) {
            BillingResult billingResultV = v();
            L(9, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
            t tVar = com.google.android.gms.internal.play_billing.v.f18118b;
            purchasesResponseListener.onQueryPurchasesResponse(billingResultV, z.f18156e);
        }
    }

    public final Handler s() {
        return Looper.myLooper() == null ? this.f5746e : new Handler(Looper.myLooper());
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showAlternativeBillingOnlyInformationDialog(final Activity activity, final AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!F()) {
            BillingResult billingResult = m.j;
            L(16, billingResult, c4.SERVICE_CONNECTION_NOT_READY);
            return billingResult;
        }
        if (!this.f5765y) {
            x.h("BillingClient", "Current Play Store version doesn't support alternative billing only.");
            BillingResult billingResult2 = m.C;
            L(16, billingResult2, c4.ALTERNATIVE_BILLING_ONLY_NOT_SUPPORTED);
            return billingResult2;
        }
        Handler handler = this.f5746e;
        final b bVar = new b(this, handler, alternativeBillingOnlyInformationDialogListener);
        if (b(new Callable() { // from class: com.android.billingclient.api.zzah
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener2 = alternativeBillingOnlyInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = bVar;
                aVar.getClass();
                try {
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.x(alternativeBillingOnlyInformationDialogListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    ((com.google.android.gms.internal.play_billing.e) gVar).s4(packageName, bundle, new f(new WeakReference(activity2), resultReceiver));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.x(alternativeBillingOnlyInformationDialogListener2, m.j, c4.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.x(alternativeBillingOnlyInformationDialogListener2, m.f5798h, c4.SHOW_ALTERNATIVE_BILLING_ONLY_DIALOG_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzai
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.x(alternativeBillingOnlyInformationDialogListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, a()) != null) {
            return m.f5799i;
        }
        BillingResult billingResultV = v();
        L(16, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
        return billingResultV;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showExternalOfferInformationDialog(final Activity activity, final ExternalOfferInformationDialogListener externalOfferInformationDialogListener) {
        if (activity == null) {
            throw new IllegalArgumentException("Please provide a valid activity.");
        }
        if (!F()) {
            BillingResult billingResult = m.j;
            L(25, billingResult, c4.SERVICE_CONNECTION_NOT_READY);
            return billingResult;
        }
        if (!this.f5766z) {
            x.h("BillingClient", "Current Play Store version doesn't support external offer.");
            BillingResult billingResult2 = m.f5809t;
            L(25, billingResult2, c4.EXTERNAL_OFFER_NOT_SUPPORTED);
            return billingResult2;
        }
        Handler handler = this.f5746e;
        final c cVar = new c(this, handler, externalOfferInformationDialogListener);
        if (b(new Callable() { // from class: com.android.billingclient.api.zzbc
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                ExternalOfferInformationDialogListener externalOfferInformationDialogListener2 = externalOfferInformationDialogListener;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = cVar;
                aVar.getClass();
                try {
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.n(externalOfferInformationDialogListener2, m.j, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    String packageName = aVar.f5748g.getPackageName();
                    String str = aVar.f5744c;
                    String str2 = aVar.f5745d;
                    long jLongValue = aVar.J.longValue();
                    int i4 = x.f18143a;
                    Bundle bundle = new Bundle();
                    x.b(jLongValue, bundle, str, str2);
                    h hVar = new h(new WeakReference(activity2), resultReceiver);
                    com.google.android.gms.internal.play_billing.e eVar = (com.google.android.gms.internal.play_billing.e) gVar;
                    Parcel parcelN2 = eVar.n2();
                    parcelN2.writeInt(22);
                    parcelN2.writeString(packageName);
                    int i10 = com.google.android.gms.internal.play_billing.i.f18006a;
                    parcelN2.writeInt(1);
                    bundle.writeToParcel(parcelN2, 0);
                    parcelN2.writeStrongBinder(hVar);
                    eVar.h4(parcelN2, 1901);
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.n(externalOfferInformationDialogListener2, m.j, c4.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.n(externalOfferInformationDialogListener2, m.f5798h, c4.SHOW_EXTERNAL_PAYMENT_DIALOG_SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, DisplayRecoverer.DEFAULT_MAX_BACKGROUND_AGE_MS, new Runnable() { // from class: com.android.billingclient.api.zzbd
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.n(externalOfferInformationDialogListener, m.f5800k, c4.EXECUTE_ASYNC_TIMEOUT, null);
            }
        }, handler, a()) != null) {
            return m.f5799i;
        }
        BillingResult billingResultV = v();
        L(25, billingResultV, c4.MISSING_RESULT_FROM_EXECUTE_ASYNC);
        return billingResultV;
    }

    @Override // com.android.billingclient.api.BillingClient
    public final BillingResult showInAppMessages(final Activity activity, InAppMessageParams inAppMessageParams, InAppMessageResponseListener inAppMessageResponseListener) {
        if (!F()) {
            x.h("BillingClient", "Service disconnected.");
            return m.j;
        }
        if (!this.f5757q) {
            x.h("BillingClient", "Current client doesn't support showing in-app messages.");
            return m.f5808s;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        final Bundle bundle = new Bundle();
        bundle.putBinder("KEY_WINDOW_TOKEN", windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.f5744c);
        String str = this.f5745d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.f5621a);
        Handler handler = this.f5746e;
        final fa.c cVar = new fa.c(this, handler, inAppMessageResponseListener);
        b(new Callable() { // from class: com.android.billingclient.api.zzbh
            @Override // java.util.concurrent.Callable
            public final Object call() {
                com.google.android.gms.internal.play_billing.g gVar;
                a aVar = this.zza;
                Bundle bundle2 = bundle;
                Activity activity2 = activity;
                ResultReceiver resultReceiver = cVar;
                aVar.getClass();
                try {
                    synchronized (aVar.f5742a) {
                        gVar = aVar.f5750i;
                    }
                    if (gVar == null) {
                        aVar.y(-1, c4.SERVICE_RESET_TO_NULL, null);
                        return null;
                    }
                    ((com.google.android.gms.internal.play_billing.e) gVar).w4(aVar.f5748g.getPackageName(), bundle2, new j(new WeakReference(activity2), resultReceiver));
                    return null;
                } catch (DeadObjectException e10) {
                    aVar.y(-1, c4.SERVICE_CALL_EXCEPTION, e10);
                    return null;
                } catch (Exception e11) {
                    aVar.y(6, c4.SERVICE_CALL_EXCEPTION, e11);
                    return null;
                }
            }
        }, 5000L, null, handler, a());
        return m.f5799i;
    }

    @Override // com.android.billingclient.api.BillingClient
    public void startConnection(BillingClientStateListener billingClientStateListener) {
        D(billingClientStateListener, 0);
    }

    public final u8.m t(BillingResult billingResult, c4 c4Var, String str, Exception exc) {
        x.i("BillingClient", str, exc);
        N(c4Var, 7, billingResult, zzcy.zza(exc));
        return new u8.m(billingResult.getResponseCode(), billingResult.getDebugMessage(), new ArrayList(), new ArrayList());
    }

    public final BillingResult u(int i4) {
        x.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        y3 y3VarR = a4.r();
        y3VarR.d();
        a4.q((a4) y3VarR.f17894b, 6);
        v4 v4VarQ = w4.q();
        v4VarQ.d();
        w4.v((w4) v4VarQ.f17894b);
        v4VarQ.f(i4 > 0);
        v4VarQ.g(i4);
        y3VarR.d();
        a4.w((a4) y3VarR.f17894b, (w4) v4VarQ.b());
        A((a4) y3VarR.b());
        return m.f5799i;
    }

    public final BillingResult v() {
        int[] iArr = {0, 3};
        synchronized (this.f5742a) {
            for (int i4 = 0; i4 < 2; i4++) {
                if (this.f5743b == iArr[i4]) {
                    return m.j;
                }
            }
            return m.f5798h;
        }
    }

    public final w0 w(final int i4) {
        if (this.F && !H()) {
            return we.c.p(new b5() { // from class: com.android.billingclient.api.zzad
                @Override // com.google.android.gms.internal.play_billing.b5
                public final Object zza(a5 a5Var) {
                    a aVar = this.zza;
                    aVar.D(new u6.d(aVar, a5Var), i4);
                    return "reconnectIfNeeded";
                }
            });
        }
        x.g("BillingClient", "Already connected or not opted into auto reconnection.");
        return new v0(m.f5799i);
    }

    public final void x(AlternativeBillingOnlyInformationDialogListener alternativeBillingOnlyInformationDialogListener, BillingResult billingResult, c4 c4Var, Exception exc) {
        N(c4Var, 16, billingResult, zzcy.zza(exc));
        alternativeBillingOnlyInformationDialogListener.onAlternativeBillingOnlyInformationDialogResponse(billingResult);
    }

    public final void y(int i4, c4 c4Var, Exception exc) {
        x3 x3Var;
        x.i("BillingClient", "showInAppMessages error.", exc);
        String strZza = zzcy.zza(exc);
        try {
            b4 b4VarR = d4.r();
            b4VarR.g(i4);
            b4VarR.f(c4Var);
            if (strZza != null) {
                b4VarR.d();
                d4.s((d4) b4VarR.f17894b, strZza);
            }
            w3 w3VarT = x3.t();
            w3VarT.f(b4VarR);
            w3VarT.h(30);
            x3Var = (x3) w3VarT.b();
        } catch (Throwable th2) {
            x.i("BillingLogger", "Unable to create logging payload", th2);
            x3Var = null;
        }
        this.f5749h.m(x3Var);
    }

    public final void z(x3 x3Var) {
        try {
            this.f5749h.n(x3Var, this.f5753m);
        } catch (Throwable th2) {
            x.i("BillingClient", "Unable to log.", th2);
        }
    }

    public a(Context context, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = o.f18057a;
        this.f5744c = "8.3.0";
        String strD = d();
        this.f5745d = strD;
        this.f5748g = context.getApplicationContext();
        h4 h4VarA = i4.A();
        h4VarA.d();
        i4.y((i4) h4VarA.f17894b);
        if (strD != null) {
            h4VarA.d();
            i4.z((i4) h4VarA.f17894b, strD);
        }
        String packageName = this.f5748g.getPackageName();
        h4VarA.d();
        i4.r((i4) h4VarA.f17894b, packageName);
        h4VarA.d();
        i4.E((i4) h4VarA.f17894b, jNextLong);
        boolean z2 = builder.f5550k;
        h4VarA.d();
        i4.x((i4) h4VarA.f17894b, z2);
        int i4 = Build.VERSION.SDK_INT;
        h4VarA.d();
        i4.B((i4) h4VarA.f17894b, i4);
        h4VarA.f();
        I(h4VarA, context);
        try {
            int i10 = this.f5748g.getPackageManager().getPackageInfo(this.f5748g.getPackageName(), 0).versionCode;
            h4VarA.d();
            i4.C((i4) h4VarA.f17894b, i10);
        } catch (Throwable th2) {
            x.i("BillingClient", "Error getting app version code.", th2);
        }
        this.f5749h = new v(this.f5748g, (i4) h4VarA.b());
        this.f5748g.getPackageName();
        this.F = builder.f5550k;
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = o.f18057a;
        this.f5744c = "8.3.0";
        String strD = d();
        this.f5745d = strD;
        this.f5748g = context.getApplicationContext();
        h4 h4VarA = i4.A();
        h4VarA.d();
        i4.y((i4) h4VarA.f17894b);
        if (strD != null) {
            h4VarA.d();
            i4.z((i4) h4VarA.f17894b, strD);
        }
        String packageName = this.f5748g.getPackageName();
        h4VarA.d();
        i4.r((i4) h4VarA.f17894b, packageName);
        h4VarA.d();
        i4.E((i4) h4VarA.f17894b, jNextLong);
        boolean z2 = builder.f5550k;
        h4VarA.d();
        i4.x((i4) h4VarA.f17894b, z2);
        int i4 = Build.VERSION.SDK_INT;
        h4VarA.d();
        i4.B((i4) h4VarA.f17894b, i4);
        h4VarA.f();
        I(h4VarA, context);
        try {
            int i10 = this.f5748g.getPackageManager().getPackageInfo(this.f5748g.getPackageName(), 0).versionCode;
            h4VarA.d();
            i4.C((i4) h4VarA.f17894b, i10);
        } catch (Throwable th2) {
            x.i("BillingClient", "Error getting app version code.", th2);
        }
        this.f5749h = new v(this.f5748g, (i4) h4VarA.b());
        x.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f5747f = new g1(this.f5748g, (PurchasesUpdatedListener) null, (UserChoiceBillingListener) null, (DeveloperProvidedBillingListener) null, this.f5749h);
        this.E = pendingPurchasesParams;
        this.f5748g.getPackageName();
        this.F = builder.f5550k;
    }

    public a(PendingPurchasesParams pendingPurchasesParams, Context context, PurchasesUpdatedListener purchasesUpdatedListener, BillingClient.Builder builder) {
        long jNextLong = new Random().nextLong();
        this.J = Long.valueOf(jNextLong);
        this.K = o.f18057a;
        this.f5744c = "8.3.0";
        String strD = d();
        this.f5745d = strD;
        this.f5748g = context.getApplicationContext();
        h4 h4VarA = i4.A();
        h4VarA.d();
        i4.y((i4) h4VarA.f17894b);
        if (strD != null) {
            h4VarA.d();
            i4.z((i4) h4VarA.f17894b, strD);
        }
        String packageName = this.f5748g.getPackageName();
        h4VarA.d();
        i4.r((i4) h4VarA.f17894b, packageName);
        h4VarA.d();
        i4.E((i4) h4VarA.f17894b, jNextLong);
        boolean z2 = builder.f5550k;
        h4VarA.d();
        i4.x((i4) h4VarA.f17894b, z2);
        int i4 = Build.VERSION.SDK_INT;
        h4VarA.d();
        i4.B((i4) h4VarA.f17894b, i4);
        h4VarA.f();
        I(h4VarA, context);
        try {
            int i10 = this.f5748g.getPackageManager().getPackageInfo(this.f5748g.getPackageName(), 0).versionCode;
            h4VarA.d();
            i4.C((i4) h4VarA.f17894b, i10);
        } catch (Throwable th2) {
            x.i("BillingClient", "Error getting app version code.", th2);
        }
        this.f5749h = new v(this.f5748g, (i4) h4VarA.b());
        if (purchasesUpdatedListener == null) {
            x.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f5747f = new g1(this.f5748g, purchasesUpdatedListener, (UserChoiceBillingListener) null, (DeveloperProvidedBillingListener) null, this.f5749h);
        this.E = pendingPurchasesParams;
        this.G = false;
        this.f5748g.getPackageName();
        this.F = builder.f5550k;
    }
}

package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import b8.c;
import bf.x0;
import com.google.android.gms.internal.ads.bu;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.c7;
import com.google.android.gms.internal.measurement.d7;
import com.google.android.gms.internal.measurement.f7;
import com.google.android.gms.internal.measurement.s6;
import com.google.android.gms.internal.measurement.v6;
import com.google.android.gms.internal.measurement.x6;
import com.google.android.gms.internal.measurement.z6;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.services.UnityAdsConstants;
import e9.a;
import e9.b;
import ic.i;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kj.d;
import q.e;
import u0.m;
import u8.j;
import x9.a2;
import x9.b2;
import x9.d2;
import x9.e0;
import x9.e2;
import x9.e4;
import x9.f2;
import x9.f4;
import x9.g2;
import x9.h1;
import x9.i1;
import x9.j1;
import x9.k2;
import x9.m0;
import x9.n2;
import x9.p2;
import x9.r2;
import x9.r3;
import x9.t;
import x9.t0;
import x9.t3;
import x9.u;
import x9.u2;
import x9.v0;
import x9.x1;
import x9.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends s6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j1 f18181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f18182b;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f18181a = null;
        this.f18182b = new e(0);
    }

    public final void M() {
        if (this.f18181a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public final void Z(String str, v6 v6Var) {
        M();
        e4 e4Var = this.f18181a.E;
        j1.j(e4Var);
        e4Var.l0(str, v6Var);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void beginAdUnitExposure(String str, long j) {
        M();
        z zVar = this.f18181a.J;
        j1.g(zVar);
        zVar.y(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.N(str, bundle, str2);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void clearMeasurementEnabled(long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.y();
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new f2(1, k2Var, null));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void endAdUnitExposure(String str, long j) {
        M();
        z zVar = this.f18181a.J;
        j1.g(zVar);
        zVar.z(j, str);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void generateEventId(v6 v6Var) {
        M();
        e4 e4Var = this.f18181a.E;
        j1.j(e4Var);
        long jW0 = e4Var.w0();
        M();
        e4 e4Var2 = this.f18181a.E;
        j1.j(e4Var2);
        e4Var2.m0(v6Var, jW0);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getAppInstanceId(v6 v6Var) {
        M();
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        h1Var.H(new i1(this, v6Var, 0));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getCachedAppInstanceId(v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        Z((String) k2Var.C.get(), v6Var);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getConditionalUserProperties(String str, String str2, v6 v6Var) {
        M();
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        h1Var.H(new c(12, this, v6Var, str, str2, false));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getCurrentScreenClass(v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        u2 u2Var = ((j1) k2Var.f20791a).H;
        j1.k(u2Var);
        r2 r2Var = u2Var.f35769c;
        Z(r2Var != null ? r2Var.f35720b : null, v6Var);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getCurrentScreenName(v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        u2 u2Var = ((j1) k2Var.f20791a).H;
        j1.k(u2Var);
        r2 r2Var = u2Var.f35769c;
        Z(r2Var != null ? r2Var.f35719a : null, v6Var);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getGmpAppId(v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        Z(k2Var.O(), v6Var);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getMaxUserProperties(String str, v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        w8.z.e(str);
        ((j1) k2Var.f20791a).getClass();
        M();
        e4 e4Var = this.f18181a.E;
        j1.j(e4Var);
        e4Var.n0(v6Var, 25);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getSessionId(v6 v6Var) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new j(k2Var, v6Var));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getTestFlag(v6 v6Var, int i4) {
        M();
        if (i4 == 0) {
            e4 e4Var = this.f18181a.E;
            j1.j(e4Var);
            k2 k2Var = this.f18181a.I;
            j1.k(k2Var);
            AtomicReference atomicReference = new AtomicReference();
            h1 h1Var = ((j1) k2Var.f20791a).C;
            j1.l(h1Var);
            e4Var.l0((String) h1Var.J(atomicReference, 15000L, "String test flag value", new d2(k2Var, atomicReference, 1)), v6Var);
            return;
        }
        if (i4 == 1) {
            e4 e4Var2 = this.f18181a.E;
            j1.j(e4Var2);
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            AtomicReference atomicReference2 = new AtomicReference();
            h1 h1Var2 = ((j1) k2Var2.f20791a).C;
            j1.l(h1Var2);
            e4Var2.m0(v6Var, ((Long) h1Var2.J(atomicReference2, 15000L, "long test flag value", new g2(k2Var2, atomicReference2, 0))).longValue());
            return;
        }
        if (i4 == 2) {
            e4 e4Var3 = this.f18181a.E;
            j1.j(e4Var3);
            k2 k2Var3 = this.f18181a.I;
            j1.k(k2Var3);
            AtomicReference atomicReference3 = new AtomicReference();
            h1 h1Var3 = ((j1) k2Var3.f20791a).C;
            j1.l(h1Var3);
            double dDoubleValue = ((Double) h1Var3.J(atomicReference3, 15000L, "double test flag value", new g2(k2Var3, atomicReference3, 1))).doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ, dDoubleValue);
            try {
                v6Var.N2(bundle);
                return;
            } catch (RemoteException e10) {
                t0 t0Var = ((j1) e4Var3.f20791a).f35599f;
                j1.l(t0Var);
                t0Var.E.f(e10, "Error returning double value to wrapper");
                return;
            }
        }
        if (i4 == 3) {
            e4 e4Var4 = this.f18181a.E;
            j1.j(e4Var4);
            k2 k2Var4 = this.f18181a.I;
            j1.k(k2Var4);
            AtomicReference atomicReference4 = new AtomicReference();
            h1 h1Var4 = ((j1) k2Var4.f20791a).C;
            j1.l(h1Var4);
            e4Var4.n0(v6Var, ((Integer) h1Var4.J(atomicReference4, 15000L, "int test flag value", new d2(k2Var4, atomicReference4, 2))).intValue());
            return;
        }
        if (i4 != 4) {
            return;
        }
        e4 e4Var5 = this.f18181a.E;
        j1.j(e4Var5);
        k2 k2Var5 = this.f18181a.I;
        j1.k(k2Var5);
        AtomicReference atomicReference5 = new AtomicReference();
        h1 h1Var5 = ((j1) k2Var5.f20791a).C;
        j1.l(h1Var5);
        e4Var5.p0(v6Var, ((Boolean) h1Var5.J(atomicReference5, 15000L, "boolean test flag value", new d2(k2Var5, atomicReference5, 0))).booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void getUserProperties(String str, String str2, boolean z2, v6 v6Var) {
        M();
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        h1Var.H(new a2(this, v6Var, str, str2, z2));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void initForTests(Map map) {
        M();
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void initialize(a aVar, d7 d7Var, long j) {
        j1 j1Var = this.f18181a;
        if (j1Var == null) {
            Context context = (Context) b.G1(aVar);
            w8.z.h(context);
            this.f18181a = j1.r(context, d7Var, Long.valueOf(j), null);
        } else {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.e("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void initializeWithElapsedTime(a aVar, d7 d7Var, long j, long j10) {
        j1 j1Var = this.f18181a;
        if (j1Var == null) {
            Context context = (Context) b.G1(aVar);
            w8.z.h(context);
            this.f18181a = j1.r(context, d7Var, Long.valueOf(j), Long.valueOf(j10));
        } else {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.e("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void isDataCollectionEnabled(v6 v6Var) {
        M();
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        h1Var.H(new i1(this, v6Var, 1));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z8, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.D(str, str2, bundle, z2, z8, j, 0L);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void logEventAndBundle(String str, String str2, Bundle bundle, v6 v6Var, long j) {
        M();
        w8.z.e(str2);
        String str3 = true != this.f18181a.f35597d.K(null, e0.f35466f1) ? "app" : "auto";
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", str3);
        u uVar = new u(str2, new t(bundle), str3, j, 0L);
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        h1Var.H(new c(this, v6Var, uVar, str));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z2, boolean z8, long j, long j10) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.D(str, str2, bundle, z2, z8, j, j10);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void logHealthData(int i4, String str, a aVar, a aVar2, a aVar3) {
        M();
        Object objG1 = aVar == null ? null : b.G1(aVar);
        Object objG2 = aVar2 == null ? null : b.G1(aVar2);
        Object objG3 = aVar3 != null ? b.G1(aVar3) : null;
        t0 t0Var = this.f18181a.f35599f;
        j1.l(t0Var);
        t0Var.H(i4, true, false, str, objG1, objG2, objG3);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityCreated(a aVar, Bundle bundle, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityCreatedByScionActivityInfo(f7.e(activity), bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityCreatedByScionActivityInfo(f7 f7Var, Bundle bundle, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        i iVar = k2Var.f35610c;
        if (iVar != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
            iVar.i(f7Var, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityDestroyed(a aVar, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityDestroyedByScionActivityInfo(f7.e(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityDestroyedByScionActivityInfo(f7 f7Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        i iVar = k2Var.f35610c;
        if (iVar != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
            iVar.j(f7Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityPaused(a aVar, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityPausedByScionActivityInfo(f7.e(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityPausedByScionActivityInfo(f7 f7Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        i iVar = k2Var.f35610c;
        if (iVar != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
            iVar.k(f7Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityResumed(a aVar, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityResumedByScionActivityInfo(f7.e(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityResumedByScionActivityInfo(f7 f7Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        i iVar = k2Var.f35610c;
        if (iVar != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
            iVar.l(f7Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivitySaveInstanceState(a aVar, v6 v6Var, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivitySaveInstanceStateByScionActivityInfo(f7.e(activity), v6Var, j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivitySaveInstanceStateByScionActivityInfo(f7 f7Var, v6 v6Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        i iVar = k2Var.f35610c;
        Bundle bundle = new Bundle();
        if (iVar != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
            iVar.m(f7Var, bundle);
        }
        try {
            v6Var.N2(bundle);
        } catch (RemoteException e10) {
            t0 t0Var = this.f18181a.f35599f;
            j1.l(t0Var);
            t0Var.E.f(e10, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityStarted(a aVar, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityStartedByScionActivityInfo(f7.e(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityStartedByScionActivityInfo(f7 f7Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        if (k2Var.f35610c != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityStopped(a aVar, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        onActivityStoppedByScionActivityInfo(f7.e(activity), j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void onActivityStoppedByScionActivityInfo(f7 f7Var, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        if (k2Var.f35610c != null) {
            k2 k2Var2 = this.f18181a.I;
            j1.k(k2Var2);
            k2Var2.S();
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void performAction(Bundle bundle, v6 v6Var, long j) {
        M();
        v6Var.N2(null);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void registerOnMeasurementEventListener(z6 z6Var) {
        Object f4Var;
        M();
        e eVar = this.f18182b;
        synchronized (eVar) {
            try {
                f4Var = (x1) eVar.get(Integer.valueOf(z6Var.zzf()));
                if (f4Var == null) {
                    f4Var = new f4(this, z6Var);
                    eVar.put(Integer.valueOf(z6Var.zzf()), f4Var);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.y();
        if (k2Var.f35612e.add(f4Var)) {
            return;
        }
        t0 t0Var = ((j1) k2Var.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.E.e("OnEventListener already registered");
    }

    @Override // com.google.android.gms.internal.measurement.t6
    @Deprecated
    public void resetAnalyticsData(long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.C.set(null);
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new b2(k2Var, j, 1));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void resetAnalyticsDataWithElapsedTime(long j, long j10) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.C.set(null);
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new b2(k2Var, j, 1));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void retrieveAndUploadBatches(x6 x6Var) {
        p2 p2Var;
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.y();
        j1 j1Var = (j1) k2Var.f20791a;
        h1 h1Var = j1Var.C;
        j1.l(h1Var);
        if (h1Var.E()) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        h1 h1Var2 = j1Var.C;
        j1.l(h1Var2);
        if (Thread.currentThread() == h1Var2.f35559d) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.f35750f.e("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        if (d.l()) {
            t0 t0Var3 = j1Var.f35599f;
            j1.l(t0Var3);
            t0Var3.f35750f.e("Cannot retrieve and upload batches from main thread");
            return;
        }
        t0 t0Var4 = j1Var.f35599f;
        j1.l(t0Var4);
        t0Var4.J.e("[sgtm] Started client-side batch upload work.");
        boolean z2 = false;
        int size = 0;
        int i4 = 0;
        while (!z2) {
            t0 t0Var5 = j1Var.f35599f;
            j1.l(t0Var5);
            t0Var5.J.e("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            h1 h1Var3 = j1Var.C;
            j1.l(h1Var3);
            h1Var3.J(atomicReference, 10000L, "[sgtm] Getting upload batches", new g2(k2Var, atomicReference, 3, false));
            t3 t3Var = (t3) atomicReference.get();
            if (t3Var == null) {
                break;
            }
            List list = t3Var.f35757a;
            if (list.isEmpty()) {
                break;
            }
            t0 t0Var6 = j1Var.f35599f;
            j1.l(t0Var6);
            t0Var6.J.f(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            size += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                r3 r3Var = (r3) it.next();
                try {
                    URL url = new URI(r3Var.f35728c).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    m0 m0VarQ = ((j1) k2Var.f20791a).q();
                    m0VarQ.y();
                    w8.z.h(m0VarQ.C);
                    String str = m0VarQ.C;
                    j1 j1Var2 = (j1) k2Var.f20791a;
                    t0 t0Var7 = j1Var2.f35599f;
                    j1.l(t0Var7);
                    xs xsVar = t0Var7.J;
                    Long lValueOf = Long.valueOf(r3Var.f35726a);
                    xsVar.h("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, r3Var.f35728c, Integer.valueOf(r3Var.f35727b.length));
                    if (!TextUtils.isEmpty(r3Var.C)) {
                        t0 t0Var8 = j1Var2.f35599f;
                        j1.l(t0Var8);
                        t0Var8.J.g("[sgtm] Uploading data from app. row_id", lValueOf, r3Var.C);
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = r3Var.f35729d;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    n2 n2Var = j1Var2.K;
                    j1.l(n2Var);
                    byte[] bArr = r3Var.f35727b;
                    x0 x0Var = new x0(17, k2Var, atomicReference2, r3Var);
                    n2Var.z();
                    w8.z.h(url);
                    w8.z.h(bArr);
                    h1 h1Var4 = ((j1) n2Var.f20791a).C;
                    j1.l(h1Var4);
                    h1Var4.L(new v0(n2Var, str, url, bArr, map, x0Var));
                    try {
                        e4 e4Var = j1Var2.E;
                        j1.j(e4Var);
                        j1 j1Var3 = (j1) e4Var.f20791a;
                        j1Var3.G.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = 60000; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    j1Var3.G.getClass();
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        t0 t0Var9 = ((j1) k2Var.f20791a).f35599f;
                        j1.l(t0Var9);
                        t0Var9.E.e("[sgtm] Interrupted waiting for uploading batch");
                    }
                    p2Var = atomicReference2.get() == null ? p2.UNKNOWN : (p2) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e10) {
                    t0 t0Var10 = ((j1) k2Var.f20791a).f35599f;
                    j1.l(t0Var10);
                    t0Var10.f35750f.h("[sgtm] Bad upload url for row_id", r3Var.f35728c, Long.valueOf(r3Var.f35726a), e10);
                    p2Var = p2.FAILURE;
                }
                if (p2Var != p2.SUCCESS) {
                    if (p2Var == p2.BACKOFF) {
                        z2 = true;
                        break;
                    }
                } else {
                    i4++;
                }
            }
        }
        t0 t0Var11 = j1Var.f35599f;
        j1.l(t0Var11);
        t0Var11.J.g("[sgtm] Completed client-side batch upload work. total, success", Integer.valueOf(size), Integer.valueOf(i4));
        try {
            x6Var.zze();
        } catch (RemoteException e11) {
            j1 j1Var4 = this.f18181a;
            w8.z.h(j1Var4);
            t0 t0Var12 = j1Var4.f35599f;
            j1.l(t0Var12);
            t0Var12.E.f(e11, "Failed to call IDynamiteUploadBatchesCallback");
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setConditionalUserProperty(Bundle bundle, long j) {
        M();
        if (bundle == null) {
            t0 t0Var = this.f18181a.f35599f;
            j1.l(t0Var);
            t0Var.f35750f.e("Conditional user property must not be null");
        } else {
            k2 k2Var = this.f18181a.I;
            j1.k(k2Var);
            k2Var.M(bundle, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setConsentThirdParty(Bundle bundle, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.T(bundle, -20, j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setCurrentScreen(a aVar, String str, String str2, long j) {
        M();
        Activity activity = (Activity) b.G1(aVar);
        w8.z.h(activity);
        setCurrentScreenByScionActivityInfo(f7.e(activity), str, str2, j);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r3 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r3 > 500) goto L34;
     */
    @Override // com.google.android.gms.internal.measurement.t6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.f7 r6, java.lang.String r7, java.lang.String r8, long r9) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.f7, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setDataCollectionEnabled(boolean z2) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.y();
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new bu(k2Var, z2));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setDefaultEventParameters(Bundle bundle) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new e2(k2Var, bundle2, 1));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setEventInterceptor(z6 z6Var) {
        M();
        m mVar = new m((Object) this, (Object) z6Var, false);
        h1 h1Var = this.f18181a.C;
        j1.l(h1Var);
        if (!h1Var.E()) {
            h1 h1Var2 = this.f18181a.C;
            j1.l(h1Var2);
            h1Var2.H(new f2(2, this, mVar));
            return;
        }
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.x();
        k2Var.y();
        m mVar2 = k2Var.f35611d;
        if (mVar != mVar2) {
            w8.z.j("EventInterceptor already set.", mVar2 == null);
        }
        k2Var.f35611d = mVar;
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setInstanceIdProvider(c7 c7Var) {
        M();
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setMeasurementEnabled(boolean z2, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        Boolean boolValueOf = Boolean.valueOf(z2);
        k2Var.y();
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new f2(1, k2Var, boolValueOf));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setMinimumSessionDuration(long j) {
        M();
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setSessionTimeoutDuration(long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        h1 h1Var = ((j1) k2Var.f20791a).C;
        j1.l(h1Var);
        h1Var.H(new b2(k2Var, j, 0));
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setSgtmDebugInfo(Intent intent) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        j1 j1Var = (j1) k2Var.f20791a;
        Uri data = intent.getData();
        if (data == null) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.H.e("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals(UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION)) {
            t0 t0Var2 = j1Var.f35599f;
            j1.l(t0Var2);
            t0Var2.H.e("[sgtm] Preview Mode was not enabled.");
            j1Var.f35597d.f35530c = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        t0 t0Var3 = j1Var.f35599f;
        j1.l(t0Var3);
        t0Var3.H.f(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        j1Var.f35597d.f35530c = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setUserId(String str, long j) {
        M();
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        j1 j1Var = (j1) k2Var.f20791a;
        if (str != null && TextUtils.isEmpty(str)) {
            t0 t0Var = j1Var.f35599f;
            j1.l(t0Var);
            t0Var.E.e("User ID must be non-empty or null");
        } else {
            h1 h1Var = j1Var.C;
            j1.l(h1Var);
            h1Var.H(new f2(4, k2Var, str));
            k2Var.J(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setUserProperty(String str, String str2, a aVar, boolean z2, long j) {
        M();
        Object objG1 = b.G1(aVar);
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.J(str, str2, objG1, z2, j);
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void unregisterOnMeasurementEventListener(z6 z6Var) {
        Object f4Var;
        M();
        e eVar = this.f18182b;
        synchronized (eVar) {
            f4Var = (x1) eVar.remove(Integer.valueOf(z6Var.zzf()));
        }
        if (f4Var == null) {
            f4Var = new f4(this, z6Var);
        }
        k2 k2Var = this.f18181a.I;
        j1.k(k2Var);
        k2Var.y();
        if (k2Var.f35612e.remove(f4Var)) {
            return;
        }
        t0 t0Var = ((j1) k2Var.f20791a).f35599f;
        j1.l(t0Var);
        t0Var.E.e("OnEventListener had not been registered");
    }

    @Override // com.google.android.gms.internal.measurement.t6
    public void setConsent(Bundle bundle, long j) {
    }
}

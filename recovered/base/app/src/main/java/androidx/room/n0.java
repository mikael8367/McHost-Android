package androidx.room;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.BroadcastReceiver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.android.gms.internal.ads.ka1;
import com.google.android.gms.internal.ads.km;
import com.google.android.gms.internal.ads.u00;
import com.google.android.gms.internal.ads.xe0;
import com.google.android.gms.internal.ads.zu;
import com.google.android.gms.internal.measurement.b7;
import com.google.android.gms.internal.measurement.jg;
import com.google.android.gms.internal.measurement.kg;
import com.google.android.gms.internal.measurement.n6;
import com.google.android.gms.internal.measurement.pf;
import com.google.android.gms.internal.measurement.v6;
import com.google.android.gms.internal.measurement.vf;
import com.google.android.gms.internal.measurement.wf;
import com.google.android.gms.internal.measurement.ya;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import x9.a4;
import x9.b4;
import x9.c3;
import x9.c4;
import x9.e4;
import x9.f3;
import x9.g4;
import x9.k2;
import x9.p1;
import x9.u1;
import x9.w1;
import x9.y3;
import x9.z3;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1705d;

    public /* synthetic */ n0() {
        this.f1702a = 1;
    }

    private final void a() {
        AtomicReference atomicReference;
        AtomicReference atomicReference2 = (AtomicReference) this.f1703b;
        synchronized (atomicReference2) {
            try {
                try {
                    c3 c3Var = (c3) this.f1705d;
                    x9.j1 j1Var = (x9.j1) c3Var.f20791a;
                    x9.a1 a1Var = j1Var.f35598e;
                    x9.j1.j(a1Var);
                    if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                        x9.h0 h0Var = c3Var.f35411d;
                        if (h0Var != null) {
                            atomicReference2.set(h0Var.C1((g4) this.f1704c));
                            String str = (String) atomicReference2.get();
                            if (str != null) {
                                k2 k2Var = ((x9.j1) c3Var.f20791a).I;
                                x9.j1.k(k2Var);
                                k2Var.C.set(str);
                                x9.a1 a1Var2 = j1Var.f35598e;
                                x9.j1.j(a1Var2);
                                a1Var2.C.o(str);
                            }
                            c3Var.M();
                            atomicReference = (AtomicReference) this.f1703b;
                            atomicReference.notify();
                            return;
                        }
                        x9.t0 t0Var = j1Var.f35599f;
                        x9.j1.l(t0Var);
                        t0Var.f35750f.e("Failed to get app instance id");
                    } else {
                        x9.t0 t0Var2 = j1Var.f35599f;
                        x9.j1.l(t0Var2);
                        t0Var2.G.e("Analytics storage consent denied; will not get app instance id");
                        k2 k2Var2 = ((x9.j1) c3Var.f20791a).I;
                        x9.j1.k(k2Var2);
                        k2Var2.C.set(null);
                        x9.a1 a1Var3 = j1Var.f35598e;
                        x9.j1.j(a1Var3);
                        a1Var3.C.o(null);
                        atomicReference2.set(null);
                    }
                    atomicReference2.notify();
                } catch (RemoteException e10) {
                    x9.t0 t0Var3 = ((x9.j1) ((c3) this.f1705d).f20791a).f35599f;
                    x9.j1.l(t0Var3);
                    t0Var3.f35750f.f(e10, "Failed to get app instance id");
                    atomicReference = (AtomicReference) this.f1703b;
                }
            } catch (Throwable th2) {
                ((AtomicReference) this.f1703b).notify();
                throw th2;
            }
        }
    }

    private final void b() {
        e4 e4Var;
        v6 v6Var = (v6) this.f1704c;
        c3 c3Var = (c3) this.f1705d;
        String strC1 = null;
        try {
            try {
                x9.j1 j1Var = (x9.j1) c3Var.f20791a;
                x9.a1 a1Var = j1Var.f35598e;
                x9.t0 t0Var = j1Var.f35599f;
                x9.j1.j(a1Var);
                if (a1Var.F().i(u1.ANALYTICS_STORAGE)) {
                    x9.h0 h0Var = c3Var.f35411d;
                    if (h0Var != null) {
                        strC1 = h0Var.C1((g4) this.f1703b);
                        if (strC1 != null) {
                            k2 k2Var = j1Var.I;
                            x9.j1.k(k2Var);
                            k2Var.C.set(strC1);
                            x9.j1.j(a1Var);
                            a1Var.C.o(strC1);
                        }
                        c3Var.M();
                        e4Var = ((x9.j1) c3Var.f20791a).E;
                        x9.j1.j(e4Var);
                        e4Var.l0(strC1, v6Var);
                    }
                    x9.j1.l(t0Var);
                    t0Var.f35750f.e("Failed to get app instance id");
                } else {
                    x9.j1.l(t0Var);
                    t0Var.G.e("Analytics storage consent denied; will not get app instance id");
                    k2 k2Var2 = j1Var.I;
                    x9.j1.k(k2Var2);
                    k2Var2.C.set(null);
                    x9.j1.j(a1Var);
                    a1Var.C.o(null);
                }
                e4Var = j1Var.E;
            } catch (RemoteException e10) {
                x9.t0 t0Var2 = ((x9.j1) c3Var.f20791a).f35599f;
                x9.j1.l(t0Var2);
                t0Var2.f35750f.f(e10, "Failed to get app instance id");
            }
            x9.j1.j(e4Var);
            e4Var.l0(strC1, v6Var);
        } catch (Throwable th2) {
            e4 e4Var2 = ((x9.j1) c3Var.f20791a).E;
            x9.j1.j(e4Var2);
            e4Var2.l0(null, v6Var);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x016b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0290  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Object objCall;
        JSONObject jSONObject;
        int i4;
        Task taskS;
        x9.t tVar;
        Cursor cursor;
        a4 a4Var;
        Cursor cursorQuery;
        a4 a4VarC0;
        Cursor cursor2;
        int i10 = 3;
        int i11 = 2;
        int i12 = 0;
        int i13 = 0;
        zAcceptThirdPartyCookies = false;
        boolean zAcceptThirdPartyCookies = false;
        switch (this.f1702a) {
            case 0:
                ug.m mVar = (ug.m) this.f1703b;
                try {
                    ug.e0.I(mVar.f33575e.minusKey(ag.d.f964a), new af.k2((m0) this.f1704c, mVar, (o0) this.f1705d, (ag.c) null, 5));
                    return;
                } catch (Throwable th2) {
                    mVar.h(th2);
                    return;
                }
            case 1:
                try {
                    objCall = ((b3.e) this.f1703b).call();
                    break;
                } catch (Exception unused) {
                    objCall = null;
                }
                ((Handler) this.f1705d).post(new ka1(i11, (b3.f) this.f1704c, objCall));
                return;
            case 2:
                com.google.android.gms.common.api.internal.g gVar = (com.google.android.gms.common.api.internal.g) this.f1703b;
                com.google.android.gms.common.api.internal.j0 j0Var = (com.google.android.gms.common.api.internal.j0) this.f1705d;
                if (j0Var.f6013b > 0) {
                    Bundle bundle = (Bundle) j0Var.f6015d;
                    gVar.onCreate(bundle != null ? bundle.getBundle((String) this.f1704c) : null);
                }
                if (j0Var.f6013b >= 2) {
                    gVar.onStart();
                }
                if (j0Var.f6013b >= 3) {
                    gVar.onResume();
                }
                if (j0Var.f6013b >= 4) {
                    gVar.onStop();
                }
                if (j0Var.f6013b >= 5) {
                    gVar.onDestroy();
                    return;
                }
                return;
            case 3:
                String str = (String) this.f1703b;
                if (TextUtils.isEmpty(str)) {
                    Log.d("UserMessagingPlatform", "Error on action: empty action name");
                    return;
                }
                String str2 = (String) this.f1704c;
                String lowerCase = str.toLowerCase();
                if (TextUtils.isEmpty(str2)) {
                    jSONObject = new JSONObject();
                } else {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (JSONException unused2) {
                        Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: failed to parse args: " + str2);
                        return;
                    }
                }
                com.google.android.gms.internal.consent_sdk.g0[] g0VarArr = (com.google.android.gms.internal.consent_sdk.g0[]) this.f1705d;
                Log.d("UserMessagingPlatform", "Action[" + lowerCase + "]: " + jSONObject.toString());
                for (int i14 = 0; i14 < g0VarArr.length; i14++) {
                    com.google.android.gms.internal.consent_sdk.g0 g0Var = g0VarArr[i14];
                    FutureTask futureTask = new FutureTask(new com.google.android.gms.internal.consent_sdk.i(i12, g0Var, lowerCase, jSONObject));
                    g0Var.mo36zza().execute(futureTask);
                    try {
                        if (((Boolean) futureTask.get()).booleanValue()) {
                            return;
                        }
                    } catch (InterruptedException e10) {
                        Log.d("UserMessagingPlatform", "Thread interrupted for Action[" + lowerCase + "]: ", e10);
                    } catch (ExecutionException e11) {
                        Log.d("UserMessagingPlatform", s.f0.o("Failed to run Action[", lowerCase, "]: "), e11.getCause());
                    }
                }
                return;
            case 4:
                com.google.android.gms.internal.consent_sdk.d dVar = (com.google.android.gms.internal.consent_sdk.d) this.f1703b;
                ja.b bVar = (ja.b) this.f1704c;
                com.google.android.gms.internal.consent_sdk.a aVar = (com.google.android.gms.internal.consent_sdk.a) this.f1705d;
                ((Handler) dVar.f15908b).post(new com.google.android.gms.internal.consent_sdk.j(bVar, i10));
                if (aVar.f15880c != 2) {
                    ((com.google.android.gms.internal.consent_sdk.q) dVar.f15911e).a();
                    return;
                }
                return;
            case 5:
                v7.n nVar = (v7.n) this.f1703b;
                ListenableFuture listenableFuture = (pa.x0) this.f1704c;
                pf pfVar = (pf) this.f1705d;
                try {
                    Object objB = pa.m0.b(listenableFuture);
                    pa.x0 x0Var = (pa.x0) nVar.f34148f;
                    x0Var.n(objB);
                    pfVar.p(x0Var);
                    return;
                } catch (Throwable unused3) {
                    pfVar.p(listenableFuture);
                    return;
                }
            case 6:
                if (((kotlin.jvm.internal.c0) this.f1703b).f26126a != null) {
                    throw new ClassCastException();
                }
                kg kgVar = (kg) this.f1704c;
                ya yaVar = (ya) this.f1705d;
                jg jgVarC = wf.c();
                kg kgVarB = wf.b(jgVarC, kgVar);
                try {
                    yaVar.run();
                    wf.b(jgVarC, kgVarB);
                    return;
                } catch (Throwable th3) {
                    try {
                        vf.a(th3);
                        throw th3;
                    } catch (Throwable th4) {
                        wf.b(jgVarC, kgVarB);
                        throw th4;
                    }
                }
            case 7:
                Bundle bundle2 = (Bundle) this.f1704c;
                ea.x xVar = (ea.x) this.f1703b;
                ea.w wVar = (ea.w) this.f1705d;
                try {
                    ea.t tVar2 = xVar.f20830a;
                    if (tVar2 == null) {
                        throw null;
                    }
                    da.d dVar2 = (da.d) tVar2.f20820k;
                    if (dVar2 == null) {
                        return;
                    }
                    da.b bVar2 = (da.b) dVar2;
                    Parcel parcelU0 = bVar2.u0();
                    int i15 = s9.a.f32076a;
                    parcelU0.writeInt(1);
                    bundle2.writeToParcel(parcelU0, 0);
                    parcelU0.writeStrongBinder(wVar);
                    bVar2.B0(parcelU0, 1);
                    return;
                } catch (RemoteException e12) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.startSession", e12);
                    return;
                }
            case 8:
                ea.f fVar = (ea.f) this.f1703b;
                ArrayList arrayList = (ArrayList) this.f1704c;
                oj.a aVar2 = (oj.a) this.f1705d;
                try {
                    da.g gVar2 = (da.g) fVar.f20773b.f20820k;
                    if (gVar2 == null) {
                        return;
                    }
                    String packageName = fVar.f20772a.getPackageName();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    while (i12 < size) {
                        Object obj = arrayList.get(i12);
                        i12++;
                        ea.u uVar = (ea.u) obj;
                        String str3 = uVar.f20821a;
                        arrayList2.add(new da.a(str3, we.c.s(str3, uVar.f20822b, uVar.f20823c).toString(), uVar.f20824d));
                    }
                    ea.c cVar = new ea.c(fVar, aVar2);
                    da.e eVar = (da.e) gVar2;
                    Parcel parcelU1 = eVar.u0();
                    parcelU1.writeString(packageName);
                    parcelU1.writeTypedList(arrayList2);
                    int i16 = s9.a.f32076a;
                    parcelU1.writeStrongBinder(cVar);
                    eVar.B0(parcelU1, 1);
                    return;
                } catch (DeadObjectException e13) {
                    Log.e("HsdpClientImpl", "hsdpService is dead", e13);
                    return;
                } catch (RemoteException e14) {
                    Log.e("HsdpClientImpl", "Failed to call hsdpService.prewarm", e14);
                    return;
                }
            case 9:
                h8.a aVar3 = (h8.a) this.f1703b;
                Bundle bundle3 = (Bundle) this.f1704c;
                km kmVar = (km) this.f1705d;
                z7.e0 e0Var = u7.k.C.f33312f;
                Context context = aVar3.f23127a;
                CookieManager cookieManagerQ = e0Var.q();
                bundle3.putBoolean("accept_3p_cookie", cookieManagerQ != null ? cookieManagerQ.acceptThirdPartyCookies(aVar3.f23128b) : false);
                r8.i.d(context, new p7.f((p7.e) new p7.e(2).k(bundle3)), kmVar);
                return;
            case 10:
                h8.q qVar = (h8.q) this.f1703b;
                Object obj2 = this.f1704c;
                Pair pair = (Pair) this.f1705d;
                if (obj2 instanceof WebView) {
                    Context context2 = qVar.f23195c;
                    CookieManager cookieManagerQ2 = u7.k.C.f33312f.q();
                    if (cookieManagerQ2 != null) {
                        zAcceptThirdPartyCookies = cookieManagerQ2.acceptThirdPartyCookies((WebView) obj2);
                    }
                }
                HashMap map = qVar.f23193a;
                Boolean boolValueOf = Boolean.valueOf(zAcceptThirdPartyCookies);
                h8.s sVar = (h8.s) map.get(boolValueOf);
                if (sVar != null) {
                    u7.k.C.f33316k.getClass();
                    if (sVar.f23206c > System.currentTimeMillis()) {
                        qVar.e(sVar, pair, true);
                        return;
                    }
                }
                HashMap map2 = qVar.f23194b;
                List arrayList3 = (List) map2.get(boolValueOf);
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList();
                    map2.put(boolValueOf, arrayList3);
                }
                arrayList3.add(pair);
                return;
            case 11:
                String str4 = (String) this.f1704c;
                Pair[] pairArr = (Pair[]) this.f1705d;
                xe0 xe0Var = (xe0) this.f1703b;
                xe0Var.getClass();
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(xe0Var.f14548a);
                if (!TextUtils.isEmpty(HandleInvocationsFromAdViewer.KEY_ACTION) && !TextUtils.isEmpty(str4)) {
                    concurrentHashMap.put(HandleInvocationsFromAdViewer.KEY_ACTION, str4);
                }
                for (Pair pair2 : pairArr) {
                    String str5 = (String) pair2.first;
                    String str6 = (String) pair2.second;
                    if (!TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str6)) {
                        concurrentHashMap.put(str5, str6);
                    }
                }
                xe0Var.b(concurrentHashMap);
                return;
            case 12:
                new zu((Context) this.f1703b, ((p7.f) this.f1704c).f29738a).u((k8.a) this.f1705d);
                return;
            case 13:
                ob.c cVar2 = (ob.c) this.f1705d;
                hb.a aVar4 = (hb.a) this.f1703b;
                cVar2.b(aVar4, (TaskCompletionSource) this.f1704c);
                ((AtomicInteger) cVar2.f28597i.f16543c).set(0);
                double dMin = Math.min(3600000.0d, Math.pow(cVar2.f28590b, cVar2.a()) * (60000.0d / cVar2.f28589a));
                String str7 = "Delay for: " + String.format(Locale.US, "%.2f", Double.valueOf(dMin / 1000.0d)) + " s for report: " + aVar4.f23250b;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str7, null);
                }
                try {
                    Thread.sleep((long) dMin);
                    return;
                } catch (InterruptedException unused4) {
                    return;
                }
            case 14:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.f1705d;
                Context context3 = (Context) this.f1704c;
                Intent intent = (Intent) this.f1703b;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    r5.v.e().a(ConstraintProxyUpdateReceiver.f1783a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    b6.h.a(context3, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    b6.h.a(context3, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    b6.h.a(context3, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    b6.h.a(context3, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 15:
                u8.a aVar5 = (u8.a) this.f1704c;
                Intent intent2 = aVar5.f33332a;
                String stringExtra = intent2.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent2.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    taskS = Tasks.forResult(null);
                } else {
                    Bundle bundle4 = new Bundle();
                    Intent intent3 = aVar5.f33332a;
                    String stringExtra2 = intent3.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent3.getStringExtra("message_id");
                    }
                    bundle4.putString("google.message_id", stringExtra2);
                    Intent intent4 = aVar5.f33332a;
                    Integer numValueOf = intent4.hasExtra("google.product_id") ? Integer.valueOf(intent4.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle4.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context4 = (Context) this.f1703b;
                    bundle4.putBoolean("supports_message_handled", true);
                    u8.m mVarO = u8.m.o(context4);
                    synchronized (mVarO) {
                        i4 = mVarO.f33374b;
                        mVarO.f33374b = i4 + 1;
                    }
                    taskS = mVarO.s(new u8.l(i4, 2, bundle4, 0));
                }
                taskS.addOnCompleteListener(u8.d.f33349c, new u8.g((CountDownLatch) this.f1705d));
                return;
            case 16:
                g4 g4Var = (g4) this.f1704c;
                z3 z3Var = ((p1) this.f1705d).f35676a;
                z3Var.V();
                x9.e eVar2 = (x9.e) this.f1703b;
                if (eVar2.f35445c.e() == null) {
                    z3Var.a0(eVar2, g4Var);
                    return;
                } else {
                    z3Var.Z(eVar2, g4Var);
                    return;
                }
            case 17:
                x9.u uVar2 = (x9.u) this.f1703b;
                g4 g4Var2 = (g4) this.f1704c;
                p1 p1Var = (p1) this.f1705d;
                p1Var.getClass();
                z3 z3Var2 = p1Var.f35676a;
                if ("_cmp".equals(uVar2.f35758a) && (tVar = uVar2.f35759b) != null) {
                    Bundle bundle5 = tVar.f35746a;
                    if (bundle5.size() != 0) {
                        String string = bundle5.getString("_cis");
                        if ("referrer broadcast".equals(string) || "referrer API".equals(string)) {
                            z3Var2.c().H.f(uVar2.toString(), "Event has been filtered ");
                            uVar2 = new x9.u("_cmpx", tVar, uVar2.f35760c, uVar2.f35761d, uVar2.f35762e);
                        }
                    }
                }
                String str8 = uVar2.f35758a;
                x9.d1 d1Var = z3Var2.f35874a;
                b4 b4Var = z3Var2.C;
                z3.T(d1Var);
                String str9 = g4Var2.f35544a;
                n6 n6Var = TextUtils.isEmpty(str9) ? null : (n6) d1Var.G.c(str9);
                if (n6Var == null) {
                    z3Var2.c().J.f(g4Var2.f35544a, "EES not loaded for");
                    z3Var2.V();
                    z3Var2.j(uVar2, g4Var2);
                    return;
                }
                try {
                    ze.f fVar2 = n6Var.f17480c;
                    z3.T(b4Var);
                    HashMap mapN0 = b4.n0(uVar2.f35759b.h(), true);
                    String strG = w1.g(str8, w1.f35795f, w1.f35790a);
                    if (strG == null) {
                        strG = str8;
                    }
                    if (n6Var.a(new com.google.android.gms.internal.measurement.b(strG, uVar2.f35761d, mapN0))) {
                        if (((com.google.android.gms.internal.measurement.b) fVar2.f37297c).equals((com.google.android.gms.internal.measurement.b) fVar2.f37296b)) {
                            z3Var2.V();
                            z3Var2.j(uVar2, g4Var2);
                        } else {
                            z3Var2.c().J.f(str8, "EES edited event");
                            z3.T(b4Var);
                            x9.u uVarB = b4.B((com.google.android.gms.internal.measurement.b) fVar2.f37297c);
                            z3Var2.V();
                            z3Var2.j(uVarB, g4Var2);
                        }
                        if (((ArrayList) fVar2.f37298d).isEmpty()) {
                            return;
                        }
                        ArrayList arrayList4 = (ArrayList) fVar2.f37298d;
                        int size2 = arrayList4.size();
                        while (i13 < size2) {
                            Object obj3 = arrayList4.get(i13);
                            i13++;
                            com.google.android.gms.internal.measurement.b bVar3 = (com.google.android.gms.internal.measurement.b) obj3;
                            z3Var2.c().J.f(bVar3.f17057a, "EES logging created event");
                            z3.T(b4Var);
                            x9.u uVarB2 = b4.B(bVar3);
                            z3Var2.V();
                            z3Var2.j(uVarB2, g4Var2);
                        }
                        return;
                    }
                } catch (b7 unused5) {
                    z3Var2.c().f35750f.g("EES error. appId, eventName", g4Var2.f35546b, str8);
                }
                z3Var2.c().J.f(str8, "EES was not applied to event");
                z3Var2.V();
                z3Var2.j(uVar2, g4Var2);
                return;
            case 18:
                p1 p1Var2 = (p1) this.f1705d;
                p1Var2.f35676a.V();
                p1Var2.f35676a.e((String) this.f1704c, (x9.u) this.f1703b);
                return;
            case 19:
                g4 g4Var3 = (g4) this.f1704c;
                z3 z3Var3 = ((p1) this.f1705d).f35676a;
                z3Var3.V();
                c4 c4Var = (c4) this.f1703b;
                if (c4Var.e() == null) {
                    z3Var3.X(c4Var.f35415b, g4Var3);
                    return;
                } else {
                    z3Var3.W(c4Var, g4Var3);
                    return;
                }
            case 20:
                p1 p1Var3 = (p1) this.f1703b;
                g4 g4Var4 = (g4) this.f1704c;
                x9.d dVar3 = (x9.d) this.f1705d;
                z3 z3Var4 = p1Var3.f35676a;
                z3Var4.V();
                String str10 = g4Var4.f35544a;
                w8.z.h(str10);
                HashMap map3 = z3Var4.f35875a0;
                z3Var4.h().x();
                z3Var4.l0();
                x9.m mVar2 = z3Var4.f35878c;
                z3.T(mVar2);
                long j = dVar3.f35420a;
                long j10 = dVar3.f35422c;
                mVar2.x();
                mVar2.y();
                try {
                    cursorQuery = mVar2.q0().query("upload_queue", new String[]{"rowId", "app_id", "measurement_batch", "upload_uri", "upload_headers", "upload_type", "retry_count", "creation_timestamp", "associated_row_id", "last_upload_timestamp"}, "rowId=?", new String[]{String.valueOf(j)}, null, null, null, UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION);
                    try {
                        try {
                            if (cursorQuery.moveToFirst()) {
                                String string2 = cursorQuery.getString(1);
                                w8.z.h(string2);
                                a4Var = null;
                                try {
                                    cursor2 = cursorQuery;
                                    try {
                                        a4VarC0 = mVar2.c0(string2, j, cursorQuery.getBlob(2), cursorQuery.getString(3), cursorQuery.getString(4), cursorQuery.getInt(5), cursorQuery.getInt(6), cursorQuery.getLong(7), cursorQuery.getLong(8), cursorQuery.getLong(9));
                                        cursor2.close();
                                    } catch (SQLiteException e15) {
                                        e = e15;
                                        cursorQuery = cursor2;
                                        try {
                                            x9.t0 t0Var = ((x9.j1) mVar2.f20791a).f35599f;
                                            x9.j1.l(t0Var);
                                            t0Var.f35750f.g("Error to querying MeasurementBatch from upload_queue. rowId", Long.valueOf(j), e);
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            a4VarC0 = a4Var;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            cursor = cursorQuery;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor = cursor2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteException e16) {
                                    e = e16;
                                    cursor2 = cursorQuery;
                                }
                            } else {
                                a4Var = null;
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                }
                                a4VarC0 = a4Var;
                            }
                        } catch (SQLiteException e17) {
                            e = e17;
                            cursor2 = cursorQuery;
                            a4Var = null;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        cursor2 = cursorQuery;
                    }
                } catch (SQLiteException e18) {
                    e = e18;
                    a4Var = null;
                    cursorQuery = null;
                } catch (Throwable th8) {
                    th = th8;
                    cursor = null;
                }
                if (a4VarC0 == null) {
                    z3Var4.c().E.g("[sgtm] Queued batch doesn't exist. appId, rowId", str10, Long.valueOf(j));
                    return;
                }
                String str11 = a4VarC0.f35367c;
                int i17 = dVar3.f35421b;
                if (i17 != 1) {
                    if (i17 == 3) {
                        y3 y3Var = (y3) map3.get(str11);
                        if (y3Var == null) {
                            y3Var = new y3(z3Var4);
                            map3.put(str11, y3Var);
                        } else {
                            y3Var.f35860b++;
                            y3Var.f35861c = y3Var.a();
                        }
                        z3Var4.f().getClass();
                        z3Var4.c().J.h("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str10, str11, Long.valueOf((y3Var.f35861c - System.currentTimeMillis()) / 1000));
                    }
                    x9.m mVar3 = z3Var4.f35878c;
                    z3.T(mVar3);
                    Long lValueOf = Long.valueOf(dVar3.f35420a);
                    mVar3.L(lValueOf);
                    z3Var4.c().J.g("[sgtm] increased batch retry count after failed client upload. appId, rowId", str10, lValueOf);
                    return;
                }
                if (map3.containsKey(str11)) {
                    map3.remove(str11);
                }
                x9.m mVar4 = z3Var4.f35878c;
                z3.T(mVar4);
                Long lValueOf2 = Long.valueOf(j);
                mVar4.F(lValueOf2);
                z3Var4.c().J.g("[sgtm] queued batch deleted after successful client upload. appId, rowId", str10, lValueOf2);
                if (j10 > 0) {
                    x9.m mVar5 = z3Var4.f35878c;
                    z3.T(mVar5);
                    x9.j1 j1Var = (x9.j1) mVar5.f20791a;
                    mVar5.x();
                    mVar5.y();
                    Long lValueOf3 = Long.valueOf(j10);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("upload_type", (Integer) 1);
                    b9.a aVar6 = j1Var.G;
                    x9.t0 t0Var2 = j1Var.f35599f;
                    aVar6.getClass();
                    contentValues.put("creation_timestamp", Long.valueOf(System.currentTimeMillis()));
                    try {
                        if (mVar5.q0().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j10), str10, String.valueOf(4)}) != 1) {
                            x9.j1.l(t0Var2);
                            t0Var2.E.g("Google Signal pending batch not updated. appId, rowId", str10, lValueOf3);
                            break;
                        }
                        z3Var4.c().J.g("[sgtm] queued Google Signal batch updated. appId, signalRowId", str10, Long.valueOf(j10));
                        z3Var4.t(str10);
                        return;
                    } catch (SQLiteException e19) {
                        x9.j1.l(t0Var2);
                        t0Var2.f35750f.h("Failed to update google Signal pending batch. appid, rowId", str10, Long.valueOf(j10), e19);
                        throw e19;
                    }
                }
                return;
            case 21:
                a();
                return;
            case 22:
                b();
                return;
            case 23:
                c3 c3Var = (c3) this.f1703b;
                g4 g4Var5 = (g4) this.f1704c;
                x9.d dVar4 = (x9.d) this.f1705d;
                x9.j1 j1Var2 = (x9.j1) c3Var.f20791a;
                x9.h0 h0Var = c3Var.f35411d;
                if (h0Var == null) {
                    x9.t0 t0Var3 = j1Var2.f35599f;
                    x9.j1.l(t0Var3);
                    t0Var3.f35750f.e("[sgtm] Discarding data. Failed to update batch upload status.");
                    return;
                }
                try {
                    h0Var.a2(g4Var5, dVar4);
                    c3Var.M();
                    return;
                } catch (RemoteException e20) {
                    x9.t0 t0Var4 = j1Var2.f35599f;
                    x9.j1.l(t0Var4);
                    t0Var4.f35750f.g("[sgtm] Failed to update batch upload status, rowId, exception", Long.valueOf(dVar4.f35420a), e20);
                    return;
                }
            case 24:
                n6.d dVar5 = (n6.d) this.f1703b;
                x9.t0 t0Var5 = (x9.t0) this.f1704c;
                JobParameters jobParameters = (JobParameters) this.f1705d;
                t0Var5.J.e("AppMeasurementJobService processed last upload request.");
                ((f3) ((Service) dVar5.f28400a)).b(jobParameters);
                return;
            default:
                com.google.android.gms.common.api.internal.r rVar = (com.google.android.gms.common.api.internal.r) this.f1703b;
                String str12 = (String) this.f1704c;
                HashMap map4 = (HashMap) this.f1705d;
                u00 u00Var = (u00) rVar.f6035d;
                if (u00Var != null) {
                    u00Var.c(str12, map4);
                    return;
                }
                return;
        }
    }

    public String toString() {
        switch (this.f1702a) {
            case 6:
                ya yaVar = (ya) this.f1705d;
                StringBuilder sb2 = new StringBuilder(yaVar.toString().length() + 14);
                sb2.append("propagating=[");
                sb2.append(yaVar);
                sb2.append("]");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ n0(int i4, Object obj, Object obj2, Object obj3) {
        this.f1702a = i4;
        this.f1703b = obj;
        this.f1704c = obj2;
        this.f1705d = obj3;
    }

    public /* synthetic */ n0(int i4, Object obj, Object obj2, Object obj3, boolean z2) {
        this.f1702a = i4;
        this.f1703b = obj2;
        this.f1704c = obj3;
        this.f1705d = obj;
    }

    public n0(c3 c3Var, AtomicReference atomicReference, g4 g4Var) {
        this.f1702a = 21;
        this.f1703b = atomicReference;
        this.f1704c = g4Var;
        Objects.requireNonNull(c3Var);
        this.f1705d = c3Var;
    }
}

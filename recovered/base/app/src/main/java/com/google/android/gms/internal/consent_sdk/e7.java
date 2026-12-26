package com.google.android.gms.internal.consent_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e7 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15938c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f15939d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f15940e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f15941f;

    public /* synthetic */ e7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i4) {
        this.f15936a = i4;
        this.f15938c = obj;
        this.f15937b = obj2;
        this.f15939d = obj3;
        this.f15940e = obj4;
        this.f15941f = obj5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        AtomicReference atomicReference;
        x9.e4 e4Var;
        switch (this.f15936a) {
            case 0:
                d dVar = (d) this.f15938c;
                Handler handler = (Handler) dVar.f15908b;
                a0 a0Var = (a0) dVar.f15915i;
                Activity activity = (Activity) this.f15937b;
                zb.d dVar2 = (zb.d) this.f15939d;
                ja.b bVar = (ja.b) this.f15940e;
                final ja.a aVar = (ja.a) this.f15941f;
                try {
                    dVar2.getClass();
                    Log.i("UserMessagingPlatform", "Use new ConsentDebugSettings.Builder().addTestDeviceHashedId(\"" + b0.a((Application) dVar.f15907a) + "\") to set this as a debug device.");
                    a aVarX = ((we.m) dVar.f15913g).x(dVar.h(((p) dVar.f15912f).b(activity, dVar2)));
                    h hVar = (h) dVar.f15910d;
                    hVar.f15955b.edit().putInt("consent_status", aVarX.f15879b).commit();
                    int i4 = aVarX.f15880c;
                    SharedPreferences.Editor editorEdit = hVar.f15955b.edit();
                    if (i4 == 1) {
                        str = "UNKNOWN";
                    } else if (i4 == 2) {
                        str = "NOT_REQUIRED";
                    } else {
                        if (i4 != 3) {
                            throw null;
                        }
                        str = "REQUIRED";
                    }
                    editorEdit.putString("privacy_options_requirement_status", str).commit();
                    ((q) dVar.f15911e).f16067c.set((r) aVarX.f15881d);
                    a0Var.a((Queue) a0Var.f15887f.get(), 8, 9, null);
                    ((r0) dVar.f15914h).f16076a.execute(new androidx.room.n0(4, dVar, bVar, aVarX));
                    return;
                } catch (n1 e10) {
                    a0Var.a((Queue) a0Var.f15887f.get(), 8, 9, com.google.android.recaptcha.internal.a.l("RequestConsentUpdate exception. Error: ", e10.getMessage(), ", cause: ", String.valueOf(e10.getCause())));
                    final int i10 = 0;
                    handler.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.w5
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i10) {
                                case 0:
                                    aVar.b(e10.a());
                                    break;
                                default:
                                    aVar.b(e10.a());
                                    break;
                            }
                        }
                    });
                    return;
                } catch (RuntimeException e11) {
                    a0Var.a((Queue) a0Var.f15887f.get(), 8, 9, "RequestConsentUpdate RuntimeException. ".concat(String.valueOf(e11.getMessage())));
                    final int i11 = 1;
                    final n1 n1Var = new n1(1, "Caught exception when trying to request consent info update: ".concat(String.valueOf(Log.getStackTraceString(e11))));
                    handler.post(new Runnable() { // from class: com.google.android.gms.internal.consent_sdk.w5
                        @Override // java.lang.Runnable
                        public final void run() {
                            switch (i11) {
                                case 0:
                                    aVar.b(n1Var.a());
                                    break;
                                default:
                                    aVar.b(n1Var.a());
                                    break;
                            }
                        }
                    });
                    return;
                }
            case 1:
                ((ea.k) this.f15938c).f20790f.f();
                ((Activity) this.f15937b).startActivityForResult(we.c.n((String) this.f15939d, (String) this.f15940e, (HashMap) this.f15941f), 0);
                return;
            case 2:
                x9.p1 p1Var = (x9.p1) this.f15938c;
                x9.g4 g4Var = (x9.g4) this.f15937b;
                Bundle bundle = (Bundle) this.f15939d;
                x9.j0 j0Var = (x9.j0) this.f15940e;
                String str2 = (String) this.f15941f;
                x9.z3 z3Var = p1Var.f35676a;
                z3Var.V();
                try {
                    j0Var.A3(z3Var.d0(bundle, g4Var));
                    return;
                } catch (RemoteException e12) {
                    z3Var.c().f35750f.g("Failed to return trigger URIs for app", str2, e12);
                    return;
                }
            case 3:
                AtomicReference atomicReference2 = (AtomicReference) this.f15938c;
                synchronized (atomicReference2) {
                    try {
                        try {
                            x9.c3 c3Var = (x9.c3) this.f15941f;
                            x9.h0 h0Var = c3Var.f35411d;
                            if (h0Var == null) {
                                x9.t0 t0Var = ((x9.j1) c3Var.f20791a).f35599f;
                                x9.j1.l(t0Var);
                                t0Var.f35750f.h("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.f15937b, (String) this.f15939d);
                                atomicReference2.set(Collections.EMPTY_LIST);
                                atomicReference2.notify();
                                return;
                            }
                            if (TextUtils.isEmpty(null)) {
                                atomicReference2.set(h0Var.V1((String) this.f15937b, (String) this.f15939d, (x9.g4) this.f15940e));
                            } else {
                                atomicReference2.set(h0Var.W0(null, (String) this.f15937b, (String) this.f15939d));
                            }
                            c3Var.M();
                            atomicReference = (AtomicReference) this.f15938c;
                            atomicReference.notify();
                            return;
                        } catch (RemoteException e13) {
                            x9.t0 t0Var2 = ((x9.j1) ((x9.c3) this.f15941f).f20791a).f35599f;
                            x9.j1.l(t0Var2);
                            t0Var2.f35750f.h("(legacy) Failed to get conditional properties; remote exception", null, (String) this.f15937b, e13);
                            ((AtomicReference) this.f15938c).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f15938c;
                        }
                    } catch (Throwable th2) {
                        ((AtomicReference) this.f15938c).notify();
                        throw th2;
                    }
                }
                break;
            default:
                com.google.android.gms.internal.measurement.v6 v6Var = (com.google.android.gms.internal.measurement.v6) this.f15940e;
                String str3 = (String) this.f15937b;
                String str4 = (String) this.f15938c;
                x9.c3 c3Var2 = (x9.c3) this.f15941f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        x9.h0 h0Var2 = c3Var2.f35411d;
                        if (h0Var2 == null) {
                            x9.j1 j1Var = (x9.j1) c3Var2.f20791a;
                            x9.t0 t0Var3 = j1Var.f35599f;
                            x9.j1.l(t0Var3);
                            t0Var3.f35750f.g("Failed to get conditional properties; not connected to service", str4, str3);
                            e4Var = j1Var.E;
                        } else {
                            arrayList = x9.e4.s0(h0Var2.V1(str4, str3, (x9.g4) this.f15939d));
                            c3Var2.M();
                            e4Var = ((x9.j1) c3Var2.f20791a).E;
                        }
                    } catch (RemoteException e14) {
                        x9.t0 t0Var4 = ((x9.j1) c3Var2.f20791a).f35599f;
                        x9.j1.l(t0Var4);
                        t0Var4.f35750f.h("Failed to get conditional properties; remote exception", str4, str3, e14);
                    }
                    x9.j1.j(e4Var);
                    e4Var.r0(v6Var, arrayList);
                    return;
                } catch (Throwable th3) {
                    x9.e4 e4Var2 = ((x9.j1) c3Var2.f20791a).E;
                    x9.j1.j(e4Var2);
                    e4Var2.r0(v6Var, arrayList);
                    throw th3;
                }
        }
    }

    public /* synthetic */ e7(x9.c3 c3Var, Serializable serializable, String str, Object obj, Object obj2, int i4) {
        this.f15936a = i4;
        this.f15938c = serializable;
        this.f15937b = str;
        this.f15939d = obj;
        this.f15940e = obj2;
        this.f15941f = c3Var;
    }
}

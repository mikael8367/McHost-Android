package com.google.android.gms.measurement.api;

import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.internal.measurement.g7;
import com.google.android.gms.internal.measurement.j7;
import com.google.android.gms.internal.measurement.m7;
import com.google.android.gms.internal.measurement.o7;
import com.google.android.gms.internal.measurement.q6;
import com.google.android.gms.internal.measurement.s7;
import com.google.android.gms.internal.measurement.v7;
import java.util.ArrayList;
import wa.b;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementSdk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v7 f18180a;

    public AppMeasurementSdk(v7 v7Var) {
        this.f18180a = v7Var;
    }

    public static AppMeasurementSdk getInstance(Context context) {
        return v7.e(context, null).f17714b;
    }

    public final void a(b bVar) {
        v7 v7Var = this.f18180a;
        ArrayList arrayList = v7Var.f17715c;
        synchronized (arrayList) {
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                try {
                    if (bVar.equals(((Pair) arrayList.get(i4)).first)) {
                        Log.w("FA", "OnEventListener already registered.");
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            s7 s7Var = new s7(bVar);
            arrayList.add(new Pair(bVar, s7Var));
            if (v7Var.f17718f != null) {
                try {
                    v7Var.f17718f.registerOnMeasurementEventListener(s7Var);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w("FA", "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            v7Var.c(new j7(v7Var, s7Var, 3));
        }
    }

    public void beginAdUnitExposure(String str) {
        v7 v7Var = this.f18180a;
        v7Var.c(new m7(v7Var, str, 0));
    }

    public void endAdUnitExposure(String str) {
        v7 v7Var = this.f18180a;
        v7Var.c(new m7(v7Var, str, 1));
    }

    public long generateEventId() {
        return this.f18180a.g();
    }

    public String getAppInstanceId() {
        q6 q6Var = new q6();
        v7 v7Var = this.f18180a;
        v7Var.c(new o7(v7Var, q6Var, 1));
        return (String) q6.Z(q6Var.M(50L), String.class);
    }

    public String getGmpAppId() {
        q6 q6Var = new q6();
        v7 v7Var = this.f18180a;
        v7Var.c(new o7(v7Var, q6Var, 0));
        return (String) q6.Z(q6Var.M(500L), String.class);
    }

    public void logEvent(String str, String str2, Bundle bundle) {
        v7 v7Var = this.f18180a;
        v7Var.c(new g7(v7Var, str, str2, bundle, true));
    }
}

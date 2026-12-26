package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import k4.a;
import x9.j1;
import x9.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class AppMeasurementReceiver extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public oj.a f18178c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f18178c == null) {
            this.f18178c = new oj.a(this, 17);
        }
        oj.a aVar = this.f18178c;
        aVar.getClass();
        t0 t0Var = j1.r(context, null, null, null).f35599f;
        j1.l(t0Var);
        if (intent == null) {
            t0Var.E.e("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        t0Var.J.f(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                t0Var.E.e("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        t0Var.J.e("Starting wakeful intent.");
        ((AppMeasurementReceiver) aVar.f28842b).getClass();
        SparseArray sparseArray = a.f25424a;
        synchronized (sparseArray) {
            try {
                int i4 = a.f25425b;
                int i10 = i4 + 1;
                a.f25425b = i10;
                if (i10 <= 0) {
                    a.f25425b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i4);
                ComponentName componentNameStartService = context.startService(className);
                if (componentNameStartService == null) {
                    return;
                }
                PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + componentNameStartService.flattenToShortString());
                wakeLockNewWakeLock.setReferenceCounted(false);
                wakeLockNewWakeLock.acquire(60000L);
                sparseArray.put(i4, wakeLockNewWakeLock);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.PowerManager;
import android.util.Log;
import com.google.android.gms.internal.ads.wz;
import com.google.android.gms.internal.ads.zu;
import com.google.firebase.messaging.FirebaseMessaging;
import l0.t0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class t extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6039a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6040b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f6041c;

    public /* synthetic */ t() {
    }

    public void a() {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        wz wzVar = (wz) this.f6041c;
        if (wzVar != null) {
            Context context = ((FirebaseMessaging) wzVar.f14363d).f18360b;
            this.f6040b = context;
            context.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.f6039a) {
            case 0:
                Uri data = intent.getData();
                if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
                    ((androidx.lifecycle.a0) ((zu) this.f6041c).f15779b).getClass();
                    throw null;
                }
                return;
            case 1:
                wz wzVar = (wz) this.f6041c;
                if (wzVar != null && wzVar.a()) {
                    if (Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    wz wzVar2 = (wz) this.f6041c;
                    ((FirebaseMessaging) wzVar2.f14363d).getClass();
                    FirebaseMessaging.b(wzVar2, 0L);
                    Context context2 = (Context) this.f6040b;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f6041c = null;
                    return;
                }
                return;
            default:
                ((t0) this.f6041c).setValue(Boolean.valueOf(((PowerManager) this.f6040b).isPowerSaveMode()));
                return;
        }
    }

    public t(zu zuVar) {
        this.f6041c = zuVar;
    }

    public t(PowerManager powerManager, t0 t0Var) {
        this.f6040b = powerManager;
        this.f6041c = t0Var;
    }
}

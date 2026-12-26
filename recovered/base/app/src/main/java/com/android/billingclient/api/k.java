package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.internal.play_billing.x;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f5790a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        com.google.android.gms.internal.play_billing.l jVar;
        x.g("BillingClientTesting", "Billing Override Service connected.");
        l lVar = this.f5790a;
        int i4 = com.google.android.gms.internal.play_billing.k.f18016b;
        if (iBinder == null) {
            jVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService");
            jVar = iInterfaceQueryLocalInterface instanceof com.google.android.gms.internal.play_billing.l ? (com.google.android.gms.internal.play_billing.l) iInterfaceQueryLocalInterface : new com.google.android.gms.internal.play_billing.j(iBinder, "com.google.android.apps.play.billingtestcompanion.aidl.IBillingOverrideService", 2);
        }
        lVar.N = jVar;
        lVar.M = 2;
        lVar.U(26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        x.h("BillingClientTesting", "Billing Override Service disconnected.");
        l lVar = this.f5790a;
        lVar.N = null;
        lVar.M = 0;
    }
}

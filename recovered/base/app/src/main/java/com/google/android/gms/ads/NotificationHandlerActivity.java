package com.google.android.gms.ads;

import a8.m;
import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.iu;
import v7.f;
import v7.n;
import v7.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationHandlerActivity extends Activity {
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            n nVar = p.f34156g.f34158b;
            is isVar = new is();
            nVar.getClass();
            iu iuVar = (iu) new f(nVar, this, isVar).d(this, false);
            if (iuVar == null) {
                m.c("OfflineUtils is null");
            } else {
                iuVar.T(getIntent());
            }
        } catch (RemoteException e10) {
            m.c("RemoteException calling handleNotificationIntent: ".concat(e10.toString()));
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        finish();
    }
}

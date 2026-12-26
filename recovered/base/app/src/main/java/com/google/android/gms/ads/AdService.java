package com.google.android.gms.ads;

import a8.m;
import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.iu;
import v7.f;
import v7.n;
import v7.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            n nVar = p.f34156g.f34158b;
            is isVar = new is();
            nVar.getClass();
            ((iu) new f(nVar, this, isVar).d(this, false)).T(intent);
        } catch (RemoteException e10) {
            m.c("RemoteException calling handleNotificationIntent: ".concat(e10.toString()));
        }
    }
}

package com.google.android.gms.ads.internal.offline.buffering;

import android.content.Context;
import android.os.RemoteException;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.iu;
import r5.q;
import r5.t;
import v7.f;
import v7.n;
import v7.p;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class OfflinePingSender extends Worker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final iu f5897a;

    public OfflinePingSender(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        n nVar = p.f34156g.f34158b;
        is isVar = new is();
        nVar.getClass();
        this.f5897a = (iu) new f(nVar, context, isVar).d(context, false);
    }

    @Override // androidx.work.Worker
    public final t doWork() {
        try {
            this.f5897a.zzg();
            return t.a();
        } catch (RemoteException unused) {
            return new q();
        }
    }
}

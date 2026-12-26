package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bh extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f18258a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f18259b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18260c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f18261d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f18262e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh(bn bnVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i4) {
        super(bnVar, taskCompletionSource);
        this.f18262e = bnVar;
        this.f18258a = bundle;
        this.f18259b = activity;
        this.f18260c = taskCompletionSource2;
        this.f18261d = i4;
    }

    @Override // ia.z
    public final void b() {
        if (bn.k(this.f18262e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f18262e;
            ia.c cVar = bnVar.f18272a;
            ia.o oVar = (ia.o) cVar.f23705n;
            Bundle bundle = this.f18258a;
            as asVarA = bnVar.f18276e.a(this.f18259b, this.f18260c, cVar);
            ia.m mVar = (ia.m) oVar;
            mVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(mVar.f13256c);
            int i4 = ia.k.f23711a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(asVarA);
            mVar.m(parcelObtain, 6);
        } catch (RemoteException e10) {
            this.f18262e.f18273b.a(e10, "requestAndShowDialog(%s)", Integer.valueOf(this.f18261d));
            this.f18260c.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}

package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class ag extends ia.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Bundle f18200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f18201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ int f18203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f18204e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ag(aj ajVar, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i4) {
        super(taskCompletionSource);
        this.f18204e = ajVar;
        this.f18200a = bundle;
        this.f18201b = activity;
        this.f18202c = taskCompletionSource2;
        this.f18203d = i4;
    }

    @Override // ia.z
    public final void b() {
        try {
            aj ajVar = this.f18204e;
            ia.t tVar = (ia.t) ajVar.f18209a.f23705n;
            Bundle bundle = this.f18200a;
            as asVarA = ajVar.f18212d.a(this.f18201b, this.f18202c, ajVar.f18209a);
            ia.r rVar = (ia.r) tVar;
            rVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(rVar.f13256c);
            int i4 = ia.k.f23711a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(asVarA);
            rVar.m(parcelObtain, 3);
        } catch (RemoteException e10) {
            this.f18204e.f18210b.a(e10, "requestAndShowDialog(%s)", Integer.valueOf(this.f18203d));
            this.f18202c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}

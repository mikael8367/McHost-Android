package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bf extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f18250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bn f18252c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(bn bnVar, TaskCompletionSource taskCompletionSource, int i4, long j, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f18252c = bnVar;
        this.f18250a = j;
        this.f18251b = taskCompletionSource2;
    }

    @Override // ia.z
    public final void b() {
        if (bn.k(this.f18252c)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f18252c;
            ia.o oVar = (ia.o) bnVar.f18272a.f23705n;
            Bundle bundleB = bn.b(bnVar, this.f18250a, 0);
            bl blVar = new bl(this.f18252c, this.f18251b);
            ia.m mVar = (ia.m) oVar;
            mVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(mVar.f13256c);
            int i4 = ia.k.f23711a;
            parcelObtain.writeInt(1);
            bundleB.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(blVar);
            mVar.m(parcelObtain, 2);
        } catch (RemoteException e10) {
            this.f18252c.f18273b.a(e10, "warmUpIntegrityToken(%s)", Long.valueOf(this.f18250a));
            this.f18251b.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}

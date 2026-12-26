package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class bg extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f18254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f18255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ bn f18257e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg(bn bnVar, TaskCompletionSource taskCompletionSource, int i4, String str, long j, long j10, TaskCompletionSource taskCompletionSource2) {
        super(bnVar, taskCompletionSource);
        this.f18257e = bnVar;
        this.f18253a = str;
        this.f18254b = j;
        this.f18255c = j10;
        this.f18256d = taskCompletionSource2;
    }

    @Override // ia.z
    public final void b() {
        if (bn.k(this.f18257e)) {
            a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            bn bnVar = this.f18257e;
            ia.o oVar = (ia.o) bnVar.f18272a.f23705n;
            Bundle bundleA = bn.a(bnVar, this.f18253a, this.f18254b, this.f18255c, 0);
            bk bkVar = new bk(this.f18257e, this.f18256d, this.f18254b);
            ia.m mVar = (ia.m) oVar;
            mVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(mVar.f13256c);
            int i4 = ia.k.f23711a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(bkVar);
            mVar.m(parcelObtain, 3);
        } catch (RemoteException e10) {
            this.f18257e.f18273b.a(e10, "requestExpressIntegrityToken(%s, %s)", this.f18253a, Long.valueOf(this.f18254b));
            this.f18256d.trySetException(new StandardIntegrityException(-100, e10));
        }
    }
}

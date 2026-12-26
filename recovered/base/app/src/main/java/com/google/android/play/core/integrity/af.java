package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
final class af extends ia.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ byte[] f18195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Long f18196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ IntegrityTokenRequest f18198d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ aj f18199e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(aj ajVar, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l10, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f18199e = ajVar;
        this.f18195a = bArr;
        this.f18196b = l10;
        this.f18197c = taskCompletionSource2;
        this.f18198d = integrityTokenRequest;
    }

    @Override // ia.z
    public final void a(Exception exc) {
        if (exc instanceof ia.d) {
            super.a(new IntegrityServiceException(-9, exc));
        } else {
            super.a(exc);
        }
    }

    @Override // ia.z
    public final void b() {
        try {
            aj ajVar = this.f18199e;
            ia.t tVar = (ia.t) ajVar.f18209a.f23705n;
            Bundle bundleA = aj.a(ajVar, this.f18195a, this.f18196b, null);
            ai aiVar = new ai(this.f18199e, this.f18197c);
            ia.r rVar = (ia.r) tVar;
            rVar.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(rVar.f13256c);
            int i4 = ia.k.f23711a;
            parcelObtain.writeInt(1);
            bundleA.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(aiVar);
            rVar.m(parcelObtain, 2);
        } catch (RemoteException e10) {
            this.f18199e.f18210b.a(e10, "requestIntegrityToken(%s)", this.f18198d);
            this.f18197c.trySetException(new IntegrityServiceException(-100, e10));
        }
    }
}

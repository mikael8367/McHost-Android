package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y6 extends com.google.android.gms.internal.ads.th implements z6 {
    public y6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy", 1);
    }

    @Override // com.google.android.gms.internal.measurement.z6
    public final void D0(long j, Bundle bundle, String str, String str2) {
        Parcel parcelU0 = u0();
        parcelU0.writeString(str);
        parcelU0.writeString(str2);
        i6.b(parcelU0, bundle);
        parcelU0.writeLong(j);
        E0(parcelU0, 1);
    }

    @Override // com.google.android.gms.internal.measurement.z6
    public final int zzf() {
        Parcel parcelM0 = m0(u0(), 2);
        int i4 = parcelM0.readInt();
        parcelM0.recycle();
        return i4;
    }
}

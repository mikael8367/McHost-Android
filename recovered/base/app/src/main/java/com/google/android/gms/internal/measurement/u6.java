package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u6 extends com.google.android.gms.internal.ads.th implements v6 {
    public u6(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver", 1);
    }

    @Override // com.google.android.gms.internal.measurement.v6
    public final void N2(Bundle bundle) {
        Parcel parcelU0 = u0();
        i6.b(parcelU0, bundle);
        E0(parcelU0, 1);
    }
}

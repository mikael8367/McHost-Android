package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class px extends th implements qx {
    @Override // com.google.android.gms.internal.ads.qx
    public final void B3(String str, Bundle bundle, String str2) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, bundle);
        G1(parcelG1, 3);
    }

    @Override // com.google.android.gms.internal.ads.qx
    public final void zza(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 2);
    }
}

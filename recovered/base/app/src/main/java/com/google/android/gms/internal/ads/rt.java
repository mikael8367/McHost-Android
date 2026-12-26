package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class rt extends th implements st {
    @Override // com.google.android.gms.internal.ads.st
    public final void b(v7.z1 z1Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, z1Var);
        G1(parcelG1, 3);
    }

    @Override // com.google.android.gms.internal.ads.st
    public final void n(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 1);
    }
}

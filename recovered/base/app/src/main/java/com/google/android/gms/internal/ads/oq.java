package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class oq extends th implements pq {
    @Override // com.google.android.gms.internal.ads.pq
    public final void R2(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 3);
    }

    @Override // com.google.android.gms.internal.ads.pq
    public final void zze() {
        G1(g1(), 2);
    }
}

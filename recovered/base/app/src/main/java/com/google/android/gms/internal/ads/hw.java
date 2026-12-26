package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hw extends th implements jw {
    public hw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd", 0);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void H3(uw uwVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, uwVar);
        G1(parcelG1, 7);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void T2(v7.r1 r1Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, r1Var);
        G1(parcelG1, 13);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void c2(v7.b3 b3Var, qw qwVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, qwVar);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void l0(mw mwVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, mwVar);
        G1(parcelG1, 2);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void r1(v7.b3 b3Var, qw qwVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, qwVar);
        G1(parcelG1, 14);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final void v0(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 5);
    }

    @Override // com.google.android.gms.internal.ads.jw
    public final v7.w1 zzl() {
        Parcel parcelZ1 = z1(g1(), 12);
        v7.w1 w1VarI4 = h70.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return w1VarI4;
    }
}

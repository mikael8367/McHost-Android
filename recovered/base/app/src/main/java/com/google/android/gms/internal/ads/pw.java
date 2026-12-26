package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class pw extends uh implements qw {
    public pw() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            zze();
        } else if (i4 == 2) {
            int i10 = parcel.readInt();
            vh.f(parcel);
            e(i10);
        } else {
            if (i4 != 3) {
                return false;
            }
            v7.z1 z1Var = (v7.z1) vh.b(parcel, v7.z1.CREATOR);
            vh.f(parcel);
            b(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }
}

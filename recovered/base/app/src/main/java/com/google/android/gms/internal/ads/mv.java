package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class mv extends uh implements nv {
    public mv() {
        super("com.google.android.gms.ads.internal.request.INonagonStreamingResponseListener");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) vh.b(parcel, ParcelFileDescriptor.CREATOR);
            vh.f(parcel);
            O2(parcelFileDescriptor);
        } else if (i4 == 2) {
            z7.m mVar = (z7.m) vh.b(parcel, z7.m.CREATOR);
            vh.f(parcel);
            b2(mVar);
        } else {
            if (i4 != 3) {
                return false;
            }
            ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) vh.b(parcel, ParcelFileDescriptor.CREATOR);
            qv qvVar = (qv) vh.b(parcel, qv.CREATOR);
            vh.f(parcel);
            o1(parcelFileDescriptor2, qvVar);
        }
        parcel2.writeNoException();
        return true;
    }
}

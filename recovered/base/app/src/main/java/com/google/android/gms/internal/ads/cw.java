package com.google.android.gms.internal.ads;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class cw extends uh implements dw {
    public cw() {
        super("com.google.android.gms.ads.internal.reward.mediation.client.IMediationRewardedVideoAdListener");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 1:
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                K(aVarZ1);
                break;
            case 2:
                e9.b.z1(parcel.readStrongBinder());
                parcel.readInt();
                vh.f(parcel);
                E2();
                break;
            case 3:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                B1(aVarZ2);
                break;
            case 4:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                D(aVarZ3);
                break;
            case 5:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                k1(aVarZ4);
                break;
            case 6:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                w(aVarZ5);
                break;
            case 7:
                e9.a aVarZ6 = e9.b.z1(parcel.readStrongBinder());
                ew ewVar = (ew) vh.b(parcel, ew.CREATOR);
                vh.f(parcel);
                l2(aVarZ6, ewVar);
                break;
            case 8:
                e9.a aVarZ7 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                Z3(aVarZ7);
                break;
            case 9:
                e9.a aVarZ8 = e9.b.z1(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                vh.f(parcel);
                y0(aVarZ8, i10);
                break;
            case 10:
                e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                n1();
                break;
            case 11:
                e9.a aVarZ9 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                A2(aVarZ9);
                break;
            case 12:
                vh.f(parcel);
                break;
            case 13:
                e9.a aVarZ10 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                H1(aVarZ10);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}

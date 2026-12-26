package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class jo extends uh implements ko {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f9453a = 0;

    public jo() {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdViewDelegate");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        eo coVar;
        switch (i4) {
            case 1:
                String string = parcel.readString();
                e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                a3(aVarZ1, string);
                parcel2.writeNoException();
                return true;
            case 2:
                String string2 = parcel.readString();
                vh.f(parcel);
                e9.a aVarZzb = zzb(string2);
                parcel2.writeNoException();
                vh.e(parcel2, aVarZzb);
                return true;
            case 3:
                e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                S3(aVarZ2);
                parcel2.writeNoException();
                return true;
            case 4:
                zzd();
                parcel2.writeNoException();
                return true;
            case 5:
                e9.b.z1(parcel.readStrongBinder());
                parcel.readInt();
                vh.f(parcel);
                parcel2.writeNoException();
                return true;
            case 6:
                e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                O0(aVarZ3);
                parcel2.writeNoException();
                return true;
            case 7:
                e9.a aVarZ4 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                X1(aVarZ4);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    coVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
                    coVar = iInterfaceQueryLocalInterface instanceof eo ? (eo) iInterfaceQueryLocalInterface : new co(strongBinder, "com.google.android.gms.ads.internal.formats.client.IMediaContent", 0);
                }
                vh.f(parcel);
                Q2(coVar);
                parcel2.writeNoException();
                return true;
            case 9:
                e9.a aVarZ5 = e9.b.z1(parcel.readStrongBinder());
                vh.f(parcel);
                s1(aVarZ5);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}

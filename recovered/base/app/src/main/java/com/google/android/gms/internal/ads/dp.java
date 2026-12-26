package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class dp extends th implements ep {
    @Override // com.google.android.gms.internal.ads.ep
    public final v7.w1 Q() {
        Parcel parcelZ1 = z1(g1(), 31);
        v7.w1 w1VarI4 = h70.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return w1VarI4;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final ao a() {
        ao ynVar;
        Parcel parcelZ1 = z1(g1(), 14);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            ynVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            ynVar = iInterfaceQueryLocalInterface instanceof ao ? (ao) iInterfaceQueryLocalInterface : new yn(strongBinder);
        }
        parcelZ1.recycle();
        return ynVar;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final List d() {
        Parcel parcelZ1 = z1(g1(), 23);
        ArrayList arrayList = parcelZ1.readArrayList(vh.f13893a);
        parcelZ1.recycle();
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final e9.a g() {
        return s.f0.j(z1(g1(), 18));
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final e9.a p() {
        return s.f0.j(z1(g1(), 19));
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final void y2(Bundle bundle) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, bundle);
        G1(parcelG1, 33);
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zze() {
        Parcel parcelZ1 = z1(g1(), 2);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final List zzf() {
        Parcel parcelZ1 = z1(g1(), 3);
        ArrayList arrayList = parcelZ1.readArrayList(vh.f13893a);
        parcelZ1.recycle();
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzg() {
        Parcel parcelZ1 = z1(g1(), 4);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final go zzh() {
        go foVar;
        Parcel parcelZ1 = z1(g1(), 5);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            foVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            foVar = iInterfaceQueryLocalInterface instanceof go ? (go) iInterfaceQueryLocalInterface : new fo(strongBinder);
        }
        parcelZ1.recycle();
        return foVar;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzi() {
        Parcel parcelZ1 = z1(g1(), 6);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzj() {
        Parcel parcelZ1 = z1(g1(), 7);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final double zzk() {
        Parcel parcelZ1 = z1(g1(), 8);
        double d10 = parcelZ1.readDouble();
        parcelZ1.recycle();
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzl() {
        Parcel parcelZ1 = z1(g1(), 9);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final String zzm() {
        Parcel parcelZ1 = z1(g1(), 10);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.ep
    public final v7.a2 zzn() {
        Parcel parcelZ1 = z1(g1(), 11);
        v7.a2 a2VarI4 = v7.y1.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return a2VarI4;
    }
}

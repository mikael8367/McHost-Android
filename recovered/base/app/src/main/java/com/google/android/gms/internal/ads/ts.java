package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ts extends th implements us {
    public ts(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper", 0);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void E(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 20);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float H() {
        Parcel parcelZ1 = z1(g1(), 25);
        float f10 = parcelZ1.readFloat();
        parcelZ1.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void L2() {
        G1(g1(), 26);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void U1(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 22);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final boolean Z0() {
        Parcel parcelZ1 = z1(g1(), 18);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a a() {
        return s.f0.j(z1(g1(), 14));
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void b0() {
        G1(g1(), 19);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float d() {
        Parcel parcelZ1 = z1(g1(), 23);
        float f10 = parcelZ1.readFloat();
        parcelZ1.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final void d1(e9.a aVar, e9.a aVar2, e9.a aVar3) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, aVar2);
        vh.e(parcelG1, aVar3);
        G1(parcelG1, 21);
    }

    @Override // com.google.android.gms.internal.ads.us
    public final boolean i() {
        Parcel parcelZ1 = z1(g1(), 17);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final float s() {
        Parcel parcelZ1 = z1(g1(), 24);
        float f10 = parcelZ1.readFloat();
        parcelZ1.recycle();
        return f10;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final Bundle x3() {
        Parcel parcelZ1 = z1(g1(), 16);
        Bundle bundle = (Bundle) vh.b(parcelZ1, Bundle.CREATOR);
        parcelZ1.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zze() {
        Parcel parcelZ1 = z1(g1(), 2);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final List zzf() {
        Parcel parcelZ1 = z1(g1(), 3);
        ArrayList arrayList = parcelZ1.readArrayList(vh.f13893a);
        parcelZ1.recycle();
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzg() {
        Parcel parcelZ1 = z1(g1(), 4);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final go zzh() {
        Parcel parcelZ1 = z1(g1(), 5);
        go goVarI4 = vn.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return goVarI4;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzi() {
        Parcel parcelZ1 = z1(g1(), 6);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzj() {
        Parcel parcelZ1 = z1(g1(), 7);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final double zzk() {
        Parcel parcelZ1 = z1(g1(), 8);
        double d10 = parcelZ1.readDouble();
        parcelZ1.recycle();
        return d10;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzl() {
        Parcel parcelZ1 = z1(g1(), 9);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final String zzm() {
        Parcel parcelZ1 = z1(g1(), 10);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final v7.a2 zzn() {
        Parcel parcelZ1 = z1(g1(), 11);
        v7.a2 a2VarI4 = v7.y1.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return a2VarI4;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final ao zzo() {
        Parcel parcelZ1 = z1(g1(), 12);
        ao aoVarI4 = zn.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return aoVarI4;
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a zzp() {
        return s.f0.j(z1(g1(), 13));
    }

    @Override // com.google.android.gms.internal.ads.us
    public final e9.a zzr() {
        return s.f0.j(z1(g1(), 15));
    }
}

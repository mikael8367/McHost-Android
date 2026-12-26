package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ou extends th implements qu {
    public ou(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay", 0);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J() {
        G1(g1(), 8);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void J3(int i4, int i10, Intent intent) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        parcelG1.writeInt(i10);
        vh.c(parcelG1, intent);
        G1(parcelG1, 12);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void O(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 13);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void e1(int i4, String[] strArr, int[] iArr) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        parcelG1.writeStringArray(strArr);
        parcelG1.writeIntArray(iArr);
        G1(parcelG1, 15);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void g0(Bundle bundle) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, bundle);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void k() {
        G1(g1(), 7);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void p1(Bundle bundle) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, bundle);
        Parcel parcelZ1 = z1(parcelG1, 6);
        if (parcelZ1.readInt() != 0) {
            bundle.readFromParcel(parcelZ1);
        }
        parcelZ1.recycle();
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void u() {
        G1(g1(), 9);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzd() {
        G1(g1(), 10);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zze() {
        G1(g1(), 14);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final boolean zzf() {
        Parcel parcelZ1 = z1(g1(), 11);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzh() {
        G1(g1(), 2);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzi() {
        G1(g1(), 3);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzj() {
        G1(g1(), 4);
    }

    @Override // com.google.android.gms.internal.ads.qu
    public final void zzk() {
        G1(g1(), 5);
    }
}

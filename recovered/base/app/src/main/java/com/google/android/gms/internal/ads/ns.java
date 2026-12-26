package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ns extends th implements ps {
    public ns(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener", 0);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void V3(v7.z1 z1Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, z1Var);
        G1(parcelG1, 24);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void W(gw gwVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, gwVar);
        G1(parcelG1, 16);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void a() {
        G1(g1(), 15);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void c4(int i4, String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        parcelG1.writeString(str);
        G1(parcelG1, 22);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void d() {
        G1(g1(), 25);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void g() {
        G1(g1(), 20);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void k() {
        G1(g1(), 13);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void k3(ro roVar, String str) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, roVar);
        parcelG1.writeString(str);
        G1(parcelG1, 10);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void r2(v7.z1 z1Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, z1Var);
        G1(parcelG1, 23);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void s2() {
        G1(g1(), 18);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void v3(ew ewVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void x(int i4) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void y(String str) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void z3(String str, String str2) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        G1(parcelG1, 9);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zze() {
        G1(g1(), 1);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzf() {
        G1(g1(), 2);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzg(int i4) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        G1(parcelG1, 3);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzh() {
        G1(g1(), 4);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzi() {
        G1(g1(), 5);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzj() {
        G1(g1(), 6);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzk() {
        G1(g1(), 8);
    }

    @Override // com.google.android.gms.internal.ads.ps
    public final void zzn() {
        G1(g1(), 11);
    }
}

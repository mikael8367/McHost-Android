package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pt extends th implements qt {
    @Override // com.google.android.gms.internal.ads.qt
    public final void C2(e9.a aVar, String str, Bundle bundle, Bundle bundle2, v7.e3 e3Var, st stVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        vh.c(parcelG1, bundle);
        vh.c(parcelG1, bundle2);
        vh.c(parcelG1, e3Var);
        vh.e(parcelG1, stVar);
        G1(parcelG1, 1);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void F1(String str, String str2, v7.b3 b3Var, e9.a aVar, ht htVar, ps psVar, v7.e3 e3Var) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, htVar);
        vh.e(parcelG1, psVar);
        vh.c(parcelG1, e3Var);
        G1(parcelG1, 13);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void K2(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 19);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean O(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 17);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean R(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 24);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void d2(String str, String str2, v7.b3 b3Var, e9.b bVar, ak0 ak0Var, ps psVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, bVar);
        vh.e(parcelG1, ak0Var);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 18);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void f2(String str, String str2, v7.b3 b3Var, e9.a aVar, mt mtVar, ps psVar, xn xnVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, mtVar);
        vh.e(parcelG1, psVar);
        vh.c(parcelG1, xnVar);
        G1(parcelG1, 22);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void i1(String str, String str2, v7.b3 b3Var, e9.a aVar, ot otVar, ps psVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, otVar);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 20);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void j1(String str, String str2, v7.b3 b3Var, e9.a aVar, ht htVar, ps psVar, v7.e3 e3Var) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, htVar);
        vh.e(parcelG1, psVar);
        vh.c(parcelG1, e3Var);
        G1(parcelG1, 21);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void o2(String str, String str2, v7.b3 b3Var, e9.a aVar, kt ktVar, ps psVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ktVar);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 14);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final boolean p0(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        Parcel parcelZ1 = z1(parcelG1, 15);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void s3(String str, String str2, v7.b3 b3Var, e9.a aVar, ft ftVar, ps psVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, ftVar);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 23);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final void t3(String str, String str2, v7.b3 b3Var, e9.a aVar, ot otVar, ps psVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, otVar);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 16);
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final wt zzf() {
        Parcel parcelZ1 = z1(g1(), 2);
        wt wtVar = (wt) vh.b(parcelZ1, wt.CREATOR);
        parcelZ1.recycle();
        return wtVar;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final wt zzg() {
        Parcel parcelZ1 = z1(g1(), 3);
        wt wtVar = (wt) vh.b(parcelZ1, wt.CREATOR);
        parcelZ1.recycle();
        return wtVar;
    }

    @Override // com.google.android.gms.internal.ads.qt
    public final v7.a2 zzh() {
        Parcel parcelZ1 = z1(g1(), 5);
        v7.a2 a2VarI4 = v7.y1.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return a2VarI4;
    }
}

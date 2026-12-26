package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ls extends th implements ms {
    @Override // com.google.android.gms.internal.ads.ms
    public final void E(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 21);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void E1(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 30);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void G2(e9.a aVar, v7.b3 b3Var, String str, String str2, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 7);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final v7.a2 H() {
        Parcel parcelZ1 = z1(g1(), 26);
        v7.a2 a2VarI4 = v7.y1.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return a2VarI4;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void J() {
        G1(g1(), 12);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void K1(boolean z2) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeInt(z2 ? 1 : 0);
        G1(parcelG1, 25);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final qs L() {
        qs qsVar;
        Parcel parcelZ1 = z1(g1(), 36);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            qsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IMediationInterscrollerAd");
            qsVar = iInterfaceQueryLocalInterface instanceof qs ? (qs) iInterfaceQueryLocalInterface : new qs(strongBinder);
        }
        parcelZ1.recycle();
        return qsVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void N1(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 39);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final ss P() {
        ss ssVar;
        Parcel parcelZ1 = z1(g1(), 16);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            ssVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
            ssVar = iInterfaceQueryLocalInterface instanceof ss ? (ss) iInterfaceQueryLocalInterface : new ss(strongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper", 0);
        }
        parcelZ1.recycle();
        return ssVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final wt Q() {
        Parcel parcelZ1 = z1(g1(), 33);
        wt wtVar = (wt) vh.b(parcelZ1, wt.CREATOR);
        parcelZ1.recycle();
        return wtVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final wt Q3() {
        Parcel parcelZ1 = z1(g1(), 34);
        wt wtVar = (wt) vh.b(parcelZ1, wt.CREATOR);
        parcelZ1.recycle();
        return wtVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void T0(e9.a aVar, v7.e3 e3Var, v7.b3 b3Var, String str, String str2, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, e3Var);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 35);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void T3(e9.a aVar, v7.b3 b3Var, String str, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 38);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void V2(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 37);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final boolean a() {
        Parcel parcelZ1 = z1(g1(), 13);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void a0(e9.a aVar, v7.e3 e3Var, v7.b3 b3Var, String str, String str2, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, e3Var);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 6);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void e4(e9.a aVar, v7.b3 b3Var, String str, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 28);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void f3(e9.a aVar, dw dwVar, List list) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, dwVar);
        parcelG1.writeStringList(list);
        G1(parcelG1, 23);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void g3() {
        G1(g1(), 9);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void l1(e9.a aVar, v7.b3 b3Var, String str, ps psVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, psVar);
        G1(parcelG1, 32);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final boolean o() {
        Parcel parcelZ1 = z1(g1(), 22);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void p2(e9.a aVar, pq pqVar, ArrayList arrayList) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.e(parcelG1, pqVar);
        parcelG1.writeTypedList(arrayList);
        G1(parcelG1, 31);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final us q() {
        us tsVar;
        Parcel parcelZ1 = z1(g1(), 27);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            tsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
            tsVar = iInterfaceQueryLocalInterface instanceof us ? (us) iInterfaceQueryLocalInterface : new ts(strongBinder);
        }
        parcelZ1.recycle();
        return tsVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void q1(e9.a aVar, v7.b3 b3Var, dw dwVar, String str) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(null);
        vh.e(parcelG1, dwVar);
        parcelG1.writeString(str);
        G1(parcelG1, 10);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void w1(String str, v7.b3 b3Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        G1(parcelG1, 11);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void x1(e9.a aVar, v7.b3 b3Var, String str, String str2, ps psVar, xn xnVar, ArrayList arrayList) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, b3Var);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        vh.e(parcelG1, psVar);
        vh.c(parcelG1, xnVar);
        parcelG1.writeStringList(arrayList);
        G1(parcelG1, 14);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final rs zzO() {
        rs rsVar;
        Parcel parcelZ1 = z1(g1(), 15);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            rsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
            rsVar = iInterfaceQueryLocalInterface instanceof rs ? (rs) iInterfaceQueryLocalInterface : new rs(strongBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper", 0);
        }
        parcelZ1.recycle();
        return rsVar;
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final e9.a zzf() {
        return s.f0.j(z1(g1(), 2));
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzh() {
        G1(g1(), 4);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzi() {
        G1(g1(), 5);
    }

    @Override // com.google.android.gms.internal.ads.ms
    public final void zzl() {
        G1(g1(), 8);
    }
}

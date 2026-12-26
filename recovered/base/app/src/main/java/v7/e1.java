package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.nq;
import com.google.android.gms.internal.ads.rq;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e1 extends th implements g1 {
    public e1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IMobileAdsSettingManager", 0);
    }

    @Override // v7.g1
    public final void A(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 10);
    }

    @Override // v7.g1
    public final void F(boolean z2) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeInt(z2 ? 1 : 0);
        G1(parcelG1, 4);
    }

    @Override // v7.g1
    public final void M0(float f10) {
        Parcel parcelG1 = g1();
        parcelG1.writeFloat(f10);
        G1(parcelG1, 2);
    }

    @Override // v7.g1
    public final void S2(o1 o1Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, o1Var);
        G1(parcelG1, 16);
    }

    @Override // v7.g1
    public final void U3(w2 w2Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, w2Var);
        G1(parcelG1, 14);
    }

    @Override // v7.g1
    public final void Y1(ks ksVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, ksVar);
        G1(parcelG1, 11);
    }

    @Override // v7.g1
    public final List a() {
        Parcel parcelZ1 = z1(g1(), 13);
        ArrayList arrayListCreateTypedArrayList = parcelZ1.createTypedArrayList(nq.CREATOR);
        parcelZ1.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // v7.g1
    public final void f0(boolean z2) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeInt(z2 ? 1 : 0);
        G1(parcelG1, 17);
    }

    @Override // v7.g1
    public final void f4(rq rqVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, rqVar);
        G1(parcelG1, 12);
    }

    @Override // v7.g1
    public final void i3(e9.a aVar, String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(null);
        vh.e(parcelG1, aVar);
        G1(parcelG1, 6);
    }

    @Override // v7.g1
    public final void j2(e9.a aVar, String str) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        G1(parcelG1, 5);
    }

    @Override // v7.g1
    public final void y(String str) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        G1(parcelG1, 18);
    }

    @Override // v7.g1
    public final void z() {
        G1(g1(), 19);
    }

    @Override // v7.g1
    public final void zze() {
        G1(g1(), 1);
    }

    @Override // v7.g1
    public final String zzm() {
        Parcel parcelZ1 = z1(g1(), 9);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // v7.g1
    public final void zzs() {
        G1(g1(), 15);
    }
}

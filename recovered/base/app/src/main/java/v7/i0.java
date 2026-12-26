package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.bj;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i0 extends th implements k0 {
    public i0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManager", 0);
    }

    @Override // v7.k0
    public final a2 B() {
        a2 x1Var;
        Parcel parcelZ1 = z1(g1(), 26);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            x1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoController");
            x1Var = iInterfaceQueryLocalInterface instanceof a2 ? (a2) iInterfaceQueryLocalInterface : new x1(strongBinder);
        }
        parcelZ1.recycle();
        return x1Var;
    }

    @Override // v7.k0
    public final void D1(y2 y2Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, y2Var);
        G1(parcelG1, 29);
    }

    @Override // v7.k0
    public final void G0(e3 e3Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, e3Var);
        G1(parcelG1, 13);
    }

    @Override // v7.k0
    public final void L1(r1 r1Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, r1Var);
        G1(parcelG1, 42);
    }

    @Override // v7.k0
    public final long N() {
        Parcel parcelZ1 = z1(g1(), 47);
        long j = parcelZ1.readLong();
        parcelZ1.recycle();
        return j;
    }

    @Override // v7.k0
    public final boolean P1(b3 b3Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, b3Var);
        Parcel parcelZ1 = z1(parcelG1, 4);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // v7.k0
    public final void R3(b3 b3Var, a0 a0Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, b3Var);
        vh.e(parcelG1, a0Var);
        G1(parcelG1, 43);
    }

    @Override // v7.k0
    public final void V(boolean z2) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeInt(z2 ? 1 : 0);
        G1(parcelG1, 34);
    }

    @Override // v7.k0
    public final void Z1(a1 a1Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, a1Var);
        G1(parcelG1, 45);
    }

    @Override // v7.k0
    public final void b4(x xVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, xVar);
        G1(parcelG1, 7);
    }

    @Override // v7.k0
    public final void c0(long j) {
        Parcel parcelG1 = g1();
        parcelG1.writeLong(j);
        G1(parcelG1, 48);
    }

    @Override // v7.k0
    public final void e3(v0 v0Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, v0Var);
        G1(parcelG1, 8);
    }

    @Override // v7.k0
    public final void g2(bj bjVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bjVar);
        G1(parcelG1, 40);
    }

    @Override // v7.k0
    public final void h() {
        G1(g1(), 2);
    }

    @Override // v7.k0
    public final void h0(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 44);
    }

    @Override // v7.k0
    public final void h2(boolean z2) {
        Parcel parcelG1 = g1();
        ClassLoader classLoader = vh.f13893a;
        parcelG1.writeInt(z2 ? 1 : 0);
        G1(parcelG1, 22);
    }

    @Override // v7.k0
    public final String i() {
        Parcel parcelZ1 = z1(g1(), 31);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // v7.k0
    public final void k0(u uVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, uVar);
        G1(parcelG1, 20);
    }

    @Override // v7.k0
    public final e9.a zza() {
        return s.f0.j(z1(g1(), 1));
    }

    @Override // v7.k0
    public final void zze() {
        G1(g1(), 5);
    }

    @Override // v7.k0
    public final void zzf() {
        G1(g1(), 6);
    }

    @Override // v7.k0
    public final e3 zzm() {
        Parcel parcelZ1 = z1(g1(), 12);
        e3 e3Var = (e3) vh.b(parcelZ1, e3.CREATOR);
        parcelZ1.recycle();
        return e3Var;
    }

    @Override // v7.k0
    public final w1 zzs() {
        w1 v1Var;
        Parcel parcelZ1 = z1(g1(), 41);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            v1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IResponseInfo");
            v1Var = iInterfaceQueryLocalInterface instanceof w1 ? (w1) iInterfaceQueryLocalInterface : new v1(strongBinder);
        }
        parcelZ1.recycle();
        return v1Var;
    }
}

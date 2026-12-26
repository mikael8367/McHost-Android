package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v extends th implements x {
    public v(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdListener", 0);
    }

    @Override // v7.x
    public final void c() {
        G1(g1(), 1);
    }

    @Override // v7.x
    public final void f(int i4) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        G1(parcelG1, 2);
    }

    @Override // v7.x
    public final void j(z1 z1Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, z1Var);
        G1(parcelG1, 8);
    }

    @Override // v7.x
    public final void zzd() {
        G1(g1(), 3);
    }

    @Override // v7.x
    public final void zze() {
        G1(g1(), 4);
    }

    @Override // v7.x
    public final void zzf() {
        G1(g1(), 5);
    }

    @Override // v7.x
    public final void zzg() {
        G1(g1(), 6);
    }

    @Override // v7.x
    public final void zzh() {
        G1(g1(), 9);
    }

    @Override // v7.x
    public final void zzi() {
        G1(g1(), 7);
    }
}

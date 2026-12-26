package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q1 extends th implements r1 {
    public q1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IOnPaidEventListener", 0);
    }

    @Override // v7.r1
    public final void X(f3 f3Var) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, f3Var);
        G1(parcelG1, 1);
    }

    @Override // v7.r1
    public final boolean zzf() {
        Parcel parcelZ1 = z1(g1(), 2);
        ClassLoader classLoader = vh.f13893a;
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }
}

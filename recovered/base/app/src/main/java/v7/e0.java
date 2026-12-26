package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.bp;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;
import com.google.android.gms.internal.ads.vo;
import com.google.android.gms.internal.ads.xn;
import com.google.android.gms.internal.ads.xo;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends th implements g0 {
    public e0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdLoaderBuilder", 0);
    }

    @Override // v7.g0
    public final void S1(String str, xo xoVar, vo voVar) {
        Parcel parcelG1 = g1();
        parcelG1.writeString(str);
        vh.e(parcelG1, xoVar);
        vh.e(parcelG1, voVar);
        G1(parcelG1, 5);
    }

    @Override // v7.g0
    public final void q2(xn xnVar) {
        Parcel parcelG1 = g1();
        vh.c(parcelG1, xnVar);
        G1(parcelG1, 6);
    }

    @Override // v7.g0
    public final void u3(x xVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, xVar);
        G1(parcelG1, 2);
    }

    @Override // v7.g0
    public final void y1(bp bpVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bpVar);
        G1(parcelG1, 10);
    }

    @Override // v7.g0
    public final d0 zze() {
        d0 b0Var;
        Parcel parcelZ1 = z1(g1(), 1);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            b0Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoader");
            b0Var = iInterfaceQueryLocalInterface instanceof d0 ? (d0) iInterfaceQueryLocalInterface : new b0(strongBinder, "com.google.android.gms.ads.internal.client.IAdLoader", 0);
        }
        parcelZ1.recycle();
        return b0Var;
    }
}

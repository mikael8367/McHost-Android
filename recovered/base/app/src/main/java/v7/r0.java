package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends th implements s0 {
    public r0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdPreloader", 0);
    }

    @Override // v7.s0
    public final void v(int i4) {
        Parcel parcelG1 = g1();
        parcelG1.writeInt(i4);
        G1(parcelG1, 18);
    }

    @Override // v7.s0
    public final void w2(ArrayList arrayList, p0 p0Var) {
        Parcel parcelG1 = g1();
        parcelG1.writeTypedList(arrayList);
        vh.e(parcelG1, p0Var);
        G1(parcelG1, 1);
    }

    @Override // v7.s0
    public final void z0(is isVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, isVar);
        G1(parcelG1, 8);
    }
}

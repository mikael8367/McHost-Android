package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends th implements d1 {
    @Override // v7.d1
    public final ks getAdapterCreator() {
        Parcel parcelZ1 = z1(g1(), 2);
        ks ksVarI4 = is.i4(parcelZ1.readStrongBinder());
        parcelZ1.recycle();
        return ksVarI4;
    }

    @Override // v7.d1
    public final n2 getLiteSdkVersion() {
        Parcel parcelZ1 = z1(g1(), 1);
        n2 n2Var = (n2) vh.b(parcelZ1, n2.CREATOR);
        parcelZ1.recycle();
        return n2Var;
    }
}

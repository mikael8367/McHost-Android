package v7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends th implements w1 {
    public v1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IResponseInfo", 0);
    }

    @Override // v7.w1
    public final String zze() {
        Parcel parcelZ1 = z1(g1(), 1);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // v7.w1
    public final String zzf() {
        Parcel parcelZ1 = z1(g1(), 2);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // v7.w1
    public final List zzg() {
        Parcel parcelZ1 = z1(g1(), 3);
        ArrayList arrayListCreateTypedArrayList = parcelZ1.createTypedArrayList(g3.CREATOR);
        parcelZ1.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // v7.w1
    public final g3 zzh() {
        Parcel parcelZ1 = z1(g1(), 4);
        g3 g3Var = (g3) vh.b(parcelZ1, g3.CREATOR);
        parcelZ1.recycle();
        return g3Var;
    }

    @Override // v7.w1
    public final Bundle zzi() {
        Parcel parcelZ1 = z1(g1(), 5);
        Bundle bundle = (Bundle) vh.b(parcelZ1, Bundle.CREATOR);
        parcelZ1.recycle();
        return bundle;
    }

    @Override // v7.w1
    public final String zzj() {
        Parcel parcelZ1 = z1(g1(), 6);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }
}

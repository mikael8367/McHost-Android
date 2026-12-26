package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.th;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k1 extends th implements l1 {
    @Override // v7.l1
    public final String zze() {
        Parcel parcelZ1 = z1(g1(), 1);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }

    @Override // v7.l1
    public final String zzf() {
        Parcel parcelZ1 = z1(g1(), 2);
        String string = parcelZ1.readString();
        parcelZ1.recycle();
        return string;
    }
}

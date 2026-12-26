package z7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends th implements t {
    @Override // z7.t
    public final boolean zze(e9.a aVar, String str, String str2) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        parcelG1.writeString(str);
        parcelG1.writeString(str2);
        Parcel parcelZ1 = z1(parcelG1, 1);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }

    @Override // z7.t
    public final void zzf(e9.a aVar) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        G1(parcelG1, 2);
    }

    @Override // z7.t
    public final boolean zzg(e9.a aVar, x7.a aVar2) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, aVar);
        vh.c(parcelG1, aVar2);
        Parcel parcelZ1 = z1(parcelG1, 3);
        boolean z2 = parcelZ1.readInt() != 0;
        parcelZ1.recycle();
        return z2;
    }
}

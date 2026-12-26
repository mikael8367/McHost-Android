package v7;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.ks;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 extends th {
    public l0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IAdManagerCreator", 0);
    }

    public final IBinder i4(e9.b bVar, e3 e3Var, String str, ks ksVar, int i4) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        vh.c(parcelG1, e3Var);
        parcelG1.writeString(str);
        vh.e(parcelG1, ksVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        parcelG1.writeInt(i4);
        Parcel parcelZ1 = z1(parcelG1, 2);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        parcelZ1.recycle();
        return strongBinder;
    }
}

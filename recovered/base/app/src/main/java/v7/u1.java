package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.is;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u1 extends th {
    public final t1 i4(e9.b bVar, is isVar) {
        t1 s1Var;
        Parcel parcelG1 = g1();
        vh.e(parcelG1, bVar);
        vh.e(parcelG1, isVar);
        parcelG1.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZ1 = z1(parcelG1, 1);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            s1Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IOutOfContextTester");
            s1Var = iInterfaceQueryLocalInterface instanceof t1 ? (t1) iInterfaceQueryLocalInterface : new s1(strongBinder);
        }
        parcelZ1.recycle();
        return s1Var;
    }
}

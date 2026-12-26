package w7;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends uh implements c {
    public static c asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper");
        return iInterfaceQueryLocalInterface instanceof c ? (c) iInterfaceQueryLocalInterface : new a(iBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpDeepLinkServiceWrapper", 0);
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        g fVar;
        e dVar = null;
        g gVar = null;
        if (i4 == 1) {
            e9.a aVarZ1 = e9.b.z1(parcel.readStrongBinder());
            ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Bundle.CREATOR);
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder != null) {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback");
                dVar = iInterfaceQueryLocalInterface instanceof e ? (e) iInterfaceQueryLocalInterface : new d(strongBinder, "com.google.android.gms.ads.internal.client.hsdp.IHsdpPrewarmServiceCallback", 0);
            }
            vh.f(parcel);
            prewarm(aVarZ1, arrayListCreateTypedArrayList, dVar);
        } else if (i4 == 2) {
            e9.a aVarZ2 = e9.b.z1(parcel.readStrongBinder());
            String string = parcel.readString();
            vh.f(parcel);
            endSession(aVarZ2, string);
        } else {
            if (i4 != 3) {
                return false;
            }
            e9.a aVarZ3 = e9.b.z1(parcel.readStrongBinder());
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Bundle bundle = (Bundle) vh.b(parcel, Bundle.CREATOR);
            boolean z2 = parcel.readInt() != 0;
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 == null) {
                fVar = gVar;
            } else {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback");
                if (iInterfaceQueryLocalInterface2 instanceof g) {
                    gVar = (g) iInterfaceQueryLocalInterface2;
                    fVar = gVar;
                } else {
                    fVar = new f(strongBinder2, "com.google.android.gms.ads.internal.client.hsdp.IHsdpServiceCallback", 0);
                }
            }
            vh.f(parcel);
            open(aVarZ3, string2, string3, bundle, z2, fVar);
        }
        parcel2.writeNoException();
        return true;
    }
}

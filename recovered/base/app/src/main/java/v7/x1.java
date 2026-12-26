package v7;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.internal.ads.th;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x1 extends th implements a2 {
    public x1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IVideoController", 0);
    }

    @Override // v7.a2
    public final void q3(b2 b2Var) {
        Parcel parcelG1 = g1();
        vh.e(parcelG1, b2Var);
        G1(parcelG1, 8);
    }

    @Override // v7.a2
    public final float zzj() {
        throw null;
    }

    @Override // v7.a2
    public final float zzk() {
        throw null;
    }

    @Override // v7.a2
    public final float zzm() {
        throw null;
    }

    @Override // v7.a2
    public final b2 zzo() {
        b2 b2Var;
        Parcel parcelZ1 = z1(g1(), 11);
        IBinder strongBinder = parcelZ1.readStrongBinder();
        if (strongBinder == null) {
            b2Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IVideoLifecycleCallbacks");
            b2Var = iInterfaceQueryLocalInterface instanceof b2 ? (b2) iInterfaceQueryLocalInterface : new b2(strongBinder);
        }
        parcelZ1.recycle();
        return b2Var;
    }
}

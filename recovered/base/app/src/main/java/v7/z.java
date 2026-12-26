package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class z extends uh implements a0 {
    public z() {
        super("com.google.android.gms.ads.internal.client.IAdLoadCallback");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            c();
        } else {
            if (i4 != 2) {
                return false;
            }
            z1 z1Var = (z1) vh.b(parcel, z1.CREATOR);
            vh.f(parcel);
            s0(z1Var);
        }
        parcel2.writeNoException();
        return true;
    }
}

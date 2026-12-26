package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h2 extends uh implements p0 {
    @Override // v7.p0
    public final void b3(v2 v2Var) {
        if (a8.f.q(v2Var) != null) {
            throw null;
        }
    }

    @Override // v7.p0
    public final void h1(v2 v2Var) {
        if (a8.f.q(v2Var) != null) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            v2 v2Var = (v2) vh.b(parcel, v2.CREATOR);
            vh.f(parcel);
            b3(v2Var);
        } else {
            if (i4 != 2) {
                return false;
            }
            v2 v2Var2 = (v2) vh.b(parcel, v2.CREATOR);
            vh.f(parcel);
            h1(v2Var2);
        }
        parcel2.writeNoException();
        return true;
    }
}

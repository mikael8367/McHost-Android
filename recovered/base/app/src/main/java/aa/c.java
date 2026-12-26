package aa;

import android.os.Parcel;
import com.google.android.gms.common.api.internal.a0;
import com.google.android.gms.internal.play_billing.h;
import pa.k0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends h {
    @Override // com.google.android.gms.internal.play_billing.h
    public final boolean B0(int i4, Parcel parcel, Parcel parcel2) {
        switch (i4) {
            case 3:
                n9.a.b(parcel);
                break;
            case 4:
                n9.a.b(parcel);
                break;
            case 5:
            default:
                return false;
            case 6:
                n9.a.b(parcel);
                break;
            case 7:
                n9.a.b(parcel);
                break;
            case 8:
                f fVar = (f) n9.a.a(parcel, f.CREATOR);
                n9.a.b(parcel);
                a0 a0Var = (a0) this;
                a0Var.f5974c.post(new k0(4, a0Var, fVar, false));
                break;
            case 9:
                n9.a.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}

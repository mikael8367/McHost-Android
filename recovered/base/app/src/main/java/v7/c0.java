package v7;

import android.os.Parcel;
import com.google.android.gms.internal.ads.uh;
import com.google.android.gms.internal.ads.vh;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 extends uh implements d0 {
    public c0() {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
    }

    @Override // com.google.android.gms.internal.ads.uh
    public final boolean h4(int i4, Parcel parcel, Parcel parcel2) {
        if (i4 == 1) {
            b3 b3Var = (b3) vh.b(parcel, b3.CREATOR);
            vh.f(parcel);
            m1(b3Var);
            parcel2.writeNoException();
            return true;
        }
        if (i4 == 2) {
            String strZzf = zzf();
            parcel2.writeNoException();
            parcel2.writeString(strZzf);
            return true;
        }
        if (i4 == 3) {
            boolean zZzg = zzg();
            parcel2.writeNoException();
            ClassLoader classLoader = vh.f13893a;
            parcel2.writeInt(zZzg ? 1 : 0);
            return true;
        }
        if (i4 == 4) {
            String strZzh = zzh();
            parcel2.writeNoException();
            parcel2.writeString(strZzh);
            return true;
        }
        if (i4 != 5) {
            return false;
        }
        b3 b3Var2 = (b3) vh.b(parcel, b3.CREATOR);
        int i10 = parcel.readInt();
        vh.f(parcel);
        u1(b3Var2, i10);
        parcel2.writeNoException();
        return true;
    }
}

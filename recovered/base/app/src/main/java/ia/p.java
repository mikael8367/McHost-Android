package ia;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class p extends j implements q {
    @Override // ia.j
    public final boolean a(int i4, Parcel parcel, Parcel parcel2, int i10) {
        if (i4 == 2) {
            Parcelable.Creator creator = Bundle.CREATOR;
            Bundle bundle = (Bundle) k.a(parcel);
            k.b(parcel);
            e(bundle);
            return true;
        }
        if (i4 == 3) {
            Parcelable.Creator creator2 = Bundle.CREATOR;
            Bundle bundle2 = (Bundle) k.a(parcel);
            k.b(parcel);
            c(bundle2);
            return true;
        }
        if (i4 == 4) {
            Parcelable.Creator creator3 = Bundle.CREATOR;
            Bundle bundle3 = (Bundle) k.a(parcel);
            k.b(parcel);
            d(bundle3);
            return true;
        }
        if (i4 != 5) {
            return false;
        }
        Parcelable.Creator creator4 = Bundle.CREATOR;
        Bundle bundle4 = (Bundle) k.a(parcel);
        k.b(parcel);
        b(bundle4);
        return true;
    }
}

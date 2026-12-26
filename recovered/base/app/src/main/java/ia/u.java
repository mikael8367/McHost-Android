package ia;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class u extends j implements v {
    @Override // ia.j
    public final boolean a(int i4, Parcel parcel, Parcel parcel2, int i10) {
        if (i4 != 2) {
            return false;
        }
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) k.a(parcel);
        k.b(parcel);
        b(bundle);
        return true;
    }
}

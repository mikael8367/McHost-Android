package w8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends x8.a {
    public static final Parcelable.Creator<n> CREATOR = new q8.d(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f34826b;

    public n(int i4, List list) {
        this.f34825a = i4;
        this.f34826b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34825a);
        g1.H(parcel, 2, this.f34826b);
        g1.L(parcel, iK);
    }
}

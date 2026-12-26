package z7;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x8.a {
    public static final Parcelable.Creator<m> CREATOR = new x9.v(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f37026b;

    public m(String str, int i4) {
        this.f37025a = str == null ? "" : str;
        this.f37026b = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37025a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f37026b);
        g1.L(parcel, iK);
    }
}

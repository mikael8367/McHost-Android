package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n2 extends x8.a {
    public static final Parcelable.Creator<n2> CREATOR = new i1(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34151c;

    public n2(int i4, int i10, String str) {
        this.f34149a = i4;
        this.f34150b = i10;
        this.f34151c = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34149a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34150b);
        cf.g1.D(parcel, 3, this.f34151c);
        cf.g1.L(parcel, iK);
    }
}

package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h3 extends x8.a {
    public static final Parcelable.Creator<h3> CREATOR = new i1(12);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34107a;

    public h3(int i4) {
        this.f34107a = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34107a);
        cf.g1.L(parcel, iK);
    }
}

package x9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o3 extends x8.a {
    public static final Parcelable.Creator<o3> CREATOR = new v(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f35668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35669c;

    public o3(String str, long j, int i4) {
        this.f35667a = str;
        this.f35668b = j;
        this.f35669c = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f35667a);
        cf.g1.J(parcel, 2, 8);
        parcel.writeLong(this.f35668b);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f35669c);
        cf.g1.L(parcel, iK);
    }
}

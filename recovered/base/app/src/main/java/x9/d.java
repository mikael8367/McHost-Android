package x9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends x8.a {
    public static final Parcelable.Creator<d> CREATOR = new q8.d(26);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35422c;

    public d(int i4, long j, long j10) {
        this.f35420a = j;
        this.f35421b = i4;
        this.f35422c = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 8);
        parcel.writeLong(this.f35420a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f35421b);
        cf.g1.J(parcel, 3, 8);
        parcel.writeLong(this.f35422c);
        cf.g1.L(parcel, iK);
    }
}

package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f3 extends x8.a {
    public static final Parcelable.Creator<f3> CREATOR = new i1(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34090d;

    public f3(int i4, int i10, long j, String str) {
        this.f34087a = i4;
        this.f34088b = i10;
        this.f34089c = str;
        this.f34090d = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34087a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34088b);
        cf.g1.D(parcel, 3, this.f34089c);
        cf.g1.J(parcel, 4, 8);
        parcel.writeLong(this.f34090d);
        cf.g1.L(parcel, iK);
    }
}

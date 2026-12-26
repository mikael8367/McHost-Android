package v8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.e1;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends x8.a {
    public static final Parcelable.Creator<s> CREATOR = new q8.d(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34241e;

    public s(int i4, int i10, long j, String str, boolean z2) {
        this.f34237a = z2;
        this.f34238b = str;
        this.f34239c = g1.I(i4) - 1;
        this.f34240d = e1.M(i10) - 1;
        this.f34241e = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34237a ? 1 : 0);
        g1.D(parcel, 2, this.f34238b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34239c);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34240d);
        g1.J(parcel, 5, 8);
        parcel.writeLong(this.f34241e);
        g1.L(parcel, iK);
    }
}

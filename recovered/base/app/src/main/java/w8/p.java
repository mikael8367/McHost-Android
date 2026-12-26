package w8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p extends x8.a {
    public static final Parcelable.Creator<p> CREATOR = new q8.d(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34833e;

    public p(int i4, int i10, long j, String str, boolean z2) {
        this.f34829a = i4;
        this.f34830b = str;
        this.f34831c = j;
        this.f34832d = i10;
        this.f34833e = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34829a);
        g1.D(parcel, 2, this.f34830b);
        g1.J(parcel, 3, 8);
        parcel.writeLong(this.f34831c);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34832d);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34833e ? 1 : 0);
        g1.L(parcel, iK);
    }
}

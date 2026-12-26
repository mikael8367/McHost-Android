package w8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends x8.a {
    public static final Parcelable.Creator<m> CREATOR = new q8.d(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34824e;

    public m(int i4, int i10, int i11, boolean z2, boolean z8) {
        this.f34820a = i4;
        this.f34821b = z2;
        this.f34822c = z8;
        this.f34823d = i10;
        this.f34824e = i11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34820a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34821b ? 1 : 0);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34822c ? 1 : 0);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34823d);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34824e);
        g1.L(parcel, iK);
    }
}

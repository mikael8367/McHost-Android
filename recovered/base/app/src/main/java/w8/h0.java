package w8;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends x8.a {
    public static final Parcelable.Creator<h0> CREATOR = new q8.d(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f34785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public v8.d[] f34786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f34788d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.v(parcel, 1, this.f34785a);
        g1.G(parcel, 2, this.f34786b, i4);
        int i10 = this.f34787c;
        g1.J(parcel, 3, 4);
        parcel.writeInt(i10);
        g1.C(parcel, 4, this.f34788d, i4);
        g1.L(parcel, iK);
    }
}

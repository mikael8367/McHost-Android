package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends x8.a {
    public static final Parcelable.Creator<o0> CREATOR = new i1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f34154b;

    public o0(String str, String str2) {
        this.f34153a = str;
        this.f34154b = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f34153a);
        cf.g1.D(parcel, 2, this.f34154b);
        cf.g1.L(parcel, iK);
    }
}

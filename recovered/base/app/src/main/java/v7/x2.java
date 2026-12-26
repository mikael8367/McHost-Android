package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x2 extends x8.a {
    public static final Parcelable.Creator<x2> CREATOR = new i1(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34181a;

    public x2(String str) {
        this.f34181a = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 15, this.f34181a);
        cf.g1.L(parcel, iK);
    }
}

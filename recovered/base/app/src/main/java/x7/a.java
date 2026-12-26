package x7;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import q8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new d(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35342c;

    public a(String str, String str2, String str3) {
        this.f35340a = str;
        this.f35341b = str2;
        this.f35342c = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f35340a);
        g1.D(parcel, 2, this.f35341b);
        g1.D(parcel, 3, this.f35342c);
        g1.L(parcel, iK);
    }
}

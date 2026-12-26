package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m extends g9.f {
    public static final Parcelable.Creator<m> CREATOR = new x9.v(11);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37084b;

    public m(String str, String str2) {
        if (str == null && str2 == null) {
            throw new IllegalArgumentException("Must specify an idToken or an accessToken.");
        }
        if (str != null && str.length() == 0) {
            throw new IllegalArgumentException("idToken cannot be empty");
        }
        if (str2 != null && str2.length() == 0) {
            throw new IllegalArgumentException("accessToken cannot be empty");
        }
        this.f37083a = str;
        this.f37084b = str2;
    }

    @Override // g9.f
    public final String e() {
        return "google.com";
    }

    @Override // g9.f
    public final g9.f f() {
        return new m(this.f37083a, this.f37084b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37083a);
        g1.D(parcel, 2, this.f37084b);
        g1.L(parcel, iK);
    }
}

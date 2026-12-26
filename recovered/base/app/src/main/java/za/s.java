package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends g9.f {
    public static final Parcelable.Creator<s> CREATOR = new x9.v(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37099a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37100b;

    public s(String str, String str2) {
        w8.z.e(str);
        this.f37099a = str;
        w8.z.e(str2);
        this.f37100b = str2;
    }

    @Override // g9.f
    public final String e() {
        return "twitter.com";
    }

    @Override // g9.f
    public final g9.f f() {
        return new s(this.f37099a, this.f37100b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37099a);
        g1.D(parcel, 2, this.f37100b);
        g1.L(parcel, iK);
    }
}

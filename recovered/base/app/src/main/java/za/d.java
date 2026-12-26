package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends g9.f {
    public static final Parcelable.Creator<d> CREATOR = new x9.v(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37073a;

    public d(String str) {
        w8.z.e(str);
        this.f37073a = str;
    }

    @Override // g9.f
    public final String e() {
        return "facebook.com";
    }

    @Override // g9.f
    public final g9.f f() {
        return new d(this.f37073a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37073a);
        g1.L(parcel, iK);
    }
}

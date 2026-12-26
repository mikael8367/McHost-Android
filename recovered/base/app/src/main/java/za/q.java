package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q extends g9.f {
    public static final Parcelable.Creator<q> CREATOR = new x9.v(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37094a;

    public q(String str) {
        w8.z.e(str);
        this.f37094a = str;
    }

    @Override // g9.f
    public final String e() {
        return "playgames.google.com";
    }

    @Override // g9.f
    public final g9.f f() {
        return new q(this.f37094a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37094a);
        g1.L(parcel, iK);
    }
}

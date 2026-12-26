package za;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends x8.a {
    public static final Parcelable.Creator<u> CREATOR = new x9.v(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f37103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f37104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f37105e;

    public u(String str, String str2, boolean z2, boolean z8) {
        this.f37101a = str;
        this.f37102b = str2;
        this.f37103c = z2;
        this.f37104d = z8;
        this.f37105e = TextUtils.isEmpty(str2) ? null : Uri.parse(str2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f37101a);
        g1.D(parcel, 3, this.f37102b);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f37103c ? 1 : 0);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f37104d ? 1 : 0);
        g1.L(parcel, iK);
    }
}

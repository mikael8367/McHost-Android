package za;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o extends g9.f implements Cloneable {
    public static final Parcelable.Creator<o> CREATOR = new x9.v(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f37088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37089e;

    public o(String str, String str2, String str3, String str4, boolean z2) {
        w8.z.a("Cannot create PhoneAuthCredential without either sessionInfo + smsCode or temporary proof + phoneNumber.", ((TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) && (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) ? false : true);
        this.f37085a = str;
        this.f37086b = str2;
        this.f37087c = str3;
        this.f37088d = z2;
        this.f37089e = str4;
    }

    public final Object clone() {
        boolean z2 = this.f37088d;
        return new o(this.f37085a, this.f37086b, this.f37087c, this.f37089e, z2);
    }

    @Override // g9.f
    public final String e() {
        return "phone";
    }

    @Override // g9.f
    public final g9.f f() {
        return (o) clone();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37085a);
        g1.D(parcel, 2, this.f37086b);
        g1.D(parcel, 4, this.f37087c);
        boolean z2 = this.f37088d;
        g1.J(parcel, 5, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g1.D(parcel, 6, this.f37089e);
        g1.L(parcel, iK);
    }
}

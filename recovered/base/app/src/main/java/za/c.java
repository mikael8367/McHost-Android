package za;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends g9.f {
    public static final Parcelable.Creator<c> CREATOR = new x9.v(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f37071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f37072e;

    public c(String str, String str2, String str3, String str4, boolean z2) {
        w8.z.e(str);
        this.f37068a = str;
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Cannot create an EmailAuthCredential without a password or emailLink.");
        }
        this.f37069b = str2;
        this.f37070c = str3;
        this.f37071d = str4;
        this.f37072e = z2;
    }

    @Override // g9.f
    public final String e() {
        return "password";
    }

    @Override // g9.f
    public final g9.f f() {
        return new c(this.f37068a, this.f37069b, this.f37070c, this.f37071d, this.f37072e);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37068a);
        g1.D(parcel, 2, this.f37069b);
        g1.D(parcel, 3, this.f37070c);
        g1.D(parcel, 4, this.f37071d);
        boolean z2 = this.f37072e;
        g1.J(parcel, 5, 4);
        parcel.writeInt(z2 ? 1 : 0);
        g1.L(parcel, iK);
    }
}

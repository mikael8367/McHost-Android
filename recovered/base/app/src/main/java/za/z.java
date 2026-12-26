package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.internal.p000firebaseauthapi.y0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z extends g9.f {
    public static final Parcelable.Creator<z> CREATOR = new x9.v(20);
    public final String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37127a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37129c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y0 f37130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f37131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37132f;

    public z(String str, String str2, String str3, y0 y0Var, String str4, String str5, String str6) {
        this.f37127a = str == null ? "" : str;
        this.f37128b = str2;
        this.f37129c = str3;
        this.f37130d = y0Var;
        this.f37131e = str4;
        this.f37132f = str5;
        this.C = str6;
    }

    public static z g(y0 y0Var) {
        w8.z.i(y0Var, "Must specify a non-null webSignInCredential");
        return new z(null, null, null, y0Var, null, null, null);
    }

    @Override // g9.f
    public final String e() {
        return this.f37127a;
    }

    @Override // g9.f
    public final g9.f f() {
        return new z(this.f37127a, this.f37128b, this.f37129c, this.f37130d, this.f37131e, this.f37132f, this.C);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37127a);
        g1.D(parcel, 2, this.f37128b);
        g1.D(parcel, 3, this.f37129c);
        g1.C(parcel, 4, this.f37130d, i4);
        g1.D(parcel, 5, this.f37131e);
        g1.D(parcel, 6, this.f37132f);
        g1.D(parcel, 7, this.C);
        g1.L(parcel, iK);
    }
}

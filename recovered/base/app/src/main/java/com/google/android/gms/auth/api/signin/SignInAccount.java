package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.common.internal.ReflectedParcelable;
import q8.d;
import w8.z;
import x8.a;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public class SignInAccount extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<SignInAccount> CREATOR = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GoogleSignInAccount f5927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f5928c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f5927b = googleSignInAccount;
        z.f(str, "8.3 and 8.4 SDKs require non-null email");
        this.f5926a = str;
        z.f(str2, "8.3 and 8.4 SDKs require non-null userId");
        this.f5928c = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 4, this.f5926a);
        g1.C(parcel, 7, this.f5927b, i4);
        g1.D(parcel, 8, this.f5928c);
        g1.L(parcel, iK);
    }
}

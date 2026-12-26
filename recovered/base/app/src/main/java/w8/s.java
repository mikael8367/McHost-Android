package w8;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s extends x8.a {
    public static final Parcelable.Creator<s> CREATOR = new q8.d(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Account f34840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final GoogleSignInAccount f34842d;

    public s(int i4, Account account, int i10, GoogleSignInAccount googleSignInAccount) {
        this.f34839a = i4;
        this.f34840b = account;
        this.f34841c = i10;
        this.f34842d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34839a);
        g1.C(parcel, 2, this.f34840b, i4);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34841c);
        g1.C(parcel, 4, this.f34842d, i4);
        g1.L(parcel, iK);
    }
}

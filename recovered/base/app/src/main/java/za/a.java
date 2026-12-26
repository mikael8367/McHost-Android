package za;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new x9.v(19);
    public final boolean C;
    public final String D;
    public int E;
    public final String F;
    public final String G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f37054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f37055c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f37056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f37057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f37058f;

    public a(String str, String str2, String str3, String str4, boolean z2, String str5, boolean z8, String str6, int i4, String str7, String str8) {
        this.f37053a = str;
        this.f37054b = str2;
        this.f37055c = str3;
        this.f37056d = str4;
        this.f37057e = z2;
        this.f37058f = str5;
        this.C = z8;
        this.D = str6;
        this.E = i4;
        this.F = str7;
        this.G = str8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f37053a);
        g1.D(parcel, 2, this.f37054b);
        g1.D(parcel, 3, this.f37055c);
        g1.D(parcel, 4, this.f37056d);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f37057e ? 1 : 0);
        g1.D(parcel, 6, this.f37058f);
        g1.J(parcel, 7, 4);
        parcel.writeInt(this.C ? 1 : 0);
        g1.D(parcel, 8, this.D);
        int i10 = this.E;
        g1.J(parcel, 9, 4);
        parcel.writeInt(i10);
        g1.D(parcel, 10, this.F);
        g1.D(parcel, 11, this.G);
        g1.L(parcel, iK);
    }

    public a(x9.b0 b0Var) {
        this.f37053a = null;
        this.f37054b = null;
        this.f37055c = null;
        this.f37056d = null;
        this.f37057e = false;
        this.f37058f = null;
        this.C = false;
        this.F = null;
        this.G = null;
    }
}

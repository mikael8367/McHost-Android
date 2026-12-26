package u8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends x8.a {
    public static final Parcelable.Creator<b> CREATOR = new q8.d(11);
    public final String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f33333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f33334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f33336d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f33337e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f33338f;

    public b(String str, String str2, String str3, String str4, String str5) {
        this.f33333a = str;
        this.f33334b = str2;
        this.f33335c = str3;
        this.f33336d = str4;
        this.f33337e = str5;
        this.C = "fcm-25.1.3";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f33333a);
        g1.D(parcel, 2, this.f33334b);
        g1.D(parcel, 3, this.f33335c);
        g1.D(parcel, 4, this.f33336d);
        g1.D(parcel, 5, this.f33337e);
        int i10 = this.f33338f;
        g1.J(parcel, 6, 4);
        parcel.writeInt(i10);
        g1.D(parcel, 7, this.C);
        g1.L(parcel, iK);
    }

    public b(String str, String str2, String str3, String str4, String str5, int i4, String str6) {
        this.f33333a = str;
        this.f33334b = str2;
        this.f33335c = str3;
        this.f33336d = str4;
        this.f33337e = str5;
        this.f33338f = i4;
        this.C = str6;
    }
}

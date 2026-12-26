package v7;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g3 extends x8.a {
    public static final Parcelable.Creator<g3> CREATOR = new i1(11);
    public final String C;
    public final String D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public z1 f34098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f34099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34101f;

    public g3(String str, long j, z1 z1Var, Bundle bundle, String str2, String str3, String str4, String str5) {
        this.f34096a = str;
        this.f34097b = j;
        this.f34098c = z1Var;
        this.f34099d = bundle;
        this.f34100e = str2;
        this.f34101f = str3;
        this.C = str4;
        this.D = str5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f34096a);
        long j = this.f34097b;
        cf.g1.J(parcel, 2, 8);
        parcel.writeLong(j);
        cf.g1.C(parcel, 3, this.f34098c, i4);
        cf.g1.v(parcel, 4, this.f34099d);
        cf.g1.D(parcel, 5, this.f34100e);
        cf.g1.D(parcel, 6, this.f34101f);
        cf.g1.D(parcel, 7, this.C);
        cf.g1.D(parcel, 8, this.D);
        cf.g1.L(parcel, iK);
    }
}

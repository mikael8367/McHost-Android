package x9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r3 extends x8.a {
    public static final Parcelable.Creator<r3> CREATOR = new v(2);
    public String C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f35726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f35727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f35729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35731f;

    public r3(long j, byte[] bArr, String str, Bundle bundle, int i4, long j10, String str2) {
        this.f35726a = j;
        this.f35727b = bArr;
        this.f35728c = str;
        this.f35729d = bundle;
        this.f35730e = i4;
        this.f35731f = j10;
        this.C = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 8);
        parcel.writeLong(this.f35726a);
        cf.g1.w(parcel, 2, this.f35727b);
        cf.g1.D(parcel, 3, this.f35728c);
        cf.g1.v(parcel, 4, this.f35729d);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f35730e);
        cf.g1.J(parcel, 6, 8);
        parcel.writeLong(this.f35731f);
        cf.g1.D(parcel, 7, this.C);
        cf.g1.L(parcel, iK);
    }
}

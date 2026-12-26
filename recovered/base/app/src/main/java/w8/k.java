package w8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends x8.a {
    public static final Parcelable.Creator<k> CREATOR = new q8.d(18);
    public final String C;
    public final int D;
    public final int E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f34804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f34805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34806f;

    public k(int i4, int i10, int i11, long j, long j10, String str, String str2, int i12, int i13) {
        this.f34801a = i4;
        this.f34802b = i10;
        this.f34803c = i11;
        this.f34804d = j;
        this.f34805e = j10;
        this.f34806f = str;
        this.C = str2;
        this.D = i12;
        this.E = i13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34801a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34802b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34803c);
        g1.J(parcel, 4, 8);
        parcel.writeLong(this.f34804d);
        g1.J(parcel, 5, 8);
        parcel.writeLong(this.f34805e);
        g1.D(parcel, 6, this.f34806f);
        g1.D(parcel, 7, this.C);
        g1.J(parcel, 8, 4);
        parcel.writeInt(this.D);
        g1.J(parcel, 9, 4);
        parcel.writeInt(this.E);
        g1.L(parcel, iK);
    }
}

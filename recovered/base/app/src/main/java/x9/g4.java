package x9;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g4 extends x8.a {
    public static final Parcelable.Creator<g4> CREATOR = new v(6);
    public final String C;
    public final boolean D;
    public final boolean E;
    public final long F;
    public final String G;
    public final long H;
    public final int I;
    public final boolean J;
    public final boolean K;
    public final Boolean L;
    public final long M;
    public final List N;
    public final String O;
    public final String P;
    public final String Q;
    public final boolean R;
    public final long S;
    public final int T;
    public final String U;
    public final int V;
    public final long W;
    public final String X;
    public final String Y;
    public final long Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35544a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final int f35545a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f35546b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final long f35547b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35549d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35550e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f35551f;

    public g4(String str, String str2, String str3, long j, String str4, long j10, long j11, String str5, boolean z2, boolean z8, String str6, long j12, int i4, boolean z10, boolean z11, Boolean bool, long j13, List list, String str7, String str8, String str9, boolean z12, long j14, int i10, String str10, int i11, long j15, String str11, String str12, long j16, int i12, long j17) {
        w8.z.e(str);
        this.f35544a = str;
        this.f35546b = true == TextUtils.isEmpty(str2) ? null : str2;
        this.f35548c = str3;
        this.F = j;
        this.f35549d = str4;
        this.f35550e = j10;
        this.f35551f = j11;
        this.C = str5;
        this.D = z2;
        this.E = z8;
        this.G = str6;
        this.H = j12;
        this.I = i4;
        this.J = z10;
        this.K = z11;
        this.L = bool;
        this.M = j13;
        this.N = list;
        this.O = str7;
        this.P = str8;
        this.Q = str9;
        this.R = z12;
        this.S = j14;
        this.T = i10;
        this.U = str10;
        this.V = i11;
        this.W = j15;
        this.X = str11;
        this.Y = str12;
        this.Z = j16;
        this.f35545a0 = i12;
        this.f35547b0 = j17;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f35544a);
        cf.g1.D(parcel, 3, this.f35546b);
        cf.g1.D(parcel, 4, this.f35548c);
        cf.g1.D(parcel, 5, this.f35549d);
        cf.g1.J(parcel, 6, 8);
        parcel.writeLong(this.f35550e);
        cf.g1.J(parcel, 7, 8);
        parcel.writeLong(this.f35551f);
        cf.g1.D(parcel, 8, this.C);
        cf.g1.J(parcel, 9, 4);
        parcel.writeInt(this.D ? 1 : 0);
        cf.g1.J(parcel, 10, 4);
        parcel.writeInt(this.E ? 1 : 0);
        cf.g1.J(parcel, 11, 8);
        parcel.writeLong(this.F);
        cf.g1.D(parcel, 12, this.G);
        cf.g1.J(parcel, 14, 8);
        parcel.writeLong(this.H);
        cf.g1.J(parcel, 15, 4);
        parcel.writeInt(this.I);
        cf.g1.J(parcel, 16, 4);
        parcel.writeInt(this.J ? 1 : 0);
        cf.g1.J(parcel, 18, 4);
        parcel.writeInt(this.K ? 1 : 0);
        cf.g1.u(parcel, 21, this.L);
        cf.g1.J(parcel, 22, 8);
        parcel.writeLong(this.M);
        cf.g1.F(parcel, 23, this.N);
        cf.g1.D(parcel, 25, this.O);
        cf.g1.D(parcel, 26, this.P);
        cf.g1.D(parcel, 27, this.Q);
        cf.g1.J(parcel, 28, 4);
        parcel.writeInt(this.R ? 1 : 0);
        cf.g1.J(parcel, 29, 8);
        parcel.writeLong(this.S);
        cf.g1.J(parcel, 30, 4);
        parcel.writeInt(this.T);
        cf.g1.D(parcel, 31, this.U);
        cf.g1.J(parcel, 32, 4);
        parcel.writeInt(this.V);
        cf.g1.J(parcel, 34, 8);
        parcel.writeLong(this.W);
        cf.g1.D(parcel, 35, this.X);
        cf.g1.D(parcel, 36, this.Y);
        cf.g1.J(parcel, 37, 8);
        parcel.writeLong(this.Z);
        cf.g1.J(parcel, 38, 4);
        parcel.writeInt(this.f35545a0);
        cf.g1.J(parcel, 39, 8);
        parcel.writeLong(this.f35547b0);
        cf.g1.L(parcel, iK);
    }

    public g4(String str, String str2, String str3, String str4, long j, long j10, String str5, boolean z2, boolean z8, long j11, String str6, long j12, int i4, boolean z10, boolean z11, Boolean bool, long j13, ArrayList arrayList, String str7, String str8, String str9, boolean z12, long j14, int i10, String str10, int i11, long j15, String str11, String str12, long j16, int i12, long j17) {
        this.f35544a = str;
        this.f35546b = str2;
        this.f35548c = str3;
        this.F = j11;
        this.f35549d = str4;
        this.f35550e = j;
        this.f35551f = j10;
        this.C = str5;
        this.D = z2;
        this.E = z8;
        this.G = str6;
        this.H = j12;
        this.I = i4;
        this.J = z10;
        this.K = z11;
        this.L = bool;
        this.M = j13;
        this.N = arrayList;
        this.O = str7;
        this.P = str8;
        this.Q = str9;
        this.R = z12;
        this.S = j14;
        this.T = i10;
        this.U = str10;
        this.V = i11;
        this.W = j15;
        this.X = str11;
        this.Y = str12;
        this.Z = j16;
        this.f35545a0 = i12;
        this.f35547b0 = j17;
    }
}

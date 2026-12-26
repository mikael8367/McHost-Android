package v7;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.nh;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b3 extends x8.a {
    public static final Parcelable.Creator<b3> CREATOR = new i1(8);
    public final int C;
    public final boolean D;
    public final String E;
    public final x2 F;
    public final Location G;
    public final String H;
    public final Bundle I;
    public final Bundle J;
    public final List K;
    public final String L;
    public final String M;
    public final boolean N;
    public final o0 O;
    public final int P;
    public final String Q;
    public final List R;
    public final int S;
    public final String T;
    public final int U;
    public final long V;
    public final long W;
    public final int X;
    public final Bundle Y = new Bundle();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f34025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f34026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f34028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f34029f;

    public b3(int i4, long j, Bundle bundle, int i10, List list, boolean z2, int i11, boolean z8, String str, x2 x2Var, Location location, String str2, Bundle bundle2, Bundle bundle3, List list2, String str3, String str4, boolean z10, o0 o0Var, int i12, String str5, List list3, int i13, String str6, int i14, long j10, long j11, int i15) {
        this.f34024a = i4;
        this.f34025b = j;
        this.f34026c = bundle == null ? new Bundle() : bundle;
        this.f34027d = i10;
        this.f34028e = list;
        this.f34029f = z2;
        this.C = i11;
        this.D = z8;
        this.E = str;
        this.F = x2Var;
        this.G = location;
        this.H = str2;
        this.I = bundle2 == null ? new Bundle() : bundle2;
        this.J = bundle3;
        this.K = list2;
        this.L = str3;
        this.M = str4;
        this.N = z10;
        this.O = o0Var;
        this.P = i12;
        this.Q = str5;
        this.R = list3 == null ? new ArrayList() : list3;
        this.S = i13;
        this.T = str6;
        this.U = i14;
        this.V = j10;
        this.W = j11;
        this.X = i15;
    }

    public final boolean e(b3 b3Var) {
        return b3Var != null && this.f34024a == b3Var.f34024a && this.f34025b == b3Var.f34025b && nh.p(this.f34026c, b3Var.f34026c) && this.f34027d == b3Var.f34027d && Objects.equals(this.f34028e, b3Var.f34028e) && this.f34029f == b3Var.f34029f && this.C == b3Var.C && this.D == b3Var.D && Objects.equals(this.E, b3Var.E) && Objects.equals(this.F, b3Var.F) && Objects.equals(this.G, b3Var.G) && Objects.equals(this.H, b3Var.H) && nh.p(this.I, b3Var.I) && nh.p(this.J, b3Var.J) && Objects.equals(this.K, b3Var.K) && Objects.equals(this.L, b3Var.L) && Objects.equals(this.M, b3Var.M) && this.N == b3Var.N && this.P == b3Var.P && Objects.equals(this.Q, b3Var.Q) && Objects.equals(this.R, b3Var.R) && this.S == b3Var.S && Objects.equals(this.T, b3Var.T) && this.U == b3Var.U && this.X == b3Var.X;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return e(b3Var) && this.V == b3Var.V;
    }

    public final boolean f() {
        Bundle bundle = this.f34026c;
        return bundle.getBoolean("is_sdk_preload", false) || bundle.getBoolean("zenith_v2", false);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f34024a), Long.valueOf(this.f34025b), this.f34026c, Integer.valueOf(this.f34027d), this.f34028e, Boolean.valueOf(this.f34029f), Integer.valueOf(this.C), Boolean.valueOf(this.D), this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, Boolean.valueOf(this.N), Integer.valueOf(this.P), this.Q, this.R, Integer.valueOf(this.S), this.T, Integer.valueOf(this.U), Long.valueOf(this.V), Long.valueOf(this.W), Integer.valueOf(this.X));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34024a);
        cf.g1.J(parcel, 2, 8);
        parcel.writeLong(this.f34025b);
        cf.g1.v(parcel, 3, this.f34026c);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34027d);
        cf.g1.F(parcel, 5, this.f34028e);
        cf.g1.J(parcel, 6, 4);
        parcel.writeInt(this.f34029f ? 1 : 0);
        cf.g1.J(parcel, 7, 4);
        parcel.writeInt(this.C);
        cf.g1.J(parcel, 8, 4);
        parcel.writeInt(this.D ? 1 : 0);
        cf.g1.D(parcel, 9, this.E);
        cf.g1.C(parcel, 10, this.F, i4);
        cf.g1.C(parcel, 11, this.G, i4);
        cf.g1.D(parcel, 12, this.H);
        cf.g1.v(parcel, 13, this.I);
        cf.g1.v(parcel, 14, this.J);
        cf.g1.F(parcel, 15, this.K);
        cf.g1.D(parcel, 16, this.L);
        cf.g1.D(parcel, 17, this.M);
        cf.g1.J(parcel, 18, 4);
        parcel.writeInt(this.N ? 1 : 0);
        cf.g1.C(parcel, 19, this.O, i4);
        cf.g1.J(parcel, 20, 4);
        parcel.writeInt(this.P);
        cf.g1.D(parcel, 21, this.Q);
        cf.g1.F(parcel, 22, this.R);
        cf.g1.J(parcel, 23, 4);
        parcel.writeInt(this.S);
        cf.g1.D(parcel, 24, this.T);
        cf.g1.J(parcel, 25, 4);
        parcel.writeInt(this.U);
        cf.g1.J(parcel, 26, 8);
        parcel.writeLong(this.V);
        cf.g1.J(parcel, 27, 8);
        parcel.writeLong(this.W);
        cf.g1.J(parcel, 28, 4);
        parcel.writeInt(this.X);
        cf.g1.L(parcel, iK);
    }
}

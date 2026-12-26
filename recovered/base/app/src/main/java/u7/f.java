package u7;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends x8.a {
    public static final Parcelable.Creator<f> CREATOR = new q8.d(8);
    public final boolean C;
    public final boolean D;
    public final boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f33294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f33295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f33296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f33297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f33298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33299f;

    public f(boolean z2, boolean z8, String str, boolean z10, float f10, int i4, boolean z11, boolean z12, boolean z13) {
        this.f33294a = z2;
        this.f33295b = z8;
        this.f33296c = str;
        this.f33297d = z10;
        this.f33298e = f10;
        this.f33299f = i4;
        this.C = z11;
        this.D = z12;
        this.E = z13;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f33294a ? 1 : 0);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f33295b ? 1 : 0);
        g1.D(parcel, 4, this.f33296c);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f33297d ? 1 : 0);
        g1.J(parcel, 6, 4);
        parcel.writeFloat(this.f33298e);
        g1.J(parcel, 7, 4);
        parcel.writeInt(this.f33299f);
        g1.J(parcel, 8, 4);
        parcel.writeInt(this.C ? 1 : 0);
        g1.J(parcel, 9, 4);
        parcel.writeInt(this.D ? 1 : 0);
        g1.J(parcel, 10, 4);
        parcel.writeInt(this.E ? 1 : 0);
        g1.L(parcel, iK);
    }

    public f(boolean z2, boolean z8, boolean z10, float f10, boolean z11, boolean z12, boolean z13) {
        this(z2, z8, null, z10, f10, -1, z11, z12, z13);
    }
}

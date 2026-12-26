package a8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.unity3d.services.UnityAdsConstants;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new q(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f276c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f278e;

    public a(String str, int i4, int i10, boolean z2, boolean z8) {
        this.f274a = str;
        this.f275b = i4;
        this.f276c = i10;
        this.f277d = z2;
        this.f278e = z8;
    }

    public static a e() {
        return new a(12451000, 12451000, true);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 2, this.f274a);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f275b);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f276c);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f277d ? 1 : 0);
        g1.J(parcel, 6, 4);
        parcel.writeInt(this.f278e ? 1 : 0);
        g1.L(parcel, iK);
    }

    public a(int i4, int i10, boolean z2) {
        this(i4, i10, 0, z2, false);
    }

    public a(int i4, int i10, int i11, boolean z2, boolean z8) {
        String str;
        if (z2) {
            str = "0";
        } else {
            str = UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION;
        }
        int length = String.valueOf(i4).length();
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + length + 13 + 2);
        a4.a.t(sb2, "afma-sdk-a-v", i4, ".", i10);
        this(l.c.n(sb2, ".", str), i4, i10, z2, z8);
    }
}

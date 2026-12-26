package ab;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x implements x8.d {
    public static final Parcelable.Creator<x> CREATOR = new b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f383c;

    public x(boolean z2) {
        this.f383c = z2;
        this.f382b = null;
        this.f381a = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f381a);
        g1.D(parcel, 2, this.f382b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f383c ? 1 : 0);
        g1.L(parcel, iK);
    }

    public x(String str, String str2, boolean z2) {
        w8.z.e(str);
        w8.z.e(str2);
        this.f381a = str;
        this.f382b = str2;
        m.d(str2);
        this.f383c = z2;
    }
}

package w8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends x8.a {
    public static final Parcelable.Creator<f> CREATOR = new q8.d(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final m f34769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f34772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f34773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f34774f;

    public f(m mVar, boolean z2, boolean z8, int[] iArr, int i4, int[] iArr2) {
        this.f34769a = mVar;
        this.f34770b = z2;
        this.f34771c = z8;
        this.f34772d = iArr;
        this.f34773e = i4;
        this.f34774f = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f34769a, i4);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34770b ? 1 : 0);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34771c ? 1 : 0);
        g1.z(parcel, 4, this.f34772d);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34773e);
        g1.z(parcel, 6, this.f34774f);
        g1.L(parcel, iK);
    }
}

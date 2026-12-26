package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y2 extends x8.a {
    public static final Parcelable.Creator<y2> CREATOR = new i1(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f34182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f34183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f34184c;

    public y2(p7.t tVar) {
        this(tVar.f29766a, tVar.f29767b, tVar.f29768c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34182a ? 1 : 0);
        cf.g1.J(parcel, 3, 4);
        parcel.writeInt(this.f34183b ? 1 : 0);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34184c ? 1 : 0);
        cf.g1.L(parcel, iK);
    }

    public y2(boolean z2, boolean z8, boolean z10) {
        this.f34182a = z2;
        this.f34183b = z8;
        this.f34184c = z10;
    }
}

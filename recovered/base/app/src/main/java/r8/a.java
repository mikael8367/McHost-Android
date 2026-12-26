package r8;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new q8.d(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f31490c;

    public a(int i4, int i10, Bundle bundle) {
        this.f31488a = i4;
        this.f31489b = i10;
        this.f31490c = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f31488a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f31489b);
        g1.v(parcel, 3, this.f31490c);
        g1.L(parcel, iK);
    }
}

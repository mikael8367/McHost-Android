package v7;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w2 extends x8.a {
    public static final Parcelable.Creator<w2> CREATOR = new i1(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34180b;

    public w2(int i4, int i10) {
        this.f34179a = i4;
        this.f34180b = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 1, 4);
        parcel.writeInt(this.f34179a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34180b);
        cf.g1.L(parcel, iK);
    }

    public w2(p7.p pVar) {
        this.f34179a = pVar.f29755a;
        this.f34180b = -1;
    }
}

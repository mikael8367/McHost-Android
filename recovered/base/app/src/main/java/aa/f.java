package aa;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import w8.t;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends x8.a {
    public static final Parcelable.Creator<f> CREATOR = new q(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v8.b f329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f330c;

    public f(int i4, v8.b bVar, t tVar) {
        this.f328a = i4;
        this.f329b = bVar;
        this.f330c = tVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f328a);
        g1.C(parcel, 2, this.f329b, i4);
        g1.C(parcel, 3, this.f330c, i4);
        g1.L(parcel, iK);
    }
}

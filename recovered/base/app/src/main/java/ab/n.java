package ab;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends x8.a {
    public static final Parcelable.Creator<n> CREATOR = new b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f364b;

    public n(ArrayList arrayList, ArrayList arrayList2) {
        this.f363a = arrayList == null ? new ArrayList() : arrayList;
        this.f364b = arrayList2 == null ? new ArrayList() : arrayList2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.H(parcel, 1, this.f363a);
        g1.H(parcel, 2, this.f364b);
        g1.L(parcel, iK);
    }
}

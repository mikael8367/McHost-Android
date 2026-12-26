package x9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x8.a {
    public static final Parcelable.Creator<i> CREATOR = new q8.d(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f35577a;

    public i(Bundle bundle) {
        this.f35577a = bundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.v(parcel, 1, this.f35577a);
        cf.g1.L(parcel, iK);
    }
}

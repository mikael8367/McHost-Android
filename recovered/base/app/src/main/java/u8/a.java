package u8;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new q8.d(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Intent f33332a;

    public a(Intent intent) {
        this.f33332a = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f33332a, i4);
        g1.L(parcel, iK);
    }
}

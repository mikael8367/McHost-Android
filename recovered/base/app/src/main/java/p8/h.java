package p8;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends x8.a {
    public static final Parcelable.Creator<h> CREATOR = new h9.g(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f29801a;

    public h(PendingIntent pendingIntent) {
        z.h(pendingIntent);
        this.f29801a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f29801a, i4);
        g1.L(parcel, iK);
    }
}

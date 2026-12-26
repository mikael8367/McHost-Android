package h9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n extends x8.a {
    public static final Parcelable.Creator<n> CREATOR = new g(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f23246a;

    public n(PendingIntent pendingIntent) {
        kotlin.jvm.internal.m.f(pendingIntent, "pendingIntent");
        this.f23246a = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.C(dest, 1, this.f23246a, i4);
        g1.L(dest, iK);
    }
}

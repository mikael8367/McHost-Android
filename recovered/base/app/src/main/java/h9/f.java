package h9;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends x8.a {
    public static final Parcelable.Creator<f> CREATOR = new g(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f23231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f23232b;

    public f(PendingIntent pendingIntent, h hVar) {
        this.f23231a = pendingIntent;
        this.f23232b = hVar;
        if (pendingIntent == null && hVar == null) {
            throw new IllegalArgumentException("pendingIntent or createCredentialResponse must be specified.");
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.C(dest, 1, this.f23231a, i4);
        g1.C(dest, 2, this.f23232b, i4);
        g1.L(dest, iK);
    }
}

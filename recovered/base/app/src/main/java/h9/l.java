package h9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends x8.a {
    public static final Parcelable.Creator<l> CREATOR = new g(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f23244a;

    public l(Bundle responseBundle) {
        kotlin.jvm.internal.m.f(responseBundle, "responseBundle");
        this.f23244a = responseBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.v(dest, 1, this.f23244a);
        g1.L(dest, iK);
    }
}

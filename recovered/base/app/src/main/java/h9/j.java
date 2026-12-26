package h9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j extends x8.a {
    public static final Parcelable.Creator<j> CREATOR = new g(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f23242a;

    public j(Bundle responseBundle) {
        kotlin.jvm.internal.m.f(responseBundle, "responseBundle");
        this.f23242a = responseBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.v(dest, 1, this.f23242a);
        g1.L(dest, iK);
    }
}

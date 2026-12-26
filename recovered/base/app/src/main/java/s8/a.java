package s8;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import kotlin.jvm.internal.m;
import q8.d;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a extends x8.a {
    public static final Parcelable.Creator<a> CREATOR = new d(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f32075a;

    public a(Bundle requestBundle) {
        m.f(requestBundle, "requestBundle");
        this.f32075a = requestBundle;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.v(dest, 1, this.f32075a);
        g1.L(dest, iK);
    }
}

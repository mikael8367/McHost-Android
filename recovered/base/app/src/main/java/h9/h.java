package h9;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h extends x8.a {
    public static final Parcelable.Creator<h> CREATOR = new g(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f23235b;

    public h(Bundle data, String type) {
        kotlin.jvm.internal.m.f(type, "type");
        kotlin.jvm.internal.m.f(data, "data");
        this.f23234a = type;
        this.f23235b = data;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.D(dest, 1, this.f23234a);
        g1.v(dest, 2, this.f23235b);
        g1.L(dest, iK);
    }
}

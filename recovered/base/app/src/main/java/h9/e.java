package h9;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends x8.a {
    public static final Parcelable.Creator<e> CREATOR = new a8.q(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f23230a;

    public e(boolean z2) {
        this.f23230a = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i4) {
        kotlin.jvm.internal.m.f(dest, "dest");
        int iK = g1.K(dest, 20293);
        g1.J(dest, 1, 4);
        dest.writeInt(this.f23230a ? 1 : 0);
        g1.L(dest, iK);
    }
}

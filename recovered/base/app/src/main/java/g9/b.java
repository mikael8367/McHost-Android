package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b extends x8.a {
    public static final Parcelable.Creator<b> CREATOR = new q(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f22138a;

    public b(boolean z2) {
        this.f22138a = z2;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b) && this.f22138a == ((b) obj).f22138a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f22138a)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f22138a ? 1 : 0);
        g1.L(parcel, iK);
    }
}

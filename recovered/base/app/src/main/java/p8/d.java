package p8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends x8.a {
    public static final Parcelable.Creator<d> CREATOR = new h9.g(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29790b;

    public d(boolean z2, String str) {
        if (z2) {
            z.h(str);
        }
        this.f29789a = z2;
        this.f29790b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f29789a == dVar.f29789a && z.l(this.f29790b, dVar.f29790b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f29789a), this.f29790b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f29789a ? 1 : 0);
        g1.D(parcel, 2, this.f29790b);
        g1.L(parcel, iK);
    }
}

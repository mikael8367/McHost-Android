package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k extends x8.a {
    public static final Parcelable.Creator<k> CREATOR = new q(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final short f22165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f22166c;

    public k(int i4, short s3, short s10) {
        this.f22164a = i4;
        this.f22165b = s3;
        this.f22166c = s10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f22164a == kVar.f22164a && this.f22165b == kVar.f22165b && this.f22166c == kVar.f22166c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f22164a), Short.valueOf(this.f22165b), Short.valueOf(this.f22166c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f22164a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f22165b);
        g1.J(parcel, 3, 4);
        parcel.writeInt(this.f22166c);
        g1.L(parcel, iK);
    }
}

package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import q9.j0;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l extends x8.a {
    public static final Parcelable.Creator<l> CREATOR = new q(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f22167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f22168b;

    public l(j0 j0Var, j0 j0Var2) {
        this.f22167a = j0Var;
        this.f22168b = j0Var2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return z.l(this.f22167a, lVar.f22167a) && z.l(this.f22168b, lVar.f22168b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22167a, this.f22168b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        j0 j0Var = this.f22167a;
        g1.w(parcel, 1, j0Var == null ? null : j0Var.j());
        j0 j0Var2 = this.f22168b;
        g1.w(parcel, 2, j0Var2 != null ? j0Var2.j() : null);
        g1.L(parcel, iK);
    }
}

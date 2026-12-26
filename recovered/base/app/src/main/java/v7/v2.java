package v7;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class v2 extends x8.a {
    public static final Parcelable.Creator<v2> CREATOR = new i1(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f34176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f34177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f34178e;

    public v2(String str, int i4, b3 b3Var, int i10, boolean z2) {
        this.f34174a = str;
        this.f34175b = i4;
        this.f34176c = b3Var;
        this.f34177d = i10;
        this.f34178e = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2)) {
            return false;
        }
        v2 v2Var = (v2) obj;
        return this.f34174a.equals(v2Var.f34174a) && this.f34175b == v2Var.f34175b && this.f34176c.e(v2Var.f34176c);
    }

    public final int hashCode() {
        return Objects.hash(this.f34174a, Integer.valueOf(this.f34175b), this.f34176c);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 1, this.f34174a);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34175b);
        cf.g1.C(parcel, 3, this.f34176c, i4);
        cf.g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34177d);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f34178e ? 1 : 0);
        cf.g1.L(parcel, iK);
    }
}

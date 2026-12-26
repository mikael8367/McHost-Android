package g9;

import a8.q;
import android.os.Parcel;
import android.os.Parcelable;
import bf.x0;
import cf.g1;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f {
    public static final Parcelable.Creator<e> CREATOR = new q(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f22148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f22149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22150c;

    public e(int i4, int i10, String str) {
        try {
            this.f22148a = h.a(i4);
            this.f22149b = str;
            this.f22150c = i10;
        } catch (g e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return z.l(this.f22148a, eVar.f22148a) && z.l(this.f22149b, eVar.f22149b) && z.l(Integer.valueOf(this.f22150c), Integer.valueOf(eVar.f22150c));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f22148a, this.f22149b, Integer.valueOf(this.f22150c)});
    }

    public final String toString() {
        x0 x0Var = new x0(getClass().getSimpleName());
        String strValueOf = String.valueOf(this.f22148a.f22156a);
        q9.b bVar = new q9.b(12, false);
        ((ze.f) x0Var.f2797d).f37298d = bVar;
        x0Var.f2797d = bVar;
        bVar.f37297c = strValueOf;
        bVar.f37296b = "errorCode";
        String str = this.f22149b;
        if (str != null) {
            x0Var.C(str, "errorMessage");
        }
        return x0Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        int i10 = this.f22148a.f22156a;
        g1.J(parcel, 2, 4);
        parcel.writeInt(i10);
        g1.D(parcel, 3, this.f22149b);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f22150c);
        g1.L(parcel, iK);
    }
}

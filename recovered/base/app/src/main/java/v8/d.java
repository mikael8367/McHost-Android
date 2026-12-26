package v8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.unity3d.ads.metadata.MediationMetaData;
import java.util.Arrays;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d extends x8.a {
    public static final Parcelable.Creator<d> CREATOR = new q8.d(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34203b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f34204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34205d;

    public d(String str, int i4, long j, boolean z2) {
        this.f34202a = str;
        this.f34203b = i4;
        this.f34204c = j;
        this.f34205d = z2;
    }

    public final long e() {
        long j = this.f34204c;
        return j == -1 ? this.f34203b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (z.l(this.f34202a, dVar.f34202a) && e() == dVar.e() && this.f34205d == dVar.f34205d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f34202a, Long.valueOf(e()), Boolean.valueOf(this.f34205d)});
    }

    public final String toString() {
        v vVar = new v(this);
        vVar.a(this.f34202a, MediationMetaData.KEY_NAME);
        vVar.a(Long.valueOf(e()), "version");
        vVar.a(Boolean.valueOf(this.f34205d), "is_fully_rolled_out");
        return vVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f34202a);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f34203b);
        long jE = e();
        g1.J(parcel, 3, 8);
        parcel.writeLong(jE);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f34205d ? 1 : 0);
        g1.L(parcel, iK);
    }

    public d(String str, long j) {
        this(str, -1, j, false);
    }
}

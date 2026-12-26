package p8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import java.util.Objects;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e extends x8.a {
    public static final Parcelable.Creator<e> CREATOR = new h9.g(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f29792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29793c;

    public e(String str, boolean z2, byte[] bArr) {
        if (z2) {
            z.h(bArr);
            z.h(str);
        }
        this.f29791a = z2;
        this.f29792b = bArr;
        this.f29793c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f29791a == eVar.f29791a && Arrays.equals(this.f29792b, eVar.f29792b) && Objects.equals(this.f29793c, eVar.f29793c);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f29792b) + (Objects.hash(Boolean.valueOf(this.f29791a), this.f29793c) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f29791a ? 1 : 0);
        g1.w(parcel, 2, this.f29792b);
        g1.D(parcel, 3, this.f29793c);
        g1.L(parcel, iK);
    }
}

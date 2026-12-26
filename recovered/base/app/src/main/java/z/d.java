package z;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36812a;

    public d(int i4) {
        this.f36812a = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f36812a == ((d) obj).f36812a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f36812a);
    }

    public final String toString() {
        return com.google.android.recaptcha.internal.a.n(new StringBuilder("DefaultLazyKey(index="), this.f36812a, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f36812a);
    }
}

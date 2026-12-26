package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import com.google.android.gms.common.internal.ReflectedParcelable;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends x8.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new q(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5935b;

    public Scope(int i4, String str) {
        z.f(str, "scopeUri must not be null or empty");
        this.f5934a = i4;
        this.f5935b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f5935b.equals(((Scope) obj).f5935b);
    }

    public final int hashCode() {
        return this.f5935b.hashCode();
    }

    public final String toString() {
        return this.f5935b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f5934a);
        g1.D(parcel, 2, this.f5935b);
        g1.L(parcel, iK);
    }
}

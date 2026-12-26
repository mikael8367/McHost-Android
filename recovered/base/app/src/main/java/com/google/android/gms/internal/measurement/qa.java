package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class qa extends x8.a {
    public static final Parcelable.Creator<qa> CREATOR = new e7(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f17581a;

    public qa(ArrayList arrayList) {
        this.f17581a = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qa) {
            return this.f17581a.equals(((qa) obj).f17581a);
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FlagOverrides(");
        boolean z2 = true;
        for (pa paVar : this.f17581a) {
            if (!z2) {
                sb2.append(", ");
            }
            paVar.e(sb2);
            z2 = false;
        }
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.H(parcel, 2, this.f17581a);
        cf.g1.L(parcel, iK);
    }
}

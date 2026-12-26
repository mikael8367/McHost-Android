package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class pa extends x8.a {
    public static final Parcelable.Creator<pa> CREATOR = new e7(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f17547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final oa f17548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f17549d;

    public pa(String str, String str2, oa oaVar, boolean z2) {
        this.f17546a = str;
        this.f17547b = str2;
        this.f17548c = oaVar;
        this.f17549d = z2;
    }

    public final void e(StringBuilder sb2) {
        sb2.append("FlagOverride(");
        sb2.append(this.f17546a);
        sb2.append(", ");
        sb2.append(this.f17547b);
        sb2.append(", ");
        this.f17548c.e(sb2);
        sb2.append(", ");
        sb2.append(this.f17549d);
        sb2.append(")");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pa)) {
            return false;
        }
        pa paVar = (pa) obj;
        return b1.b(this.f17546a, paVar.f17546a) && b1.b(this.f17547b, paVar.f17547b) && b1.b(this.f17548c, paVar.f17548c) && this.f17549d == paVar.f17549d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        e(sb2);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f17546a);
        cf.g1.D(parcel, 3, this.f17547b);
        cf.g1.C(parcel, 4, this.f17548c, i4);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f17549d ? 1 : 0);
        cf.g1.L(parcel, iK);
    }
}

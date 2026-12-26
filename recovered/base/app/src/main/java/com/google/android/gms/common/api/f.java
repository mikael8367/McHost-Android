package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f extends x8.a {
    public static final Parcelable.Creator<f> CREATOR = q.f6063b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f5943d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5946c;

    static {
        f fVar = new f(null, false);
        fVar.f5946c = false;
        f5943d = fVar;
    }

    public f(g gVar, boolean z2) {
        this.f5944a = gVar;
        this.f5945b = z2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return z.l(this.f5944a, fVar.f5944a) && this.f5946c == fVar.f5946c && this.f5945b == fVar.f5945b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5944a, Boolean.valueOf(this.f5946c), Boolean.valueOf(this.f5945b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5944a);
        return a4.a.j(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        if (this.f5946c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f5944a, i4);
        g1.J(parcel, 2, 4);
        parcel.writeInt(this.f5945b ? 1 : 0);
        g1.L(parcel, iK);
    }
}

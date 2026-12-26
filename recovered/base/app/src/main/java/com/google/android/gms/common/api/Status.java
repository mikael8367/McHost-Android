package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import cf.x5;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import s1.v;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends x8.a implements n, ReflectedParcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PendingIntent f5940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v8.b f5941d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Status f5936e = new Status(0, null, null, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Status f5937f = new Status(14, null, null, null);
    public static final Status C = new Status(8, null, null, null);
    public static final Status D = new Status(15, null, null, null);
    public static final Status E = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new q(3);

    public Status(int i4, String str, PendingIntent pendingIntent, v8.b bVar) {
        this.f5938a = i4;
        this.f5939b = str;
        this.f5940c = pendingIntent;
        this.f5941d = bVar;
    }

    public final boolean e() {
        return this.f5938a <= 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f5938a == status.f5938a && z.l(this.f5939b, status.f5939b) && z.l(this.f5940c, status.f5940c) && z.l(this.f5941d, status.f5941d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f5938a), this.f5939b, this.f5940c, this.f5941d});
    }

    public final String toString() {
        v vVar = new v(this);
        String strK = this.f5939b;
        if (strK == null) {
            strK = x5.k(this.f5938a);
        }
        vVar.a(strK, "statusCode");
        vVar.a(this.f5940c, "resolution");
        return vVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f5938a);
        g1.D(parcel, 2, this.f5939b);
        g1.C(parcel, 3, this.f5940c, i4);
        g1.C(parcel, 4, this.f5941d, i4);
        g1.L(parcel, iK);
    }

    @Override // com.google.android.gms.common.api.n
    public final Status b() {
        return this;
    }
}

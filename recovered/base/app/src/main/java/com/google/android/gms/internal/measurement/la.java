package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class la extends x8.a {
    public static final Parcelable.Creator<la> CREATOR = new e7(3);
    public final long C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f17410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ka[] f17412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TreeMap f17413e = new TreeMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f17414f;

    public la(String str, String str2, ka[] kaVarArr, boolean z2, byte[] bArr, long j) {
        this.f17409a = str;
        this.f17411c = str2;
        this.f17412d = kaVarArr;
        this.f17414f = z2;
        this.f17410b = bArr;
        this.C = j;
        for (ka kaVar : kaVarArr) {
            this.f17413e.put(Integer.valueOf(kaVar.f17383a), kaVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof la)) {
            return false;
        }
        la laVar = (la) obj;
        return b1.b(this.f17409a, laVar.f17409a) && b1.b(this.f17411c, laVar.f17411c) && this.f17413e.equals(laVar.f17413e) && this.f17414f == laVar.f17414f && Arrays.equals(this.f17410b, laVar.f17410b) && this.C == laVar.C;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17409a, this.f17411c, this.f17413e, Boolean.valueOf(this.f17414f), this.f17410b, Long.valueOf(this.C)});
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configurations('");
        sb2.append(this.f17409a);
        sb2.append("', '");
        sb2.append(this.f17411c);
        sb2.append("', (");
        Iterator it = this.f17413e.values().iterator();
        while (it.hasNext()) {
            sb2.append((ka) it.next());
            sb2.append(", ");
        }
        sb2.append("), ");
        sb2.append(this.f17414f);
        sb2.append(", ");
        byte[] bArr = this.f17410b;
        sb2.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb2.append(", ");
        return s.f0.p(sb2, this.C, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.D(parcel, 2, this.f17409a);
        cf.g1.D(parcel, 3, this.f17411c);
        cf.g1.G(parcel, 4, this.f17412d, i4);
        cf.g1.J(parcel, 5, 4);
        parcel.writeInt(this.f17414f ? 1 : 0);
        cf.g1.w(parcel, 6, this.f17410b);
        cf.g1.J(parcel, 7, 8);
        parcel.writeLong(this.C);
        cf.g1.L(parcel, iK);
    }
}

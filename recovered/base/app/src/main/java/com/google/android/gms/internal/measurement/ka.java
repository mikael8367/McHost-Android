package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ka extends x8.a implements Comparable {
    public static final Parcelable.Creator<ka> CREATOR = new e7(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final oa[] f17384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f17385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TreeMap f17386d = new TreeMap();

    public ka(int i4, oa[] oaVarArr, String[] strArr) {
        this.f17383a = i4;
        this.f17384b = oaVarArr;
        for (oa oaVar : oaVarArr) {
            this.f17386d.put(oaVar.f17512a, oaVar);
        }
        this.f17385c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f17383a - ((ka) obj).f17383a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ka)) {
            return false;
        }
        ka kaVar = (ka) obj;
        return this.f17383a == kaVar.f17383a && b1.b(this.f17386d, kaVar.f17386d) && Arrays.equals(this.f17385c, kaVar.f17385c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Configuration(");
        sb2.append(this.f17383a);
        sb2.append(", (");
        Iterator it = this.f17386d.values().iterator();
        while (it.hasNext()) {
            sb2.append((oa) it.next());
            sb2.append(", ");
        }
        sb2.append("), (");
        String[] strArr = this.f17385c;
        if (strArr != null) {
            for (String str : strArr) {
                sb2.append(str);
                sb2.append(", ");
            }
        } else {
            sb2.append("null");
        }
        sb2.append("))");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = cf.g1.K(parcel, 20293);
        cf.g1.J(parcel, 2, 4);
        parcel.writeInt(this.f17383a);
        cf.g1.G(parcel, 3, this.f17384b, i4);
        cf.g1.E(parcel, 4, this.f17385c);
        cf.g1.L(parcel, iK);
    }
}

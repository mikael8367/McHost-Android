package p8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends x8.a {
    public static final Parcelable.Creator<c> CREATOR = new h9.g(21);
    public final boolean C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f29783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29786d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f29787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f29788f;

    public c(boolean z2, String str, String str2, boolean z8, String str3, ArrayList arrayList, boolean z10) {
        boolean z11 = true;
        if (z8 && z10) {
            z11 = false;
        }
        z.a("filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.", z11);
        this.f29783a = z2;
        if (z2) {
            z.i(str, "serverClientId must be provided if Google ID tokens are requested");
        }
        this.f29784b = str;
        this.f29785c = str2;
        this.f29786d = z8;
        ArrayList arrayList2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            arrayList2 = new ArrayList(arrayList);
            Collections.sort(arrayList2);
        }
        this.f29788f = arrayList2;
        this.f29787e = str3;
        this.C = z10;
    }

    public static b e() {
        b bVar = new b();
        bVar.f29780a = false;
        bVar.f29781b = null;
        bVar.f29782c = true;
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f29783a == cVar.f29783a && z.l(this.f29784b, cVar.f29784b) && z.l(this.f29785c, cVar.f29785c) && this.f29786d == cVar.f29786d && z.l(this.f29787e, cVar.f29787e) && z.l(this.f29788f, cVar.f29788f) && this.C == cVar.C;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f29783a), this.f29784b, this.f29785c, Boolean.valueOf(this.f29786d), this.f29787e, this.f29788f, Boolean.valueOf(this.C)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.J(parcel, 1, 4);
        parcel.writeInt(this.f29783a ? 1 : 0);
        g1.D(parcel, 2, this.f29784b);
        g1.D(parcel, 3, this.f29785c);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f29786d ? 1 : 0);
        g1.D(parcel, 5, this.f29787e);
        g1.F(parcel, 6, this.f29788f);
        g1.J(parcel, 7, 4);
        parcel.writeInt(this.C ? 1 : 0);
        g1.L(parcel, iK);
    }
}

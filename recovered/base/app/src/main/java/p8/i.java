package p8;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i extends x8.a {
    public static final Parcelable.Creator<i> CREATOR = new h9.g(25);
    public final String C;
    public final String D;
    public final g9.i E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f29802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29804c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f29805d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f29806e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f29807f;

    public i(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, g9.i iVar) {
        z.h(str);
        this.f29802a = str;
        this.f29803b = str2;
        this.f29804c = str3;
        this.f29805d = str4;
        this.f29806e = uri;
        this.f29807f = str5;
        this.C = str6;
        this.D = str7;
        this.E = iVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return z.l(this.f29802a, iVar.f29802a) && z.l(this.f29803b, iVar.f29803b) && z.l(this.f29804c, iVar.f29804c) && z.l(this.f29805d, iVar.f29805d) && z.l(this.f29806e, iVar.f29806e) && z.l(this.f29807f, iVar.f29807f) && z.l(this.C, iVar.C) && z.l(this.D, iVar.D) && z.l(this.E, iVar.E);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29802a, this.f29803b, this.f29804c, this.f29805d, this.f29806e, this.f29807f, this.C, this.D, this.E});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.D(parcel, 1, this.f29802a);
        g1.D(parcel, 2, this.f29803b);
        g1.D(parcel, 3, this.f29804c);
        g1.D(parcel, 4, this.f29805d);
        g1.C(parcel, 5, this.f29806e, i4);
        g1.D(parcel, 6, this.f29807f);
        g1.D(parcel, 7, this.C);
        g1.D(parcel, 8, this.D);
        g1.C(parcel, 9, this.E, i4);
        g1.L(parcel, iK);
    }
}

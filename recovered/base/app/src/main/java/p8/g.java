package p8;

import android.os.Parcel;
import android.os.Parcelable;
import cf.g1;
import java.util.Arrays;
import w8.z;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g extends x8.a {
    public static final Parcelable.Creator<g> CREATOR = new h9.g(19);
    public final d C;
    public final boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f29795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f29796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f29797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f29799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f29800f;

    public g(f fVar, c cVar, String str, boolean z2, int i4, e eVar, d dVar, boolean z8) {
        z.h(fVar);
        this.f29795a = fVar;
        z.h(cVar);
        this.f29796b = cVar;
        this.f29797c = str;
        this.f29798d = z2;
        this.f29799e = i4;
        this.f29800f = eVar == null ? new e(null, false, null) : eVar;
        this.C = dVar == null ? new d(false, null) : dVar;
        this.D = z8;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return z.l(this.f29795a, gVar.f29795a) && z.l(this.f29796b, gVar.f29796b) && z.l(this.f29800f, gVar.f29800f) && z.l(this.C, gVar.C) && z.l(this.f29797c, gVar.f29797c) && this.f29798d == gVar.f29798d && this.f29799e == gVar.f29799e && this.D == gVar.D;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f29795a, this.f29796b, this.f29800f, this.C, this.f29797c, Boolean.valueOf(this.f29798d), Integer.valueOf(this.f29799e), Boolean.valueOf(this.D)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        int iK = g1.K(parcel, 20293);
        g1.C(parcel, 1, this.f29795a, i4);
        g1.C(parcel, 2, this.f29796b, i4);
        g1.D(parcel, 3, this.f29797c);
        g1.J(parcel, 4, 4);
        parcel.writeInt(this.f29798d ? 1 : 0);
        g1.J(parcel, 5, 4);
        parcel.writeInt(this.f29799e);
        g1.C(parcel, 6, this.f29800f, i4);
        g1.C(parcel, 7, this.C, i4);
        g1.J(parcel, 8, 4);
        parcel.writeInt(this.D ? 1 : 0);
        g1.L(parcel, iK);
    }
}

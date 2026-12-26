package x9;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u extends x8.a {
    public static final Parcelable.Creator<u> CREATOR = new v(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f35759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f35761d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f35762e;

    public u(String str, t tVar, String str2, long j, long j10) {
        this.f35758a = str;
        this.f35759b = tVar;
        this.f35760c = str2;
        this.f35761d = j;
        this.f35762e = j10;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f35759b);
        String str = this.f35760c;
        int length = String.valueOf(str).length();
        String str2 = this.f35758a;
        StringBuilder sb2 = new StringBuilder(length + 13 + String.valueOf(str2).length() + 8 + strValueOf.length());
        a4.a.u(sb2, "origin=", str, ",name=", str2);
        return l.c.n(sb2, ",params=", strValueOf);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        v.a(this, parcel, i4);
    }

    public u(u uVar, long j, long j10) {
        w8.z.h(uVar);
        this.f35758a = uVar.f35758a;
        this.f35759b = uVar.f35759b;
        this.f35760c = uVar.f35760c;
        this.f35761d = j;
        this.f35762e = j10;
    }
}

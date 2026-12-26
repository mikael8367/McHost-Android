package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class we {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f14174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x4 f14176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f14177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f14178e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f14179f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f14180g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f14181h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f14182i;

    static {
        String str = zr0.f15760a;
        Integer.toString(0, 36);
        Integer.toString(1, 36);
        Integer.toString(2, 36);
        Integer.toString(3, 36);
        Integer.toString(4, 36);
        Integer.toString(5, 36);
        Integer.toString(6, 36);
    }

    public we(Object obj, int i4, x4 x4Var, Object obj2, int i10, long j, long j10, int i11, int i12) {
        iz.l(i4 >= 0);
        iz.l(i10 >= 0);
        this.f14174a = obj;
        this.f14175b = i4;
        this.f14176c = x4Var;
        this.f14177d = obj2;
        this.f14178e = i10;
        this.f14179f = j;
        this.f14180g = j10;
        this.f14181h = i11;
        this.f14182i = i12;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && we.class == obj.getClass()) {
            we weVar = (we) obj;
            if (this.f14175b == weVar.f14175b && this.f14178e == weVar.f14178e && this.f14179f == weVar.f14179f && this.f14180g == weVar.f14180g && this.f14181h == weVar.f14181h && this.f14182i == weVar.f14182i && Objects.equals(this.f14176c, weVar.f14176c) && Objects.equals(this.f14174a, weVar.f14174a) && Objects.equals(this.f14177d, weVar.f14177d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f14174a, Integer.valueOf(this.f14175b), this.f14176c, this.f14177d, Integer.valueOf(this.f14178e), Long.valueOf(this.f14179f), Long.valueOf(this.f14180g), Integer.valueOf(this.f14181h), Integer.valueOf(this.f14182i));
    }

    public final String toString() {
        int i4 = this.f14175b;
        int length = String.valueOf(i4).length();
        int i10 = this.f14178e;
        int length2 = String.valueOf(i10).length();
        long j = this.f14179f;
        StringBuilder sb2 = new StringBuilder(length + 19 + length2 + 6 + String.valueOf(j).length());
        a4.a.t(sb2, "mediaItem=", i4, ", period=", i10);
        sb2.append(", pos=");
        sb2.append(j);
        String string = sb2.toString();
        int i11 = this.f14181h;
        if (i11 == -1) {
            return string;
        }
        int length3 = string.length();
        long j10 = this.f14180g;
        int length4 = String.valueOf(i11).length() + length3 + 13 + String.valueOf(j10).length() + 10;
        int i12 = this.f14182i;
        StringBuilder sb3 = new StringBuilder(length4 + 5 + String.valueOf(i12).length());
        sb3.append(string);
        sb3.append(", contentPos=");
        sb3.append(j10);
        return x8.b.b(sb3, ", adGroup=", i11, ", ad=", i12);
    }
}

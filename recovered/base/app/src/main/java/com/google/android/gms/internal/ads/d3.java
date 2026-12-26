package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d3 f7118c = new d3(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f7119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7120b;

    public d3(long j, long j10) {
        this.f7119a = j;
        this.f7120b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d3.class == obj.getClass()) {
            d3 d3Var = (d3) obj;
            if (this.f7119a == d3Var.f7119a && this.f7120b == d3Var.f7120b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f7119a) * 31) + ((int) this.f7120b);
    }

    public final String toString() {
        long j = this.f7119a;
        int length = String.valueOf(j).length();
        long j10 = this.f7120b;
        StringBuilder sb2 = new StringBuilder(length + 19 + String.valueOf(j10).length() + 1);
        s.f0.x(sb2, "[timeUs=", j, ", position=");
        return a4.a.g(j10, "]", sb2);
    }
}

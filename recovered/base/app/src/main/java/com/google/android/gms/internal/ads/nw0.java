package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class nw0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f11017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f11018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11020e;

    public nw0(String str, boolean z2, boolean z8, long j, long j10) {
        this.f11016a = str;
        this.f11017b = z2;
        this.f11018c = z8;
        this.f11019d = j;
        this.f11020e = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nw0)) {
            return false;
        }
        nw0 nw0Var = (nw0) obj;
        return this.f11016a.equals(nw0Var.f11016a) && this.f11017b == nw0Var.f11017b && this.f11018c == nw0Var.f11018c && this.f11019d == nw0Var.f11019d && this.f11020e == nw0Var.f11020e;
    }

    public final int hashCode() {
        return ((((((((((((this.f11016a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f11017b ? 1237 : 1231)) * 1000003) ^ (true != this.f11018c ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f11019d)) * 1000003) ^ 1237) * 1000003) ^ ((int) this.f11020e);
    }

    public final String toString() {
        boolean z2 = this.f11017b;
        int length = String.valueOf(z2).length();
        boolean z8 = this.f11018c;
        int length2 = String.valueOf(z8).length();
        long j = this.f11019d;
        int length3 = String.valueOf(j).length();
        long j10 = this.f11020e;
        int length4 = String.valueOf(j10).length();
        String str = this.f11016a;
        StringBuilder sb2 = new StringBuilder(str.length() + 56 + length + 32 + length2 + 57 + length3 + 61 + length4 + 1);
        sb2.append("AdShield2Options{clientVersion=");
        sb2.append(str);
        sb2.append(", shouldGetAdvertisingId=");
        sb2.append(z2);
        sb2.append(", isGooglePlayServicesAvailable=");
        sb2.append(z8);
        sb2.append(", enableQuerySignalsTimeout=false, querySignalsTimeoutMs=");
        sb2.append(j);
        sb2.append(", enableQuerySignalsCache=false, querySignalsCacheTtlSeconds=");
        sb2.append(j10);
        sb2.append("}");
        return sb2.toString();
    }
}

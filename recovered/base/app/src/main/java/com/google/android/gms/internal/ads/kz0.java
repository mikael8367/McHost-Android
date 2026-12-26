package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class kz0 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f9987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9988c;

    public kz0(long j, long j10, long j11) {
        this.f9986a = j;
        this.f9987b = j10;
        this.f9988c = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kz0)) {
            return false;
        }
        kz0 kz0Var = (kz0) obj;
        return this.f9986a == kz0Var.f9986a && this.f9987b == kz0Var.f9987b && this.f9988c == kz0Var.f9988c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9988c) + ((Long.hashCode(this.f9987b) + ((Long.hashCode(this.f9986a) + 527) * 31)) * 31);
    }

    public final String toString() {
        long j = this.f9986a;
        int length = String.valueOf(j).length();
        long j10 = this.f9987b;
        int length2 = String.valueOf(j10).length();
        long j11 = this.f9988c;
        StringBuilder sb2 = new StringBuilder(length + 48 + length2 + 12 + String.valueOf(j11).length());
        s.f0.x(sb2, "Mp4Timestamp: creation time=", j, ", modification time=");
        sb2.append(j10);
        sb2.append(", timescale=");
        sb2.append(j11);
        return sb2.toString();
    }
}

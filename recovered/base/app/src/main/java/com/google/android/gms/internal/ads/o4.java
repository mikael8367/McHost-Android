package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class o4 implements m7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f11168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11169b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11170c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f11171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11172e;

    public o4(long j, long j10, long j11, long j12, long j13) {
        this.f11168a = j;
        this.f11169b = j10;
        this.f11170c = j11;
        this.f11171d = j12;
        this.f11172e = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o4.class == obj.getClass()) {
            o4 o4Var = (o4) obj;
            if (this.f11168a == o4Var.f11168a && this.f11169b == o4Var.f11169b && this.f11170c == o4Var.f11170c && this.f11171d == o4Var.f11171d && this.f11172e == o4Var.f11172e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f11172e) + ((Long.hashCode(this.f11171d) + ((Long.hashCode(this.f11170c) + ((Long.hashCode(this.f11169b) + ((Long.hashCode(this.f11168a) + 527) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        long j = this.f11168a;
        int length = String.valueOf(j).length();
        long j10 = this.f11169b;
        int length2 = String.valueOf(j10).length();
        long j11 = this.f11170c;
        int length3 = String.valueOf(j11).length();
        long j12 = this.f11171d;
        int length4 = String.valueOf(j12).length();
        long j13 = this.f11172e;
        StringBuilder sb2 = new StringBuilder(length + 54 + length2 + 31 + length3 + 21 + length4 + 12 + String.valueOf(j13).length());
        s.f0.x(sb2, "Motion photo metadata: photoStartPosition=", j, ", photoSize=");
        sb2.append(j10);
        s.f0.x(sb2, ", photoPresentationTimestampUs=", j11, ", videoStartPosition=");
        sb2.append(j12);
        sb2.append(", videoSize=");
        sb2.append(j13);
        return sb2.toString();
    }
}

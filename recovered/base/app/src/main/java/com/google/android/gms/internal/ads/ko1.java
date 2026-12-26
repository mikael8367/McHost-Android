package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ko1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f9897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f9898d;

    public ko1(yo1 yo1Var) {
        yo1Var.getClass();
    }

    public static /* synthetic */ String a(int i4, int i10, byte b10, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + b10 + String.valueOf(i4).length());
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
        sb2.append(i4);
        return sb2.toString();
    }

    public long b() {
        int i4;
        long j = this.f9896b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        a3 a3Var = (a3) this.f9897c;
        long j10 = a3Var.f6115f;
        int i10 = this.f9895a;
        long j11 = j * j10;
        if (i10 != -1 && (i4 = this.f9898d) != -1) {
            j11 -= (long) (i10 + i4);
        }
        if (j11 > 0) {
            return zr0.v(a3Var.f6112c, j11 - 1);
        }
        return -9223372036854775807L;
    }

    public ko1(com.google.android.gms.internal.measurement.x0 x0Var) {
        x0Var.getClass();
    }
}

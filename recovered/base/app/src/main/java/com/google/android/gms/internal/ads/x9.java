package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final xq0 f14491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f14492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14493c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f14494d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f14495e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f14497g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f14498h;

    public x9(int i4) {
        switch (i4) {
            case 1:
                this.f14491a = new xq0();
                this.f14496f = -9223372036854775807L;
                this.f14497g = -9223372036854775807L;
                this.f14498h = -9223372036854775807L;
                this.f14492b = new bn0();
                break;
            default:
                this.f14491a = new xq0();
                this.f14496f = -9223372036854775807L;
                this.f14497g = -9223372036854775807L;
                this.f14498h = -9223372036854775807L;
                this.f14492b = new bn0();
                break;
        }
    }

    public static long a(bn0 bn0Var) {
        int i4 = bn0Var.f6618b;
        if (bn0Var.B() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        bn0Var.H(bArr, 0, 9);
        bn0Var.E(i4);
        byte b10 = bArr[0];
        if ((b10 & 196) != 68) {
            return -9223372036854775807L;
        }
        byte b11 = bArr[2];
        if ((b11 & 4) != 4) {
            return -9223372036854775807L;
        }
        byte b12 = bArr[4];
        if ((b12 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return -9223372036854775807L;
        }
        long j = b10;
        long j10 = b11;
        long j11 = (248 & j10) >> 3;
        long j12 = (j10 & 3) << 13;
        return j12 | ((bArr[1] & 255) << 20) | ((j & 3) << 28) | (((j & 56) >> 3) << 30) | (j11 << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b12) & 248) >> 3);
    }

    public static final int c(byte[] bArr, int i4) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }

    public void b(q2 q2Var) {
        byte[] bArr = zr0.f15761b;
        int length = bArr.length;
        this.f14492b.z(0, bArr);
        this.f14493c = true;
        q2Var.zzl();
    }
}

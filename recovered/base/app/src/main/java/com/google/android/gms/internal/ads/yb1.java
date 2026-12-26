package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class yb1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f14828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f14829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f14830d;

    public yb1(oi.a aVar) {
        this.f14827a = 0;
        this.f14828b = 0;
        aVar.getClass();
        this.f14829c = new byte[65531];
        this.f14830d = 65531;
    }

    public static final void c(short[] sArr) {
        Arrays.fill(sArr, (short) 1024);
    }

    public int a(short[] sArr, int i4) {
        d();
        short s3 = sArr[i4];
        int i10 = this.f14827a;
        int i11 = (i10 >>> 11) * s3;
        int i12 = this.f14828b;
        if ((i12 ^ Integer.MIN_VALUE) < (Integer.MIN_VALUE ^ i11)) {
            this.f14827a = i11;
            sArr[i4] = (short) (s3 + ((2048 - s3) >>> 5));
            return 0;
        }
        this.f14827a = i10 - i11;
        this.f14828b = i12 - i11;
        sArr[i4] = (short) (s3 - (s3 >>> 5));
        return 1;
    }

    public int b(short[] sArr) {
        int iA = 1;
        do {
            iA = a(sArr, iA) | (iA << 1);
        } while (iA < sArr.length);
        return iA - sArr.length;
    }

    public void d() {
        int i4 = this.f14827a;
        if (((-16777216) & i4) == 0) {
            try {
                int i10 = this.f14828b << 8;
                byte[] bArr = this.f14829c;
                int i11 = this.f14830d;
                this.f14830d = i11 + 1;
                this.f14828b = i10 | (bArr[i11] & 255);
                this.f14827a = i4 << 8;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new oi.c();
            }
        }
    }

    public boolean e() {
        int i4 = (this.f14829c[this.f14828b] & 255) >> this.f14830d;
        g(1);
        return 1 == (i4 & 1);
    }

    public int f(int i4) {
        int i10 = this.f14828b;
        int i11 = i10 + 1;
        int iMin = Math.min(i4, 8 - this.f14830d);
        byte[] bArr = this.f14829c;
        int i12 = ((bArr[i10] & 255) >> this.f14830d) & (255 >> (8 - iMin));
        while (iMin < i4) {
            i12 |= (bArr[i11] & 255) << iMin;
            iMin += 8;
            i11++;
        }
        int i13 = i12 & ((-1) >>> (32 - i4));
        g(i4);
        return i13;
    }

    public void g(int i4) {
        int i10;
        int i11 = i4 / 8;
        int i12 = this.f14828b + i11;
        this.f14828b = i12;
        int i13 = (i4 - (i11 * 8)) + this.f14830d;
        this.f14830d = i13;
        if (i13 > 7) {
            i12++;
            this.f14828b = i12;
            i13 -= 8;
            this.f14830d = i13;
        }
        boolean z2 = false;
        if (i12 >= 0 && (i12 < (i10 = this.f14827a) || (i12 == i10 && i13 == 0))) {
            z2 = true;
        }
        iz.N(z2);
    }

    public yb1(byte[] bArr) {
        this.f14829c = bArr;
        this.f14827a = bArr.length;
    }
}

package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class gl0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f8314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8317d;

    public gl0(byte[] bArr, int i4) {
        this.f8314a = bArr;
        this.f8317d = i4;
    }

    public final void a(bn0 bn0Var) {
        byte[] bArr = bn0Var.f6617a;
        int i4 = bn0Var.f6619c;
        this.f8314a = bArr;
        this.f8315b = 0;
        this.f8316c = 0;
        this.f8317d = i4;
        d(bn0Var.f6618b * 8);
    }

    public final int b() {
        return ((this.f8317d - this.f8315b) * 8) - this.f8316c;
    }

    public final int c() {
        iz.N(this.f8316c == 0);
        return this.f8315b;
    }

    public final void d(int i4) {
        int i10 = i4 / 8;
        this.f8315b = i10;
        this.f8316c = i4 - (i10 * 8);
        m();
    }

    public final void e() {
        int i4 = this.f8316c + 1;
        this.f8316c = i4;
        if (i4 == 8) {
            this.f8316c = 0;
            this.f8315b++;
        }
        m();
    }

    public final void f(int i4) {
        int i10 = i4 / 8;
        int i11 = this.f8315b + i10;
        this.f8315b = i11;
        int i12 = (i4 - (i10 * 8)) + this.f8316c;
        this.f8316c = i12;
        if (i12 > 7) {
            this.f8315b = i11 + 1;
            this.f8316c = i12 - 8;
        }
        m();
    }

    public final boolean g() {
        int i4 = this.f8314a[this.f8315b] & (128 >> this.f8316c);
        e();
        return i4 != 0;
    }

    public final int h(int i4) {
        int i10;
        if (i4 == 0) {
            return 0;
        }
        this.f8316c += i4;
        int i11 = 0;
        while (true) {
            i10 = this.f8316c;
            if (i10 <= 8) {
                break;
            }
            int i12 = i10 - 8;
            this.f8316c = i12;
            byte[] bArr = this.f8314a;
            int i13 = this.f8315b;
            this.f8315b = i13 + 1;
            i11 |= (bArr[i13] & 255) << i12;
        }
        byte[] bArr2 = this.f8314a;
        int i14 = this.f8315b;
        int i15 = i11 | ((bArr2[i14] & 255) >> (8 - i10));
        int i16 = 32 - i4;
        if (i10 == 8) {
            this.f8316c = 0;
            this.f8315b = i14 + 1;
        }
        int i17 = ((-1) >>> i16) & i15;
        m();
        return i17;
    }

    public final long i(int i4) {
        if (i4 <= 32) {
            int iH = h(i4);
            String str = zr0.f15760a;
            return 4294967295L & ((long) iH);
        }
        int iH2 = h(i4 - 32);
        int iH3 = h(32);
        String str2 = zr0.f15760a;
        return (4294967295L & ((long) iH3)) | ((((long) iH2) & 4294967295L) << 32);
    }

    public final void j(int i4, byte[] bArr) {
        int i10;
        int i11 = 0;
        while (true) {
            i10 = i4 >> 3;
            if (i11 >= i10) {
                break;
            }
            byte[] bArr2 = this.f8314a;
            int i12 = this.f8315b;
            int i13 = i12 + 1;
            this.f8315b = i13;
            byte b10 = bArr2[i12];
            int i14 = this.f8316c;
            byte b11 = (byte) (b10 << i14);
            bArr[i11] = b11;
            bArr[i11] = (byte) (((bArr2[i13] & 255) >> (8 - i14)) | b11);
            i11++;
        }
        int i15 = i4 & 7;
        if (i15 == 0) {
            return;
        }
        byte b12 = (byte) (bArr[i10] & (255 >> i15));
        bArr[i10] = b12;
        int i16 = this.f8316c;
        if (i16 + i15 > 8) {
            byte[] bArr3 = this.f8314a;
            int i17 = this.f8315b;
            this.f8315b = i17 + 1;
            b12 = (byte) (b12 | ((bArr3[i17] & 255) << i16));
            bArr[i10] = b12;
            i16 -= 8;
        }
        int i18 = i16 + i15;
        this.f8316c = i18;
        byte[] bArr4 = this.f8314a;
        int i19 = this.f8315b;
        bArr[i10] = (byte) (((byte) (((255 & bArr4[i19]) >> (8 - i18)) << (8 - i15))) | b12);
        if (i18 == 8) {
            this.f8316c = 0;
            this.f8315b = i19 + 1;
        }
        m();
    }

    public final void k() {
        if (this.f8316c == 0) {
            return;
        }
        this.f8316c = 0;
        this.f8315b++;
        m();
    }

    public final void l(int i4) {
        iz.N(this.f8316c == 0);
        this.f8315b += i4;
        m();
    }

    public final void m() {
        int i4;
        int i10 = this.f8315b;
        boolean z2 = false;
        if (i10 >= 0 && (i10 < (i4 = this.f8317d) || (i10 == i4 && this.f8316c == 0))) {
            z2 = true;
        }
        iz.N(z2);
    }

    public gl0() {
        this.f8314a = zr0.f15761b;
    }
}

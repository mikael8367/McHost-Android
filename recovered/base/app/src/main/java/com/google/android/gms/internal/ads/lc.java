package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class lc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f10086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10087b;

    public lc(int[] iArr, int i4) {
        int length = iArr.length;
        if (length == 4) {
            this.f10087b = i4;
            this.f10086a = iArr;
        } else {
            StringBuilder sb2 = new StringBuilder(s.f0.e(length, 44));
            sb2.append(qc.a("Ake3rgkWMjm+UlOd1Tg3PHccqBbIRJQk3bhyKj5k"));
            sb2.append(length);
            sb2.append(qc.a("a0CvvBEaN339T0zNlXk="));
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    public int a() {
        int[] iArr = this.f10086a;
        int i4 = this.f10087b - 1;
        this.f10087b = i4;
        return iArr[i4];
    }

    public void b(int i4) {
        int i10 = this.f10087b;
        int[] iArr = this.f10086a;
        if (i10 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f10086a = iArrCopyOf;
        }
        int[] iArr2 = this.f10086a;
        int i11 = this.f10087b;
        this.f10087b = i11 + 1;
        iArr2[i11] = i4;
    }

    public void c(int i4, int i10, int i11) {
        int i12 = this.f10087b;
        int i13 = i12 + 3;
        int[] iArr = this.f10086a;
        if (i13 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f10086a = iArrCopyOf;
        }
        int[] iArr2 = this.f10086a;
        iArr2[i12] = i4 + i11;
        iArr2[i12 + 1] = i10 + i11;
        iArr2[i12 + 2] = i11;
        this.f10087b = i13;
    }

    public void d(int i4, int i10, int i11, int i12) {
        int i13 = this.f10087b;
        int i14 = i13 + 4;
        int[] iArr = this.f10086a;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(this, newSize)");
            this.f10086a = iArrCopyOf;
        }
        int[] iArr2 = this.f10086a;
        iArr2[i13] = i4;
        iArr2[i13 + 1] = i10;
        iArr2[i13 + 2] = i11;
        iArr2[i13 + 3] = i12;
        this.f10087b = i14;
    }

    public void e(int i4, int i10) {
        if (i4 < i10) {
            int i11 = i4 - 3;
            for (int i12 = i4; i12 < i10; i12 += 3) {
                int[] iArr = this.f10086a;
                int i13 = iArr[i12];
                int i14 = iArr[i10];
                if (i13 < i14 || (i13 == i14 && iArr[i12 + 1] <= iArr[i10 + 1])) {
                    i11 += 3;
                    f(i11, i12);
                }
            }
            f(i11 + 3, i10);
            e(i4, i11);
            e(i11 + 6, i10);
        }
    }

    public void f(int i4, int i10) {
        int[] iArr = this.f10086a;
        int i11 = iArr[i4];
        iArr[i4] = iArr[i10];
        iArr[i10] = i11;
        int i12 = i4 + 1;
        int i13 = i10 + 1;
        int i14 = iArr[i12];
        iArr[i12] = iArr[i13];
        iArr[i13] = i14;
        int i15 = i4 + 2;
        int i16 = i10 + 2;
        int i17 = iArr[i15];
        iArr[i15] = iArr[i16];
        iArr[i16] = i17;
    }

    public void g(int i4, byte[] bArr) {
        int i10 = 1777080124;
        int i11 = 1777080124;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        char c10 = 0;
        int i24 = 0;
        char c11 = 0;
        char c12 = 0;
        while (true) {
            if (i11 == 719824015) {
                int i25 = (-235787554) + i11;
                i11 += 799411447;
                if (i12 == i13) {
                    i11 = i25;
                }
            } else if (i11 == 1519235462) {
                int[] iArr = this.f10086a;
                i14 += (((i15 << i16) ^ (i15 >>> i17)) + i15) ^ (i12 + iArr[i12 & i18]);
                i12 += i19;
                i15 += (iArr[(i12 >>> i20) & i18] + i12) ^ (((i14 << i16) ^ (i14 >>> i17)) + i14);
                i11 -= 799411447;
            } else {
                if (i11 != i10) {
                    bArr[0] = (byte) (i14 >> i21);
                    bArr[1] = (byte) ((((i14 >> i22) & i23) << i21) >> i21);
                    bArr[c10] = (byte) ((((i14 >> i24) & i23) << i21) >> i21);
                    bArr[i18] = (byte) (((i14 & i23) << i21) >> i21);
                    bArr[i16] = (byte) (i15 >> i21);
                    bArr[i17] = (byte) ((((i15 >> i22) & i23) << i21) >> i21);
                    bArr[c11] = (byte) ((((i15 >> i24) & i23) << i21) >> i21);
                    bArr[c12] = (byte) (((i15 & i23) << i21) >> i21);
                    return;
                }
                i14 = this.f10087b;
                i11 -= 1057256109;
                i18 = 3;
                i23 = 255;
                c12 = 7;
                c11 = 6;
                c10 = 2;
                i21 = 24;
                i20 = 11;
                i19 = 1340169305;
                i17 = 5;
                i16 = 4;
                i13 = -64255200;
                i22 = 16;
                i24 = 8;
                i15 = i4;
                i12 = 0;
            }
            i10 = 1777080124;
        }
    }

    public lc() {
        this.f10086a = new int[10];
    }

    public lc(int i4) {
        this.f10086a = new int[i4];
    }
}

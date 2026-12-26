package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f81 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f7915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7918e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7919f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f7920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f7921h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f7922i;

    /* JADX WARN: Illegal instructions before constructor call */
    public f81(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i4 = 0; i4 < cArr.length; i4++) {
            char c10 = cArr[i4];
            if (!(c10 < 128)) {
                throw new IllegalArgumentException(s80.L("Non-ASCII character: %s", Character.valueOf(c10)));
            }
            if (!(bArr[c10] == -1)) {
                throw new IllegalArgumentException(s80.L("Duplicate character: %s", Character.valueOf(c10)));
            }
            bArr[c10] = (byte) i4;
        }
        this(str, cArr, bArr, false);
    }

    public final int a(char c10) throws i81 {
        if (c10 > 127) {
            throw new i81("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c10))));
        }
        byte b10 = this.f7920g[c10];
        if (b10 != -1) {
            return b10;
        }
        if (c10 <= ' ' || c10 == 127) {
            throw new i81("Unrecognized character: 0x".concat(String.valueOf(Integer.toHexString(c10))));
        }
        throw new i81(l.c.m(new StringBuilder(String.valueOf(c10).length() + 24), "Unrecognized character: ", c10));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f81)) {
            return false;
        }
        f81 f81Var = (f81) obj;
        return this.f7922i == f81Var.f7922i && Arrays.equals(this.f7915b, f81Var.f7915b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7915b) + (true != this.f7922i ? 1237 : 1231);
    }

    public final String toString() {
        return this.f7914a;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067 A[LOOP:0: B:19:0x0063->B:21:0x0067, LOOP_END] */
    public f81(String str, char[] cArr, byte[] bArr, boolean z2) {
        int iNumberOfLeadingZeros;
        boolean[] zArr;
        this.f7914a = str;
        cArr.getClass();
        this.f7915b = cArr;
        try {
            int length = cArr.length;
            RoundingMode roundingMode = RoundingMode.UNNECESSARY;
            if (length > 0) {
                switch (q81.f11953a[roundingMode.ordinal()]) {
                    case 1:
                        hf1.p(((length + (-1)) & length) == 0);
                    case 2:
                    case 3:
                        iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros(length);
                        this.f7917d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i4 = 1 << (3 - iNumberOfTrailingZeros);
                        this.f7918e = i4;
                        this.f7919f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros;
                        this.f7916c = length - 1;
                        this.f7920g = bArr;
                        zArr = new boolean[i4];
                        for (int i10 = 0; i10 < this.f7919f; i10++) {
                            int i11 = this.f7917d;
                            RoundingMode roundingMode2 = RoundingMode.CEILING;
                            zArr[yv0.q(i10 * 8, i11)] = true;
                        }
                        this.f7921h = zArr;
                        this.f7922i = z2;
                        return;
                    case 4:
                    case 5:
                        iNumberOfLeadingZeros = 32 - Integer.numberOfLeadingZeros(length - 1);
                        this.f7917d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros2 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i12 = 1 << (3 - iNumberOfTrailingZeros2);
                        this.f7918e = i12;
                        this.f7919f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros2;
                        this.f7916c = length - 1;
                        this.f7920g = bArr;
                        zArr = new boolean[i12];
                        while (i10 < this.f7919f) {
                            int i13 = this.f7917d;
                            RoundingMode roundingMode3 = RoundingMode.CEILING;
                            zArr[yv0.q(i10 * 8, i13)] = true;
                        }
                        this.f7921h = zArr;
                        this.f7922i = z2;
                        return;
                    case 6:
                    case 7:
                    case 8:
                        int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(length);
                        iNumberOfLeadingZeros = (31 - iNumberOfLeadingZeros2) + ((((-1257966797) >>> iNumberOfLeadingZeros2) - length) >>> 31);
                        this.f7917d = iNumberOfLeadingZeros;
                        int iNumberOfTrailingZeros3 = Integer.numberOfTrailingZeros(iNumberOfLeadingZeros);
                        int i14 = 1 << (3 - iNumberOfTrailingZeros3);
                        this.f7918e = i14;
                        this.f7919f = iNumberOfLeadingZeros >> iNumberOfTrailingZeros3;
                        this.f7916c = length - 1;
                        this.f7920g = bArr;
                        zArr = new boolean[i14];
                        while (i10 < this.f7919f) {
                            int i15 = this.f7917d;
                            RoundingMode roundingMode4 = RoundingMode.CEILING;
                            zArr[yv0.q(i10 * 8, i15)] = true;
                        }
                        this.f7921h = zArr;
                        this.f7922i = z2;
                        return;
                    default:
                        throw new AssertionError();
                }
            } else {
                throw new IllegalArgumentException("x (0) must be > 0");
            }
        } catch (ArithmeticException e10) {
            int length2 = cArr.length;
            throw new IllegalArgumentException(s.f0.m(length2, "Illegal alphabet length ", new StringBuilder(String.valueOf(length2).length() + 24)), e10);
        }
    }
}

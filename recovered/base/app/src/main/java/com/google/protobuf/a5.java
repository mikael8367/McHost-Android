package com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class a5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z4 f18401a;

    static {
        f18401a = (x4.f18652e && x4.f18651d && !c.a()) ? new z4(0) : new z4(1);
    }

    public static int a(byte[] bArr, int i4, int i10) {
        byte b10 = bArr[i4 - 1];
        int i11 = i10 - i4;
        if (i11 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i11 == 1) {
            return f(b10, bArr[i4]);
        }
        if (i11 == 2) {
            return g(b10, bArr[i4], bArr[i4 + 1]);
        }
        throw new AssertionError();
    }

    public static int b(int i4, int i10, int i11, ByteBuffer byteBuffer) {
        if (i11 == 0) {
            if (i4 > -12) {
                return -1;
            }
            return i4;
        }
        if (i11 == 1) {
            return f(i4, byteBuffer.get(i10));
        }
        if (i11 == 2) {
            return g(i4, byteBuffer.get(i10), byteBuffer.get(i10 + 1));
        }
        throw new AssertionError();
    }

    public static String c(ByteBuffer byteBuffer, int i4, int i10) throws InvalidProtocolBufferException {
        long j;
        byte bF;
        byte bF2;
        z4 z4Var = f18401a;
        z4Var.getClass();
        if (byteBuffer.hasArray()) {
            return z4Var.d(byteBuffer.array(), byteBuffer.arrayOffset() + i4, i10);
        }
        if (!byteBuffer.isDirect()) {
            return z4.e(byteBuffer, i4, i10);
        }
        switch (z4Var.f18694a) {
            case 0:
                if ((i4 | i10 | ((byteBuffer.limit() - i4) - i10)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i4), Integer.valueOf(i10)));
                }
                long jB = x4.b(byteBuffer) + ((long) i4);
                long j10 = ((long) i10) + jB;
                char[] cArr = new char[i10];
                int i11 = 0;
                while (true) {
                    j = 1;
                    if (jB < j10 && (bF2 = x4.f18650c.f(jB)) >= 0) {
                        jB++;
                        cArr[i11] = (char) bF2;
                        i11++;
                    }
                }
                int i12 = i11;
                while (jB < j10) {
                    long j11 = jB + j;
                    w4 w4Var = x4.f18650c;
                    byte bF3 = w4Var.f(jB);
                    if (bF3 >= 0) {
                        int i13 = i12 + 1;
                        cArr[i12] = (char) bF3;
                        while (j11 < j10 && (bF = x4.f18650c.f(j11)) >= 0) {
                            j11 += j;
                            cArr[i13] = (char) bF;
                            i13++;
                        }
                        i12 = i13;
                        jB = j11;
                    } else if (bF3 < -32) {
                        if (j11 >= j10) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        jB += 2;
                        z4.b(bF3, w4Var.f(j11), cArr, i12);
                        i12++;
                    } else if (bF3 < -16) {
                        if (j11 >= j10 - j) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        long j12 = 2 + jB;
                        jB += 3;
                        z4.c(bF3, w4Var.f(j11), w4Var.f(j12), cArr, i12);
                        i12++;
                    } else {
                        if (j11 >= j10 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bF4 = w4Var.f(j11);
                        long j13 = jB + 3;
                        byte bF5 = w4Var.f(2 + jB);
                        jB += 4;
                        z4.a(bF3, bF4, bF5, w4Var.f(j13), cArr, i12);
                        i12 += 2;
                    }
                    j = 1;
                }
                return new String(cArr, 0, i12);
            default:
                return z4.e(byteBuffer, i4, i10);
        }
    }

    public static void d(String str, ByteBuffer byteBuffer) {
        long j;
        char c10;
        long j10;
        int i4;
        char c11;
        char cCharAt;
        z4 z4Var = f18401a;
        z4Var.getClass();
        if (byteBuffer.hasArray()) {
            int iArrayOffset = byteBuffer.arrayOffset();
            byteBuffer.position(z4Var.f(str, byteBuffer.array(), byteBuffer.position() + iArrayOffset, byteBuffer.remaining()) - iArrayOffset);
            return;
        }
        if (!byteBuffer.isDirect()) {
            z4.g(str, byteBuffer);
            return;
        }
        switch (z4Var.f18694a) {
            case 0:
                long jB = x4.b(byteBuffer);
                long jPosition = ((long) byteBuffer.position()) + jB;
                long jLimit = ((long) byteBuffer.limit()) + jB;
                int length = str.length();
                if (length > jLimit - jPosition) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length - 1) + " at index " + byteBuffer.limit());
                }
                int i10 = 0;
                while (true) {
                    j = 1;
                    c10 = 128;
                    if (i10 < length && (cCharAt = str.charAt(i10)) < 128) {
                        x4.m((byte) cCharAt, jPosition);
                        i10++;
                        jPosition = 1 + jPosition;
                    }
                }
                if (i10 == length) {
                    byteBuffer.position((int) (jPosition - jB));
                    return;
                }
                while (i10 < length) {
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 >= c10 || jPosition >= jLimit) {
                        j10 = j;
                        if (cCharAt2 < 2048 && jPosition <= jLimit - 2) {
                            long j11 = jPosition + j10;
                            x4.m((byte) ((cCharAt2 >>> 6) | 960), jPosition);
                            jPosition += 2;
                            x4.m((byte) ((cCharAt2 & '?') | 128), j11);
                        } else {
                            if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || jPosition > jLimit - 3) {
                                jB = jB;
                                jLimit = jLimit;
                                if (jPosition > jLimit - 4) {
                                    if (55296 <= cCharAt2 && cCharAt2 <= 57343 && ((i4 = i10 + 1) == length || !Character.isSurrogatePair(cCharAt2, str.charAt(i4)))) {
                                        throw new y4(i10, length);
                                    }
                                    throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + jPosition);
                                }
                                int i11 = i10 + 1;
                                if (i11 != length) {
                                    char cCharAt3 = str.charAt(i11);
                                    if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                        int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                        x4.m((byte) ((codePoint >>> 18) | 240), jPosition);
                                        c11 = 128;
                                        x4.m((byte) (((codePoint >>> 12) & 63) | 128), jPosition + j10);
                                        long j12 = jPosition + 3;
                                        x4.m((byte) (((codePoint >>> 6) & 63) | 128), jPosition + 2);
                                        jPosition += 4;
                                        x4.m((byte) ((codePoint & 63) | 128), j12);
                                        i10 = i11;
                                    } else {
                                        i10 = i11;
                                    }
                                }
                                throw new y4(i10 - 1, length);
                            }
                            x4.m((byte) ((cCharAt2 >>> '\f') | 480), jPosition);
                            long j13 = jPosition + 2;
                            x4.m((byte) (((cCharAt2 >>> 6) & 63) | 128), jPosition + j10);
                            jPosition += 3;
                            x4.m((byte) ((cCharAt2 & '?') | 128), j13);
                        }
                        c11 = 128;
                    } else {
                        x4.m((byte) cCharAt2, jPosition);
                        jB = jB;
                        jLimit = jLimit;
                        c11 = c10;
                        jPosition += j;
                        j10 = j;
                    }
                    i10++;
                    c10 = c11;
                    j = j10;
                    jB = jB;
                    jLimit = jLimit;
                }
                byteBuffer.position((int) (jPosition - jB));
                return;
            default:
                z4.g(str, byteBuffer);
                return;
        }
    }

    public static int e(String str) {
        int length = str.length();
        int i4 = 0;
        int i10 = 0;
        while (i10 < length && str.charAt(i10) < 128) {
            i10++;
        }
        int i11 = length;
        while (i10 < length) {
            char cCharAt = str.charAt(i10);
            if (cCharAt >= 2048) {
                int length2 = str.length();
                while (i10 < length2) {
                    char cCharAt2 = str.charAt(i10);
                    if (cCharAt2 < 2048) {
                        i4 += (127 - cCharAt2) >>> 31;
                    } else {
                        i4 += 2;
                        if (55296 <= cCharAt2 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i10) < 65536) {
                                throw new y4(i10, length2);
                            }
                            i10++;
                        }
                    }
                    i10++;
                }
                i11 += i4;
                break;
            }
            i11 += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (i11 >= length) {
            return i11;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) i11) + 4294967296L));
    }

    public static int f(int i4, int i10) {
        if (i4 > -12 || i10 > -65) {
            return -1;
        }
        return i4 ^ (i10 << 8);
    }

    public static int g(int i4, int i10, int i11) {
        if (i4 > -12 || i10 > -65 || i11 > -65) {
            return -1;
        }
        return (i4 ^ (i10 << 8)) ^ (i11 << 16);
    }
}

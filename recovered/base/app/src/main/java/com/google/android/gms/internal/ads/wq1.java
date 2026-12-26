package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public abstract class wq1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14288a = 0;

    static {
        int i4 = jo1.f9456a;
    }

    public static boolean a(byte[] bArr, int i4, int i10) {
        while (i4 < i10 && bArr[i4] >= 0) {
            i4++;
        }
        if (i4 >= i10) {
            return true;
        }
        while (i4 < i10) {
            int i11 = i4 + 1;
            byte b10 = bArr[i4];
            if (b10 >= 0) {
                i4 = i11;
            } else if (b10 < -32) {
                if (i11 >= i10 || b10 < -62) {
                    return false;
                }
                i4 += 2;
                if (bArr[i11] > -65) {
                    return false;
                }
            } else if (b10 < -16) {
                if (i11 >= i10 - 1) {
                    return false;
                }
                int i12 = i4 + 2;
                byte b11 = bArr[i11];
                if (b11 > -65) {
                    return false;
                }
                if (b10 == -32 && b11 < -96) {
                    return false;
                }
                if (b10 == -19 && b11 >= -96) {
                    return false;
                }
                i4 += 3;
                if (bArr[i12] > -65) {
                    return false;
                }
            } else {
                if (i11 >= i10 - 2) {
                    return false;
                }
                int i13 = i4 + 2;
                byte b12 = bArr[i11];
                if (b12 > -65) {
                    return false;
                }
                if ((((b12 + 112) + (b10 << 28)) >> 30) != 0) {
                    return false;
                }
                int i14 = i4 + 3;
                if (bArr[i13] > -65) {
                    return false;
                }
                i4 += 4;
                if (bArr[i14] > -65) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int b(String str) {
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
                try {
                    int length2 = str.length();
                    while (i10 < length2) {
                        char cCharAt2 = str.charAt(i10);
                        if (cCharAt2 < 2048) {
                            i4 += (127 - cCharAt2) >>> 31;
                        } else {
                            i4 += 2;
                            if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                                if (Character.codePointAt(str, i10) < 65536) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 32 + String.valueOf(length2).length());
                                    sb2.append("Unpaired surrogate at index ");
                                    sb2.append(i10);
                                    sb2.append(" of ");
                                    sb2.append(length2);
                                    throw new vq1(sb2.toString());
                                }
                                i10++;
                            }
                        }
                        i10++;
                    }
                    i11 += i4;
                    break;
                } catch (vq1 unused) {
                    return str.getBytes(StandardCharsets.UTF_8).length;
                }
            }
            i11 += (127 - cCharAt) >>> 31;
            i10++;
        }
        if (i11 >= length) {
            return i11;
        }
        long j = ((long) i11) + 4294967296L;
        StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 34);
        sb3.append("UTF-8 length does not fit in int: ");
        sb3.append(j);
        throw new IllegalArgumentException(sb3.toString());
    }

    public static int c(String str, byte[] bArr, int i4, int i10) {
        int i11;
        int i12;
        int length;
        int i13;
        char cCharAt;
        int length2 = str.length();
        int i14 = 0;
        while (true) {
            i11 = i4 + i10;
            if (i14 >= length2 || (i13 = i14 + i4) >= i11 || (cCharAt = str.charAt(i14)) >= 128) {
                break;
            }
            bArr[i13] = (byte) cCharAt;
            i14++;
        }
        if (i14 == length2) {
            return i4 + length2;
        }
        int i15 = i4 + i14;
        while (i14 < length2) {
            char cCharAt2 = str.charAt(i14);
            if (cCharAt2 < 128 && i15 < i11) {
                bArr[i15] = (byte) cCharAt2;
                i15++;
            } else if (cCharAt2 < 2048 && i15 <= i11 - 2) {
                bArr[i15] = (byte) ((cCharAt2 >>> 6) | 960);
                bArr[i15 + 1] = (byte) ((cCharAt2 & '?') | 128);
                i15 += 2;
            } else {
                if ((cCharAt2 >= 55296 && cCharAt2 <= 57343) || i15 > i11 - 3) {
                    if (i15 <= i11 - 4) {
                        i14++;
                        if (i14 != str.length()) {
                            char cCharAt3 = str.charAt(i14);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int i16 = i15 + 3;
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                bArr[i15] = (byte) ((codePoint >>> 18) | 240);
                                bArr[i15 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                bArr[i15 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                i15 += 4;
                                bArr[i16] = (byte) ((codePoint & 63) | 128);
                            }
                        }
                        byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
                        length = bytes.length;
                        if (length - i4 > i10) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes, 0, bArr, i4, length);
                    } else {
                        if (cCharAt2 < 55296 || cCharAt2 > 57343 || ((i12 = i14 + 1) != str.length() && Character.isSurrogatePair(cCharAt2, str.charAt(i12)))) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        byte[] bytes2 = str.getBytes(StandardCharsets.UTF_8);
                        length = bytes2.length;
                        if (length - i4 > i10) {
                            throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
                        }
                        System.arraycopy(bytes2, 0, bArr, i4, length);
                    }
                    return i4 + length;
                }
                bArr[i15] = (byte) ((cCharAt2 >>> '\f') | 480);
                bArr[i15 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                bArr[i15 + 2] = (byte) ((cCharAt2 & '?') | 128);
                i15 += 3;
            }
            i14++;
        }
        return i15;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0093  */
    /* JADX WARN: Code duplicated, block: B:44:0x0094 A[PHI: r4
      0x0094: PHI (r4v6 byte) = (r4v5 byte), (r4v9 byte) binds: [B:41:0x008f, B:43:0x0093] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00ac A[SYNTHETIC] */
    public static String d(byte[] bArr, int i4, int i10) {
        if (i10 == 0) {
            return "";
        }
        int length = bArr.length;
        if ((((length - i4) - i10) | i4 | i10) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(length), Integer.valueOf(i4), Integer.valueOf(i10)));
        }
        int i11 = i4 + i10;
        char[] cArr = new char[i10];
        int i12 = 0;
        while (i4 < i11) {
            byte b10 = bArr[i4];
            if (b10 < 0) {
                break;
            }
            i4++;
            cArr[i12] = (char) b10;
            i12++;
        }
        while (i4 < i11) {
            int i13 = i4 + 1;
            byte b11 = bArr[i4];
            if (b11 >= 0) {
                cArr[i12] = (char) b11;
                i12++;
                i4 = i13;
                while (i4 < i11) {
                    byte b12 = bArr[i4];
                    if (b12 < 0) {
                        break;
                    }
                    i4++;
                    cArr[i12] = (char) b12;
                    i12++;
                }
            } else {
                if (b11 >= -32) {
                    if (b11 >= -16) {
                        if (i13 >= i11 - 2) {
                            throw new qp1("Protocol message had invalid UTF-8.");
                        }
                        byte b13 = bArr[i13];
                        int i14 = i4 + 3;
                        byte b14 = bArr[i4 + 2];
                        i4 += 4;
                        byte b15 = bArr[i14];
                        if (!ue1.f(b13)) {
                            if ((((b13 + 112) + (b11 << 28)) >> 30) == 0 && !ue1.f(b14) && !ue1.f(b15)) {
                                int i15 = ((b13 & 63) << 12) | ((b11 & 7) << 18) | ((b14 & 63) << 6) | (b15 & 63);
                                cArr[i12] = (char) ((i15 >>> 10) + 55232);
                                cArr[i12 + 1] = (char) ((i15 & 1023) + 56320);
                                i12 += 2;
                            }
                        }
                        throw new qp1("Protocol message had invalid UTF-8.");
                    }
                    if (i13 >= i11 - 1) {
                        throw new qp1("Protocol message had invalid UTF-8.");
                    }
                    int i16 = i12 + 1;
                    int i17 = i4 + 2;
                    byte b16 = bArr[i13];
                    i4 += 3;
                    byte b17 = bArr[i17];
                    if (!ue1.f(b16)) {
                        if (b11 != -32) {
                            if (b11 != -19) {
                                if (!ue1.f(b17)) {
                                    cArr[i12] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i12 = i16;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!ue1.f(b17)) {
                                    cArr[i12] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i12 = i16;
                                }
                            }
                        } else if (b16 >= -96) {
                            b11 = -32;
                            if (b11 != -19) {
                                if (!ue1.f(b17)) {
                                    cArr[i12] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i12 = i16;
                                }
                            } else if (b16 < -96) {
                                b11 = -19;
                                if (!ue1.f(b17)) {
                                    cArr[i12] = (char) (((b16 & 63) << 6) | ((b11 & 15) << 12) | (b17 & 63));
                                    i12 = i16;
                                }
                            }
                        }
                    }
                    throw new qp1("Protocol message had invalid UTF-8.");
                }
                if (i13 >= i11) {
                    throw new qp1("Protocol message had invalid UTF-8.");
                }
                int i18 = i12 + 1;
                i4 += 2;
                byte b18 = bArr[i13];
                if (b11 < -62 || ue1.f(b18)) {
                    throw new qp1("Protocol message had invalid UTF-8.");
                }
                cArr[i12] = (char) ((b18 & 63) | ((b11 & 31) << 6));
                i12 = i18;
            }
        }
        return new String(cArr, 0, i12);
    }
}

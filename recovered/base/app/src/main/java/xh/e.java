package xh;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import s.f0;
import x9.a0;
import yh.i0;
import yh.j0;
import yh.k;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f36244a = j0.a(Charset.defaultCharset());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f36245b = new a0(22);

    public static String a(byte[] bArr, int i4, int i10) {
        try {
            try {
                return b(bArr, i4, i10, f36244a);
            } catch (IOException unused) {
                return b(bArr, i4, i10, f36245b);
            }
        } catch (IOException e10) {
            throw new UncheckedIOException(e10);
        }
    }

    public static String b(byte[] bArr, int i4, int i10, i0 i0Var) {
        int i11 = 0;
        for (int i12 = i4; i11 < i10 && bArr[i12] != 0; i12++) {
            i11++;
        }
        if (i11 <= 0) {
            return "";
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i4, bArr2, 0, i11);
        return i0Var.a(bArr2);
    }

    public static long c(byte[] bArr, int i4, int i10) {
        int i11 = i4 + i10;
        if (i10 < 2) {
            throw new IllegalArgumentException(f0.n("Length ", i10, " must be at least 2"));
        }
        long j = 0;
        if (bArr[i4] == 0) {
            return 0L;
        }
        int i12 = i4;
        while (i12 < i11 && bArr[i12] == 32) {
            i12++;
        }
        byte b10 = bArr[i11 - 1];
        while (i12 < i11 && (b10 == 0 || b10 == 32)) {
            b10 = bArr[i11 - 2];
            i11--;
        }
        while (i12 < i11) {
            byte b11 = bArr[i12];
            if (b11 < 48 || b11 > 55) {
                String strReplace = new String(bArr, i4, i10, Charset.defaultCharset()).replace("\u0000", "{NUL}");
                StringBuilder sbD = x8.b.d("Invalid byte ", b11, " at offset ");
                sbD.append(i12 - i4);
                sbD.append(" in '");
                sbD.append(strReplace);
                throw new IllegalArgumentException(f0.m(i10, "' len=", sbD));
            }
            j = (j << 3) + ((long) (b11 - 48));
            i12++;
        }
        return j;
    }

    public static long d(byte[] bArr, int i4, int i10) {
        byte b10 = bArr[i4];
        if ((b10 & 128) == 0) {
            return c(bArr, i4, i10);
        }
        boolean z2 = b10 == -1;
        if (i10 < 9) {
            if (i10 >= 9) {
                throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "At offset ", ", ", " byte binary number exceeds maximum signed long value"));
            }
            long jPow = 0;
            for (int i11 = 1; i11 < i10; i11++) {
                jPow = (jPow << 8) + ((long) (bArr[i4 + i11] & 255));
            }
            if (z2) {
                jPow = (jPow - 1) ^ (((long) Math.pow(2.0d, ((double) (i10 - 1)) * 8.0d)) - 1);
            }
            return z2 ? -jPow : jPow;
        }
        int i12 = i10 - 1;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i4 + 1, bArr2, 0, i12);
        BigInteger bigInteger = new BigInteger(bArr2);
        if (z2) {
            bigInteger = bigInteger.add(BigInteger.valueOf(-1L)).not();
        }
        if (bigInteger.bitLength() > 63) {
            throw new IllegalArgumentException(com.google.android.recaptcha.internal.a.i(i4, i10, "At offset ", ", ", " byte binary number exceeds maximum signed long value"));
        }
        long jLongValue = bigInteger.longValue();
        return z2 ? -jLongValue : jLongValue;
    }

    public static HashMap e(c cVar, ArrayList arrayList, HashMap map, long j) {
        int i4;
        int i10;
        long j10;
        HashMap map2 = new HashMap(map);
        int i11 = 0;
        Long lValueOf = null;
        do {
            int i12 = 0;
            int i13 = 0;
            while (true) {
                i4 = cVar.read();
                int i14 = -1;
                long j11 = 0;
                if (i4 == -1) {
                    i10 = -1;
                    break;
                }
                i12++;
                i11++;
                if (i4 == 10) {
                    i10 = -1;
                    break;
                }
                if (i4 == 32) {
                    ii.a aVar = new ii.a();
                    while (true) {
                        int i15 = cVar.read();
                        if (i15 == i14) {
                            i10 = i14;
                            i4 = i15;
                            break;
                        }
                        i12++;
                        i11++;
                        if (i11 >= 0 && (j < j11 || i11 < j)) {
                            if (i15 == 61) {
                                Charset charset = StandardCharsets.UTF_8;
                                String str = new String(aVar.I(), charset);
                                int i16 = i13 - i12;
                                if (i16 <= 1) {
                                    map2.remove(str);
                                } else {
                                    if (j >= j11 && i16 > j - ((long) i11)) {
                                        throw new IOException(f0.n("Paxheader value size ", i16, " exceeds size of header record"));
                                    }
                                    byte[] bArrG = ci.d.g(cVar, i16);
                                    int length = bArrG.length;
                                    if (length != i16) {
                                        throw new IOException(com.google.android.recaptcha.internal.a.k("Failed to read Paxheader. Expected ", i16, length, " bytes, read "));
                                    }
                                    i11 += i16;
                                    int i17 = i16 - 1;
                                    if (bArrG[i17] != 10) {
                                        throw new IOException("Failed to read Paxheader.Value should end with a newline");
                                    }
                                    String str2 = new String(bArrG, 0, i17, charset);
                                    map2.put(str, str2);
                                    if (str.equals("GNU.sparse.offset")) {
                                        if (lValueOf != null) {
                                            j10 = 0;
                                            arrayList.add(new d(lValueOf.longValue(), 0L));
                                        } else {
                                            j10 = 0;
                                        }
                                        try {
                                            lValueOf = Long.valueOf(str2);
                                            if (lValueOf.longValue() < j10) {
                                                throw new IOException("Failed to read Paxheader.GNU.sparse.offset contains negative value");
                                            }
                                        } catch (NumberFormatException unused) {
                                            throw new IOException("Failed to read Paxheader.GNU.sparse.offset contains a non-numeric value");
                                        }
                                    }
                                    if (str.equals("GNU.sparse.numbytes")) {
                                        if (lValueOf == null) {
                                            throw new IOException("Failed to read Paxheader.GNU.sparse.offset is expected before GNU.sparse.numbytes shows up.");
                                        }
                                        long jE = ci.d.e(str2);
                                        if (jE < 0) {
                                            throw new IOException("Failed to read Paxheader.GNU.sparse.numbytes contains negative value");
                                        }
                                        arrayList.add(new d(lValueOf.longValue(), jE));
                                        lValueOf = null;
                                    }
                                }
                                i4 = i15;
                                i10 = -1;
                                break;
                            }
                            aVar.write((byte) i15);
                            i14 = -1;
                            j11 = 0;
                        }
                        i4 = i15;
                        i10 = -1;
                        break;
                        break;
                    }
                }
                if (i4 < 48 || i4 > 57) {
                    throw new IOException("Failed to read Paxheader. Encountered a non-number while reading length");
                }
                i13 = (i13 * 10) + (i4 - 48);
            }
        } while (i4 != i10);
        if (lValueOf != null) {
            arrayList.add(new d(lValueOf.longValue(), 0L));
        }
        return map2;
    }

    public static long[] f(InputStream inputStream) {
        long j = 0;
        long j10 = 0;
        while (true) {
            int i4 = inputStream.read();
            if (i4 == 10) {
                return new long[]{j10, j + 1};
            }
            j++;
            if (i4 == -1) {
                throw new IOException("Unexpected EOF when reading parse information of 1.X PAX format");
            }
            if (i4 < 48 || i4 > 57) {
                throw new IOException("Corrupted TAR archive. Non-numeric value in sparse headers block");
            }
            j10 = (j10 * 10) + ((long) (i4 - 48));
        }
    }

    public static List g(byte[] bArr, int i4, int i10) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = (i11 * 24) + i4;
            try {
                long jD = d(bArr, i12, 12);
                long jD2 = d(bArr, i12 + 12, 12);
                d dVar = new d(jD, jD2);
                if (jD < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative offset");
                }
                if (jD2 < 0) {
                    throw new IOException("Corrupted TAR archive, sparse entry with negative numbytes");
                }
                arrayList.add(dVar);
            } catch (IllegalArgumentException e10) {
                throw new IOException("Corrupted TAR archive, sparse entry is invalid", e10);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }
}

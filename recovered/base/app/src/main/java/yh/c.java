package yh;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f36677a;

    public c(int i4) {
        if (i4 < 0 || i4 > 30) {
            throw new IllegalArgumentException(l.c.e(i4, "depth must be bigger than 0 and not bigger than 30 but is "));
        }
        int[] iArr = new int[(int) ((1 << (i4 + 1)) - 1)];
        Arrays.fill(iArr, -1);
        this.f36677a = iArr;
    }

    public static c b(hi.c cVar, int i4) throws IOException {
        if (i4 < 0) {
            throw new IllegalArgumentException(l.c.e(i4, "totalNumberOfValues must be bigger than 0, is "));
        }
        int i10 = cVar.read() + 1;
        if (i10 == 0) {
            throw new IOException("Cannot read the size of the encoded tree, unexpected end of stream");
        }
        byte[] bArrG = ci.d.g(cVar, i10);
        if (bArrG.length != i10) {
            throw new EOFException();
        }
        int[] iArr = new int[i4];
        int i11 = 0;
        int iMax = 0;
        for (byte b10 : bArrG) {
            int i12 = ((b10 & 240) >> 4) + 1;
            if (i11 + i12 > i4) {
                throw new IOException("Number of values exceeds given total number of values");
            }
            int i13 = (b10 & 15) + 1;
            int i14 = 0;
            while (i14 < i12) {
                iArr[i11] = i13;
                i14++;
                i11++;
            }
            iMax = Math.max(iMax, i13);
        }
        int[] iArr2 = new int[i4];
        for (int i15 = 0; i15 < i4; i15++) {
            iArr2[i15] = i15;
        }
        int[] iArr3 = new int[i4];
        int i16 = 0;
        for (int i17 = 0; i17 < i4; i17++) {
            for (int i18 = 0; i18 < i4; i18++) {
                if (iArr[i18] == i17) {
                    iArr3[i16] = i17;
                    iArr2[i16] = i18;
                    i16++;
                }
            }
        }
        int[] iArr4 = new int[i4];
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        for (int i22 = i4 - 1; i22 >= 0; i22--) {
            i19 += i20;
            int i23 = iArr3[i22];
            if (i23 != i21) {
                i20 = 1 << (16 - i23);
                i21 = i23;
            }
            iArr4[iArr2[i22]] = i19;
        }
        c cVar2 = new c(iMax);
        for (int i24 = 0; i24 < i4; i24++) {
            int i25 = iArr[i24];
            if (i25 > 0) {
                cVar2.a(0, Integer.reverse(iArr4[i24] << 16), i25, i24);
            }
        }
        return cVar2;
    }

    public final void a(int i4, int i10, int i11, int i12) {
        int[] iArr = this.f36677a;
        if (i11 != 0) {
            iArr[i4] = -2;
            a((i4 * 2) + 1 + (i10 & 1), i10 >>> 1, i11 - 1, i12);
        } else if (iArr[i4] == -1) {
            iArr[i4] = i12;
        } else {
            throw new IllegalArgumentException(l.c.f(iArr[i4], ")", x8.b.d("Tree value at index ", i4, " has already been assigned (")));
        }
    }

    public final int c(d dVar) throws IOException {
        int i4 = 0;
        while (true) {
            int iK = (int) dVar.k(1);
            if (iK == -1) {
                return -1;
            }
            int i10 = (i4 * 2) + 1 + iK;
            int i11 = this.f36677a[i10];
            if (i11 != -2) {
                if (i11 != -1) {
                    return i11;
                }
                throw new IOException(com.google.android.recaptcha.internal.a.i(iK, i4, "The child ", " of node at index ", " is not defined"));
            }
            i4 = i10;
        }
    }
}

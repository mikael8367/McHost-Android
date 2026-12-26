package yh;

import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class z extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v0 f36789e = new v0(23);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36790d;

    public static void i(int i4, int i10, int i11, String str) throws ZipException {
        if (i10 + i4 <= i11) {
            return;
        }
        throw new ZipException("Invalid X0017_StrongEncryptionHeader: " + str + " " + i4 + " doesn't fit into " + i11 + " bytes of data at position " + i10);
    }

    @Override // yh.n, yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        super.d(bArr, i4, i10);
        a(4, i10);
        int iB = (int) ci.d.b(bArr, i4, 2);
        i(iB, 4, i10, "ivSize");
        int i11 = i4 + 4;
        a(i11, iB);
        Arrays.copyOfRange(bArr, i11, iB);
        int i12 = iB + 16;
        a(i12, i10);
        int i13 = i4 + iB;
        ci.d.b(bArr, i13 + 6, 2);
        ci.d.b(bArr, i13 + 10, 2);
        ci.d.b(bArr, i13 + 12, 2);
        int iB2 = (int) ci.d.b(bArr, i13 + 14, 2);
        i(iB2, i12, i10, "erdSize");
        int i14 = i13 + 16;
        a(i14, iB2);
        Arrays.copyOfRange(bArr, i14, iB2);
        int i15 = iB + 20 + iB2;
        a(i15, i10);
        if (ci.d.b(bArr, i14 + iB2, 4) == 0) {
            a(i15 + 2, i10);
            int iB3 = (int) ci.d.b(bArr, i13 + 20 + iB2, 2);
            i(iB3, iB + 22 + iB2, i10, "vSize");
            if (iB3 < 4) {
                throw new ZipException(s.f0.n("Invalid X0017_StrongEncryptionHeader: vSize ", iB3, " is too small to hold CRC"));
            }
            int i16 = i13 + 22 + iB2;
            int i17 = iB3 - 4;
            a(i16, i17);
            Arrays.copyOfRange(bArr, i16, i17);
            int i18 = (i16 + iB3) - 4;
            a(i18, 4);
            Arrays.copyOfRange(bArr, i18, 4);
            return;
        }
        a(i15 + 6, i10);
        int i19 = i13 + 22 + iB2;
        this.f36790d = (int) ci.d.b(bArr, i19, 2);
        int i20 = i13 + 24 + iB2;
        int iB4 = (int) ci.d.b(bArr, i20, 2);
        if (iB4 < this.f36790d) {
            StringBuilder sbD = x8.b.d("Invalid X0017_StrongEncryptionHeader: resize ", iB4, " is too small to hold hashSize");
            sbD.append(this.f36790d);
            throw new ZipException(sbD.toString());
        }
        i(iB4, iB + 24 + iB2, i10, "resize");
        Arrays.copyOfRange(bArr, i20, this.f36790d);
        int i21 = this.f36790d;
        Arrays.copyOfRange(bArr, i20 + i21, iB4 - i21);
        a(iB + 26 + iB2 + iB4 + 2, i10);
        int iB5 = (int) ci.d.b(bArr, i13 + 26 + iB2 + iB4, 2);
        if (iB5 < 4) {
            throw new ZipException(s.f0.n("Invalid X0017_StrongEncryptionHeader: vSize ", iB5, " is too small to hold CRC"));
        }
        i(iB5, l.c.b(iB, 22, iB2, iB4), i10, "vSize");
        int i22 = i19 + iB4;
        Arrays.copyOfRange(bArr, i22, iB5 - 4);
        Arrays.copyOfRange(bArr, (i22 + iB5) - 4, 4);
    }

    @Override // yh.n, yh.k0
    public final void h(byte[] bArr, int i4, int i10) throws ZipException {
        super.h(bArr, i4, i10);
        a(12, i10);
        ci.d.b(bArr, i4, 2);
        ci.d.b(bArr, i4 + 4, 2);
        ci.d.b(bArr, i4 + 6, 2);
        if (ci.d.b(bArr, i4 + 8, 4) > 0) {
            a(16, i10);
            this.f36790d = (int) ci.d.b(bArr, i4 + 14, 2);
        }
    }
}

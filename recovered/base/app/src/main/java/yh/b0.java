package yh;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Arrays;
import java.util.zip.ZipException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements k0, Cloneable, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final v0 f36671d = new v0(30837);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final v0 f36672e = new v0(0);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f36673f = BigInteger.valueOf(1000);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BigInteger f36675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BigInteger f36676c;

    public static byte[] i(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        int i4 = 0;
        for (int i10 = 0; i10 < length && bArr[i10] == 0; i10++) {
            i4++;
        }
        int iMax = Math.max(1, bArr.length - i4);
        byte[] bArr2 = new byte[iMax];
        int length2 = iMax - (bArr.length - i4);
        System.arraycopy(bArr, i4, bArr2, length2, iMax - length2);
        return bArr2;
    }

    @Override // yh.k0
    public final v0 b() {
        return f36671d;
    }

    @Override // yh.k0
    public final v0 c() {
        byte[] bArrI = i(this.f36675b.toByteArray());
        int length = bArrI == null ? 0 : bArrI.length;
        byte[] bArrI2 = i(this.f36676c.toByteArray());
        return new v0(length + 3 + (bArrI2 != null ? bArrI2.length : 0));
    }

    public final Object clone() {
        return super.clone();
    }

    @Override // yh.k0
    public final void d(byte[] bArr, int i4, int i10) throws ZipException {
        BigInteger bigInteger = f36673f;
        this.f36675b = bigInteger;
        this.f36676c = bigInteger;
        if (i10 < 3) {
            throw new ZipException(s.f0.n("X7875_NewUnix length is too short, only ", i10, " bytes"));
        }
        int i11 = i4 + 1;
        int i12 = bArr[i4];
        int i13 = x0.f36785b;
        if (i12 < 0) {
            i12 += 256;
        }
        this.f36674a = i12;
        int i14 = i4 + 2;
        int i15 = bArr[i11];
        if (i15 < 0) {
            i15 += 256;
        }
        int i16 = i15 + 3;
        if (i16 > i10) {
            throw new ZipException(com.google.android.recaptcha.internal.a.i(i15, i10, "X7875_NewUnix invalid: uidSize ", " doesn't fit into ", " bytes"));
        }
        int i17 = i15 + i14;
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i14, i17);
        x0.d(bArrCopyOfRange);
        this.f36675b = new BigInteger(1, bArrCopyOfRange);
        int i18 = i17 + 1;
        int i19 = bArr[i17];
        if (i19 < 0) {
            i19 += 256;
        }
        if (i16 + i19 > i10) {
            throw new ZipException(com.google.android.recaptcha.internal.a.i(i19, i10, "X7875_NewUnix invalid: gidSize ", " doesn't fit into ", " bytes"));
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i18, i19 + i18);
        x0.d(bArrCopyOfRange2);
        this.f36676c = new BigInteger(1, bArrCopyOfRange2);
    }

    @Override // yh.k0
    public final byte[] e() {
        byte[] byteArray = this.f36675b.toByteArray();
        byte[] byteArray2 = this.f36676c.toByteArray();
        byte[] bArrI = i(byteArray);
        int length = bArrI != null ? bArrI.length : 0;
        byte[] bArrI2 = i(byteArray2);
        int length2 = bArrI2 != null ? bArrI2.length : 0;
        int i4 = length + 3;
        byte[] bArr = new byte[i4 + length2];
        if (bArrI != null) {
            x0.d(bArrI);
        }
        if (bArrI2 != null) {
            x0.d(bArrI2);
        }
        bArr[0] = x0.f(this.f36674a);
        bArr[1] = x0.f(length);
        if (bArrI != null) {
            System.arraycopy(bArrI, 0, bArr, 2, length);
        }
        bArr[2 + length] = x0.f(length2);
        if (bArrI2 != null) {
            System.arraycopy(bArrI2, 0, bArr, i4, length2);
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            if (this.f36674a == b0Var.f36674a && this.f36675b.equals(b0Var.f36675b) && this.f36676c.equals(b0Var.f36676c)) {
                return true;
            }
        }
        return false;
    }

    @Override // yh.k0
    public final byte[] f() {
        return ci.d.f5512a;
    }

    @Override // yh.k0
    public final v0 g() {
        return f36672e;
    }

    public final int hashCode() {
        return (Integer.rotateLeft(this.f36675b.hashCode(), 16) ^ (this.f36674a * (-1234567))) ^ this.f36676c.hashCode();
    }

    public final String toString() {
        return "0x7875 Zip Extra Field: UID=" + this.f36675b + " GID=" + this.f36676c;
    }

    @Override // yh.k0
    public final void h(byte[] bArr, int i4, int i10) {
    }
}

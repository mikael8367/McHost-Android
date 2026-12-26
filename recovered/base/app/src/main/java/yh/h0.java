package yh;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h0 f36704b = new h0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f36705a;

    public h0(byte[] bArr, int i4) {
        this.f36705a = b(i4, bArr);
    }

    public static BigInteger b(int i4, byte[] bArr) {
        int i10 = i4 + 7;
        BigInteger bigIntegerValueOf = BigInteger.valueOf(((((long) bArr[i10]) << 56) & 9151314442816847872L) + ((((long) bArr[i4 + 6]) << 48) & 71776119061217280L) + ((((long) bArr[i4 + 5]) << 40) & 280375465082880L) + ((((long) bArr[i4 + 4]) << 32) & 1095216660480L) + ((((long) bArr[i4 + 3]) << 24) & 4278190080L) + ((((long) bArr[i4 + 2]) << 16) & 16711680) + ((((long) bArr[i4 + 1]) << 8) & 65280) + (((long) bArr[i4]) & 255));
        return (bArr[i10] & (-128)) == -128 ? bigIntegerValueOf.setBit(63) : bigIntegerValueOf;
    }

    public final byte[] a() {
        BigInteger bigInteger = this.f36705a;
        long jLongValue = bigInteger.longValue();
        byte[] bArr = {(byte) (255 & jLongValue), (byte) ((65280 & jLongValue) >> 8), (byte) ((16711680 & jLongValue) >> 16), (byte) ((4278190080L & jLongValue) >> 24), (byte) ((1095216660480L & jLongValue) >> 32), (byte) ((280375465082880L & jLongValue) >> 40), (byte) ((71776119061217280L & jLongValue) >> 48), (byte) ((jLongValue & 9151314442816847872L) >> 56)};
        if (bigInteger.testBit(63)) {
            bArr[7] = (byte) (bArr[7] | (-128));
        }
        return bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        return this.f36705a.equals(((h0) obj).f36705a);
    }

    public final int hashCode() {
        return this.f36705a.hashCode();
    }

    public final String toString() {
        return "ZipEightByteInteger value: " + this.f36705a;
    }

    public h0(long j) {
        this.f36705a = BigInteger.valueOf(j);
    }
}

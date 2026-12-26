package q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f30080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f30082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30085f;

    public final int a(int i4) {
        int i10 = this.f30083d;
        int i11 = i4 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f30080a;
            int i13 = i11 >> 3;
            int i14 = (i11 & 7) << 3;
            long j = ((jArr[i13 + 1] << (64 - i14)) & ((-i14) >> 63)) | (jArr[i13] >>> i14);
            long j10 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j10 != 0) {
                return (i11 + (Long.numberOfTrailingZeros(j10) >> 3)) & i10;
            }
            i12 += 8;
            i11 = (i11 + i12) & i10;
        }
    }

    public final int b(int i4) {
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f30083d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        while (true) {
            long[] jArr = this.f30080a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i13) & i12;
                if (this.f30081b[iNumberOfTrailingZeros] == i4) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
    }

    public final void c(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, s.c(i4)) : 0;
        this.f30083d = iMax;
        if (iMax == 0) {
            jArr = s.f30115a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
        }
        this.f30080a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f30085f = s.a(this.f30083d) - this.f30084e;
        this.f30081b = new int[iMax];
        this.f30082c = new int[iMax];
    }

    public final boolean equals(Object obj) {
        boolean z2;
        boolean z8 = true;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f30084e != this.f30084e) {
            return false;
        }
        int[] iArr = this.f30081b;
        int[] iArr2 = this.f30082c;
        long[] jArr = this.f30080a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        loop0: while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i4 - length)) >>> 31);
                int i11 = 0;
                while (i11 < i10) {
                    if ((255 & j) < 128) {
                        int i12 = (i4 << 3) + i11;
                        int i13 = iArr[i12];
                        int i14 = iArr2[i12];
                        int iB = lVar.b(i13);
                        if (iB < 0 || i14 != lVar.f30082c[iB]) {
                            break loop0;
                        }
                    }
                    j >>= 8;
                    i11++;
                    z8 = z8;
                }
                z2 = z8;
                if (i10 != 8) {
                    return z2;
                }
            } else {
                z2 = z8;
            }
            if (i4 == length) {
                return z2;
            }
            i4++;
            z8 = z2;
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f30081b;
        int[] iArr2 = this.f30082c;
        long[] jArr = this.f30080a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i4 = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i4 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        int i12 = (i4 << 3) + i11;
                        int i13 = iArr[i12];
                        iHashCode += Integer.hashCode(iArr2[i12]) ^ Integer.hashCode(i13);
                    }
                    j >>= 8;
                }
                if (i10 != 8) {
                    return iHashCode;
                }
            }
            if (i4 == length) {
                return iHashCode;
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:19:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x0068 A[LOOP:0: B:9:0x001e->B:21:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x006b A[EDGE_INSN: B:25:0x006b->B:22:0x006b BREAK  A[LOOP:0: B:9:0x001e->B:21:0x0068], SYNTHETIC] */
    public final String toString() {
        if (this.f30084e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        int[] iArr = this.f30081b;
        int[] iArr2 = this.f30082c;
        long[] jArr = this.f30080a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i10 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i11 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j) < 128) {
                            int i13 = (i4 << 3) + i12;
                            int i14 = iArr[i13];
                            int i15 = iArr2[i13];
                            sb2.append(i14);
                            sb2.append("=");
                            sb2.append(i15);
                            i10++;
                            if (i10 < this.f30084e) {
                                sb2.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        sb2.append('}');
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }
}

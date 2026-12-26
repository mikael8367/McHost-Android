package q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f30092a = s.f30115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f30093b = i.f30073a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30095d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30096e;

    public n(int i4) {
        if (i4 >= 0) {
            c(s.d(i4));
        } else {
            r.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i10 = i4 & 127;
        int i11 = this.f30094c;
        int i12 = (i4 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f30092a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j10 = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j11 = (((long) i10) * 72340172838076673L) ^ j10;
            for (long j12 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L); j12 != 0; j12 &= j12 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j12) >> 3) + i12) & i11;
                if (this.f30093b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j10 & ((~j10) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b(int i4) {
        int i10 = this.f30094c;
        int i11 = i4 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f30092a;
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

    public final void c(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, s.c(i4)) : 0;
        this.f30094c = iMax;
        if (iMax == 0) {
            jArr = s.f30115a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
        }
        this.f30092a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f30096e = s.a(this.f30094c) - this.f30095d;
        this.f30093b = new long[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (nVar.f30095d != this.f30095d) {
            return false;
        }
        long[] jArr = this.f30093b;
        long[] jArr2 = this.f30092a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr2[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128 && !nVar.a(jArr[(i4 << 3) + i11])) {
                            return false;
                        }
                        j >>= 8;
                    }
                    if (i10 == 8) {
                        if (i4 != length) {
                            i4++;
                        }
                    }
                } else if (i4 != length) {
                    i4++;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f30093b;
        long[] jArr2 = this.f30092a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i4 = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr2[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8 - ((~(i4 - length)) >>> 31);
                for (int i11 = 0; i11 < i10; i11++) {
                    if ((255 & j) < 128) {
                        iHashCode = Long.hashCode(jArr[(i4 << 3) + i11]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:19:0x005d A[DONT_INVERT, PHI: r7
      0x005d: PHI (r7v2 int) = (r7v1 int), (r7v3 int) binds: [B:6:0x0026, B:18:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f A[LOOP:0: B:5:0x0018->B:20:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "[");
        long[] jArr = this.f30093b;
        long[] jArr2 = this.f30092a;
        int length = jArr2.length - 2;
        if (length < 0) {
            sb2.append((CharSequence) "]");
            break;
        }
        int i4 = 0;
        int i10 = 0;
        loop0: while (true) {
            long j = jArr2[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i4 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j) < 128) {
                        long j10 = jArr[(i4 << 3) + i12];
                        if (i10 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i10 != 0) {
                            sb2.append((CharSequence) ", ");
                        }
                        sb2.append(j10);
                        i10++;
                    }
                    j >>= 8;
                }
                if (i11 == 8) {
                    if (i4 == length) {
                        i4++;
                    }
                }
                sb2.append((CharSequence) "]");
                break;
            }
            if (i4 == length) {
                sb2.append((CharSequence) "]");
                break;
            }
            i4++;
        }
        String string = sb2.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }
}

package q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f30086a = s.f30115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f30087b = h.f30072a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f30088c = r.a.f31213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30091f;

    public m(int i4) {
        if (i4 >= 0) {
            c(s.d(i4));
        } else {
            r.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i4) {
        int i10 = this.f30089d;
        int i11 = i4 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f30086a;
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

    public final Object b(int i4) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i4) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f30089d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = this.f30086a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i13) & i12;
                if (this.f30087b[iNumberOfTrailingZeros] == i4) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i14 += 8;
            i13 = (i13 + i14) & i12;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f30088c[iNumberOfTrailingZeros];
        }
        return null;
    }

    public final void c(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, s.c(i4)) : 0;
        this.f30089d = iMax;
        if (iMax == 0) {
            jArr = s.f30115a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
        }
        this.f30086a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f30091f = s.a(this.f30089d) - this.f30090e;
        this.f30087b = new int[iMax];
        this.f30088c = new Object[iMax];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8, types: [int] */
    /* JADX WARN: Type inference failed for: r22v0 */
    /* JADX WARN: Type inference failed for: r22v1, types: [int] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v5 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final boolean equals(Object obj) {
        boolean z2;
        int[] iArr;
        boolean z8;
        Object[] objArr;
        long[] jArr;
        ?? r22;
        boolean z10;
        Object[] objArr2;
        long[] jArr2;
        char c10;
        long j;
        int[] iArr2;
        int iNumberOfTrailingZeros;
        boolean z11 = true;
        if (obj == this) {
            return true;
        }
        boolean z12 = false;
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (mVar.f30090e != this.f30090e) {
            return false;
        }
        int[] iArr3 = this.f30087b;
        Object[] objArr3 = this.f30088c;
        long[] jArr3 = this.f30086a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return true;
        }
        int i4 = 0;
        loop0: while (true) {
            long j10 = jArr3[i4];
            char c11 = 7;
            long j11 = -9187201950435737472L;
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i10 = 8;
                int i11 = 8 - ((~(i4 - length)) >>> 31);
                z2 = z11;
                ?? r7 = z12;
                while (r7 < i11) {
                    if ((j10 & 255) < 128) {
                        int i12 = (i4 << 3) + (r7 == true ? 1 : 0);
                        z10 = z12;
                        int i13 = iArr3[i12];
                        c10 = c11;
                        Object obj2 = objArr3[i12];
                        if (obj2 != null) {
                            r22 = r7 == true ? 1 : 0;
                            objArr2 = objArr3;
                            jArr2 = jArr3;
                            j = j11;
                            iArr2 = iArr3;
                            if (!obj2.equals(mVar.b(i13))) {
                                return z10;
                            }
                        } else {
                            if (mVar.b(i13) != null) {
                                break loop0;
                            }
                            int iHashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = iHashCode ^ (iHashCode << 16);
                            j = j11;
                            int i15 = i14 & 127;
                            int i16 = mVar.f30089d;
                            int i17 = (i14 >>> 7) & i16;
                            ?? r17 = z10;
                            ?? r10 = r7;
                            while (true) {
                                long[] jArr4 = mVar.f30086a;
                                int i18 = i17 >> 3;
                                int i19 = (i17 & 7) << 3;
                                long j12 = jArr4[i18] >>> i19;
                                long j13 = jArr4[i18 + 1] << (64 - i19);
                                r22 = r10;
                                iArr2 = iArr3;
                                long j14 = j12 | (j13 & ((-i19) >> 63));
                                Object[] objArr4 = objArr3;
                                jArr2 = jArr3;
                                long j15 = (((long) i15) * 72340172838076673L) ^ j14;
                                long j16 = (j15 - 72340172838076673L) & (~j15) & j;
                                while (j16 != 0) {
                                    iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j16) >> 3)) & i16;
                                    objArr2 = objArr4;
                                    if (mVar.f30087b[iNumberOfTrailingZeros] == i13) {
                                        break;
                                    }
                                    j16 &= j16 - 1;
                                    objArr4 = objArr2;
                                }
                                objArr2 = objArr4;
                                if ((j14 & ((~j14) << 6) & j) != 0) {
                                    iNumberOfTrailingZeros = -1;
                                    break;
                                }
                                int i20 = r17 + 8;
                                i17 = (i17 + i20) & i16;
                                iArr3 = iArr2;
                                r10 = r22 == true ? 1 : 0;
                                jArr3 = jArr2;
                                objArr3 = objArr2;
                                r17 = i20;
                            }
                            if (!(iNumberOfTrailingZeros >= 0 ? z2 : z10)) {
                                break loop0;
                            }
                        }
                    } else {
                        r22 = r7 == true ? 1 : 0;
                        z10 = z12;
                        objArr2 = objArr3;
                        jArr2 = jArr3;
                        c10 = c11;
                        j = j11;
                        iArr2 = iArr3;
                    }
                    j10 >>= i10;
                    c11 = c10;
                    iArr3 = iArr2;
                    z12 = z10;
                    j11 = j;
                    i10 = i10;
                    jArr3 = jArr2;
                    objArr3 = objArr2;
                    r7 = r22 + 1;
                }
                z8 = z12;
                objArr = objArr3;
                jArr = jArr3;
                int i21 = i10;
                iArr = iArr3;
                if (i11 != i21) {
                    return z2;
                }
            } else {
                z2 = z11;
                iArr = iArr3;
                z8 = z12;
                objArr = objArr3;
                jArr = jArr3;
            }
            if (i4 == length) {
                return z2;
            }
            i4++;
            iArr3 = iArr;
            z11 = z2;
            z12 = z8;
            jArr3 = jArr;
            objArr3 = objArr;
        }
        return z10;
    }

    public final int hashCode() {
        int[] iArr = this.f30087b;
        Object[] objArr = this.f30088c;
        long[] jArr = this.f30086a;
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
                        Object obj = objArr[i12];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Integer.hashCode(i13);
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

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.f30090e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        int[] iArr = this.f30087b;
        Object[] objArr = this.f30088c;
        long[] jArr = this.f30086a;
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
                            Object obj = objArr[i13];
                            sb2.append(i14);
                            sb2.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            i10++;
                            if (i10 < this.f30090e) {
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

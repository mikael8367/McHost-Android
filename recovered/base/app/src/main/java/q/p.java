package q;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f30103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f30104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f30105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f30108f;

    public p(int i4) {
        this.f30103a = s.f30115a;
        Object[] objArr = r.a.f31213c;
        this.f30104b = objArr;
        this.f30105c = objArr;
        if (i4 >= 0) {
            f(s.d(i4));
        } else {
            r.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a() {
        this.f30107e = 0;
        long[] jArr = this.f30103a;
        if (jArr != s.f30115a) {
            wf.l.F(jArr);
            long[] jArr2 = this.f30103a;
            int i4 = this.f30106d;
            int i10 = i4 >> 3;
            long j = 255 << ((i4 & 7) << 3);
            jArr2[i10] = (jArr2[i10] & (~j)) | j;
        }
        wf.l.E(0, this.f30106d, null, this.f30105c);
        wf.l.E(0, this.f30106d, null, this.f30104b);
        this.f30108f = s.a(this.f30106d) - this.f30107e;
    }

    public final boolean b(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i10 = i4 & 127;
        int i11 = this.f30106d;
        int i12 = (i4 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f30103a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j10 = (((long) i10) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i12) & i11;
                if (kotlin.jvm.internal.m.a(this.f30104b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i13 += 8;
            i12 = (i12 + i13) & i11;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int c(int i4) {
        int i10 = this.f30106d;
        int i11 = i4 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f30103a;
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

    public final int d(Object obj) {
        long j;
        long j10;
        long j11;
        long[] jArr;
        Object[] objArr;
        int i4 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 >>> 7;
        int i12 = i10 & 127;
        int i13 = this.f30106d;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr2 = this.f30103a;
            int i16 = i14 >> 3;
            int i17 = (i14 & 7) << 3;
            long j12 = ((jArr2[i16 + 1] << (64 - i17)) & ((-i17) >> 63)) | (jArr2[i16] >>> i17);
            long j13 = i12;
            int i18 = i12;
            long j14 = j12 ^ (j13 * 72340172838076673L);
            long j15 = (~j14) & (j14 - 72340172838076673L) & (-9187201950435737472L);
            while (j15 != 0) {
                int iNumberOfTrailingZeros = (i14 + (Long.numberOfTrailingZeros(j15) >> 3)) & i13;
                int i19 = i4;
                if (kotlin.jvm.internal.m.a(this.f30104b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j15 &= j15 - 1;
                i4 = i19;
            }
            int i20 = i4;
            if ((((~j12) << 6) & j12 & (-9187201950435737472L)) != 0) {
                int iC = c(i11);
                long j16 = 255;
                if (this.f30108f != 0 || ((this.f30103a[iC >> 3] >> ((iC & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j10 = j13;
                    j11 = 128;
                } else {
                    int i21 = this.f30106d;
                    if (i21 > 8) {
                        int i22 = 8;
                        if (Long.compareUnsigned(((long) this.f30107e) * 32, ((long) i21) * 25) <= 0) {
                            long[] jArr3 = this.f30103a;
                            int i23 = this.f30106d;
                            Object[] objArr2 = this.f30104b;
                            Object[] objArr3 = this.f30105c;
                            j11 = 128;
                            int i24 = (i23 + 7) >> 3;
                            int i25 = 0;
                            while (i25 < i24) {
                                long j17 = j16;
                                long j18 = jArr3[i25] & (-9187201950435737472L);
                                jArr3[i25] = (-72340172838076674L) & ((~j18) + (j18 >>> 7));
                                i25++;
                                i22 = i22;
                                j13 = j13;
                                j16 = j17;
                            }
                            j = j16;
                            j10 = j13;
                            int i26 = i22;
                            int iK = wf.l.K(jArr3);
                            int i27 = iK - 1;
                            jArr3[i27] = (jArr3[i27] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iK] = jArr3[0];
                            int i28 = 0;
                            while (i28 != i23) {
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                long j19 = (jArr3[i29] >> i30) & j;
                                if (j19 != 128 && j19 == 254) {
                                    Object obj2 = objArr2[i28];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i20;
                                    int i31 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i32 = i31 >>> 7;
                                    int iC2 = c(i32);
                                    int i33 = i32 & i23;
                                    if (((iC2 - i33) & i23) / i26 == ((i28 - i33) & i23) / i26) {
                                        jArr3[i29] = (((long) (i31 & 127)) << i30) | (jArr3[i29] & (~(j << i30)));
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i28++;
                                        i26 = i26;
                                    } else {
                                        int i34 = i26;
                                        int i35 = iC2 >> 3;
                                        long j20 = jArr3[i35];
                                        int i36 = (iC2 & 7) << 3;
                                        if (((j20 >> i36) & j) == 128) {
                                            objArr = objArr2;
                                            jArr3[i35] = ((~(j << i36)) & j20) | (((long) (i31 & 127)) << i36);
                                            jArr3[i29] = (jArr3[i29] & (~(j << i30))) | (128 << i30);
                                            objArr[iC2] = objArr[i28];
                                            objArr[i28] = null;
                                            objArr3[iC2] = objArr3[i28];
                                            objArr3[i28] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i35] = (((long) (i31 & 127)) << i36) | ((~(j << i36)) & j20);
                                            Object obj3 = objArr[iC2];
                                            objArr[iC2] = objArr[i28];
                                            objArr[i28] = obj3;
                                            Object obj4 = objArr3[iC2];
                                            objArr3[iC2] = objArr3[i28];
                                            objArr3[i28] = obj4;
                                            i28--;
                                        }
                                        jArr3[jArr3.length - 1] = jArr3[0];
                                        i28++;
                                        i26 = i34;
                                        i23 = i23;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i28++;
                                }
                            }
                            this.f30108f = s.a(this.f30106d) - this.f30107e;
                        }
                        iC = c(i11);
                    }
                    j = 255;
                    j10 = j13;
                    j11 = 128;
                    int iB = s.b(this.f30106d);
                    long[] jArr4 = this.f30103a;
                    Object[] objArr4 = this.f30104b;
                    Object[] objArr5 = this.f30105c;
                    int i37 = this.f30106d;
                    f(iB);
                    long[] jArr5 = this.f30103a;
                    Object[] objArr6 = this.f30104b;
                    Object[] objArr7 = this.f30105c;
                    int i38 = this.f30106d;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr4[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < 128) {
                            Object obj5 = objArr4[i39];
                            int iHashCode3 = (obj5 != null ? obj5.hashCode() : 0) * i20;
                            int i40 = iHashCode3 ^ (iHashCode3 << 16);
                            int iC3 = c(i40 >>> 7);
                            jArr = jArr5;
                            long j21 = i40 & 127;
                            int i41 = iC3 >> 3;
                            int i42 = (iC3 & 7) << 3;
                            long j22 = (jArr[i41] & (~(255 << i42))) | (j21 << i42);
                            jArr[i41] = j22;
                            jArr[(((iC3 - 7) & i38) + (i38 & 7)) >> 3] = j22;
                            objArr6[iC3] = obj5;
                            objArr7[iC3] = objArr5[i39];
                        } else {
                            jArr = jArr5;
                        }
                        i39++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iC = c(i11);
                }
                this.f30107e++;
                int i43 = this.f30108f;
                long[] jArr6 = this.f30103a;
                int i44 = iC >> 3;
                long j23 = jArr6[i44];
                int i45 = (iC & 7) << 3;
                this.f30108f = i43 - (((j23 >> i45) & j) == j11 ? 1 : 0);
                int i46 = this.f30106d;
                long j24 = (j23 & (~(j << i45))) | (j10 << i45);
                jArr6[i44] = j24;
                jArr6[(((iC - 7) & i46) + (i46 & 7)) >> 3] = j24;
                return ~iC;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
            i4 = i20;
        }
    }

    public final Object e(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f30106d;
        int i13 = i10 >>> 7;
        loop0: while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f30103a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i14) & i12;
                if (kotlin.jvm.internal.m.a(this.f30104b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i4 += 8;
            i13 = i14 + i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f30105c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (pVar.f30107e != this.f30107e) {
            return false;
        }
        Object[] objArr = this.f30104b;
        Object[] objArr2 = this.f30105c;
        long[] jArr = this.f30103a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i4 != length) {
                        break;
                        break;
                    }
                    i4++;
                } else {
                    int i10 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128) {
                            int i12 = (i4 << 3) + i11;
                            Object obj2 = objArr[i12];
                            Object obj3 = objArr2[i12];
                            if (obj3 == null) {
                                if (pVar.e(obj2) != null || !pVar.b(obj2)) {
                                    return false;
                                }
                            } else if (!obj3.equals(pVar.e(obj2))) {
                                return false;
                            }
                        }
                        j >>= 8;
                    }
                    if (i10 != 8) {
                        break;
                    }
                    if (i4 != length) {
                        break;
                    }
                    i4++;
                }
            }
        }
        return true;
    }

    public final void f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, s.c(i4)) : 0;
        this.f30106d = iMax;
        if (iMax == 0) {
            jArr = s.f30115a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
            int i10 = iMax >> 3;
            long j = 255 << ((iMax & 7) << 3);
            jArr[i10] = (jArr[i10] & (~j)) | j;
        }
        this.f30103a = jArr;
        this.f30108f = s.a(this.f30106d) - this.f30107e;
        Object[] objArr = r.a.f31213c;
        this.f30104b = iMax == 0 ? objArr : new Object[iMax];
        if (iMax != 0) {
            objArr = new Object[iMax];
        }
        this.f30105c = objArr;
    }

    public final Object g(Object obj) {
        int iNumberOfTrailingZeros;
        int i4 = 0;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = this.f30106d;
        int i13 = i10 >>> 7;
        loop0: while (true) {
            int i14 = i13 & i12;
            long[] jArr = this.f30103a;
            int i15 = i14 >> 3;
            int i16 = (i14 & 7) << 3;
            long j = ((jArr[i15 + 1] << (64 - i16)) & ((-i16) >> 63)) | (jArr[i15] >>> i16);
            long j10 = (((long) i11) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i14) & i12;
                if (kotlin.jvm.internal.m.a(this.f30104b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i4 += 8;
            i13 = i14 + i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return h(iNumberOfTrailingZeros);
        }
        return null;
    }

    public final Object h(int i4) {
        this.f30107e--;
        long[] jArr = this.f30103a;
        int i10 = this.f30106d;
        int i11 = i4 >> 3;
        int i12 = (i4 & 7) << 3;
        long j = (jArr[i11] & (~(255 << i12))) | (254 << i12);
        jArr[i11] = j;
        jArr[(((i4 - 7) & i10) + (i10 & 7)) >> 3] = j;
        this.f30104b[i4] = null;
        Object[] objArr = this.f30105c;
        Object obj = objArr[i4];
        objArr[i4] = null;
        return obj;
    }

    public final int hashCode() {
        Object[] objArr = this.f30104b;
        Object[] objArr2 = this.f30105c;
        long[] jArr = this.f30103a;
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
                        Object obj = objArr[i12];
                        Object obj2 = objArr2[i12];
                        iHashCode += (obj2 != null ? obj2.hashCode() : 0) ^ (obj != null ? obj.hashCode() : 0);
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

    public final void i(Object obj, Object obj2) {
        int iD = d(obj);
        if (iD < 0) {
            iD = ~iD;
        }
        this.f30104b[iD] = obj;
        this.f30105c[iD] = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0070 A[DONT_INVERT, PHI: r8
      0x0070: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:25:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:27:0x0072 A[LOOP:0: B:9:0x001e->B:27:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075 A[EDGE_INSN: B:31:0x0075->B:28:0x0075 BREAK  A[LOOP:0: B:9:0x001e->B:27:0x0072], SYNTHETIC] */
    public final String toString() {
        if (this.f30107e == 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder("{");
        Object[] objArr = this.f30104b;
        Object[] objArr2 = this.f30105c;
        long[] jArr = this.f30103a;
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
                            Object obj = objArr[i13];
                            Object obj2 = objArr2[i13];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb2.append(obj);
                            sb2.append("=");
                            if (obj2 == this) {
                                obj2 = "(this)";
                            }
                            sb2.append(obj2);
                            i10++;
                            if (i10 < this.f30107e) {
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

    public /* synthetic */ p() {
        this(6);
    }
}

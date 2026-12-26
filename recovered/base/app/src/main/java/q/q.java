package q;

import l0.f2;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f30109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object[] f30110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30111c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f30112d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f30113e;

    public q(int i4) {
        this.f30109a = s.f30115a;
        this.f30110b = r.a.f31213c;
        if (i4 >= 0) {
            f(s.d(i4));
        } else {
            r.a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final void a(Object obj) {
        this.f30110b[d(obj)] = obj;
    }

    public final void b() {
        this.f30112d = 0;
        long[] jArr = this.f30109a;
        if (jArr != s.f30115a) {
            wf.l.F(jArr);
            long[] jArr2 = this.f30109a;
            int i4 = this.f30111c;
            int i10 = i4 >> 3;
            long j = 255 << ((i4 & 7) << 3);
            jArr2[i10] = (jArr2[i10] & (~j)) | j;
        }
        wf.l.E(0, this.f30111c, null, this.f30110b);
        this.f30113e = s.a(this.f30111c) - this.f30112d;
    }

    public final boolean c(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i10 = i4 & 127;
        int i11 = this.f30111c;
        int i12 = (i4 >>> 7) & i11;
        int i13 = 0;
        loop0: while (true) {
            long[] jArr = this.f30109a;
            int i14 = i12 >> 3;
            int i15 = (i12 & 7) << 3;
            long j = ((jArr[i14 + 1] << (64 - i15)) & ((-i15) >> 63)) | (jArr[i14] >>> i15);
            long j10 = (((long) i10) * 72340172838076673L) ^ j;
            for (long j11 = (~j10) & (j10 - 72340172838076673L) & (-9187201950435737472L); j11 != 0; j11 &= j11 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j11) >> 3) + i12) & i11;
                if (kotlin.jvm.internal.m.a(this.f30110b[iNumberOfTrailingZeros], obj)) {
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
        int i13 = this.f30111c;
        int i14 = i11 & i13;
        int i15 = 0;
        while (true) {
            long[] jArr2 = this.f30109a;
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
                if (kotlin.jvm.internal.m.a(this.f30110b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j15 &= j15 - 1;
                i4 = i19;
            }
            int i20 = i4;
            if ((((~j12) << 6) & j12 & (-9187201950435737472L)) != 0) {
                int iE = e(i11);
                long j16 = 255;
                if (this.f30113e != 0 || ((this.f30109a[iE >> 3] >> ((iE & 7) << 3)) & 255) == 254) {
                    j = 255;
                    j10 = j13;
                    j11 = 128;
                } else {
                    int i21 = this.f30111c;
                    if (i21 > 8) {
                        int i22 = 8;
                        if (Long.compareUnsigned(((long) this.f30112d) * 32, ((long) i21) * 25) <= 0) {
                            long[] jArr3 = this.f30109a;
                            int i23 = this.f30111c;
                            Object[] objArr2 = this.f30110b;
                            int i24 = (i23 + 7) >> 3;
                            int i25 = 0;
                            j11 = 128;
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
                            long j19 = 72057594037927935L;
                            jArr3[i27] = (jArr3[i27] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iK] = jArr3[0];
                            int i28 = 0;
                            while (i28 != i23) {
                                int i29 = i28 >> 3;
                                int i30 = (i28 & 7) << 3;
                                long j20 = (jArr3[i29] >> i30) & j;
                                if (j20 != 128 && j20 == 254) {
                                    Object obj2 = objArr2[i28];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : 0) * i20;
                                    int i31 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i32 = i31 >>> 7;
                                    int iE2 = e(i32);
                                    int i33 = i32 & i23;
                                    if (((iE2 - i33) & i23) / i26 == ((i28 - i33) & i23) / i26) {
                                        long j21 = j19;
                                        jArr3[i29] = (((long) (i31 & 127)) << i30) | ((~(j << i30)) & jArr3[i29]);
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j21) | Long.MIN_VALUE;
                                        i28++;
                                        j19 = j21;
                                    } else {
                                        long j22 = j19;
                                        int i34 = iE2 >> 3;
                                        long j23 = jArr3[i34];
                                        int i35 = (iE2 & 7) << 3;
                                        if (((j23 >> i35) & j) == 128) {
                                            objArr = objArr2;
                                            jArr3[i34] = ((~(j << i35)) & j23) | (((long) (i31 & 127)) << i35);
                                            jArr3[i29] = (jArr3[i29] & (~(j << i30))) | (128 << i30);
                                            objArr[iE2] = objArr[i28];
                                            objArr[i28] = null;
                                        } else {
                                            objArr = objArr2;
                                            jArr3[i34] = (((long) (i31 & 127)) << i35) | ((~(j << i35)) & j23);
                                            Object obj3 = objArr[iE2];
                                            objArr[iE2] = objArr[i28];
                                            objArr[i28] = obj3;
                                            i28--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[0] & j22) | Long.MIN_VALUE;
                                        i28++;
                                        j19 = j22;
                                        i26 = i26;
                                        i23 = i23;
                                        objArr2 = objArr;
                                    }
                                } else {
                                    i28++;
                                }
                            }
                            this.f30113e = s.a(this.f30111c) - this.f30112d;
                        }
                        iE = e(i11);
                    }
                    j = 255;
                    j10 = j13;
                    j11 = 128;
                    int iB = s.b(this.f30111c);
                    long[] jArr4 = this.f30109a;
                    Object[] objArr3 = this.f30110b;
                    int i36 = this.f30111c;
                    f(iB);
                    long[] jArr5 = this.f30109a;
                    Object[] objArr4 = this.f30110b;
                    int i37 = this.f30111c;
                    int i38 = 0;
                    while (i38 < i36) {
                        if (((jArr4[i38 >> 3] >> ((i38 & 7) << 3)) & 255) < 128) {
                            Object obj4 = objArr3[i38];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i20;
                            int i39 = iHashCode3 ^ (iHashCode3 << 16);
                            int iE3 = e(i39 >>> 7);
                            long j24 = i39 & 127;
                            int i40 = iE3 >> 3;
                            int i41 = (iE3 & 7) << 3;
                            jArr = jArr5;
                            long j25 = (jArr5[i40] & (~(255 << i41))) | (j24 << i41);
                            jArr[i40] = j25;
                            jArr[(((iE3 - 7) & i37) + (i37 & 7)) >> 3] = j25;
                            objArr4[iE3] = obj4;
                        } else {
                            jArr = jArr5;
                        }
                        i38++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iE = e(i11);
                }
                this.f30112d++;
                int i42 = this.f30113e;
                long[] jArr6 = this.f30109a;
                int i43 = iE >> 3;
                long j26 = jArr6[i43];
                int i44 = (iE & 7) << 3;
                this.f30113e = i42 - (((j26 >> i44) & j) == j11 ? 1 : 0);
                int i45 = this.f30111c;
                long j27 = (j26 & (~(j << i44))) | (j10 << i44);
                jArr6[i43] = j27;
                jArr6[(((iE - 7) & i45) + (i45 & 7)) >> 3] = j27;
                return iE;
            }
            i15 += 8;
            i14 = (i14 + i15) & i13;
            i12 = i18;
            i4 = i20;
        }
    }

    public final int e(int i4) {
        int i10 = this.f30111c;
        int i11 = i4 & i10;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f30109a;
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

    /* JADX WARN: Code duplicated, block: B:25:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:14:0x0021->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        if (qVar.f30112d != this.f30112d) {
            return false;
        }
        Object[] objArr = this.f30110b;
        long[] jArr = this.f30109a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128 && !qVar.c(objArr[(i4 << 3) + i11])) {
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

    public final void f(int i4) {
        long[] jArr;
        int iMax = i4 > 0 ? Math.max(7, s.c(i4)) : 0;
        this.f30111c = iMax;
        if (iMax == 0) {
            jArr = s.f30115a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            wf.l.F(jArr);
        }
        this.f30109a = jArr;
        int i10 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i10] = (jArr[i10] & (~j)) | j;
        this.f30113e = s.a(this.f30111c) - this.f30112d;
        this.f30110b = iMax == 0 ? r.a.f31213c : new Object[iMax];
    }

    public final boolean g() {
        return this.f30112d == 0;
    }

    public final void h(int i4) {
        this.f30112d--;
        long[] jArr = this.f30109a;
        int i10 = this.f30111c;
        int i11 = i4 >> 3;
        int i12 = (i4 & 7) << 3;
        long j = (jArr[i11] & (~(255 << i12))) | (254 << i12);
        jArr[i11] = j;
        jArr[(((i4 - 7) & i10) + (i10 & 7)) >> 3] = j;
        this.f30110b[i4] = null;
    }

    public final int hashCode() {
        int iHashCode = (this.f30111c * 31) + this.f30112d;
        Object[] objArr = this.f30110b;
        long[] jArr = this.f30109a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i4 = 0;
            while (true) {
                long j = jArr[i4];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i10 = 8 - ((~(i4 - length)) >>> 31);
                    for (int i11 = 0; i11 < i10; i11++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i4 << 3) + i11];
                            if (!kotlin.jvm.internal.m.a(obj, this)) {
                                iHashCode += obj != null ? obj.hashCode() : 0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i10 != 8) {
                        return iHashCode;
                    }
                }
                if (i4 != length) {
                    i4++;
                }
            }
        }
        return iHashCode;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0066 A[DONT_INVERT, PHI: r8
      0x0066: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:6:0x0029, B:18:0x0064] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[LOOP:0: B:5:0x001b->B:20:0x0068, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[SYNTHETIC] */
    public final String toString() {
        f2 f2Var = new f2(this, 1);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f30110b;
        long[] jArr = this.f30109a;
        int length = jArr.length - 2;
        if (length < 0) {
            sb2.append((CharSequence) "]");
            break;
        }
        int i4 = 0;
        int i10 = 0;
        loop0: while (true) {
            long j = jArr[i4];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i4 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j) < 128) {
                        Object obj = objArr[(i4 << 3) + i12];
                        if (i10 == -1) {
                            sb2.append((CharSequence) "...");
                            break loop0;
                        }
                        if (i10 != 0) {
                            sb2.append((CharSequence) ", ");
                        }
                        sb2.append((CharSequence) f2Var.invoke(obj));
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

    public /* synthetic */ q() {
        this(6);
    }
}

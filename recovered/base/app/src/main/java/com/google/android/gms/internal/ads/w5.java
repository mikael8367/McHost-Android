package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;
import java.io.EOFException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class w5 implements p2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public r2 f14086e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3 f14087f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public d8 f14090i;
    public d8 j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f14092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f14093m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f14095o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public a6 f14096p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f14097q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f14082a = new bn0(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a3 f14083b = new a3();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x2 f14084c = new x2();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f14091k = -9223372036854775807L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ry0 f14085d = new ry0(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l3 f14088g = new n2();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f14094n = -1;

    static {
        int i4 = tt.K;
    }

    public final boolean a(q2 q2Var, boolean z2) throws EOFException {
        int iZzm;
        int i4;
        int iA;
        q2Var.zzl();
        if (q2Var.zzn() == 0) {
            d8 d8VarD = this.f14085d.d(q2Var, null, 131072);
            this.f14090i = d8VarD;
            if (d8VarD != null) {
                this.f14084c.a(d8VarD);
            }
            iZzm = (int) q2Var.zzm();
            if (!z2) {
                q2Var.e(iZzm);
            }
            i4 = 0;
        } else {
            iZzm = 0;
            i4 = 0;
        }
        int i10 = i4;
        int i11 = i10;
        while (true) {
            if (b(q2Var)) {
                if (i10 > 0) {
                    break;
                }
                g();
                throw new EOFException();
            }
            bn0 bn0Var = this.f14082a;
            bn0Var.E(0);
            int iB = bn0Var.b();
            if ((i4 == 0 || ((-128000) & iB) == (((long) i4) & (-128000))) && (iA = r41.a(iB)) != -1) {
                i10++;
                if (i10 != 1) {
                    if (i10 == 4) {
                        break;
                    }
                } else {
                    this.f14083b.d(iB);
                    i4 = iB;
                }
                q2Var.c(iA - 4);
            } else {
                int i12 = i11 + 1;
                if (i11 == 131072) {
                    if (z2) {
                        return false;
                    }
                    g();
                    throw new EOFException();
                }
                if (z2) {
                    q2Var.zzl();
                    q2Var.c(iZzm + i12);
                } else {
                    q2Var.e(1);
                }
                i10 = 0;
                i11 = i12;
                i4 = 0;
            }
        }
        if (z2) {
            q2Var.e(iZzm + i11);
        } else {
            q2Var.zzl();
        }
        this.f14089h = i4;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final boolean b(q2 q2Var) {
        a6 a6Var = this.f14096p;
        if (a6Var != null) {
            long jZzj = a6Var.zzj();
            if (jZzj == -1 || q2Var.zzm() <= jZzj - 4) {
                try {
                    if (!q2Var.l(this.f14082a.f6617a, 0, 4, true)) {
                        return false;
                    }
                } catch (EOFException unused) {
                }
            }
        } else if (!q2Var.l(this.f14082a.f6617a, 0, 4, true)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        return a(q2Var, true);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f14086e = r2Var;
        l3 l3VarB = r2Var.b(0, 1);
        this.f14087f = l3VarB;
        this.f14088g = l3VarB;
        this.f14086e.z();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        this.f14089h = 0;
        this.f14091k = -9223372036854775807L;
        this.f14092l = 0L;
        this.f14095o = 0;
        this.f14094n = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0245  */
    /* JADX WARN: Code duplicated, block: B:102:0x024f  */
    /* JADX WARN: Code duplicated, block: B:112:0x029d  */
    /* JADX WARN: Code duplicated, block: B:113:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:116:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x031d  */
    /* JADX WARN: Code duplicated, block: B:130:0x032b  */
    /* JADX WARN: Code duplicated, block: B:132:0x032f  */
    /* JADX WARN: Code duplicated, block: B:134:0x033b  */
    /* JADX WARN: Code duplicated, block: B:136:0x033f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0353  */
    /* JADX WARN: Code duplicated, block: B:151:0x039c  */
    /* JADX WARN: Code duplicated, block: B:166:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:29:0x0077  */
    /* JADX WARN: Code duplicated, block: B:35:0x0089 A[PHI: r24
      0x0089: PHI (r24v2 com.google.android.gms.internal.ads.bn0) = 
      (r24v0 com.google.android.gms.internal.ads.bn0)
      (r24v0 com.google.android.gms.internal.ads.bn0)
      (r24v0 com.google.android.gms.internal.ads.bn0)
      (r24v0 com.google.android.gms.internal.ads.bn0)
      (r24v4 com.google.android.gms.internal.ads.bn0)
     binds: [B:128:0x0327, B:135:0x033d, B:138:0x0350, B:117:0x02c6, B:34:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01be  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cc A[LOOP:4: B:79:0x01ca->B:80:0x01cc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01df  */
    /* JADX WARN: Code duplicated, block: B:88:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:94:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36, types: [com.google.android.gms.internal.ads.c3] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38, types: [com.google.android.gms.internal.ads.a6, com.google.android.gms.internal.ads.c3] */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v76 */
    /* JADX WARN: Type inference failed for: r3v77 */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        bn0 bn0Var;
        int iB;
        bn0 bn0Var2;
        int iB2;
        int iH;
        long jMin;
        long[] jArr;
        y5 y5Var;
        int iMax;
        int i4;
        long j;
        ko1 ko1Var;
        a3 a3Var;
        d8 d8Var;
        long jZzn;
        long jZzo;
        long jB;
        long j10;
        long j11;
        int iD;
        Object u5Var;
        long jZzo2;
        long jB2;
        String strK;
        float fIntBitsToFloat;
        x5 x5VarA;
        x5 x5VarA2;
        long[] jArr2;
        int i10;
        ?? u5Var2;
        ?? z5Var;
        m7 m7Var;
        char c10;
        long jU;
        m7 m7Var2;
        int iK;
        this.f14087f.getClass();
        String str = zr0.f15760a;
        if (this.f14089h == 0) {
            try {
                a(q2Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        a6 a6Var = this.f14096p;
        bn0 bn0Var3 = this.f14082a;
        a3 a3Var2 = this.f14083b;
        if (a6Var == null) {
            bn0 bn0Var4 = new bn0(a3Var2.f6111b);
            q2Var.i(bn0Var4.f6617a, 0, a3Var2.f6111b);
            int i11 = 21;
            if ((a3Var2.f6110a & 1) != 0) {
                if (a3Var2.f6113d != 1) {
                    i11 = 36;
                }
            } else if (a3Var2.f6113d == 1) {
                i11 = 13;
            }
            if (bn0Var4.f6619c >= i11 + 4) {
                bn0Var4.E(i11);
                iB = bn0Var4.b();
                if (iB != 1483304551) {
                    if (iB == 1231971951) {
                        iB = 1231971951;
                    } else if (bn0Var4.f6619c >= 40) {
                        bn0Var4.E(36);
                        if (bn0Var4.b() == 1447187017) {
                            iB = 1447187017;
                        } else {
                            iB = 0;
                        }
                    } else {
                        iB = 0;
                    }
                }
            } else if (bn0Var4.f6619c >= 40) {
                bn0Var4.E(36);
                if (bn0Var4.b() == 1447187017) {
                    iB = 1447187017;
                } else {
                    iB = 0;
                }
            } else {
                iB = 0;
            }
            x2 x2Var = this.f14084c;
            Object v5Var = null;
            if (iB == 1231971951) {
                bn0Var2 = bn0Var3;
                iB2 = bn0Var4.b();
                if ((iB2 & 1) != 0) {
                    iH = bn0Var4.h();
                } else {
                    iH = -1;
                }
                if ((iB2 & 2) != 0) {
                    jMin = bn0Var4.P();
                } else {
                    jMin = -1;
                }
                if ((iB2 & 4) == 4) {
                    jArr2 = new long[100];
                    for (i10 = 0; i10 < 100; i10++) {
                        jArr2[i10] = bn0Var4.K();
                    }
                    jArr = jArr2;
                } else {
                    jArr = null;
                }
                if ((iB2 & 8) != 0) {
                    bn0Var4.G(4);
                }
                if (bn0Var4.B() >= 24) {
                    strK = bn0Var4.k(9, StandardCharsets.UTF_8);
                    bn0Var4.G(2);
                    fIntBitsToFloat = Float.intBitsToFloat(bn0Var4.b());
                    int iL = bn0Var4.L();
                    int iL2 = bn0Var4.L();
                    x5VarA = x5.a(iL);
                    x5VarA2 = x5.a(iL2);
                    if (fIntBitsToFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && x5VarA == null && x5VarA2 == null) {
                        y5Var = null;
                    } else {
                        y5Var = new y5(fIntBitsToFloat, x5VarA, x5VarA2);
                    }
                    bn0Var4.G(2);
                    int iO = bn0Var4.O();
                    i4 = iO >> 12;
                    iMax = iO & 4095;
                    if (strK.startsWith("LAME") || strK.startsWith("Lavf") || strK.startsWith("Lavc")) {
                        i4 += 529;
                        iMax = Math.max(0, iMax - 529);
                    }
                } else {
                    y5Var = null;
                    iMax = -1;
                    i4 = -1;
                }
                j = iH;
                ko1Var = new ko1();
                a3 a3Var3 = new a3();
                a3Var3.f6110a = a3Var2.f6110a;
                a3Var3.f6116g = (String) a3Var2.f6116g;
                a3Var3.f6111b = a3Var2.f6111b;
                a3Var3.f6112c = a3Var2.f6112c;
                a3Var3.f6113d = a3Var2.f6113d;
                a3Var3.f6114e = a3Var2.f6114e;
                a3Var3.f6115f = a3Var2.f6115f;
                ko1Var.f9897c = a3Var3;
                ko1Var.f9896b = j;
                ko1Var.f9895a = i4;
                ko1Var.f9898d = iMax;
                a3Var = (a3) ko1Var.f9897c;
                if ((x2Var.f14391a != -1 || x2Var.f14392b == -1) && i4 != -1 && iMax != -1) {
                    x2Var.f14391a = i4;
                    x2Var.f14392b = iMax;
                }
                if (y5Var != null) {
                    d8Var = new d8(y5Var);
                } else {
                    d8Var = null;
                }
                this.j = d8Var;
                jZzn = q2Var.zzn();
                q2Var.e(a3Var2.f6111b);
                if (iB == 1483304551) {
                    jZzo2 = q2Var.zzo();
                    jB2 = ko1Var.b();
                    if (jB2 != -9223372036854775807L) {
                        u5Var = null;
                    } else {
                        if (jMin != -1 && jZzo2 != -1 && jZzn + jMin != jZzo2) {
                            long j12 = jZzo2 - jZzn;
                            StringBuilder sb2 = new StringBuilder(String.valueOf(jMin).length() + String.valueOf(j12).length() + 53 + 23);
                            s.f0.x(sb2, "Data size mismatch between stream (", j12, ") and Xing frame (");
                            sb2.append(jMin);
                            sb2.append("), using smaller value.");
                            yv0.y("XingSeeker", sb2.toString());
                            jMin = Math.min(jMin, j12);
                        }
                        u5Var = new c6(jZzn, a3Var.f6111b, jB2, jMin, jArr);
                    }
                } else {
                    jZzo = q2Var.zzo();
                    jB = ko1Var.b();
                    if (jB != -9223372036854775807L) {
                        if (jMin != -1) {
                            jZzo = jZzn + jMin;
                            j10 = jMin - ((long) a3Var.f6111b);
                        } else if (jZzo != -1) {
                            j10 = (jZzo - jZzn) - ((long) a3Var.f6111b);
                        } else {
                            u5Var = null;
                        }
                        j11 = jZzo;
                        iD = iz.d(j10, jB);
                        if (iD != -2147483647) {
                            u5Var = null;
                        } else {
                            u5Var = new u5(j11, jZzn + ((long) a3Var.f6111b), iD, bp1.g(r41.b(j10, j, RoundingMode.HALF_UP)), true, jB);
                        }
                    } else {
                        u5Var = null;
                    }
                }
            } else if (iB != 1447187017) {
                if (iB != 1483304551) {
                    q2Var.zzl();
                    bn0Var2 = bn0Var3;
                } else {
                    bn0Var2 = bn0Var3;
                    iB2 = bn0Var4.b();
                    if ((iB2 & 1) != 0) {
                        iH = bn0Var4.h();
                    } else {
                        iH = -1;
                    }
                    if ((iB2 & 2) != 0) {
                        jMin = bn0Var4.P();
                    } else {
                        jMin = -1;
                    }
                    if ((iB2 & 4) == 4) {
                        jArr2 = new long[100];
                        while (i10 < 100) {
                            jArr2[i10] = bn0Var4.K();
                        }
                        jArr = jArr2;
                    } else {
                        jArr = null;
                    }
                    if ((iB2 & 8) != 0) {
                        bn0Var4.G(4);
                    }
                    if (bn0Var4.B() >= 24) {
                        strK = bn0Var4.k(9, StandardCharsets.UTF_8);
                        bn0Var4.G(2);
                        fIntBitsToFloat = Float.intBitsToFloat(bn0Var4.b());
                        int iL3 = bn0Var4.L();
                        int iL4 = bn0Var4.L();
                        x5VarA = x5.a(iL3);
                        x5VarA2 = x5.a(iL4);
                        if (fIntBitsToFloat > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            y5Var = new y5(fIntBitsToFloat, x5VarA, x5VarA2);
                        } else {
                            y5Var = new y5(fIntBitsToFloat, x5VarA, x5VarA2);
                        }
                        bn0Var4.G(2);
                        int iO2 = bn0Var4.O();
                        i4 = iO2 >> 12;
                        iMax = iO2 & 4095;
                        if (strK.startsWith("LAME")) {
                            i4 += 529;
                            iMax = Math.max(0, iMax - 529);
                        } else {
                            i4 += 529;
                            iMax = Math.max(0, iMax - 529);
                        }
                    } else {
                        y5Var = null;
                        iMax = -1;
                        i4 = -1;
                    }
                    j = iH;
                    ko1Var = new ko1();
                    a3 a3Var4 = new a3();
                    a3Var4.f6110a = a3Var2.f6110a;
                    a3Var4.f6116g = (String) a3Var2.f6116g;
                    a3Var4.f6111b = a3Var2.f6111b;
                    a3Var4.f6112c = a3Var2.f6112c;
                    a3Var4.f6113d = a3Var2.f6113d;
                    a3Var4.f6114e = a3Var2.f6114e;
                    a3Var4.f6115f = a3Var2.f6115f;
                    ko1Var.f9897c = a3Var4;
                    ko1Var.f9896b = j;
                    ko1Var.f9895a = i4;
                    ko1Var.f9898d = iMax;
                    a3Var = (a3) ko1Var.f9897c;
                    if (x2Var.f14391a != -1) {
                        x2Var.f14391a = i4;
                        x2Var.f14392b = iMax;
                    } else {
                        x2Var.f14391a = i4;
                        x2Var.f14392b = iMax;
                    }
                    if (y5Var != null) {
                        d8Var = new d8(y5Var);
                    } else {
                        d8Var = null;
                    }
                    this.j = d8Var;
                    jZzn = q2Var.zzn();
                    q2Var.e(a3Var2.f6111b);
                    if (iB == 1483304551) {
                        jZzo2 = q2Var.zzo();
                        jB2 = ko1Var.b();
                        if (jB2 != -9223372036854775807L) {
                            if (jMin != -1) {
                                long j13 = jZzo2 - jZzn;
                                StringBuilder sb3 = new StringBuilder(String.valueOf(jMin).length() + String.valueOf(j13).length() + 53 + 23);
                                s.f0.x(sb3, "Data size mismatch between stream (", j13, ") and Xing frame (");
                                sb3.append(jMin);
                                sb3.append("), using smaller value.");
                                yv0.y("XingSeeker", sb3.toString());
                                jMin = Math.min(jMin, j13);
                            }
                            u5Var = new c6(jZzn, a3Var.f6111b, jB2, jMin, jArr);
                        }
                    } else {
                        jZzo = q2Var.zzo();
                        jB = ko1Var.b();
                        if (jB != -9223372036854775807L) {
                            if (jMin != -1) {
                                jZzo = jZzn + jMin;
                                j10 = jMin - ((long) a3Var.f6111b);
                            } else if (jZzo != -1) {
                                j10 = (jZzo - jZzn) - ((long) a3Var.f6111b);
                            }
                            j11 = jZzo;
                            iD = iz.d(j10, jB);
                            if (iD != -2147483647) {
                                u5Var = new u5(j11, jZzn + ((long) a3Var.f6111b), iD, bp1.g(r41.b(j10, j, RoundingMode.HALF_UP)), true, jB);
                            }
                        }
                    }
                }
                u5Var = null;
            } else {
                long jZzo3 = q2Var.zzo();
                long jZzn2 = q2Var.zzn();
                bn0Var4.G(6);
                int iB3 = bn0Var4.b();
                bn0Var2 = bn0Var3;
                long j14 = a3Var2.f6111b;
                long j15 = iB3;
                int iB4 = bn0Var4.b();
                if (iB4 <= 0) {
                    u5Var = null;
                    break;
                }
                long jV = zr0.v(a3Var2.f6112c, (((long) iB4) * ((long) a3Var2.f6115f)) - 1);
                int iL5 = bn0Var4.L();
                int iL6 = bn0Var4.L();
                int iL7 = bn0Var4.L();
                bn0Var4.G(2);
                long j16 = jZzn2 + ((long) a3Var2.f6111b);
                long[] jArr3 = new long[iL5];
                long[] jArr4 = new long[iL5];
                int i12 = 0;
                while (true) {
                    if (i12 >= iL5) {
                        long j17 = jZzn2 + j14;
                        long jMax = j17 + j15;
                        if (jZzo3 != -1 && jZzo3 != jMax) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(jZzo3).length() + 27 + String.valueOf(jMax).length());
                            s.f0.x(sb4, "VBRI data size mismatch: ", jZzo3, ", ");
                            sb4.append(jMax);
                            yv0.A("VbriSeeker", sb4.toString());
                        }
                        if (jMax != j16) {
                            StringBuilder sb5 = new StringBuilder(String.valueOf(j16).length() + String.valueOf(jMax).length() + 43 + 28);
                            s.f0.x(sb5, "VBRI bytes and ToC mismatch (using max): ", jMax, ", ");
                            sb5.append(j16);
                            sb5.append("\nSeeking will be inaccurate.");
                            yv0.A("VbriSeeker", sb5.toString());
                            jMax = Math.max(jMax, j16);
                        }
                        u5Var = new b6(jArr3, jArr4, jV, j17, jMax);
                        break;
                    }
                    long j18 = j15;
                    jArr3[i12] = (((long) i12) * jV) / ((long) iL5);
                    jArr4[i12] = j16;
                    if (iL7 == 1) {
                        iK = bn0Var4.K();
                    } else if (iL7 == 2) {
                        iK = bn0Var4.L();
                    } else if (iL7 == 3) {
                        iK = bn0Var4.O();
                    } else {
                        if (iL7 != 4) {
                            u5Var = null;
                            break;
                        }
                        iK = bn0Var4.h();
                    }
                    j16 += ((long) iK) * ((long) iL6);
                    i12++;
                    iL5 = iL5;
                    j15 = j18;
                }
                q2Var.e(a3Var2.f6111b);
            }
            d8 d8Var2 = this.f14090i;
            long jZzn3 = q2Var.zzn();
            if (d8Var2 != null) {
                m7[] m7VarArr = d8Var2.f7181a;
                int length = m7VarArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        m7Var = null;
                        break;
                    }
                    m7 m7Var3 = m7VarArr[i13];
                    if (d5.class.isAssignableFrom(m7Var3.getClass())) {
                        m7Var = (m7) d5.class.cast(m7Var3);
                        if (!d51.f7148a.zza(m7Var)) {
                            m7Var = null;
                        }
                    } else {
                        m7Var = null;
                    }
                    if (m7Var != null) {
                        break;
                    }
                    i13++;
                }
                d5 d5Var = (d5) m7Var;
                if (d5Var != null) {
                    for (m7 m7Var4 : d8Var2.f7181a) {
                        if (f5.class.isAssignableFrom(m7Var4.getClass())) {
                            m7Var2 = (m7) f5.class.cast(m7Var4);
                            if (!((f5) m7Var2).f6140a.equals("TLEN")) {
                                m7Var2 = null;
                            }
                        } else {
                            m7Var2 = null;
                        }
                        if (m7Var2 != null) {
                            v5Var = m7Var2;
                            break;
                        }
                    }
                    f5 f5Var = (f5) v5Var;
                    if (f5Var == null) {
                        jU = -9223372036854775807L;
                        c10 = 0;
                    } else {
                        c10 = 0;
                        jU = zr0.u(Long.parseLong((String) f5Var.f7873c.get(0)));
                    }
                    int[] iArr = d5Var.f7143e;
                    int length2 = iArr.length;
                    int i14 = length2 + 1;
                    long[] jArr5 = new long[i14];
                    long[] jArr6 = new long[i14];
                    jArr5[c10] = jZzn3;
                    jArr6[c10] = 0;
                    long j19 = 0;
                    int i15 = 1;
                    while (i15 <= length2) {
                        int[] iArr2 = iArr;
                        int i16 = i15 - 1;
                        long j20 = jZzn3 + ((long) (d5Var.f7141c + iArr2[i16]));
                        j19 += (long) (d5Var.f7142d + d5Var.f7144f[i16]);
                        jArr5[i15] = j20;
                        jArr6[i15] = j19;
                        i15++;
                        iArr = iArr2;
                        jZzn3 = j20;
                    }
                    v5Var = new v5(jU, jArr5, jArr6);
                }
            }
            if (this.f14097q) {
                z5Var = new z5(-9223372036854775807L, 0L);
                bn0Var = bn0Var2;
            } else {
                if (v5Var != null) {
                    u5Var2 = v5Var;
                    bn0Var = bn0Var2;
                } else {
                    bn0Var = bn0Var2;
                    if (u5Var == null) {
                        q2Var.i(bn0Var.f6617a, 0, 4);
                        bn0Var.E(0);
                        a3Var2.d(bn0Var.b());
                        u5Var2 = new u5(q2Var.zzo(), q2Var.zzn(), a3Var2.f6114e, a3Var2.f6111b, true, -9223372036854775807L);
                    } else {
                        u5Var2 = u5Var;
                    }
                }
                boolean z2 = u5Var2 instanceof u5;
                z5Var = u5Var2;
                if (!z2) {
                    u5Var2.zzb();
                    z5Var = u5Var2;
                }
            }
            this.f14096p = z5Var;
            l3 l3Var = this.f14087f;
            z5Var.zza();
            l3Var.getClass();
            this.f14086e.A(this.f14096p);
            d8 d8VarB = this.f14090i;
            if (d8VarB != null) {
                d8 d8Var3 = this.j;
                if (d8Var3 != null) {
                    d8VarB = d8VarB.b(d8Var3);
                }
            } else {
                d8VarB = this.j;
            }
            nx1 nx1Var = new nx1();
            nx1Var.d("audio/mpeg");
            nx1Var.e((String) a3Var2.f6116g);
            nx1Var.f11038o = CodedOutputStream.DEFAULT_BUFFER_SIZE;
            nx1Var.G = a3Var2.f6113d;
            nx1Var.I = a3Var2.f6112c;
            nx1Var.K = x2Var.f14391a;
            nx1Var.L = x2Var.f14392b;
            nx1Var.f11034k = d8VarB;
            if (this.f14096p.zzk() != -2147483647) {
                nx1Var.f11032h = this.f14096p.zzk();
            }
            this.f14088g.b(new jy1(nx1Var));
            this.f14093m = q2Var.zzn();
        } else {
            bn0Var = bn0Var3;
            long j21 = this.f14093m;
            if (j21 != 0) {
                long jZzn4 = q2Var.zzn();
                if (jZzn4 < j21) {
                    q2Var.e((int) (j21 - jZzn4));
                }
            }
        }
        int i17 = this.f14095o;
        if (i17 == 0) {
            q2Var.zzl();
            if (b(q2Var)) {
                return -1;
            }
            bn0Var.E(0);
            int iB5 = bn0Var.b();
            if (((-128000) & iB5) != (((long) this.f14089h) & (-128000)) || r41.a(iB5) == -1) {
                q2Var.e(1);
                this.f14089h = 0;
                return 0;
            }
            a3Var2.d(iB5);
            if (this.f14091k == -9223372036854775807L) {
                this.f14091k = this.f14096p.b(q2Var.zzn());
            }
            i17 = a3Var2.f6111b;
            this.f14095o = i17;
            this.f14094n = q2Var.zzn() + ((long) i17);
        }
        int iD2 = this.f14088g.d(q2Var, i17, true);
        if (iD2 == -1) {
            return -1;
        }
        int i18 = this.f14095o - iD2;
        this.f14095o = i18;
        if (i18 > 0) {
            return 0;
        }
        this.f14088g.e(((this.f14092l * 1000000) / ((long) a3Var2.f6112c)) + this.f14091k, 1, a3Var2.f6111b, 0, null);
        this.f14092l += (long) a3Var2.f6115f;
        this.f14095o = 0;
        return 0;
    }

    public final void g() {
        a6 a6Var = this.f14096p;
        if ((a6Var instanceof u5) && ((u5) a6Var).zzb()) {
            long j = this.f14094n;
            if (j == -1 || j == this.f14096p.zzj()) {
                return;
            }
            u5 u5Var = (u5) this.f14096p;
            this.f14096p = new u5(this.f14094n, u5Var.f13481b, u5Var.f13484e, u5Var.f13482c, false, u5Var.f13487h);
            r2 r2Var = this.f14086e;
            r2Var.getClass();
            r2Var.A(this.f14096p);
            this.f14087f.getClass();
            this.f14096p.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}

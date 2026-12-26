package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c4 implements p2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r2 f6772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l3 f6773e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d8 f6775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public u2 f6776h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6777i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b4 f6778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f6779l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f6780m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6769a = new byte[42];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f6770b = new bn0(new byte[32768], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cf.e4 f6771c = new cf.e4();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6774f = 0;

    static {
        int i4 = yv0.f15408m0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        d8 d8VarD = new ry0(2).d(q2Var, bc1.G, 0);
        if (d8VarD != null) {
            int length = d8VarD.f7181a.length;
        }
        bn0 bn0Var = new bn0(4);
        ((k2) q2Var).l(bn0Var.f6617a, 0, 4, false);
        return bn0Var.P() == 1716281667;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f6772d = r2Var;
        this.f6773e = r2Var.b(0, 1);
        r2Var.z();
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        if (j == 0) {
            this.f6774f = 0;
        } else {
            b4 b4Var = this.f6778k;
            if (b4Var != null) {
                b4Var.a(j10);
            }
        }
        this.f6780m = j10 != 0 ? -1L : 0L;
        this.f6779l = 0;
        this.f6770b.y(0);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        u2 u2Var;
        c3 t2Var;
        long j;
        long j10;
        boolean zM;
        int i4 = this.f6774f;
        d8 d8Var = null;
        boolean z2 = true;
        int i10 = 0;
        if (i4 == 0) {
            q2Var.zzl();
            long jZzm = q2Var.zzm();
            d8 d8VarD = new ry0(2).d(q2Var, null, 0);
            if (d8VarD != null && d8VarD.f7181a.length != 0) {
                d8Var = d8VarD;
            }
            q2Var.e((int) (q2Var.zzm() - jZzm));
            this.f6775g = d8Var;
            this.f6774f = 1;
            return 0;
        }
        byte[] bArr = this.f6769a;
        if (i4 == 1) {
            q2Var.i(bArr, 0, 42);
            q2Var.zzl();
            this.f6774f = 2;
            return 0;
        }
        int i11 = 3;
        int i12 = 4;
        if (i4 == 2) {
            bn0 bn0Var = new bn0(4);
            q2Var.d(bn0Var.f6617a, 0, 4);
            if (bn0Var.P() != 1716281667) {
                throw ra.a(null, "Failed to read FLAC stream marker.");
            }
            this.f6774f = 3;
            return 0;
        }
        int i13 = 7;
        if (i4 != 3) {
            long j11 = 0;
            if (i4 == 4) {
                q2Var.zzl();
                bn0 bn0Var2 = new bn0(2);
                q2Var.i(bn0Var2.f6617a, 0, 2);
                int iL = bn0Var2.L();
                if ((iL >> 2) != 16382) {
                    q2Var.zzl();
                    throw ra.a(null, "First frame does not start with sync code.");
                }
                q2Var.zzl();
                this.j = iL;
                r2 r2Var = this.f6772d;
                String str = zr0.f15760a;
                long jZzn = q2Var.zzn();
                long jZzo = q2Var.zzo();
                u2 u2Var2 = this.f6776h;
                u2Var2.getClass();
                zu zuVar = u2Var2.f13425k;
                if (zuVar != null && ((long[]) zuVar.f15778a).length > 0) {
                    t2Var = new t2(u2Var2, 0, jZzn);
                    i10 = 0;
                } else if (jZzo == -1 || u2Var2.j <= 0) {
                    i10 = 0;
                    t2Var = new t2(u2Var2.a(), 0L);
                } else {
                    int i14 = this.j;
                    int i15 = u2Var2.f13418c;
                    wy0 wy0Var = new wy0(u2Var2, 2);
                    a4 a4Var = new a4(u2Var2, i14);
                    long jA = u2Var2.a();
                    long j12 = u2Var2.j;
                    int i16 = u2Var2.f13419d;
                    if (i16 > 0) {
                        j = ((((long) i16) + ((long) i15)) / 2) + 1;
                    } else {
                        int i17 = u2Var2.f13416a;
                        long j13 = 4096;
                        if (i17 == u2Var2.f13417b && i17 > 0) {
                            j13 = i17;
                        }
                        j = (((j13 * ((long) u2Var2.f13422g)) * ((long) u2Var2.f13423h)) / 8) + 64;
                    }
                    b4 b4Var = new b4(wy0Var, a4Var, jA, j12, jZzn, jZzo, j, Math.max(6, i15));
                    this.f6778k = b4Var;
                    t2Var = b4Var.f6456a;
                }
                r2Var.A(t2Var);
                this.f6774f = 5;
                return i10;
            }
            this.f6773e.getClass();
            u2 u2Var3 = this.f6776h;
            u2Var3.getClass();
            b4 b4Var2 = this.f6778k;
            if (b4Var2 != null && b4Var2.f6458c != null) {
                return b4Var2.b(q2Var, e4Var);
            }
            if (this.f6780m == -1) {
                q2Var.zzl();
                q2Var.c(1);
                byte[] bArr2 = new byte[1];
                q2Var.i(bArr2, 0, 1);
                int i18 = bArr2[0] & 1;
                boolean z8 = 1 == i18;
                q2Var.c(2);
                i13 = 1 != i18 ? 6 : 7;
                bn0 bn0Var3 = new bn0(i13);
                byte[] bArr3 = bn0Var3.f6617a;
                int i19 = 0;
                while (i19 < i13) {
                    int iK = q2Var.k(bArr3, i19, i13 - i19);
                    if (iK == -1) {
                        break;
                    }
                    i19 += iK;
                }
                bn0Var3.C(i19);
                q2Var.zzl();
                try {
                    long jO = bn0Var3.o();
                    if (!z8) {
                        jO *= (long) u2Var3.f13417b;
                    }
                    long j14 = u2Var3.j;
                    if (j14 == 0 || jO <= j14) {
                        j11 = jO;
                    } else {
                        z2 = false;
                    }
                } catch (NumberFormatException unused) {
                }
                if (!z2) {
                    throw ra.a(null, null);
                }
                this.f6780m = j11;
            } else {
                bn0 bn0Var4 = this.f6770b;
                int i20 = bn0Var4.f6619c;
                if (i20 < 32768) {
                    int iF = q2Var.f(bn0Var4.f6617a, i20, 32768 - i20);
                    z2 = iF == -1;
                    if (!z2) {
                        bn0Var4.C(i20 + iF);
                    } else if (bn0Var4.B() == 0) {
                        long j15 = this.f6780m * 1000000;
                        u2 u2Var4 = this.f6776h;
                        String str2 = zr0.f15760a;
                        this.f6773e.e(j15 / ((long) u2Var4.f13420e), 1, this.f6779l, 0, null);
                        return -1;
                    }
                } else {
                    z2 = false;
                }
                int i21 = bn0Var4.f6618b;
                int i22 = this.f6779l;
                int i23 = this.f6777i;
                if (i22 < i23) {
                    bn0Var4.G(Math.min(i23 - i22, bn0Var4.B()));
                }
                this.f6776h.getClass();
                int i24 = bn0Var4.f6618b;
                while (true) {
                    int i25 = bn0Var4.f6619c - 16;
                    cf.e4 e4Var2 = this.f6771c;
                    if (i24 > i25) {
                        if (z2) {
                            while (true) {
                                int i26 = bn0Var4.f6619c;
                                if (i24 <= i26 - this.f6777i) {
                                    bn0Var4.E(i24);
                                    try {
                                        zM = iz.m(bn0Var4, this.f6776h, this.j, e4Var2);
                                    } catch (IndexOutOfBoundsException unused2) {
                                        zM = false;
                                    }
                                    if (bn0Var4.f6618b <= bn0Var4.f6619c && zM) {
                                        bn0Var4.E(i24);
                                        j10 = e4Var2.f3573a;
                                        break;
                                    }
                                    i24++;
                                } else {
                                    bn0Var4.E(i26);
                                }
                            }
                        } else {
                            bn0Var4.E(i24);
                        }
                        j10 = -1;
                        break;
                    }
                    bn0Var4.E(i24);
                    if (iz.m(bn0Var4, this.f6776h, this.j, e4Var2)) {
                        bn0Var4.E(i24);
                        j10 = e4Var2.f3573a;
                        break;
                    }
                    i24++;
                }
                int i27 = bn0Var4.f6618b - i21;
                bn0Var4.E(i21);
                this.f6773e.a(i27, bn0Var4);
                int i28 = this.f6779l + i27;
                this.f6779l = i28;
                if (j10 != -1) {
                    long j16 = this.f6780m * 1000000;
                    u2 u2Var5 = this.f6776h;
                    String str3 = zr0.f15760a;
                    this.f6773e.e(j16 / ((long) u2Var5.f13420e), 1, i28, 0, null);
                    this.f6779l = 0;
                    this.f6780m = j10;
                }
                int length = bn0Var4.f6617a.length - bn0Var4.f6619c;
                if (bn0Var4.B() < 16 && length < 16) {
                    int iB = bn0Var4.B();
                    byte[] bArr4 = bn0Var4.f6617a;
                    System.arraycopy(bArr4, bn0Var4.f6618b, bArr4, 0, iB);
                    bn0Var4.E(0);
                    bn0Var4.C(iB);
                }
            }
            return 0;
        }
        int i29 = 0;
        u2 u2Var6 = this.f6776h;
        while (true) {
            q2Var.zzl();
            byte[] bArr5 = new byte[i12];
            gl0 gl0Var = new gl0(bArr5, i12);
            int i30 = i29;
            q2Var.i(bArr5, i30, i12);
            boolean zG = gl0Var.g();
            int iH = gl0Var.h(i13);
            int iH2 = gl0Var.h(24) + i12;
            if (iH == 0) {
                byte[] bArr6 = new byte[38];
                q2Var.d(bArr6, i30, 38);
                u2Var6 = new u2(bArr6, i12);
                bArr = bArr;
            } else {
                if (u2Var6 == null) {
                    throw new IllegalArgumentException();
                }
                d8 d8Var2 = u2Var6.f13426l;
                if (iH == i11) {
                    bn0 bn0Var5 = new bn0(iH2);
                    q2Var.d(bn0Var5.f6617a, i30, iH2);
                    bArr = bArr;
                    u2Var6 = new u2(u2Var6.f13416a, u2Var6.f13417b, u2Var6.f13418c, u2Var6.f13419d, u2Var6.f13420e, u2Var6.f13422g, u2Var6.f13423h, u2Var6.j, s80.C(bn0Var5), u2Var6.f13426l);
                } else {
                    int i31 = i12;
                    if (iH == i31) {
                        bn0 bn0Var6 = new bn0(iH2);
                        q2Var.d(bn0Var6.f6617a, 0, iH2);
                        bn0Var6.G(i31);
                        d8 d8VarA = n3.a(Arrays.asList((String[]) yv0.s(bn0Var6, false, false).f8039b));
                        if (d8Var2 != null) {
                            d8VarA = d8Var2.b(d8VarA);
                        }
                        u2Var = new u2(u2Var6.f13416a, u2Var6.f13417b, u2Var6.f13418c, u2Var6.f13419d, u2Var6.f13420e, u2Var6.f13422g, u2Var6.f13423h, u2Var6.j, u2Var6.f13425k, d8VarA);
                    } else if (iH == 6) {
                        bn0 bn0Var7 = new bn0(iH2);
                        q2Var.d(bn0Var7.f6617a, 0, iH2);
                        bn0Var7.G(4);
                        d8 d8Var3 = new d8(v61.j(r4.b(bn0Var7)));
                        if (d8Var2 != null) {
                            d8Var3 = d8Var2.b(d8Var3);
                        }
                        u2Var = new u2(u2Var6.f13416a, u2Var6.f13417b, u2Var6.f13418c, u2Var6.f13419d, u2Var6.f13420e, u2Var6.f13422g, u2Var6.f13423h, u2Var6.j, u2Var6.f13425k, d8Var3);
                    } else {
                        bArr = bArr;
                        q2Var.e(iH2);
                    }
                    u2Var6 = u2Var;
                }
            }
            String str4 = zr0.f15760a;
            this.f6776h = u2Var6;
            if (zG) {
                this.f6777i = Math.max(u2Var6.f13418c, 6);
                jy1 jy1VarB = this.f6776h.b(bArr, this.f6775g);
                l3 l3Var = this.f6773e;
                nx1 nx1Var = new nx1(jy1VarB);
                nx1Var.d("audio/flac");
                l3Var.b(new jy1(nx1Var));
                l3 l3Var2 = this.f6773e;
                this.f6776h.a();
                l3Var2.getClass();
                this.f6774f = 4;
                return 0;
            }
            bArr = bArr;
            i11 = 3;
            i12 = 4;
            i13 = 7;
            i29 = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}

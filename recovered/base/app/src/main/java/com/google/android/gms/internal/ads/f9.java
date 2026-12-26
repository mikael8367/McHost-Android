package com.google.android.gms.internal.ads;

import java.math.RoundingMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class f9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f7923a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7926d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f7928f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l3 f7929g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f7931i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f7933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public jy1 f7934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f7935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7937p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f7940s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f7943v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f7944w;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f7930h = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f7941t = -9223372036854775807L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7942u = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f7924b = new AtomicInteger();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7938q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7939r = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f7927e = "video/mp2t";

    public f9(String str, int i4, int i10) {
        this.f7923a = new bn0(new byte[i10]);
        this.f7925c = str;
        this.f7926d = i4;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f7928f = gaVar.f8240e;
        gaVar.b();
        this.f7929g = r2Var.b(gaVar.f8239d, 1);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        if (j != -9223372036854775807L) {
            if (this.f7930h != 0) {
                this.f7942u = j;
            } else {
                this.f7941t = j;
                this.f7942u = -9223372036854775807L;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) throws ra {
        int i4;
        int i10;
        byte b10;
        int i11;
        byte b11;
        int iH;
        long jW;
        int i12;
        int i13;
        int i14;
        this.f7929g.getClass();
        while (bn0Var.B() > 0) {
            int i15 = this.f7930h;
            bn0 bn0Var2 = this.f7923a;
            int i16 = 2;
            switch (i15) {
                case 0:
                    while (bn0Var.B() > 0) {
                        int i17 = this.f7932k << 8;
                        this.f7932k = i17;
                        int iK = i17 | bn0Var.K();
                        this.f7932k = iK;
                        int iP = yv0.p(iK);
                        this.f7937p = iP;
                        if (iP != 0) {
                            e(this.f7932k);
                            this.f7932k = 0;
                            if (!this.f7944w || this.f7937p != 2) {
                                int i18 = this.f7937p;
                                if (i18 == 1) {
                                    this.f7944w = false;
                                    i4 = 1;
                                    i18 = 1;
                                } else {
                                    i4 = i18;
                                }
                                if (i18 != 3 && i18 != 4) {
                                    if (i4 == 1) {
                                        this.f7930h = 1;
                                    } else {
                                        this.f7930h = 2;
                                    }
                                }
                                this.f7930h = 4;
                            }
                            this.f7931i = 0;
                        }
                        break;
                    }
                    break;
                case 1:
                    if (d(bn0Var, bn0Var2.f6617a, 18)) {
                        this.f7943v = true;
                        byte[] bArr = bn0Var2.f6617a;
                        if (this.f7934m == null) {
                            String str = this.f7928f;
                            gl0 gl0VarS = yv0.S(bArr);
                            gl0VarS.f(60);
                            int i19 = yv0.f15398d[gl0VarS.h(6)];
                            int i20 = yv0.f15400e[gl0VarS.h(4)];
                            int iH2 = gl0VarS.h(5);
                            int i21 = iH2 >= 29 ? -1 : (yv0.f15402f[iH2] * 1000) / 2;
                            gl0VarS.f(10);
                            int i22 = i19 + (gl0VarS.h(2) > 0 ? 1 : 0);
                            nx1 nx1Var = new nx1();
                            nx1Var.f11025a = str;
                            nx1Var.d("video/mp2t");
                            nx1Var.e("audio/vnd.dts");
                            nx1Var.f11032h = i21;
                            nx1Var.G = i22;
                            nx1Var.I = i20;
                            nx1Var.f11041r = null;
                            nx1Var.f11028d = this.f7925c;
                            nx1Var.f11030f = this.f7926d;
                            this.f7934m = new jy1(nx1Var);
                            this.f7940s = true;
                        }
                        this.f7935n = yv0.D(bArr);
                        byte b12 = bArr[0];
                        if (b12 != -2) {
                            if (b12 == -1) {
                                i10 = (bArr[4] & 7) << 4;
                                b11 = bArr[7];
                            } else if (b12 != 31) {
                                i10 = (bArr[4] & 1) << 6;
                                b10 = bArr[5];
                            } else {
                                i10 = (bArr[r6] & 7) << 4;
                                b11 = bArr[6];
                            }
                            i11 = b11 & 60;
                            this.f7933l = bp1.g(zr0.v(this.f7934m.J, (((i11 >> 2) | i10) + 1) * 32));
                            bn0Var2.E(0);
                            this.f7929g.a(18, bn0Var2);
                            this.f7930h = 6;
                        } else {
                            i10 = (bArr[r6] & 1) << 6;
                            b10 = bArr[4];
                        }
                        i11 = b10 & 252;
                        this.f7933l = bp1.g(zr0.v(this.f7934m.J, (((i11 >> 2) | i10) + 1) * 32));
                        bn0Var2.E(0);
                        this.f7929g.a(18, bn0Var2);
                        this.f7930h = 6;
                        break;
                    }
                    break;
                case 2:
                    if (d(bn0Var, bn0Var2.f6617a, 7)) {
                        gl0 gl0VarS2 = yv0.S(bn0Var2.f6617a);
                        gl0VarS2.f(42);
                        this.f7938q = gl0VarS2.h(true != gl0VarS2.g() ? 8 : 12) + 1;
                        this.f7930h = 3;
                    }
                    break;
                case 3:
                    if (d(bn0Var, bn0Var2.f6617a, this.f7938q)) {
                        o2 o2VarF = yv0.F(bn0Var2.f6617a);
                        f(o2VarF);
                        this.f7935n = o2VarF.f11110d;
                        long j = o2VarF.f11111e;
                        if (j != -9223372036854775807L) {
                            this.f7933l = j;
                        }
                        bn0Var2.E(0);
                        this.f7929g.a(this.f7938q, bn0Var2);
                        this.f7930h = 6;
                    }
                    break;
                case 4:
                    if (d(bn0Var, bn0Var2.f6617a, 6)) {
                        gl0 gl0VarS3 = yv0.S(bn0Var2.f6617a);
                        gl0VarS3.f(32);
                        int iR = yv0.R(gl0VarS3, yv0.H) + 1;
                        this.f7939r = iR;
                        int i23 = this.f7931i;
                        if (i23 > iR) {
                            int i24 = i23 - iR;
                            this.f7931i = i23 - i24;
                            bn0Var.E(bn0Var.f6618b - i24);
                        }
                        this.f7930h = 5;
                    }
                    break;
                case 5:
                    if (d(bn0Var, bn0Var2.f6617a, this.f7939r)) {
                        byte[] bArr2 = bn0Var2.f6617a;
                        gl0 gl0VarS4 = yv0.S(bArr2);
                        int iH3 = gl0VarS4.h(32);
                        int iR2 = yv0.R(gl0VarS4, yv0.D);
                        int i25 = iR2 + 1;
                        char c10 = iH3 == 1078008818 ? (char) 1 : (char) 0;
                        if (c10 == 0) {
                            iH = -2147483647;
                            jW = -9223372036854775807L;
                        } else {
                            if (!gl0VarS4.g()) {
                                throw ra.b("Only supports full channel mask-based audio presentation");
                            }
                            int i26 = iR2 - 1;
                            int i27 = bArr2[i26] << 8;
                            int i28 = bArr2[iR2] & 255;
                            String str2 = zr0.f15760a;
                            char c11 = 65535;
                            for (int i29 = 0; i29 < i26; i29++) {
                                int unsignedInt = Byte.toUnsignedInt(bArr2[i29]);
                                int[] iArr = zr0.f15767h;
                                char c12 = (char) (iArr[((c11 >> '\f') ^ (unsignedInt >> 4)) & 255] ^ ((char) (c11 << 4)));
                                c11 = (char) (((char) (c12 << 4)) ^ iArr[((c12 >> '\f') ^ (unsignedInt & 15)) & 255]);
                            }
                            if ((((char) i27) | i28) != c11) {
                                throw ra.a(null, "CRC check failed");
                            }
                            int iH4 = gl0VarS4.h(2);
                            if (iH4 == 0) {
                                i12 = 512;
                            } else if (iH4 == 1) {
                                i12 = 480;
                            } else {
                                if (iH4 != 2) {
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(iH4).length() + 51);
                                    sb2.append("Unsupported base duration index in DTS UHD header: ");
                                    sb2.append(iH4);
                                    throw ra.a(null, sb2.toString());
                                }
                                i12 = 384;
                            }
                            int iH5 = gl0VarS4.h(3) + 1;
                            int iH6 = gl0VarS4.h(2);
                            if (iH6 == 0) {
                                i13 = 32000;
                            } else if (iH6 == 1) {
                                i13 = 44100;
                            } else {
                                if (iH6 != 2) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(iH6).length() + 48);
                                    sb3.append("Unsupported clock rate index in DTS UHD header: ");
                                    sb3.append(iH6);
                                    throw ra.a(null, sb3.toString());
                                }
                                i13 = 48000;
                            }
                            if (gl0VarS4.g()) {
                                gl0VarS4.f(36);
                            }
                            int i30 = i12 * iH5;
                            iH = (1 << gl0VarS4.h(2)) * i13;
                            jW = zr0.w(i30, 1000000L, i13, RoundingMode.DOWN);
                        }
                        int i31 = iH;
                        int iR3 = 0;
                        for (char c13 = 0; c13 < c10; c13 = 1) {
                            iR3 += yv0.R(gl0VarS4, yv0.E);
                        }
                        for (int i32 = 0; i32 <= 0; i32++) {
                            AtomicInteger atomicInteger = this.f7924b;
                            if (c10 != 0) {
                                atomicInteger.set(yv0.R(gl0VarS4, yv0.F));
                            }
                            iR3 += atomicInteger.get() != 0 ? yv0.R(gl0VarS4, yv0.G) : 0;
                        }
                        int i33 = i25 + iR3;
                        o2 o2Var = new o2("audio/vnd.dts.uhd;profile=p2", 2, i31, i33, jW);
                        if (this.f7937p == 3) {
                            f(o2Var);
                        }
                        this.f7935n = i33;
                        if (jW == -9223372036854775807L) {
                            jW = 0;
                        }
                        this.f7933l = jW;
                        bn0Var2.E(0);
                        this.f7929g.a(this.f7939r, bn0Var2);
                        this.f7930h = 6;
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    int iMin = Math.min(bn0Var.B(), this.f7935n - this.f7931i);
                    this.f7929g.a(iMin, bn0Var);
                    int i34 = this.f7931i + iMin;
                    this.f7931i = i34;
                    int i35 = this.f7935n;
                    if (i34 == i35) {
                        if (this.f7937p == 1) {
                            this.f7936o = i35;
                            this.f7931i = 0;
                            this.j = 0;
                            this.f7930h = 7;
                        } else {
                            iz.N(this.f7941t != -9223372036854775807L);
                            int i36 = this.f7935n;
                            int i37 = this.f7937p;
                            if (i37 == 2) {
                                i14 = this.f7936o;
                            } else {
                                i16 = i37;
                                i14 = 0;
                            }
                            int i38 = i36 + i14;
                            long j10 = this.f7941t;
                            this.f7929g.e(j10, i16 == 4 ? 0 : 1, i38, 0, null);
                            this.f7941t += this.f7933l;
                            long j11 = this.f7942u;
                            if (j11 != -9223372036854775807L) {
                                if (j11 != j10) {
                                    this.f7941t = j11;
                                }
                                this.f7942u = -9223372036854775807L;
                            }
                            this.f7936o = 0;
                            this.f7930h = 0;
                        }
                    }
                    break;
                default:
                    while (bn0Var.B() > 0 && this.f7931i < 4) {
                        int i39 = this.j << 8;
                        this.j = i39;
                        this.j = i39 | bn0Var.K();
                        this.f7931i++;
                    }
                    if (this.f7931i == 4) {
                        if (yv0.p(this.j) == 2) {
                            e(this.j);
                            this.f7937p = 2;
                            this.j = 0;
                            this.f7930h = 2;
                        } else {
                            if (this.f7940s) {
                                l3 l3Var = this.f7929g;
                                jy1 jy1Var = this.f7934m;
                                jy1Var.getClass();
                                l3Var.b(jy1Var);
                                this.f7940s = false;
                            }
                            iz.N(this.f7941t != -9223372036854775807L);
                            long j12 = this.f7941t;
                            this.f7929g.e(j12, 1, this.f7936o, 0, null);
                            this.f7941t += this.f7933l;
                            long j13 = this.f7942u;
                            if (j13 != -9223372036854775807L) {
                                if (j13 != j12) {
                                    this.f7941t = j13;
                                }
                                this.f7942u = -9223372036854775807L;
                            }
                            this.f7936o = 0;
                            int i40 = this.j;
                            this.f7932k = i40;
                            this.j = 0;
                            int iP2 = yv0.p(i40);
                            this.f7937p = iP2;
                            if (iP2 == 3 || iP2 == 4) {
                                e(i40);
                                this.f7932k = 0;
                                this.f7930h = 4;
                            } else if (iP2 == 1) {
                                e(i40);
                                this.f7932k = 0;
                                this.f7930h = 1;
                            } else {
                                this.f7931i = 0;
                                this.f7930h = 0;
                            }
                        }
                    }
                    break;
            }
        }
    }

    public final boolean d(bn0 bn0Var, byte[] bArr, int i4) {
        int iMin = Math.min(bn0Var.B(), i4 - this.f7931i);
        bn0Var.H(bArr, this.f7931i, iMin);
        int i10 = this.f7931i + iMin;
        this.f7931i = i10;
        return i10 == i4;
    }

    public final void e(int i4) {
        byte[] bArr = this.f7923a.f6617a;
        bArr[0] = (byte) ((i4 >> 24) & 255);
        bArr[1] = (byte) ((i4 >> 16) & 255);
        bArr[2] = (byte) ((i4 >> 8) & 255);
        bArr[3] = (byte) (i4 & 255);
        this.f7931i = 4;
    }

    public final void f(o2 o2Var) {
        int i4;
        int i10 = o2Var.f11108b;
        if (i10 == -2147483647 || (i4 = o2Var.f11109c) == -1) {
            return;
        }
        String str = o2Var.f11107a;
        if (str == null) {
            jy1 jy1Var = this.f7934m;
            str = jy1Var != null ? jy1Var.f9560o : null;
        }
        jy1 jy1Var2 = this.f7934m;
        if (jy1Var2 != null && !this.f7940s && i4 == jy1Var2.H && i10 == jy1Var2.J && Objects.equals(str, jy1Var2.f9560o)) {
            return;
        }
        jy1 jy1Var3 = this.f7934m;
        nx1 nx1Var = jy1Var3 == null ? new nx1() : new nx1(jy1Var3);
        nx1Var.f11025a = this.f7928f;
        nx1Var.d(this.f7927e);
        nx1Var.e(str);
        nx1Var.G = i4;
        nx1Var.I = i10;
        nx1Var.f11028d = this.f7925c;
        nx1Var.f11030f = this.f7926d;
        jy1 jy1Var4 = new jy1(nx1Var);
        this.f7934m = jy1Var4;
        this.f7929g.b(jy1Var4);
        this.f7940s = false;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f7930h = 0;
        this.f7931i = 0;
        this.f7932k = 0;
        this.j = 0;
        this.f7936o = 0;
        this.f7941t = -9223372036854775807L;
        this.f7942u = -9223372036854775807L;
        this.f7924b.set(0);
        this.f7940s = false;
        this.f7944w = this.f7943v;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zzm() {
        if (this.f7930h == 7) {
            l3 l3Var = this.f7929g;
            l3Var.getClass();
            if (this.f7940s) {
                jy1 jy1Var = this.f7934m;
                jy1Var.getClass();
                l3Var.b(jy1Var);
                this.f7940s = false;
            }
            long j = this.f7941t;
            if (j != -9223372036854775807L) {
                this.f7929g.e(j, 1, this.f7936o, 0, null);
                this.f7941t += this.f7933l;
            }
            this.f7936o = 0;
            this.f7931i = 0;
            this.f7932k = 0;
            this.j = 0;
            this.f7930h = 0;
        }
    }
}

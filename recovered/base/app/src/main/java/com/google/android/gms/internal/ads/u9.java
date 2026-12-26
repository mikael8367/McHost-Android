package com.google.android.gms.internal.ads;

import com.google.protobuf.CodedOutputStream;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u9 implements h9 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f13514e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3 f13515f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f13518i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13519k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f13520l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f13522n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f13523o;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f13527s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f13529u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f13513d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f13510a = new bn0(new byte[15], 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl0 f13511b = new gl0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f13512c = new bn0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final cf.lg f13524p = new cf.lg(2);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13525q = -2147483647;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13526r = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f13528t = -1;
    public boolean j = true;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f13521m = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f13516g = -9.223372036854776E18d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f13517h = -9.223372036854776E18d;

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f13514e = gaVar.f8240e;
        gaVar.b();
        this.f13515f = r2Var.b(gaVar.f8239d, 1);
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f13519k = i4;
        if (!this.j && (this.f13523o != 0 || !this.f13521m)) {
            this.f13518i = true;
        }
        if (j != -9223372036854775807L) {
            double d10 = j;
            if (this.f13518i) {
                this.f13517h = d10;
            } else {
                this.f13516g = d10;
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:156:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:160:0x030c  */
    /* JADX WARN: Code duplicated, block: B:163:0x0316  */
    /* JADX WARN: Code duplicated, block: B:194:0x0415  */
    /* JADX WARN: Instruction removed from duplicated block: B:156:0x02f1, please report this as an issue */
    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) throws ra {
        int i4;
        int i10;
        int iH;
        int iH2;
        int i11;
        char c10;
        byte[] bArr;
        long j;
        long j10;
        r71 r71VarK;
        char c11;
        int iH3;
        char c12;
        long jI;
        this.f13515f.getClass();
        while (bn0Var.B() > 0) {
            int i12 = this.f13513d;
            int i13 = 8;
            int i14 = 1;
            if (i12 == 0) {
                int i15 = this.f13519k;
                if ((i15 & 2) != 0) {
                    if ((i15 & 4) == 0) {
                        while (bn0Var.B() > 0) {
                            int i16 = this.f13520l << 8;
                            this.f13520l = i16;
                            int iK = i16 | bn0Var.K();
                            this.f13520l = iK;
                            if ((iK & 16777215) == 12583333) {
                                bn0Var.E(bn0Var.f6618b - 3);
                                this.f13520l = 0;
                            }
                        }
                    }
                    this.f13513d = 1;
                    break;
                }
                bn0Var.E(bn0Var.f6619c);
            } else {
                cf.lg lgVar = this.f13524p;
                bn0 bn0Var2 = this.f13512c;
                if (i12 != 1) {
                    int i17 = lgVar.f4265b;
                    if (i17 == 1 || i17 == 17) {
                        int i18 = bn0Var.f6618b;
                        int iMin = Math.min(bn0Var.B(), bn0Var2.B());
                        bn0Var.H(bn0Var2.f6617a, bn0Var2.f6618b, iMin);
                        bn0Var2.G(iMin);
                        bn0Var.E(i18);
                    }
                    int iMin2 = Math.min(bn0Var.B(), lgVar.f4267d - this.f13522n);
                    this.f13515f.a(iMin2, bn0Var);
                    int i19 = this.f13522n + iMin2;
                    this.f13522n = i19;
                    if (i19 != lgVar.f4267d) {
                        continue;
                    } else {
                        int i20 = lgVar.f4265b;
                        if (i20 == 1) {
                            byte[] bArr2 = bn0Var2.f6617a;
                            gl0 gl0Var = new gl0(bArr2, bArr2.length);
                            int iH4 = gl0Var.h(8);
                            char c13 = 5;
                            int iH5 = gl0Var.h(5);
                            if (iH5 != 31) {
                                switch (iH5) {
                                    case 0:
                                        iH2 = 96000;
                                        break;
                                    case 1:
                                        iH2 = 88200;
                                        break;
                                    case 2:
                                        iH2 = 64000;
                                        break;
                                    case 3:
                                        iH2 = 48000;
                                        break;
                                    case 4:
                                        iH2 = 44100;
                                        break;
                                    case 5:
                                        iH2 = 32000;
                                        break;
                                    case 6:
                                        iH2 = 24000;
                                        break;
                                    case 7:
                                        iH2 = 22050;
                                        break;
                                    case 8:
                                        iH2 = 16000;
                                        break;
                                    case 9:
                                        iH2 = 12000;
                                        break;
                                    case 10:
                                        iH2 = 11025;
                                        break;
                                    case 11:
                                        iH2 = 8000;
                                        break;
                                    case 12:
                                        iH2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iH5).length() + 32);
                                        sb2.append("Unsupported sampling rate index ");
                                        sb2.append(iH5);
                                        throw ra.b(sb2.toString());
                                    case 15:
                                        iH2 = 57600;
                                        break;
                                    case 16:
                                        iH2 = 51200;
                                        break;
                                    case 17:
                                        iH2 = 40000;
                                        break;
                                    case 18:
                                        iH2 = 38400;
                                        break;
                                    case 19:
                                        iH2 = 34150;
                                        break;
                                    case 20:
                                        iH2 = 28800;
                                        break;
                                    case 21:
                                        iH2 = 25600;
                                        break;
                                    case 22:
                                        iH2 = 20000;
                                        break;
                                    case 23:
                                        iH2 = 19200;
                                        break;
                                    case 24:
                                        iH2 = 17075;
                                        break;
                                    case 25:
                                        iH2 = 14400;
                                        break;
                                    case 26:
                                        iH2 = 12800;
                                        break;
                                    case 27:
                                        iH2 = 9600;
                                        break;
                                }
                            } else {
                                iH2 = gl0Var.h(24);
                            }
                            int iH6 = gl0Var.h(3);
                            int i21 = 4;
                            if (iH6 == 0) {
                                i11 = 768;
                            } else if (iH6 == 1) {
                                i11 = 1024;
                            } else if (iH6 == 2 || iH6 == 3) {
                                i11 = 2048;
                            } else {
                                if (iH6 != 4) {
                                    StringBuilder sb3 = new StringBuilder(s.f0.e(iH6, 36));
                                    sb3.append("Unsupported coreSbrFrameLengthIndex ");
                                    sb3.append(iH6);
                                    throw ra.b(sb3.toString());
                                }
                                i11 = CodedOutputStream.DEFAULT_BUFFER_SIZE;
                            }
                            int i22 = i11;
                            if (iH6 == 0 || iH6 == 1) {
                                c10 = 0;
                            } else if (iH6 == 2) {
                                c10 = 2;
                            } else if (iH6 == 3) {
                                c10 = 3;
                            } else {
                                if (iH6 != 4) {
                                    StringBuilder sb4 = new StringBuilder(s.f0.e(iH6, 36));
                                    sb4.append("Unsupported coreSbrFrameLengthIndex ");
                                    sb4.append(iH6);
                                    throw ra.b(sb4.toString());
                                }
                                c10 = 1;
                            }
                            gl0Var.f(2);
                            hf1.u(gl0Var);
                            int iH7 = gl0Var.h(5);
                            int i23 = 0;
                            int iD = 0;
                            while (true) {
                                int i24 = i14;
                                int i25 = 16;
                                if (i23 < iH7 + 1) {
                                    int iH8 = gl0Var.h(3);
                                    iD = hf1.D(gl0Var, 5, 8, 16) + 1 + iD;
                                    if ((iH8 == 0 || iH8 == 2) && gl0Var.g()) {
                                        hf1.u(gl0Var);
                                    }
                                    i23++;
                                    i14 = i24;
                                } else {
                                    int iD2 = hf1.D(gl0Var, 4, 8, 16) + 1;
                                    gl0Var.e();
                                    int i26 = 0;
                                    while (true) {
                                        double d10 = 2.0d;
                                        if (i26 < iD2) {
                                            int iH9 = gl0Var.h(2);
                                            if (iH9 == 0) {
                                                c11 = c13;
                                                gl0Var.f(3);
                                                if (gl0Var.g()) {
                                                    gl0Var.f(13);
                                                }
                                                if (c10 > 0) {
                                                    hf1.A(gl0Var);
                                                }
                                            } else if (iH9 != i24) {
                                                if (iH9 == 3) {
                                                    hf1.D(gl0Var, i21, i13, i25);
                                                    int iD3 = hf1.D(gl0Var, i21, i13, i25);
                                                    if (gl0Var.g()) {
                                                        hf1.D(gl0Var, i13, i25, 0);
                                                    }
                                                    gl0Var.e();
                                                    if (iD3 > 0) {
                                                        gl0Var.f(iD3 * 8);
                                                    }
                                                }
                                                c11 = 5;
                                            } else {
                                                gl0Var.f(3);
                                                boolean zG = gl0Var.g();
                                                if (zG) {
                                                    gl0Var.f(13);
                                                }
                                                if (zG) {
                                                    gl0Var.e();
                                                }
                                                if (c10 > 0) {
                                                    hf1.A(gl0Var);
                                                    iH3 = gl0Var.h(2);
                                                    c12 = c10;
                                                } else {
                                                    iH3 = 0;
                                                    c12 = 0;
                                                }
                                                if (iH3 > 0) {
                                                    gl0Var.f(6);
                                                    int iH10 = gl0Var.h(2);
                                                    gl0Var.f(i21);
                                                    c11 = 5;
                                                    if (gl0Var.g()) {
                                                        gl0Var.f(5);
                                                    }
                                                    if (iH3 == 2 || iH3 == 3) {
                                                        gl0Var.f(6);
                                                    }
                                                    if (iH10 == 2) {
                                                        gl0Var.e();
                                                    }
                                                } else {
                                                    c11 = 5;
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iD - 1) / Math.log(2.0d))) + 1;
                                                int iH11 = gl0Var.h(2);
                                                if (iH11 > 0 && gl0Var.g()) {
                                                    gl0Var.f(iFloor);
                                                }
                                                if (gl0Var.g()) {
                                                    gl0Var.f(iFloor);
                                                }
                                                if (c12 == 0 && iH11 == 0) {
                                                    gl0Var.e();
                                                }
                                            }
                                            i26++;
                                            c13 = c11;
                                            i13 = 8;
                                            i25 = 16;
                                            i21 = 4;
                                            i24 = 1;
                                        } else {
                                            if (gl0Var.g()) {
                                                int i27 = 8;
                                                int iD4 = hf1.D(gl0Var, 2, 4, 8) + 1;
                                                int i28 = 0;
                                                bArr = null;
                                                while (i28 < iD4) {
                                                    int iD5 = hf1.D(gl0Var, 4, i27, 16);
                                                    int iD6 = hf1.D(gl0Var, 4, i27, 16);
                                                    if (iD5 == 7) {
                                                        int iH12 = gl0Var.h(4) + 1;
                                                        gl0Var.f(4);
                                                        byte[] bArr3 = new byte[iH12];
                                                        for (int i29 = 0; i29 < iH12; i29++) {
                                                            bArr3[i29] = (byte) gl0Var.h(i27);
                                                        }
                                                        bArr = bArr3;
                                                    } else {
                                                        gl0Var.f(iD6 * i27);
                                                    }
                                                    i28++;
                                                    i27 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iH2) {
                                                case 14700:
                                                case 16000:
                                                    d10 = 3.0d;
                                                    this.f13525q = (int) (((double) iH2) * d10);
                                                    this.f13526r = (int) (((double) i22) * d10);
                                                    j = this.f13528t;
                                                    j10 = lgVar.f4266c;
                                                    if (j != j10) {
                                                        this.f13528t = j10;
                                                        String strConcat = iH4 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(iH4))) : "mhm1";
                                                        if (bArr != null || bArr.length <= 0) {
                                                            r71VarK = null;
                                                        } else {
                                                            r71VarK = v61.k(zr0.f15761b, bArr);
                                                        }
                                                        nx1 nx1Var = new nx1();
                                                        nx1Var.f11025a = this.f13514e;
                                                        nx1Var.d("video/mp2t");
                                                        nx1Var.e("audio/mhm1");
                                                        nx1Var.I = this.f13525q;
                                                        nx1Var.j = strConcat;
                                                        nx1Var.f11040q = r71VarK;
                                                        this.f13515f.b(new jy1(nx1Var));
                                                    }
                                                    i10 = 1;
                                                    this.f13529u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f13525q = (int) (((double) iH2) * d10);
                                                    this.f13526r = (int) (((double) i22) * d10);
                                                    j = this.f13528t;
                                                    j10 = lgVar.f4266c;
                                                    if (j != j10) {
                                                        this.f13528t = j10;
                                                        if (iH4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            r71VarK = null;
                                                        } else {
                                                            r71VarK = null;
                                                        }
                                                        nx1 nx1Var2 = new nx1();
                                                        nx1Var2.f11025a = this.f13514e;
                                                        nx1Var2.d("video/mp2t");
                                                        nx1Var2.e("audio/mhm1");
                                                        nx1Var2.I = this.f13525q;
                                                        nx1Var2.j = strConcat;
                                                        nx1Var2.f11040q = r71VarK;
                                                        this.f13515f.b(new jy1(nx1Var2));
                                                    }
                                                    i10 = 1;
                                                    this.f13529u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d10 = 1.5d;
                                                    this.f13525q = (int) (((double) iH2) * d10);
                                                    this.f13526r = (int) (((double) i22) * d10);
                                                    j = this.f13528t;
                                                    j10 = lgVar.f4266c;
                                                    if (j != j10) {
                                                        this.f13528t = j10;
                                                        if (iH4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            r71VarK = null;
                                                        } else {
                                                            r71VarK = null;
                                                        }
                                                        nx1 nx1Var3 = new nx1();
                                                        nx1Var3.f11025a = this.f13514e;
                                                        nx1Var3.d("video/mp2t");
                                                        nx1Var3.e("audio/mhm1");
                                                        nx1Var3.I = this.f13525q;
                                                        nx1Var3.j = strConcat;
                                                        nx1Var3.f11040q = r71VarK;
                                                        this.f13515f.b(new jy1(nx1Var3));
                                                    }
                                                    i10 = 1;
                                                    this.f13529u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d10 = 1.0d;
                                                    this.f13525q = (int) (((double) iH2) * d10);
                                                    this.f13526r = (int) (((double) i22) * d10);
                                                    j = this.f13528t;
                                                    j10 = lgVar.f4266c;
                                                    if (j != j10) {
                                                        this.f13528t = j10;
                                                        if (iH4 != -1) {
                                                        }
                                                        if (bArr != null) {
                                                            r71VarK = null;
                                                        } else {
                                                            r71VarK = null;
                                                        }
                                                        nx1 nx1Var4 = new nx1();
                                                        nx1Var4.f11025a = this.f13514e;
                                                        nx1Var4.d("video/mp2t");
                                                        nx1Var4.e("audio/mhm1");
                                                        nx1Var4.I = this.f13525q;
                                                        nx1Var4.j = strConcat;
                                                        nx1Var4.f11040q = r71VarK;
                                                        this.f13515f.b(new jy1(nx1Var4));
                                                    }
                                                    i10 = 1;
                                                    this.f13529u = true;
                                                    break;
                                                default:
                                                    StringBuilder sb5 = new StringBuilder(String.valueOf(iH2).length() + 26);
                                                    sb5.append("Unsupported sampling rate ");
                                                    sb5.append(iH2);
                                                    throw ra.b(sb5.toString());
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i20 == 17) {
                                byte[] bArr4 = bn0Var2.f6617a;
                                gl0 gl0Var2 = new gl0(bArr4, bArr4.length);
                                if (gl0Var2.g()) {
                                    gl0Var2.f(2);
                                    iH = gl0Var2.h(13);
                                } else {
                                    iH = 0;
                                }
                                this.f13527s = iH;
                            } else if (i20 == 2) {
                                if (this.f13529u) {
                                    this.j = false;
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                int i30 = this.f13526r - this.f13527s;
                                double d11 = this.f13525q;
                                long jRound = Math.round(this.f13516g);
                                if (this.f13518i) {
                                    this.f13518i = false;
                                    this.f13516g = this.f13517h;
                                } else {
                                    this.f13516g += (((double) i30) * 1000000.0d) / d11;
                                }
                                this.f13515f.e(jRound, i4, this.f13523o, 0, null);
                                this.f13529u = false;
                                this.f13527s = 0;
                                this.f13523o = 0;
                            }
                            i10 = 1;
                        }
                        this.f13513d = i10;
                    }
                } else {
                    int iB = bn0Var.B();
                    bn0 bn0Var3 = this.f13510a;
                    int iMin3 = Math.min(iB, bn0Var3.B());
                    bn0Var.H(bn0Var3.f6617a, bn0Var3.f6618b, iMin3);
                    bn0Var3.G(iMin3);
                    if (bn0Var3.B() == 0) {
                        int i31 = bn0Var3.f6619c;
                        byte[] bArr5 = bn0Var3.f6617a;
                        gl0 gl0Var3 = this.f13511b;
                        gl0Var3.f8314a = bArr5;
                        gl0Var3.f8315b = 0;
                        gl0Var3.f8316c = 0;
                        gl0Var3.f8317d = i31;
                        gl0Var3.c();
                        int iD7 = hf1.D(gl0Var3, 3, 8, 8);
                        lgVar.f4265b = iD7;
                        if (iD7 != -1) {
                            iz.l(Math.max(Math.max(2, 8), 32) <= 63);
                            Math.addExact(Math.addExact(3L, 255L), 4294967296L);
                            if (gl0Var3.b() < 2) {
                                jI = -1;
                            } else {
                                jI = gl0Var3.i(2);
                                if (jI == 3) {
                                    if (gl0Var3.b() < 8) {
                                        jI = -1;
                                    } else {
                                        long jI2 = gl0Var3.i(8);
                                        long j11 = jI2 + 3;
                                        if (jI2 != 255) {
                                            jI = j11;
                                        } else if (gl0Var3.b() < 32) {
                                            jI = -1;
                                        } else {
                                            jI = gl0Var3.i(32) + j11;
                                        }
                                    }
                                }
                            }
                            lgVar.f4266c = jI;
                            if (jI != -1) {
                                if (jI > 16) {
                                    StringBuilder sb6 = new StringBuilder(String.valueOf(jI).length() + 49);
                                    sb6.append("Contains sub-stream with an invalid packet label ");
                                    sb6.append(jI);
                                    throw ra.b(sb6.toString());
                                }
                                if (jI == 0) {
                                    int i32 = lgVar.f4265b;
                                    if (i32 == 1) {
                                        throw ra.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                    }
                                    if (i32 == 2) {
                                        throw ra.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                    }
                                    if (i32 == 17) {
                                        throw ra.a(null, "AudioTruncation packet with invalid packet label 0");
                                    }
                                }
                                int iD8 = hf1.D(gl0Var3, 11, 24, 24);
                                lgVar.f4267d = iD8;
                                if (iD8 != -1) {
                                    this.f13522n = 0;
                                    this.f13523o = iD8 + i31 + this.f13523o;
                                    bn0Var3.E(0);
                                    this.f13515f.a(bn0Var3.f6619c, bn0Var3);
                                    bn0Var3.y(2);
                                    bn0Var2.y(lgVar.f4267d);
                                    this.f13521m = true;
                                    this.f13513d = 2;
                                }
                            }
                        }
                        int i33 = bn0Var3.f6619c;
                        if (i33 < 15) {
                            bn0Var3.C(i33 + 1);
                        }
                    }
                    this.f13521m = false;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f13513d = 0;
        this.f13520l = 0;
        this.f13510a.y(2);
        this.f13522n = 0;
        this.f13523o = 0;
        this.f13525q = -2147483647;
        this.f13526r = -1;
        this.f13527s = 0;
        this.f13528t = -1L;
        this.f13529u = false;
        this.f13518i = false;
        this.f13521m = true;
        this.j = true;
        this.f13516g = -9.223372036854776E18d;
        this.f13517h = -9.223372036854776E18d;
    }
}

package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class d9 implements h9 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final byte[] f7183x = {73, 68, 51};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f7184a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f7187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f7189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f7190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l3 f7191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l3 f7192i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7196n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7199q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f7200r;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f7202t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public l3 f7204v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f7205w;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl0 f7185b = new gl0(new byte[7], 7);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f7186c = new bn0(Arrays.copyOf(f7183x, 10));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7197o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f7198p = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f7201s = -9223372036854775807L;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f7203u = -9223372036854775807L;
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7193k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7194l = 256;

    public d9(String str, int i4, String str2, boolean z2) {
        this.f7184a = z2;
        this.f7187d = str;
        this.f7188e = i4;
        this.f7189f = str2;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f7190g = gaVar.f8240e;
        gaVar.b();
        l3 l3VarB = r2Var.b(gaVar.f8239d, 1);
        this.f7191h = l3VarB;
        this.f7204v = l3VarB;
        if (!this.f7184a) {
            this.f7192i = new n2();
            return;
        }
        gaVar.a();
        gaVar.b();
        l3 l3VarB2 = r2Var.b(gaVar.f8239d, 5);
        this.f7192i = l3VarB2;
        nx1 nx1Var = new nx1();
        gaVar.b();
        nx1Var.f11025a = gaVar.f8240e;
        nx1Var.d(this.f7189f);
        nx1Var.e("application/id3");
        l3VarB2.b(new jy1(nx1Var));
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f7203u = j;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:108:0x02af  */
    /* JADX WARN: Code duplicated, block: B:111:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:117:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:119:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02da  */
    /* JADX WARN: Code duplicated, block: B:123:0x02de  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x0317 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x030f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x0305 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x02f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:0x02e2 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) throws ra {
        int i4;
        int i10;
        char c10;
        int i11;
        char c11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z2;
        int i16;
        int i17;
        int i18;
        this.f7191h.getClass();
        String str = zr0.f15760a;
        while (bn0Var.B() > 0) {
            int i19 = this.j;
            bn0 bn0Var2 = this.f7186c;
            gl0 gl0Var = this.f7185b;
            byte b10 = -1;
            int i20 = 4;
            int i21 = 3;
            int i22 = 0;
            int i23 = 1;
            if (i19 == 0) {
                byte[] bArr = bn0Var.f6617a;
                int i24 = bn0Var.f6618b;
                int i25 = bn0Var.f6619c;
                while (true) {
                    if (i24 < i25) {
                        int i26 = i24 + 1;
                        int i27 = i21;
                        byte b11 = bArr[i24];
                        int i28 = b11 & 255;
                        if (this.f7194l == 512 && (((((byte) i28) & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) == 65520) {
                            if (!this.f7196n) {
                                int i29 = i24 - 1;
                                bn0Var.E(i24);
                                byte[] bArr2 = gl0Var.f8314a;
                                if (bn0Var.B() < i23) {
                                    i23 = i23;
                                } else {
                                    bn0Var.H(bArr2, i22, i23);
                                    gl0Var.d(i20);
                                    int iH = gl0Var.h(i23);
                                    int i30 = this.f7197o;
                                    if (i30 == -1 || iH == i30) {
                                        if (this.f7198p != -1) {
                                            byte[] bArr3 = gl0Var.f8314a;
                                            if (bn0Var.B() >= i23) {
                                                bn0Var.H(bArr3, i22, i23);
                                                gl0Var.d(2);
                                                i16 = 4;
                                                i14 = i23;
                                                if (gl0Var.h(4) == this.f7198p) {
                                                    bn0Var.E(i26);
                                                } else {
                                                    i23 = i14;
                                                }
                                            }
                                        } else {
                                            i14 = i23;
                                            i16 = 4;
                                        }
                                        byte[] bArr4 = gl0Var.f8314a;
                                        if (bn0Var.B() >= i16) {
                                            bn0Var.H(bArr4, i22, i16);
                                            gl0Var.d(14);
                                            int iH2 = gl0Var.h(13);
                                            if (iH2 >= 7) {
                                                byte[] bArr5 = bn0Var.f6617a;
                                                int i31 = bn0Var.f6619c;
                                                int i32 = i29 + iH2;
                                                if (i32 < i31) {
                                                    byte b12 = bArr5[i32];
                                                    b10 = -1;
                                                    if (b12 == -1) {
                                                        int i33 = i32 + 1;
                                                        if (i33 != i31) {
                                                            byte b13 = bArr5[i33];
                                                            if ((((b13 & 255 ? 1 : 0) | 65280 ? 1 : 0) & 65526) == 65520 && ((b13 & 8) >> 3) == iH) {
                                                            }
                                                        }
                                                    } else if (b12 == 73 && ((i17 = i32 + 1) == i31 || (bArr5[i17] == 68 && ((i18 = i32 + 2) == i31 || bArr5[i18] == 51)))) {
                                                    }
                                                }
                                            } else {
                                                b10 = -1;
                                            }
                                            i23 = i14;
                                        }
                                        this.f7199q = (b11 & 8) >> 3;
                                        i15 = i14;
                                        if (i15 != ((b11 & 1) ^ 1)) {
                                            z2 = 0;
                                        } else {
                                            z2 = i15;
                                        }
                                        this.f7195m = z2;
                                        if (this.f7196n) {
                                            this.j = i27;
                                            this.f7193k = 0;
                                        } else {
                                            this.j = i15;
                                            this.f7193k = 0;
                                        }
                                        bn0Var.E(i26);
                                    } else {
                                        b10 = -1;
                                    }
                                    i4 = this.f7194l;
                                    i10 = i28 | i4;
                                    if (i10 == 329) {
                                        c10 = 256;
                                        i11 = 3;
                                        c11 = 2;
                                        i12 = 0;
                                        i13 = 768;
                                    } else if (i10 == 511) {
                                        c10 = 256;
                                        i11 = 3;
                                        c11 = 2;
                                        i12 = 0;
                                        i13 = 512;
                                    } else if (i10 == 836) {
                                        c10 = 256;
                                        i11 = 3;
                                        c11 = 2;
                                        i12 = 0;
                                        i13 = 1024;
                                    } else if (i10 != 1075) {
                                        c10 = 256;
                                        if (i4 != 256) {
                                            this.f7194l = 256;
                                            i20 = 4;
                                            i21 = 3;
                                            i22 = 0;
                                        } else {
                                            i11 = 3;
                                            c11 = 2;
                                            i12 = 0;
                                            int i34 = i12;
                                            i21 = i11;
                                            i22 = i34;
                                            i24 = i26;
                                            i20 = 4;
                                        }
                                    } else {
                                        this.j = 2;
                                        this.f7193k = 3;
                                        this.f7202t = 0;
                                        bn0Var2.E(0);
                                        bn0Var.E(i26);
                                    }
                                    this.f7194l = i13;
                                    int i35 = i12;
                                    i21 = i11;
                                    i22 = i35;
                                    i24 = i26;
                                    i20 = 4;
                                }
                                b10 = -1;
                                i4 = this.f7194l;
                                i10 = i28 | i4;
                                if (i10 == 329) {
                                    c10 = 256;
                                    i11 = 3;
                                    c11 = 2;
                                    i12 = 0;
                                    i13 = 768;
                                } else if (i10 == 511) {
                                    c10 = 256;
                                    i11 = 3;
                                    c11 = 2;
                                    i12 = 0;
                                    i13 = 512;
                                } else if (i10 == 836) {
                                    c10 = 256;
                                    i11 = 3;
                                    c11 = 2;
                                    i12 = 0;
                                    i13 = 1024;
                                } else if (i10 != 1075) {
                                    c10 = 256;
                                    if (i4 != 256) {
                                        this.f7194l = 256;
                                        i20 = 4;
                                        i21 = 3;
                                        i22 = 0;
                                    } else {
                                        i11 = 3;
                                        c11 = 2;
                                        i12 = 0;
                                        int i36 = i12;
                                        i21 = i11;
                                        i22 = i36;
                                        i24 = i26;
                                        i20 = 4;
                                    }
                                } else {
                                    this.j = 2;
                                    this.f7193k = 3;
                                    this.f7202t = 0;
                                    bn0Var2.E(0);
                                    bn0Var.E(i26);
                                }
                                this.f7194l = i13;
                                int i37 = i12;
                                i21 = i11;
                                i22 = i37;
                                i24 = i26;
                                i20 = 4;
                            }
                            i14 = i23;
                            this.f7199q = (b11 & 8) >> 3;
                            i15 = i14;
                            if (i15 != ((b11 & 1) ^ 1)) {
                                z2 = 0;
                            } else {
                                z2 = i15;
                            }
                            this.f7195m = z2;
                            if (this.f7196n) {
                                this.j = i15;
                                this.f7193k = 0;
                            } else {
                                this.j = i27;
                                this.f7193k = 0;
                            }
                            bn0Var.E(i26);
                        } else {
                            b10 = b10;
                        }
                        i23 = i23;
                        i4 = this.f7194l;
                        i10 = i28 | i4;
                        if (i10 == 329) {
                            c10 = 256;
                            i11 = 3;
                            c11 = 2;
                            i12 = 0;
                            i13 = 768;
                        } else if (i10 == 511) {
                            c10 = 256;
                            i11 = 3;
                            c11 = 2;
                            i12 = 0;
                            i13 = 512;
                        } else if (i10 == 836) {
                            c10 = 256;
                            i11 = 3;
                            c11 = 2;
                            i12 = 0;
                            i13 = 1024;
                        } else if (i10 != 1075) {
                            c10 = 256;
                            if (i4 != 256) {
                                this.f7194l = 256;
                                i20 = 4;
                                i21 = 3;
                                i22 = 0;
                            } else {
                                i11 = 3;
                                c11 = 2;
                                i12 = 0;
                                int i38 = i12;
                                i21 = i11;
                                i22 = i38;
                                i24 = i26;
                                i20 = 4;
                            }
                        } else {
                            this.j = 2;
                            this.f7193k = 3;
                            this.f7202t = 0;
                            bn0Var2.E(0);
                            bn0Var.E(i26);
                        }
                        this.f7194l = i13;
                        int i39 = i12;
                        i21 = i11;
                        i22 = i39;
                        i24 = i26;
                        i20 = 4;
                    } else {
                        bn0Var.E(i24);
                    }
                }
            } else if (i19 != 1) {
                if (i19 == 2) {
                    byte[] bArr6 = bn0Var2.f6617a;
                    int iMin = Math.min(bn0Var.B(), 10 - this.f7193k);
                    bn0Var.H(bArr6, this.f7193k, iMin);
                    int i40 = this.f7193k + iMin;
                    this.f7193k = i40;
                    if (i40 == 10) {
                        this.f7192i.a(10, bn0Var2);
                        bn0Var2.E(6);
                        l3 l3Var = this.f7192i;
                        int iG = bn0Var2.g() + 10;
                        this.j = 4;
                        this.f7193k = 10;
                        this.f7204v = l3Var;
                        this.f7205w = 0L;
                        this.f7202t = iG;
                    }
                } else if (i19 != 3) {
                    int iMin2 = Math.min(bn0Var.B(), this.f7202t - this.f7193k);
                    this.f7204v.a(iMin2, bn0Var);
                    int i41 = this.f7193k + iMin2;
                    this.f7193k = i41;
                    if (i41 == this.f7202t) {
                        iz.N(this.f7203u != -9223372036854775807L);
                        this.f7204v.e(this.f7203u, 1, this.f7202t, 0, null);
                        this.f7203u += this.f7205w;
                        this.j = 0;
                        this.f7193k = 0;
                        this.f7194l = 256;
                    }
                } else {
                    int i42 = true != this.f7195m ? 5 : 7;
                    byte[] bArr7 = gl0Var.f8314a;
                    int iMin3 = Math.min(bn0Var.B(), i42 - this.f7193k);
                    bn0Var.H(bArr7, this.f7193k, iMin3);
                    int i43 = this.f7193k + iMin3;
                    this.f7193k = i43;
                    if (i43 == i42) {
                        gl0Var.d(0);
                        if (this.f7200r) {
                            gl0Var.f(10);
                        } else {
                            int iH3 = gl0Var.h(2) + 1;
                            if (iH3 != 2) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(iH3).length() + 50);
                                sb2.append("Detected audio object type: ");
                                sb2.append(iH3);
                                sb2.append(", but assuming AAC LC.");
                                yv0.A("AdtsReader", sb2.toString());
                            }
                            gl0Var.f(5);
                            int iH4 = gl0Var.h(3);
                            int i44 = this.f7198p;
                            byte[] bArr8 = {(byte) (((i44 >> 1) & 7) | 16), (byte) (((iH4 << 3) & 120) | ((i44 << 7) & 128))};
                            t5 t5VarQ = tt.q(new gl0(bArr8, 2), false);
                            nx1 nx1Var = new nx1();
                            nx1Var.f11025a = this.f7190g;
                            nx1Var.d(this.f7189f);
                            nx1Var.e("audio/mp4a-latm");
                            nx1Var.j = (String) t5VarQ.f13114c;
                            nx1Var.G = t5VarQ.f13113b;
                            nx1Var.I = t5VarQ.f13112a;
                            nx1Var.f11040q = Collections.singletonList(bArr8);
                            nx1Var.f11028d = this.f7187d;
                            nx1Var.f11030f = this.f7188e;
                            jy1 jy1Var = new jy1(nx1Var);
                            this.f7201s = 1024000000 / ((long) jy1Var.J);
                            this.f7191h.b(jy1Var);
                            this.f7200r = true;
                        }
                        gl0Var.f(4);
                        int iH5 = gl0Var.h(13);
                        int i45 = iH5 - 7;
                        if (this.f7195m) {
                            i45 = iH5 - 9;
                        }
                        l3 l3Var2 = this.f7191h;
                        long j = this.f7201s;
                        this.j = 4;
                        this.f7193k = 0;
                        this.f7204v = l3Var2;
                        this.f7205w = j;
                        this.f7202t = i45;
                    }
                }
            } else if (bn0Var.B() != 0) {
                gl0Var.f8314a[0] = bn0Var.f6617a[bn0Var.f6618b];
                gl0Var.d(2);
                int iH6 = gl0Var.h(4);
                int i46 = this.f7198p;
                if (i46 == -1 || iH6 == i46) {
                    if (!this.f7196n) {
                        this.f7196n = true;
                        this.f7197o = this.f7199q;
                        this.f7198p = iH6;
                    }
                    this.j = 3;
                    this.f7193k = 0;
                } else {
                    this.f7196n = false;
                    this.j = 0;
                    this.f7193k = 0;
                    this.f7194l = 256;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f7203u = -9223372036854775807L;
        this.f7196n = false;
        this.j = 0;
        this.f7193k = 0;
        this.f7194l = 256;
    }
}

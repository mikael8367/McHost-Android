package com.google.android.gms.internal.ads;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s9 implements h9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f12729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final bn0 f12730c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gl0 f12731d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l3 f12732e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f12733f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public jy1 f12734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f12736i;
    public int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f12737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f12738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f12739m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12740n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12741o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12742p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f12743q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f12744r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12745s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f12746t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12747u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f12748v;

    public s9(String str, int i4) {
        this.f12728a = str;
        this.f12729b = i4;
        bn0 bn0Var = new bn0(1024);
        this.f12730c = bn0Var;
        byte[] bArr = bn0Var.f6617a;
        this.f12731d = new gl0(bArr, bArr.length);
        this.f12738l = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void a(r2 r2Var, ga gaVar) {
        gaVar.a();
        gaVar.b();
        this.f12732e = r2Var.b(gaVar.f8239d, 1);
        gaVar.b();
        this.f12733f = gaVar.f8240e;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void b(int i4, long j) {
        this.f12738l = j;
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void c(bn0 bn0Var) throws ra {
        int iH;
        int i4;
        int iH2;
        boolean zG;
        int i10;
        this.f12732e.getClass();
        while (bn0Var.B() > 0) {
            int i11 = this.f12735h;
            if (i11 != 0) {
                int i12 = 2;
                if (i11 != 1) {
                    gl0 gl0Var = this.f12731d;
                    bn0 bn0Var2 = this.f12730c;
                    if (i11 != 2) {
                        int iMin = Math.min(bn0Var.B(), this.j - this.f12736i);
                        bn0Var.H(gl0Var.f8314a, this.f12736i, iMin);
                        int i13 = this.f12736i + iMin;
                        this.f12736i = i13;
                        if (i13 == this.j) {
                            gl0Var.d(0);
                            if (gl0Var.g()) {
                                if (this.f12739m) {
                                }
                                this.f12735h = 0;
                            } else {
                                this.f12739m = true;
                                int iH3 = gl0Var.h(1);
                                if (iH3 == 1) {
                                    iH2 = gl0Var.h(1);
                                    i4 = 1;
                                } else {
                                    i4 = iH3;
                                    iH2 = 0;
                                }
                                this.f12740n = iH2;
                                if (iH2 != 0) {
                                    throw ra.a(null, null);
                                }
                                if (i4 == 1) {
                                    gl0Var.h((gl0Var.h(2) + 1) * 8);
                                    i4 = 1;
                                }
                                if (!gl0Var.g()) {
                                    throw ra.a(null, null);
                                }
                                this.f12741o = gl0Var.h(6);
                                int iH4 = gl0Var.h(4);
                                int iH5 = gl0Var.h(3);
                                if (iH4 != 0 || iH5 != 0) {
                                    throw ra.a(null, null);
                                }
                                if (i4 == 0) {
                                    int i14 = (gl0Var.f8315b * 8) + gl0Var.f8316c;
                                    int iB = gl0Var.b();
                                    t5 t5VarQ = tt.q(gl0Var, true);
                                    this.f12748v = (String) t5VarQ.f13114c;
                                    this.f12745s = t5VarQ.f13112a;
                                    this.f12747u = t5VarQ.f13113b;
                                    int iB2 = iB - gl0Var.b();
                                    gl0Var.d(i14);
                                    byte[] bArr = new byte[(iB2 + 7) / 8];
                                    gl0Var.j(iB2, bArr);
                                    nx1 nx1Var = new nx1();
                                    nx1Var.f11025a = this.f12733f;
                                    nx1Var.d("video/mp2t");
                                    nx1Var.e("audio/mp4a-latm");
                                    nx1Var.j = this.f12748v;
                                    nx1Var.G = this.f12747u;
                                    nx1Var.I = this.f12745s;
                                    nx1Var.f11040q = Collections.singletonList(bArr);
                                    nx1Var.f11028d = this.f12728a;
                                    nx1Var.f11030f = this.f12729b;
                                    jy1 jy1Var = new jy1(nx1Var);
                                    if (!jy1Var.equals(this.f12734g)) {
                                        this.f12734g = jy1Var;
                                        this.f12746t = 1024000000 / ((long) jy1Var.J);
                                        this.f12732e.b(jy1Var);
                                    }
                                } else {
                                    int iH6 = gl0Var.h((gl0Var.h(2) + 1) * 8);
                                    int iB3 = gl0Var.b();
                                    t5 t5VarQ2 = tt.q(gl0Var, true);
                                    this.f12748v = (String) t5VarQ2.f13114c;
                                    this.f12745s = t5VarQ2.f13112a;
                                    this.f12747u = t5VarQ2.f13113b;
                                    gl0Var.f(iH6 - (iB3 - gl0Var.b()));
                                }
                                int iH7 = gl0Var.h(3);
                                this.f12742p = iH7;
                                if (iH7 == 0) {
                                    gl0Var.f(8);
                                } else if (iH7 == 1) {
                                    gl0Var.f(9);
                                } else if (iH7 == 3 || iH7 == 4 || iH7 == 5) {
                                    gl0Var.f(6);
                                } else {
                                    if (iH7 != 6 && iH7 != 7) {
                                        throw new IllegalStateException();
                                    }
                                    gl0Var.f(1);
                                }
                                boolean zG2 = gl0Var.g();
                                this.f12743q = zG2;
                                this.f12744r = 0L;
                                if (zG2) {
                                    if (i4 != 1) {
                                        do {
                                            zG = gl0Var.g();
                                            this.f12744r = (this.f12744r << 8) + ((long) gl0Var.h(8));
                                        } while (zG);
                                    } else {
                                        this.f12744r = gl0Var.h((gl0Var.h(2) + 1) * 8);
                                    }
                                }
                                if (gl0Var.g()) {
                                    gl0Var.f(8);
                                }
                            }
                            if (this.f12740n != 0) {
                                throw ra.a(null, null);
                            }
                            if (this.f12741o != 0) {
                                throw ra.a(null, null);
                            }
                            if (this.f12742p != 0) {
                                throw ra.a(null, null);
                            }
                            int i15 = 0;
                            do {
                                iH = gl0Var.h(8);
                                i15 += iH;
                            } while (iH == 255);
                            int i16 = (gl0Var.f8315b * 8) + gl0Var.f8316c;
                            if ((i16 & 7) == 0) {
                                bn0Var2.E(i16 >> 3);
                            } else {
                                gl0Var.j(i15 * 8, bn0Var2.f6617a);
                                bn0Var2.E(0);
                            }
                            this.f12732e.a(i15, bn0Var2);
                            iz.N(this.f12738l != -9223372036854775807L);
                            this.f12732e.e(this.f12738l, 1, i15, 0, null);
                            this.f12738l += this.f12746t;
                            if (this.f12743q) {
                                gl0Var.f((int) this.f12744r);
                            }
                            this.f12735h = 0;
                        } else {
                            continue;
                        }
                    } else {
                        int iK = ((this.f12737k & (-225)) << 8) | bn0Var.K();
                        this.j = iK;
                        if (iK > bn0Var2.f6617a.length) {
                            bn0Var2.y(iK);
                            byte[] bArr2 = bn0Var2.f6617a;
                            int length = bArr2.length;
                            gl0Var.f8314a = bArr2;
                            i10 = 0;
                            gl0Var.f8315b = 0;
                            gl0Var.f8316c = 0;
                            gl0Var.f8317d = length;
                        } else {
                            i10 = 0;
                        }
                        this.f12736i = i10;
                        this.f12735h = 3;
                    }
                } else {
                    int iK2 = bn0Var.K();
                    if ((iK2 & 224) == 224) {
                        this.f12737k = iK2;
                    } else if (iK2 != 86) {
                        i12 = 0;
                    }
                    this.f12735h = i12;
                }
            } else if (bn0Var.K() == 86) {
                this.f12735h = 1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.h9
    public final void zza() {
        this.f12735h = 0;
        this.f12738l = -9223372036854775807L;
        this.f12739m = false;
    }
}

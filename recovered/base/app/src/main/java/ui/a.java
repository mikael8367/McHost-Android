package ui;

import bi.b;
import com.google.android.gms.internal.ads.r9;
import com.google.android.gms.internal.ads.yb1;
import java.lang.reflect.Array;
import oi.c;
import s1.v;
import we.d;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f33643b = new int[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r9 f33644c = new r9(18, (byte) 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final short[][] f33645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final short[] f33646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final short[] f33647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final short[] f33648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final short[] f33649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final short[][] f33650i;
    public final short[][] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final short[][] f33651k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final short[] f33652l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ti.a f33653m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final yb1 f33654n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final b f33655o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final d f33656p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final d f33657q;

    public a(ti.a aVar, yb1 yb1Var, int i4, int i10, int i11) {
        Class cls = Short.TYPE;
        this.f33645d = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.f33646e = new short[12];
        this.f33647f = new short[12];
        this.f33648g = new short[12];
        this.f33649h = new short[12];
        this.f33650i = (short[][]) Array.newInstance((Class<?>) cls, 12, 16);
        this.j = (short[][]) Array.newInstance((Class<?>) cls, 4, 64);
        this.f33651k = new short[][]{new short[2], new short[2], new short[4], new short[4], new short[8], new short[8], new short[16], new short[16], new short[32], new short[32]};
        this.f33652l = new short[16];
        this.f33642a = (1 << i11) - 1;
        this.f33656p = new d(this);
        this.f33657q = new d(this);
        this.f33653m = aVar;
        this.f33654n = yb1Var;
        this.f33655o = new b(this, i4, i10);
        b();
    }

    public final void a() throws c {
        int i4;
        int iJ;
        ti.a aVar = this.f33653m;
        int i10 = aVar.f33040g;
        if (i10 > 0) {
            aVar.a(aVar.f33041h, i10);
        }
        while (true) {
            int i11 = aVar.f33037d;
            int i12 = aVar.f33039f;
            yb1 yb1Var = this.f33654n;
            if (i11 >= i12) {
                yb1Var.d();
                return;
            }
            int i13 = i11 & this.f33642a;
            short[][] sArr = this.f33645d;
            r9 r9Var = this.f33644c;
            int iA = 1;
            if (yb1Var.a(sArr[r9Var.f12355b], i13) == 0) {
                b bVar = this.f33655o;
                ti.a aVar2 = ((a) bVar.f2895e).f33653m;
                int i14 = aVar2.f33037d;
                int i15 = i14 - 1;
                if (i14 <= 0) {
                    i15 += aVar2.f33035b;
                }
                int i16 = aVar2.f33034a[i15] & 255;
                int i17 = bVar.f2892b;
                v vVar = ((v[]) bVar.f2894d)[(i16 >> (8 - i17)) + ((i14 & bVar.f2893c) << i17)];
                short[] sArr2 = (short[]) vVar.f31915b;
                a aVar3 = (a) ((b) vVar.f31916c).f2895e;
                ti.a aVar4 = aVar3.f33653m;
                yb1 yb1Var2 = aVar3.f33654n;
                r9 r9Var2 = aVar3.f33644c;
                if (r9Var2.f12355b < 7) {
                    do {
                        iA = (iA << 1) | yb1Var2.a(sArr2, iA);
                    } while (iA < 256);
                } else {
                    int i18 = aVar3.f33643b[0];
                    int i19 = aVar4.f33037d;
                    int i20 = (i19 - i18) - 1;
                    if (i18 >= i19) {
                        i20 += aVar4.f33035b;
                    }
                    int i21 = aVar4.f33034a[i20] & 255;
                    int i22 = 1;
                    int i23 = 256;
                    do {
                        i21 <<= 1;
                        int i24 = i21 & i23;
                        int iA2 = yb1Var2.a(sArr2, i23 + i24 + i22);
                        i22 = (i22 << 1) | iA2;
                        i23 &= (~i24) ^ (0 - iA2);
                    } while (i22 < 256);
                    iA = i22;
                }
                byte[] bArr = aVar4.f33034a;
                int i25 = aVar4.f33037d;
                int i26 = i25 + 1;
                aVar4.f33037d = i26;
                bArr[i25] = (byte) iA;
                if (aVar4.f33038e < i26) {
                    aVar4.f33038e = i26;
                }
                int i27 = r9Var2.f12355b;
                if (i27 <= 3) {
                    r9Var2.f12355b = 0;
                } else {
                    r9Var2.f12355b = i27 <= 9 ? i27 - 3 : i27 - 6;
                }
            } else {
                int iA3 = yb1Var.a(this.f33646e, r9Var.f12355b);
                int[] iArr = this.f33643b;
                if (iA3 == 0) {
                    r9Var.f12355b = r9Var.f12355b >= 7 ? 10 : 7;
                    iArr[3] = iArr[2];
                    iArr[2] = iArr[1];
                    iArr[1] = iArr[0];
                    iJ = this.f33656p.j(i13);
                    int iB = yb1Var.b(this.j[iJ < 6 ? iJ - 2 : 3]);
                    if (iB < 4) {
                        iArr[0] = iB;
                    } else {
                        int i28 = iB >> 1;
                        int i29 = ((iB & 1) | 2) << (i28 - 1);
                        iArr[0] = i29;
                        if (iB < 14) {
                            short[] sArr3 = this.f33651k[iB - 4];
                            int i30 = 1;
                            int i31 = 0;
                            int i32 = 0;
                            while (true) {
                                int iA4 = yb1Var.a(sArr3, i30);
                                i30 = (i30 << 1) | iA4;
                                int i33 = i32 + 1;
                                i31 |= iA4 << i32;
                                if (i30 >= sArr3.length) {
                                    break;
                                } else {
                                    i32 = i33;
                                }
                            }
                            iArr[0] = i29 | i31;
                        } else {
                            int i34 = i28 - 5;
                            int i35 = 0;
                            do {
                                yb1Var.d();
                                int i36 = yb1Var.f14827a >>> 1;
                                yb1Var.f14827a = i36;
                                int i37 = yb1Var.f14828b;
                                int i38 = (i37 - i36) >>> 31;
                                yb1Var.f14828b = i37 - (i36 & (i38 - 1));
                                i35 = (i35 << 1) | (1 - i38);
                                i34--;
                            } while (i34 != 0);
                            int i39 = i29 | (i35 << 4);
                            iArr[0] = i39;
                            int i40 = 1;
                            int i41 = 0;
                            int i42 = 0;
                            while (true) {
                                short[] sArr4 = this.f33652l;
                                int iA5 = yb1Var.a(sArr4, i40);
                                i40 = (i40 << 1) | iA5;
                                int i43 = i42 + 1;
                                i41 |= iA5 << i42;
                                if (i40 >= sArr4.length) {
                                    break;
                                } else {
                                    i42 = i43;
                                }
                            }
                            iArr[0] = i39 | i41;
                        }
                    }
                } else {
                    if (yb1Var.a(this.f33647f, r9Var.f12355b) == 0) {
                        if (yb1Var.a(this.f33650i[r9Var.f12355b], i13) == 0) {
                            r9Var.f12355b = r9Var.f12355b >= 7 ? 11 : 9;
                        }
                        iJ = iA;
                    } else {
                        if (yb1Var.a(this.f33648g, r9Var.f12355b) == 0) {
                            i4 = iArr[1];
                        } else {
                            if (yb1Var.a(this.f33649h, r9Var.f12355b) == 0) {
                                i4 = iArr[2];
                            } else {
                                i4 = iArr[3];
                                iArr[3] = iArr[2];
                            }
                            iArr[2] = iArr[1];
                        }
                        iArr[1] = iArr[0];
                        iArr[0] = i4;
                    }
                    r9Var.f12355b = r9Var.f12355b < 7 ? 8 : 11;
                    iA = this.f33657q.j(i13);
                    iJ = iA;
                }
                aVar.a(iArr[0], iJ);
            }
        }
    }

    public final void b() {
        int[] iArr = this.f33643b;
        int i4 = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        this.f33644c.f12355b = 0;
        int i10 = 0;
        while (true) {
            short[][] sArr = this.f33645d;
            if (i10 >= sArr.length) {
                break;
            }
            yb1.c(sArr[i10]);
            i10++;
        }
        yb1.c(this.f33646e);
        yb1.c(this.f33647f);
        yb1.c(this.f33648g);
        yb1.c(this.f33649h);
        int i11 = 0;
        while (true) {
            short[][] sArr2 = this.f33650i;
            if (i11 >= sArr2.length) {
                break;
            }
            yb1.c(sArr2[i11]);
            i11++;
        }
        int i12 = 0;
        while (true) {
            short[][] sArr3 = this.j;
            if (i12 >= sArr3.length) {
                break;
            }
            yb1.c(sArr3[i12]);
            i12++;
        }
        int i13 = 0;
        while (true) {
            short[][] sArr4 = this.f33651k;
            if (i13 >= sArr4.length) {
                break;
            }
            yb1.c(sArr4[i13]);
            i13++;
        }
        yb1.c(this.f33652l);
        while (true) {
            v[] vVarArr = (v[]) this.f33655o.f2894d;
            if (i4 >= vVarArr.length) {
                this.f33656p.q();
                this.f33657q.q();
                return;
            } else {
                yb1.c((short[]) vVarArr[i4].f31915b);
                i4++;
            }
        }
    }
}

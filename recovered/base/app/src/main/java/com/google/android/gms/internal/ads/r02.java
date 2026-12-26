package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import java.io.EOFException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class r02 implements l3 {
    public boolean A;
    public jy1 B;
    public boolean C;
    public boolean D;
    public boolean E;
    public long F;
    public int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p02 f12219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b7.c f12220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ob f12221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final bc1 f12222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public m02 f12223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public jy1 f12224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public sq0 f12225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f12227i;
    public long[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f12228k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int[] f12229l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long[] f12230m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public j3[] f12231n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f12232o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f12233p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12234q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12235r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f12236s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f12237t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f12238u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f12239v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12240w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f12241x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f12242y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f12243z;

    public r02(w wVar, bc1 bc1Var, bc0 bc0Var) {
        this.f12222d = bc1Var;
        p02 p02Var = new p02();
        p02Var.f11468b = wVar;
        p02Var.f11469c = new bn0(32);
        e6 e6Var = new e6(0L);
        p02Var.f11470d = e6Var;
        p02Var.f11471e = e6Var;
        p02Var.f11472f = e6Var;
        this.f12219a = p02Var;
        this.f12220b = new b7.c();
        this.f12226h = 1000;
        this.f12227i = new long[1000];
        this.j = new long[1000];
        this.f12230m = new long[1000];
        this.f12229l = new int[1000];
        this.f12228k = new int[1000];
        this.f12231n = new j3[1000];
        this.f12221c = new ob(9, false);
        this.f12236s = Long.MIN_VALUE;
        this.f12238u = Long.MIN_VALUE;
        this.f12239v = Long.MIN_VALUE;
        this.A = true;
        this.f12243z = true;
        this.C = true;
        this.f12237t = Long.MIN_VALUE;
        this.f12240w = -1;
        this.f12241x = -1;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:4:0x0002, B:8:0x000e, B:13:0x0020, B:15:0x0038, B:19:0x0051, B:21:0x005f, B:25:0x0068, B:18:0x004f), top: B:35:0x0002 }] */
    @Override // com.google.android.gms.internal.ads.l3
    public final void b(jy1 jy1Var) {
        boolean z2;
        synchronized (this) {
            z2 = false;
            try {
                this.A = false;
                if (!Objects.equals(jy1Var, this.B)) {
                    ob obVar = this.f12221c;
                    if (((SparseArray) obVar.f11263b).size() == 0) {
                        this.B = jy1Var;
                    } else {
                        SparseArray sparseArray = (SparseArray) obVar.f11263b;
                        if (((q02) sparseArray.valueAt(sparseArray.size() - 1)).f11820a.equals(jy1Var)) {
                            SparseArray sparseArray2 = (SparseArray) obVar.f11263b;
                            this.B = ((q02) sparseArray2.valueAt(sparseArray2.size() - 1)).f11820a;
                        } else {
                            this.B = jy1Var;
                        }
                    }
                    boolean z8 = this.C;
                    jy1 jy1Var2 = this.B;
                    String str = jy1Var2.f9560o;
                    this.C = z8 & (ea.f(str) == 1 && ea.d(str, jy1Var2.f9556k));
                    this.D = false;
                    z2 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m02 m02Var = this.f12223e;
        if (m02Var == null || !z2) {
            return;
        }
        m02Var.K.post(m02Var.I);
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final int c(zt1 zt1Var, int i4, boolean z2) throws EOFException {
        p02 p02Var = this.f12219a;
        int iB = p02Var.b(i4);
        e6 e6Var = (e6) p02Var.f11472f;
        v vVar = (v) e6Var.f7565c;
        byte[] bArr = vVar.f13728a;
        long j = p02Var.f11467a - e6Var.f7563a;
        vVar.getClass();
        int iF = zt1Var.f(bArr, (int) j, iB);
        if (iF == -1) {
            if (z2) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = p02Var.f11467a + ((long) iF);
        p02Var.f11467a = j10;
        e6 e6Var2 = (e6) p02Var.f11472f;
        if (j10 == e6Var2.f7564b) {
            p02Var.f11472f = (e6) e6Var2.f7566d;
        }
        return iF;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:82:0x0136 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:39:0x0080, B:41:0x0084, B:45:0x009a, B:48:0x00a1, B:52:0x00a9, B:75:0x00ee, B:80:0x011d, B:101:0x0186, B:103:0x018f, B:82:0x0136, B:84:0x013a, B:86:0x014c, B:90:0x0155, B:91:0x015a, B:93:0x0160, B:97:0x016e, B:99:0x0173, B:100:0x0183, B:109:0x01fd, B:55:0x00c1, B:74:0x00ec, B:60:0x00ca, B:62:0x00ce, B:63:0x00d1, B:65:0x00db, B:69:0x00e2, B:73:0x00ea), top: B:112:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x013a A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:39:0x0080, B:41:0x0084, B:45:0x009a, B:48:0x00a1, B:52:0x00a9, B:75:0x00ee, B:80:0x011d, B:101:0x0186, B:103:0x018f, B:82:0x0136, B:84:0x013a, B:86:0x014c, B:90:0x0155, B:91:0x015a, B:93:0x0160, B:97:0x016e, B:99:0x0173, B:100:0x0183, B:109:0x01fd, B:55:0x00c1, B:74:0x00ec, B:60:0x00ca, B:62:0x00ce, B:63:0x00d1, B:65:0x00db, B:69:0x00e2, B:73:0x00ea), top: B:112:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x014c A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:39:0x0080, B:41:0x0084, B:45:0x009a, B:48:0x00a1, B:52:0x00a9, B:75:0x00ee, B:80:0x011d, B:101:0x0186, B:103:0x018f, B:82:0x0136, B:84:0x013a, B:86:0x014c, B:90:0x0155, B:91:0x015a, B:93:0x0160, B:97:0x016e, B:99:0x0173, B:100:0x0183, B:109:0x01fd, B:55:0x00c1, B:74:0x00ec, B:60:0x00ca, B:62:0x00ce, B:63:0x00d1, B:65:0x00db, B:69:0x00e2, B:73:0x00ea), top: B:112:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0152  */
    /* JADX WARN: Code duplicated, block: B:89:0x0154  */
    /* JADX WARN: Code duplicated, block: B:93:0x0160 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:39:0x0080, B:41:0x0084, B:45:0x009a, B:48:0x00a1, B:52:0x00a9, B:75:0x00ee, B:80:0x011d, B:101:0x0186, B:103:0x018f, B:82:0x0136, B:84:0x013a, B:86:0x014c, B:90:0x0155, B:91:0x015a, B:93:0x0160, B:97:0x016e, B:99:0x0173, B:100:0x0183, B:109:0x01fd, B:55:0x00c1, B:74:0x00ec, B:60:0x00ca, B:62:0x00ce, B:63:0x00d1, B:65:0x00db, B:69:0x00e2, B:73:0x00ea), top: B:112:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x016b  */
    /* JADX WARN: Code duplicated, block: B:96:0x016d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0173 A[Catch: all -> 0x009e, TryCatch #0 {all -> 0x009e, blocks: (B:39:0x0080, B:41:0x0084, B:45:0x009a, B:48:0x00a1, B:52:0x00a9, B:75:0x00ee, B:80:0x011d, B:101:0x0186, B:103:0x018f, B:82:0x0136, B:84:0x013a, B:86:0x014c, B:90:0x0155, B:91:0x015a, B:93:0x0160, B:97:0x016e, B:99:0x0173, B:100:0x0183, B:109:0x01fd, B:55:0x00c1, B:74:0x00ec, B:60:0x00ca, B:62:0x00ce, B:63:0x00d1, B:65:0x00db, B:69:0x00e2, B:73:0x00ea), top: B:112:0x0080 }] */
    @Override // com.google.android.gms.internal.ads.l3
    public final void e(long j, int i4, int i10, int i11, j3 j3Var) {
        int i12;
        int i13;
        jy1 jy1Var;
        int i14;
        SparseArray sparseArray;
        int iKeyAt;
        boolean z2;
        boolean z8;
        if (this.E) {
            if (Math.abs(j - this.F) <= 1000) {
                int i15 = this.G;
                if (i15 > 1) {
                    this.G = i15 - 1;
                } else {
                    this.E = false;
                }
                h(i10, i11);
                return;
            }
            if ((i4 & 1) == 0 || j <= this.f12239v + 1000) {
                h(i10, i11);
                return;
            }
            this.E = false;
        }
        int i16 = i4 & 1;
        if (this.f12243z) {
            if (i16 == 0) {
                h(i10, i11);
                return;
            }
            this.f12243z = false;
        }
        if (!this.C) {
            i12 = i4;
        } else if (j < this.f12236s) {
            h(i10, i11);
            return;
        } else if (i16 == 0) {
            if (!this.D) {
                yv0.A("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.B)));
                this.D = true;
            }
            i12 = i4 | 1;
        } else {
            i12 = i4;
        }
        long j10 = (this.f12219a.f11467a - ((long) i10)) - ((long) i11);
        synchronized (this) {
            try {
                int i17 = this.f12232o;
                if (i17 > 0) {
                    int iL = l(i17 - 1);
                    iz.l(this.j[iL] + ((long) this.f12228k[iL]) <= j10);
                }
                int i18 = 536870912 & i12;
                this.f12242y = i18 != 0;
                this.f12239v = Math.max(this.f12239v, j);
                int i19 = this.f12233p;
                int i20 = this.f12232o;
                int i21 = i19 + i20;
                long j11 = this.f12237t;
                if (j11 != Long.MIN_VALUE && this.f12240w == -1) {
                    if (j >= j11) {
                        int i22 = this.f12241x;
                        if (i22 == -1) {
                            this.f12241x = i21;
                            i22 = i21;
                        }
                        int i23 = (i21 - i22) + 1;
                        int i24 = i12 & 1;
                        jy1 jy1Var2 = this.B;
                        int i25 = 16;
                        if (jy1Var2 != null && (i13 = jy1Var2.f9562q) != -1) {
                            i25 = i13;
                        }
                        if (i23 >= i25 + 1 || i24 != 0 || i18 != 0) {
                            this.f12240w = i22;
                        }
                    }
                    this.f12241x = -1;
                }
                int iL2 = l(i20);
                this.f12230m[iL2] = j;
                this.j[iL2] = j10;
                this.f12228k[iL2] = i10;
                this.f12229l[iL2] = i12;
                this.f12231n[iL2] = j3Var;
                this.f12227i[iL2] = 0;
                ob obVar = this.f12221c;
                if (((SparseArray) obVar.f11263b).size() == 0) {
                    jy1Var = this.B;
                    if (jy1Var != null) {
                        throw null;
                    }
                    i14 = this.f12233p + this.f12232o;
                    q02 q02Var = new q02(jy1Var);
                    sparseArray = (SparseArray) obVar.f11263b;
                    if (obVar.f11262a == -1) {
                        if (sparseArray.size() == 0) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        iz.N(z8);
                        obVar.f11262a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i14 >= iKeyAt) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        iz.l(z2);
                        if (iKeyAt == i14) {
                            ((qx1) obVar.f11264c).mo33zza(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i14, q02Var);
                } else {
                    SparseArray sparseArray2 = (SparseArray) obVar.f11263b;
                    if (!((q02) sparseArray2.valueAt(sparseArray2.size() - 1)).f11820a.equals(this.B)) {
                        jy1Var = this.B;
                        if (jy1Var != null) {
                            throw null;
                        }
                        i14 = this.f12233p + this.f12232o;
                        q02 q02Var2 = new q02(jy1Var);
                        sparseArray = (SparseArray) obVar.f11263b;
                        if (obVar.f11262a == -1) {
                            if (sparseArray.size() == 0) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            iz.N(z8);
                            obVar.f11262a = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i14 >= iKeyAt) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iz.l(z2);
                            if (iKeyAt == i14) {
                                ((qx1) obVar.f11264c).mo33zza(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i14, q02Var2);
                    }
                }
                int i26 = this.f12232o + 1;
                this.f12232o = i26;
                int i27 = this.f12226h;
                if (i26 == i27) {
                    int i28 = i27 + 1000;
                    long[] jArr = new long[i28];
                    long[] jArr2 = new long[i28];
                    long[] jArr3 = new long[i28];
                    int[] iArr = new int[i28];
                    int[] iArr2 = new int[i28];
                    j3[] j3VarArr = new j3[i28];
                    int i29 = this.f12234q;
                    int i30 = i27 - i29;
                    System.arraycopy(this.j, i29, jArr2, 0, i30);
                    System.arraycopy(this.f12230m, this.f12234q, jArr3, 0, i30);
                    System.arraycopy(this.f12229l, this.f12234q, iArr, 0, i30);
                    System.arraycopy(this.f12228k, this.f12234q, iArr2, 0, i30);
                    System.arraycopy(this.f12231n, this.f12234q, j3VarArr, 0, i30);
                    System.arraycopy(this.f12227i, this.f12234q, jArr, 0, i30);
                    int i31 = this.f12234q;
                    System.arraycopy(this.j, 0, jArr2, i30, i31);
                    System.arraycopy(this.f12230m, 0, jArr3, i30, i31);
                    System.arraycopy(this.f12229l, 0, iArr, i30, i31);
                    System.arraycopy(this.f12228k, 0, iArr2, i30, i31);
                    System.arraycopy(this.f12231n, 0, j3VarArr, i30, i31);
                    System.arraycopy(this.f12227i, 0, jArr, i30, i31);
                    this.j = jArr2;
                    this.f12230m = jArr3;
                    this.f12229l = iArr;
                    this.f12228k = iArr2;
                    this.f12231n = j3VarArr;
                    this.f12227i = jArr;
                    this.f12234q = 0;
                    this.f12226h = i28;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.l3
    public final void f(bn0 bn0Var, int i4, int i10) {
        while (true) {
            p02 p02Var = this.f12219a;
            if (i4 <= 0) {
                p02Var.getClass();
                return;
            }
            int iB = p02Var.b(i4);
            e6 e6Var = (e6) p02Var.f11472f;
            v vVar = (v) e6Var.f7565c;
            byte[] bArr = vVar.f13728a;
            long j = p02Var.f11467a - e6Var.f7563a;
            vVar.getClass();
            bn0Var.H(bArr, (int) j, iB);
            i4 -= iB;
            long j10 = p02Var.f11467a + ((long) iB);
            p02Var.f11467a = j10;
            e6 e6Var2 = (e6) p02Var.f11472f;
            if (j10 == e6Var2.f7564b) {
                p02Var.f11472f = (e6) e6Var2.f7566d;
            }
        }
    }

    public final void g() {
        long jK;
        p02 p02Var = this.f12219a;
        synchronized (this) {
            int i4 = this.f12232o;
            jK = i4 == 0 ? -1L : k(i4);
        }
        p02Var.a(jK);
    }

    public final void h(int i4, int i10) {
        if (i10 == 0) {
            p02 p02Var = this.f12219a;
            long j = p02Var.f11467a;
            long j10 = j - ((long) i4);
            w wVar = (w) p02Var.f11468b;
            iz.l(j10 <= j);
            p02Var.f11467a = j10;
            if (j10 != 0) {
                e6 e6Var = (e6) p02Var.f11470d;
                if (j10 != e6Var.f7563a) {
                    while (p02Var.f11467a > e6Var.f7564b) {
                        e6Var = (e6) e6Var.f7566d;
                    }
                    e6 e6Var2 = (e6) e6Var.f7566d;
                    e6Var2.getClass();
                    if (((v) e6Var2.f7565c) != null) {
                        wVar.b(e6Var2);
                        e6Var2.f7565c = null;
                        e6Var2.f7566d = null;
                    }
                    e6 e6Var3 = new e6(e6Var.f7564b);
                    e6Var.f7566d = e6Var3;
                    if (p02Var.f11467a == e6Var.f7564b) {
                        e6Var = e6Var3;
                    }
                    p02Var.f11472f = e6Var;
                    if (((e6) p02Var.f11471e) == e6Var2) {
                        p02Var.f11471e = e6Var3;
                        return;
                    }
                    return;
                }
            }
            e6 e6Var4 = (e6) p02Var.f11470d;
            if (((v) e6Var4.f7565c) != null) {
                wVar.b(e6Var4);
                e6Var4.f7565c = null;
                e6Var4.f7566d = null;
            }
            e6 e6Var5 = new e6(p02Var.f11467a);
            p02Var.f11470d = e6Var5;
            p02Var.f11471e = e6Var5;
            p02Var.f11472f = e6Var5;
        }
    }

    public final void i(jy1 jy1Var, u50 u50Var) {
        jy1 jy1Var2 = this.f12224f;
        kw1 kw1Var = jy1Var2 == null ? null : jy1Var2.f9564s;
        this.f12224f = jy1Var;
        kw1 kw1Var2 = jy1Var.f9564s;
        this.f12222d.getClass();
        int i4 = kw1Var2 != null ? 1 : 0;
        nx1 nx1Var = new nx1(jy1Var);
        nx1Var.O = i4;
        u50Var.f13492c = new jy1(nx1Var);
        u50Var.f13491b = this.f12225g;
        if (jy1Var2 == null || !Objects.equals(kw1Var, kw1Var2)) {
            sq0 sq0Var = kw1Var2 != null ? new sq0(new fy1(new iy1()), 15) : null;
            this.f12225g = sq0Var;
            u50Var.f13491b = sq0Var;
        }
    }

    public final int j(int i4, int i10, long j, boolean z2) {
        int i11 = -1;
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = this.f12230m[i4];
            if (j10 > j) {
                break;
            }
            if (!z2 || (this.f12229l[i4] & 1) != 0) {
                if (j10 == j) {
                    return i12;
                }
                i11 = i12;
            }
            i4++;
            if (i4 == this.f12226h) {
                i4 = 0;
            }
        }
        return i11;
    }

    public final long k(int i4) {
        long j = this.f12238u;
        long jMax = Long.MIN_VALUE;
        if (i4 != 0) {
            int iL = l(i4 - 1);
            for (int i10 = 0; i10 < i4; i10++) {
                jMax = Math.max(jMax, this.f12230m[iL]);
                if ((this.f12229l[iL] & 1) != 0) {
                    break;
                }
                iL--;
                if (iL == -1) {
                    iL = this.f12226h - 1;
                }
            }
        }
        this.f12238u = Math.max(j, jMax);
        this.f12232o -= i4;
        int i11 = this.f12233p + i4;
        this.f12233p = i11;
        int i12 = this.f12234q + i4;
        this.f12234q = i12;
        int i13 = this.f12226h;
        if (i12 >= i13) {
            this.f12234q = i12 - i13;
        }
        int i14 = this.f12235r - i4;
        this.f12235r = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f12235r = 0;
        }
        while (true) {
            ob obVar = this.f12221c;
            SparseArray sparseArray = (SparseArray) obVar.f11263b;
            if (i15 >= sparseArray.size() - 1) {
                break;
            }
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            ((qx1) obVar.f11264c).mo33zza(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = obVar.f11262a;
            if (i17 > 0) {
                obVar.f11262a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f12232o != 0) {
            return this.j[this.f12234q];
        }
        int i18 = this.f12234q;
        if (i18 == 0) {
            i18 = this.f12226h;
        }
        int i19 = i18 - 1;
        return this.j[i19] + ((long) this.f12228k[i19]);
    }

    public final int l(int i4) {
        int i10 = this.f12234q + i4;
        int i11 = this.f12226h;
        return i10 < i11 ? i10 : i10 - i11;
    }

    public final void m(boolean z2) {
        ob obVar;
        SparseArray sparseArray;
        p02 p02Var = this.f12219a;
        e6 e6Var = (e6) p02Var.f11470d;
        w wVar = (w) p02Var.f11468b;
        if (((v) e6Var.f7565c) != null) {
            wVar.b(e6Var);
            e6Var.f7565c = null;
            e6Var.f7566d = null;
        }
        e6 e6Var2 = (e6) p02Var.f11470d;
        int i4 = 0;
        iz.N(((v) e6Var2.f7565c) == null);
        e6Var2.f7563a = 0L;
        e6Var2.f7564b = 65536L;
        e6 e6Var3 = (e6) p02Var.f11470d;
        p02Var.f11471e = e6Var3;
        p02Var.f11472f = e6Var3;
        p02Var.f11467a = 0L;
        wVar.zzd();
        this.f12232o = 0;
        this.f12233p = 0;
        this.f12234q = 0;
        this.f12235r = 0;
        this.f12240w = -1;
        this.f12241x = -1;
        this.f12243z = true;
        this.f12236s = Long.MIN_VALUE;
        this.f12238u = Long.MIN_VALUE;
        this.f12239v = Long.MIN_VALUE;
        this.f12242y = false;
        this.E = false;
        while (true) {
            obVar = this.f12221c;
            sparseArray = (SparseArray) obVar.f11263b;
            if (i4 >= sparseArray.size()) {
                break;
            }
            ((qx1) obVar.f11264c).mo33zza(sparseArray.valueAt(i4));
            i4++;
        }
        obVar.f11262a = -1;
        sparseArray.clear();
        if (z2) {
            this.B = null;
            this.A = true;
            this.C = true;
        }
    }

    public final synchronized jy1 n() {
        if (this.A) {
            return null;
        }
        return this.B;
    }

    public final synchronized boolean o(boolean z2) {
        int i4;
        try {
            int i10 = this.f12233p;
            int i11 = this.f12235r;
            int i12 = i10 + i11;
            int i13 = this.f12240w;
            boolean z8 = true;
            if (i13 != -1 && i12 >= i13) {
                return true;
            }
            if (i11 != this.f12232o) {
                if (!(i13 == -1 && (i4 = this.f12241x) != -1 && i10 + i11 >= i4)) {
                    if (((q02) this.f12221c.d(i12)).f11820a != this.f12224f) {
                        return true;
                    }
                    int iL = l(this.f12235r);
                    if (this.f12225g != null) {
                        int i14 = this.f12229l[iL];
                        z8 = false;
                    }
                    return z8;
                }
            }
            if (!z2 && !this.f12242y) {
                jy1 jy1Var = this.B;
                if (jy1Var == null) {
                    z8 = false;
                } else if (jy1Var == this.f12224f) {
                    return false;
                }
            }
            return z8;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    public final synchronized boolean p(boolean z2, long j) {
        Throwable th2;
        long jMin;
        r02 r02Var;
        long j10;
        int iJ;
        try {
            try {
                synchronized (this) {
                    try {
                        this.f12235r = 0;
                        p02 p02Var = this.f12219a;
                        p02Var.f11471e = (e6) p02Var.f11470d;
                        int iL = l(0);
                        long j11 = this.f12237t;
                        if (j11 != Long.MIN_VALUE) {
                            try {
                                jMin = Math.min(this.f12239v, j11);
                            } catch (Throwable th3) {
                                th2 = th3;
                                throw th2;
                            }
                        } else {
                            jMin = this.f12239v;
                        }
                        int i4 = this.f12235r;
                        int i10 = this.f12232o;
                        if ((i4 != i10) && j >= this.f12230m[iL]) {
                            if (j > jMin) {
                                if (z2) {
                                    z2 = true;
                                }
                            }
                            if (this.C) {
                                iJ = i10 - i4;
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= iJ) {
                                        r02Var = this;
                                        j10 = j;
                                        if (!z2) {
                                            iJ = -1;
                                            break;
                                        }
                                        break;
                                    }
                                    if (this.f12230m[iL] >= j) {
                                        r02Var = this;
                                        j10 = j;
                                        iJ = i11;
                                        break;
                                    }
                                    iL++;
                                    if (iL == this.f12226h) {
                                        iL = 0;
                                    }
                                    i11++;
                                }
                            } else {
                                int i12 = i10 - i4;
                                r02Var = this;
                                j10 = j;
                                iJ = r02Var.j(iL, i12, j10, true);
                            }
                            if (iJ != -1) {
                                r02Var.f12236s = j10;
                                r02Var.f12235r += iJ;
                                return true;
                            }
                        }
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        while (true) {
                            try {
                                throw th;
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        }
                    }
                }
            } catch (Throwable th6) {
                th = th6;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            th2 = th;
            throw th2;
        }
    }
}

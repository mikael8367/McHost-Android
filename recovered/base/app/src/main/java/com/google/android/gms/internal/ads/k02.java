package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class k02 implements s02 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m02 f9596c;

    public /* synthetic */ k02(m02 m02Var, int i4, boolean z2) {
        this.f9596c = m02Var;
        this.f9594a = i4;
        this.f9595b = z2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    @Override // com.google.android.gms.internal.ads.s02
    public final int a(long j) {
        boolean z2;
        int iJ;
        m02 m02Var = this.f9596c;
        int i4 = this.f9594a;
        i02 i02Var = m02Var.M;
        if (i02Var.c()) {
            return 0;
        }
        m02Var.k(i4);
        r02 r02Var = m02Var.Q[i4];
        boolean zA = i02Var.a();
        synchronized (r02Var) {
            int i10 = r02Var.f12235r;
            int iL = r02Var.l(i10);
            int i11 = r02Var.f12235r;
            int i12 = r02Var.f12232o;
            z2 = true;
            if ((i11 != i12) && j >= r02Var.f12230m[iL]) {
                if (j <= r02Var.f12239v || !zA) {
                    iJ = r02Var.j(iL, i12 - i10, j, true);
                    if (iJ == -1) {
                    }
                } else {
                    iJ = i12 - i10;
                }
            }
            iJ = 0;
        }
        synchronized (r02Var) {
            if (iJ >= 0) {
                try {
                    if (r02Var.f12235r + iJ > r02Var.f12232o) {
                        z2 = false;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            } else {
                z2 = false;
            }
            iz.l(z2);
            r02Var.f12235r += iJ;
        }
        if (iJ != 0) {
            return iJ;
        }
        m02Var.l(i4);
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00db A[DONT_GENERATE] */
    @Override // com.google.android.gms.internal.ads.s02
    public final int b(u50 u50Var, cu1 cu1Var, int i4) {
        int i10;
        int i11;
        int i12;
        boolean z2;
        int i13;
        m02 m02Var = this.f9596c;
        int i14 = this.f9594a;
        i02 i02Var = m02Var.M;
        if (i02Var.c()) {
            return -3;
        }
        m02Var.k(i14);
        r02 r02Var = m02Var.Q[i14];
        boolean zA = i02Var.a();
        r02Var.getClass();
        boolean z8 = (i4 & 2) != 0;
        b7.c cVar = r02Var.f12220b;
        synchronized (r02Var) {
            try {
                int i15 = r02Var.f12233p;
                int i16 = r02Var.f12235r;
                int i17 = i15 + i16;
                int i18 = r02Var.f12240w;
                boolean z10 = i18 != -1 && i17 >= i18;
                i10 = -4;
                if (i16 != r02Var.f12232o) {
                    if ((i18 == -1 && (i13 = r02Var.f12241x) != -1 && i15 + i16 >= i13) || z10) {
                        if (zA) {
                        }
                        i11 = 4;
                        cu1Var.f12996b = 4;
                        cu1Var.f7011f = Long.MIN_VALUE;
                        i12 = -4;
                    } else {
                        jy1 jy1Var = ((q02) r02Var.f12221c.d(i17)).f11820a;
                        if (z8 || jy1Var != r02Var.f12224f) {
                            r02Var.i(jy1Var, u50Var);
                            i12 = -5;
                        } else {
                            int iL = r02Var.l(r02Var.f12235r);
                            if (r02Var.f12225g != null) {
                                int i19 = r02Var.f12229l[iL];
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                int i20 = r02Var.f12229l[iL];
                                cu1Var.f12996b = i20;
                                if (r02Var.f12235r == r02Var.f12232o - 1 && (zA || r02Var.f12242y)) {
                                    cu1Var.f12996b = 536870912 | i20;
                                }
                                cu1Var.f7011f = r02Var.f12230m[iL];
                                cVar.f2183c = r02Var.f12228k[iL];
                                cVar.f2182b = r02Var.j[iL];
                                cVar.f2184d = r02Var.f12231n[iL];
                                i12 = -4;
                            } else {
                                i11 = 4;
                                i12 = -3;
                            }
                        }
                        i11 = 4;
                    }
                } else if (!zA || r02Var.f12242y || z10) {
                    i11 = 4;
                    cu1Var.f12996b = 4;
                    cu1Var.f7011f = Long.MIN_VALUE;
                    i12 = -4;
                } else {
                    jy1 jy1Var2 = r02Var.B;
                    if (jy1Var2 == null || (!z8 && jy1Var2 == r02Var.f12224f)) {
                        i11 = 4;
                        i12 = -3;
                    } else {
                        r02Var.i(jy1Var2, u50Var);
                        i12 = -5;
                        i11 = 4;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i12 != -4) {
            i10 = i12;
        } else if (!cu1Var.i(i11)) {
            int i21 = i4 & 1;
            if ((i4 & 4) == 0) {
                if (i21 != 0) {
                    p02 p02Var = r02Var.f12219a;
                    p02.c((e6) p02Var.f11471e, cu1Var, cVar, (bn0) p02Var.f11469c);
                } else {
                    p02 p02Var2 = r02Var.f12219a;
                    p02Var2.f11471e = p02.c((e6) p02Var2.f11471e, cu1Var, cVar, (bn0) p02Var2.f11469c);
                    r02Var.f12235r++;
                }
            } else if (i21 == 0) {
                r02Var.f12235r++;
            }
        }
        if (i10 == -3) {
            m02Var.l(i14);
        }
        return i10;
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final boolean zzc() {
        m02 m02Var = this.f9596c;
        i02 i02Var = m02Var.M;
        return !i02Var.c() && m02Var.Q[this.f9594a].o(i02Var.a());
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final void zzd() {
        IOException iOException;
        int i4 = this.f9594a;
        m02 m02Var = this.f9596c;
        sq0 sq0Var = m02Var.Q[i4].f12225g;
        if (sq0Var != null) {
            throw ((fy1) sq0Var.f12909b);
        }
        int i10 = m02Var.f10416a0 == 7 ? 6 : 3;
        zq0 zq0Var = m02Var.F;
        IOException iOException2 = (IOException) zq0Var.f15754d;
        if (iOException2 != null) {
            throw iOException2;
        }
        e0 e0Var = (e0) zq0Var.f15753c;
        if (e0Var != null && (iOException = e0Var.f7485c) != null && e0Var.f7486d > i10) {
            throw iOException;
        }
    }

    @Override // com.google.android.gms.internal.ads.s02
    public final int zzg() {
        return this.f9595b ? 4 : 0;
    }
}

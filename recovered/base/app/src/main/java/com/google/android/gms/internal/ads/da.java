package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class da implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f7210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f7211b = new bn0(new byte[9400], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SparseIntArray f7212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e9 f7213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final bc1 f7214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseArray f7215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseBooleanArray f7216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseBooleanArray f7217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x9 f7218i;
    public b4 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public r2 f7219k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f7220l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f7221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f7222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f7223o;

    static {
        int i4 = tt.K;
    }

    public da(bc1 bc1Var, xq0 xq0Var, e9 e9Var) {
        this.f7213d = e9Var;
        this.f7214e = bc1Var;
        this.f7210a = Collections.singletonList(xq0Var);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f7216g = sparseBooleanArray;
        this.f7217h = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.f7215f = sparseArray;
        this.f7212c = new SparseIntArray();
        this.f7218i = new x9(1);
        this.f7219k = r2.f12250m;
        this.f7223o = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f7215f.put(sparseArray2.keyAt(i4), (ha) sparseArray2.valueAt(i4));
        }
        this.f7215f.put(0, new ba(new oa0(this)));
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        byte[] bArr = this.f7211b.f6617a;
        k2 k2Var = (k2) q2Var;
        k2Var.l(bArr, 0, 940, false);
        for (int i4 = 0; i4 < 188; i4++) {
            int i10 = 0;
            while (true) {
                if (i10 >= 5) {
                    k2Var.h(i4, false);
                    return true;
                }
                if (bArr[(i10 * 188) + i4] != 71) {
                    break;
                }
                i10++;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f7219k = new com.google.android.gms.common.api.internal.z(r2Var, this.f7214e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002f  */
    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        b4 b4Var;
        long j11;
        List list = this.f7210a;
        int size = list.size();
        int i4 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            xq0 xq0Var = (xq0) list.get(i10);
            synchronized (xq0Var) {
                j11 = xq0Var.f14619b;
            }
            if (j11 != -9223372036854775807L) {
                long jA = xq0Var.a();
                if (jA != -9223372036854775807L && jA != 0 && jA != j10) {
                    xq0Var.b(j10);
                }
            } else {
                xq0Var.b(j10);
            }
        }
        if (j10 != 0 && (b4Var = this.j) != null) {
            b4Var.a(j10);
        }
        this.f7211b.y(0);
        this.f7212c.clear();
        while (true) {
            SparseArray sparseArray = this.f7215f;
            if (i4 >= sparseArray.size()) {
                return;
            }
            ((ha) sparseArray.valueAt(i4)).zzb();
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        q2 q2Var2;
        int i4;
        int i10;
        long j;
        long jQ;
        long jZzo = q2Var.zzo();
        if (this.f7220l) {
            long j10 = -9223372036854775807L;
            x9 x9Var = this.f7218i;
            if (jZzo != -1 && !x9Var.f14493c) {
                int i11 = this.f7223o;
                bn0 bn0Var = x9Var.f14492b;
                if (i11 <= 0) {
                    x9Var.b(q2Var);
                    return 0;
                }
                if (x9Var.f14495e) {
                    if (x9Var.f14497g == -9223372036854775807L) {
                        x9Var.b(q2Var);
                        return 0;
                    }
                    if (x9Var.f14494d) {
                        long j11 = x9Var.f14496f;
                        if (j11 == -9223372036854775807L) {
                            x9Var.b(q2Var);
                            return 0;
                        }
                        xq0 xq0Var = x9Var.f14491a;
                        x9Var.f14498h = xq0Var.d(x9Var.f14497g) - xq0Var.c(j11);
                        x9Var.b(q2Var);
                        return 0;
                    }
                    int iMin = (int) Math.min(112800L, q2Var.zzo());
                    if (q2Var.zzn() != 0) {
                        e4Var.f3573a = 0L;
                        return 1;
                    }
                    bn0Var.y(iMin);
                    q2Var.zzl();
                    q2Var.i(bn0Var.f6617a, 0, iMin);
                    int i12 = bn0Var.f6619c;
                    for (int i13 = bn0Var.f6618b; i13 < i12; i13++) {
                        if (bn0Var.f6617a[i13] == 71) {
                            jQ = iz.q(bn0Var, i13, i11);
                            if (jQ != -9223372036854775807L) {
                                x9Var.f14496f = jQ;
                                x9Var.f14494d = true;
                                return 0;
                            }
                        }
                    }
                    jQ = -9223372036854775807L;
                    x9Var.f14496f = jQ;
                    x9Var.f14494d = true;
                    return 0;
                }
                long jZzo2 = q2Var.zzo();
                int iMin2 = (int) Math.min(112800L, jZzo2);
                long j12 = jZzo2 - ((long) iMin2);
                if (q2Var.zzn() != j12) {
                    e4Var.f3573a = j12;
                    return 1;
                }
                bn0Var.y(iMin2);
                q2Var.zzl();
                q2Var.i(bn0Var.f6617a, 0, iMin2);
                int i14 = bn0Var.f6618b;
                int i15 = bn0Var.f6619c;
                for (int i16 = i15 - 188; i16 >= i14; i16--) {
                    byte[] bArr = bn0Var.f6617a;
                    int i17 = 0;
                    for (int i18 = -4; i18 <= 4; i18++) {
                        int i19 = (i18 * 188) + i16;
                        if (i19 >= i14 && i19 < i15 && bArr[i19] == 71) {
                            i17++;
                            if (i17 == 5) {
                                long jQ2 = iz.q(bn0Var, i16, i11);
                                if (jQ2 == -9223372036854775807L) {
                                    break;
                                }
                                j10 = jQ2;
                                break;
                            }
                        } else {
                            i17 = 0;
                        }
                    }
                }
                x9Var.f14497g = j10;
                x9Var.f14495e = true;
                return 0;
            }
            if (this.f7221m) {
                i4 = 1;
                j = 0;
            } else {
                this.f7221m = true;
                long j13 = x9Var.f14498h;
                if (j13 != -9223372036854775807L) {
                    xq0 xq0Var2 = x9Var.f14491a;
                    int i20 = this.f7223o;
                    bc1 bc1Var = new bc1(10);
                    ob obVar = new ob();
                    obVar.f11262a = i20;
                    obVar.f11263b = xq0Var2;
                    obVar.f11264c = new bn0();
                    i4 = 1;
                    j = 0;
                    b4 b4Var = new b4(bc1Var, obVar, j13, j13 + 1, 0L, jZzo, 188L, 940);
                    this.j = b4Var;
                    this.f7219k.A(b4Var.f6456a);
                } else {
                    i4 = 1;
                    j = 0;
                    this.f7219k.A(new t2(j13, 0L));
                }
            }
            if (this.f7222n) {
                this.f7222n = false;
                e(j, j);
                if (q2Var.zzn() != j) {
                    e4Var.f3573a = j;
                    return i4;
                }
            }
            b4 b4Var2 = this.j;
            if (b4Var2 != null && b4Var2.f6458c != null) {
                return b4Var2.b(q2Var, e4Var);
            }
            q2Var2 = q2Var;
        } else {
            q2Var2 = q2Var;
            i4 = 1;
        }
        bn0 bn0Var2 = this.f7211b;
        byte[] bArr2 = bn0Var2.f6617a;
        if (9400 - bn0Var2.f6618b < 188) {
            int iB = bn0Var2.B();
            if (iB > 0) {
                System.arraycopy(bArr2, bn0Var2.f6618b, bArr2, 0, iB);
            }
            bn0Var2.z(iB, bArr2);
        }
        while (true) {
            int iB2 = bn0Var2.B();
            SparseArray sparseArray = this.f7215f;
            if (iB2 >= 188) {
                int i21 = bn0Var2.f6618b;
                int i22 = bn0Var2.f6619c;
                byte[] bArr3 = bn0Var2.f6617a;
                while (i21 < i22 && bArr3[i21] != 71) {
                    i21++;
                }
                bn0Var2.E(i21);
                int i23 = i21 + 188;
                int i24 = bn0Var2.f6619c;
                if (i23 > i24) {
                    return 0;
                }
                int iB3 = bn0Var2.b();
                if ((8388608 & iB3) != 0) {
                    bn0Var2.E(i23);
                    return 0;
                }
                int i25 = (4194304 & iB3) != 0 ? 1 : 0;
                int i26 = iB3 & 32;
                int i27 = (iB3 >> 8) & 8191;
                ha haVar = (iB3 & 16) != 0 ? (ha) sparseArray.get(i27) : null;
                if (haVar == null) {
                    bn0Var2.E(i23);
                    return 0;
                }
                int i28 = iB3 & 15;
                SparseIntArray sparseIntArray = this.f7212c;
                int i29 = sparseIntArray.get(i27, i28 - 1);
                sparseIntArray.put(i27, i28);
                if (i29 == i28) {
                    bn0Var2.E(i23);
                    return 0;
                }
                if (i28 != ((i29 + 1) & 15)) {
                    haVar.zzb();
                }
                if (i26 != 0) {
                    int iK = bn0Var2.K();
                    i25 |= (bn0Var2.K() & 64) != 0 ? 2 : 0;
                    bn0Var2.G(iK - 1);
                }
                boolean z2 = this.f7220l;
                if (z2 || !this.f7217h.get(i27, false)) {
                    bn0Var2.C(i23);
                    haVar.a(i25, bn0Var2);
                    bn0Var2.C(i24);
                }
                if (!z2 && this.f7220l && jZzo != -1) {
                    this.f7222n = true;
                }
                bn0Var2.E(i23);
                return 0;
            }
            int i30 = bn0Var2.f6619c;
            int iF = q2Var2.f(bArr2, i30, 9400 - i30);
            if (iF == -1) {
                int i31 = 0;
                while (i31 < sparseArray.size()) {
                    ha haVar2 = (ha) sparseArray.valueAt(i31);
                    if (haVar2 instanceof w9) {
                        w9 w9Var = (w9) haVar2;
                        int i32 = w9Var.f14137c;
                        if (i32 != 3) {
                            i10 = i4;
                            if (i32 == i10) {
                                w9Var.a(i10, new bn0());
                            }
                        } else if (w9Var.j == -1) {
                            i10 = i4;
                            w9Var.a(i10, new bn0());
                        }
                    }
                    i31++;
                    i4 = 1;
                }
                return -1;
            }
            bn0Var2.C(i30 + iF);
            i4 = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}

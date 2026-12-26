package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e7 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r2 f7571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j7 f7572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f7573c;

    static {
        int i4 = hf1.N;
    }

    public final boolean a(q2 q2Var) {
        g7 g7Var = new g7();
        if (g7Var.b(q2Var, true) && (g7Var.f8201a & 2) == 2) {
            int iMin = Math.min(g7Var.f8205e, 8);
            bn0 bn0Var = new bn0(iMin);
            q2Var.i(bn0Var.f6617a, 0, iMin);
            bn0Var.E(0);
            if (bn0Var.B() >= 5 && bn0Var.K() == 127 && bn0Var.P() == 1179402563) {
                this.f7572b = new d7();
                return true;
            }
            bn0Var.E(0);
            try {
                if (yv0.C(1, bn0Var, true)) {
                    this.f7572b = new k7();
                    return true;
                }
            } catch (ra unused) {
            }
            bn0Var.E(0);
            if (i7.e(bn0Var, i7.f8934o)) {
                this.f7572b = new i7();
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        try {
            return a(q2Var);
        } catch (ra unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f7571a = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        j7 j7Var = this.f7572b;
        if (j7Var != null) {
            f7 f7Var = j7Var.f9298a;
            g7 g7Var = (g7) f7Var.f7904d;
            g7Var.f8201a = 0;
            g7Var.f8202b = 0L;
            g7Var.f8203c = 0;
            g7Var.f8204d = 0;
            g7Var.f8205e = 0;
            ((bn0) f7Var.f7905e).y(0);
            f7Var.f7902b = -1;
            f7Var.f7901a = false;
            if (j == 0) {
                j7Var.a(!j7Var.f9308l);
                return;
            }
            if (j7Var.f9305h != 0) {
                long j11 = (((long) j7Var.f9306i) * j10) / 1000000;
                j7Var.f9302e = j11;
                h7 h7Var = j7Var.f9301d;
                String str = zr0.f15760a;
                h7Var.d(j11);
                j7Var.f9305h = 2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0174 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x0175  */
    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        byte[] bArr;
        this.f7571a.getClass();
        if (this.f7572b == null) {
            if (!a(q2Var)) {
                throw ra.a(null, "Failed to determine bitstream type");
            }
            q2Var.zzl();
        }
        if (!this.f7573c) {
            l3 l3VarB = this.f7571a.b(0, 1);
            this.f7571a.z();
            j7 j7Var = this.f7572b;
            j7Var.f9300c = this.f7571a;
            j7Var.f9299b = l3VarB;
            j7Var.a(true);
            this.f7573c = true;
        }
        j7 j7Var2 = this.f7572b;
        f7 f7Var = j7Var2.f9298a;
        j7Var2.f9299b.getClass();
        String str = zr0.f15760a;
        int i4 = j7Var2.f9305h;
        int i10 = 3;
        int i11 = -1;
        if (i4 != 0) {
            if (i4 == 1) {
                q2Var.e((int) j7Var2.f9303f);
                j7Var2.f9305h = 2;
                return 0;
            }
            if (i4 != 2) {
                return -1;
            }
            long jC = j7Var2.f9301d.c(q2Var);
            if (jC >= 0) {
                e4Var.f3573a = jC;
                return 1;
            }
            if (jC < -1) {
                j7Var2.d(-(jC + 2));
            }
            if (!j7Var2.f9308l) {
                c3 c3VarZzc = j7Var2.f9301d.zzc();
                c3VarZzc.getClass();
                j7Var2.f9300c.A(c3VarZzc);
                l3 l3Var = j7Var2.f9299b;
                c3VarZzc.zza();
                l3Var.getClass();
                j7Var2.f9308l = true;
            }
            if (j7Var2.f9307k <= 0 && !f7Var.k(q2Var)) {
                j7Var2.f9305h = 3;
                return -1;
            }
            j7Var2.f9307k = 0L;
            bn0 bn0Var = (bn0) f7Var.f7905e;
            long jB = j7Var2.b(bn0Var);
            if (jB >= 0) {
                long j = j7Var2.f9304g;
                if (j + jB >= j7Var2.f9302e) {
                    long j10 = (j * 1000000) / ((long) j7Var2.f9306i);
                    j7Var2.f9299b.a(bn0Var.f6619c, bn0Var);
                    j7Var2.f9299b.e(j10, 1, bn0Var.f6619c, 0, null);
                    j7Var2.f9302e = -1L;
                }
            }
            j7Var2.f9304g += jB;
            return 0;
        }
        while (true) {
            boolean zK = f7Var.k(q2Var);
            bn0 bn0Var2 = (bn0) f7Var.f7905e;
            if (!zK) {
                j7Var2.f9305h = i10;
                return i11;
            }
            long jZzn = q2Var.zzn();
            long j11 = j7Var2.f9303f;
            j7Var2.f9307k = jZzn - j11;
            if (!j7Var2.c(bn0Var2, j11, j7Var2.j)) {
                jy1 jy1Var = (jy1) j7Var2.j.f15778a;
                j7Var2.f9306i = jy1Var.J;
                if (!j7Var2.f9309m) {
                    j7Var2.f9299b.b(jy1Var);
                    j7Var2.f9309m = true;
                }
                e6 e6Var = (e6) j7Var2.j.f15779b;
                if (e6Var == null) {
                    if (q2Var.zzo() == -1) {
                        j7Var2.f9301d = new bc1(16);
                    } else {
                        g7 g7Var = (g7) f7Var.f7904d;
                        j7Var2.f9301d = new c7(j7Var2, j7Var2.f9303f, q2Var.zzo(), g7Var.f8204d + g7Var.f8205e, g7Var.f8202b, (g7Var.f8201a & 4) != 0);
                    }
                    j7Var2.f9305h = 2;
                    bArr = bn0Var2.f6617a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    bn0Var2.z(bn0Var2.f6619c, Arrays.copyOf(bArr, Math.max(65025, bn0Var2.f6619c)));
                    return 0;
                }
                j7Var2.f9301d = e6Var;
                j7Var2.f9305h = 2;
                bArr = bn0Var2.f6617a;
                if (bArr.length == 65025) {
                    return 0;
                }
                bn0Var2.z(bn0Var2.f6619c, Arrays.copyOf(bArr, Math.max(65025, bn0Var2.f6619c)));
                return 0;
            }
            j7Var2.f9303f = q2Var.zzn();
            i10 = 3;
            i11 = -1;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}

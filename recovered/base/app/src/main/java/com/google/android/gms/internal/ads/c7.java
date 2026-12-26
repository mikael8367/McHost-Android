package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c7 implements h7 {
    public long C;
    public long D;
    public long E;
    public long F;
    public long G;
    public long H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g7 f6815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f6816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f6817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j7 f6818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f6819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f6820f;

    public c7(j7 j7Var, long j, long j10, long j11, long j12, boolean z2) {
        iz.l(j >= 0 && j10 > j);
        this.f6818d = j7Var;
        this.f6816b = j;
        this.f6817c = j10;
        if (j11 == j10 - j || z2) {
            this.f6820f = j12;
            this.f6819e = 4;
        } else {
            this.f6819e = 0;
        }
        this.f6815a = new g7();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ca  */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // com.google.android.gms.internal.ads.h7
    public final long c(q2 q2Var) throws IOException {
        long j;
        ?? r7;
        long j10;
        long j11;
        long jMax;
        g7 g7Var;
        long j12;
        int i4 = this.f6819e;
        long j13 = this.f6817c;
        g7 g7Var2 = this.f6815a;
        if (i4 == 0) {
            j = 0;
            long jZzn = q2Var.zzn();
            this.C = jZzn;
            this.f6819e = 1;
            long j14 = (-65307) + j13;
            if (j14 > jZzn) {
                return j14;
            }
            r7 = 0;
        } else if (i4 != 1) {
            if (i4 == 2) {
                long j15 = this.E;
                long j16 = this.F;
                if (j15 == j16) {
                    jMax = -1;
                    j11 = -1;
                } else {
                    long jZzn2 = q2Var.zzn();
                    if (g7Var2.a(q2Var, j16)) {
                        g7Var2.b(q2Var, false);
                        q2Var.zzl();
                        long j17 = this.D;
                        long j18 = g7Var2.f8202b;
                        long j19 = j17 - j18;
                        j10 = 2;
                        int i10 = g7Var2.f8204d + g7Var2.f8205e;
                        if (j19 < 0 || j19 >= 72000) {
                            if (j19 < 0) {
                                this.F = jZzn2;
                                this.H = j18;
                            } else {
                                this.E = q2Var.zzn() + ((long) i10);
                                this.G = j18;
                            }
                            long j20 = this.F;
                            long j21 = this.E;
                            long j22 = j20 - j21;
                            if (j22 < 100000) {
                                this.F = j21;
                                g7Var2 = g7Var2;
                                j11 = -1;
                                jMax = j21;
                            } else {
                                g7Var2 = g7Var2;
                                long jZzn3 = q2Var.zzn() - (((long) i10) * (j19 <= 0 ? 2L : 1L));
                                j11 = -1;
                                String str = zr0.f15760a;
                                jMax = Math.max(j21, Math.min(((j19 * j22) / (this.H - this.G)) + jZzn3, j20 - 1));
                            }
                        } else {
                            g7Var2 = g7Var2;
                            jMax = -1;
                            j11 = -1;
                        }
                    } else {
                        jMax = this.E;
                        if (jMax == jZzn2) {
                            throw new IOException("No ogg page can be found.");
                        }
                        j11 = -1;
                    }
                    if (jMax != j11) {
                        return jMax;
                    }
                    this.f6819e = 3;
                    g7Var = g7Var2;
                    j12 = j11;
                }
                j10 = 2;
                if (jMax != j11) {
                    return jMax;
                }
                this.f6819e = 3;
                g7Var = g7Var2;
                j12 = j11;
            } else {
                if (i4 != 3) {
                    return -1L;
                }
                g7Var = g7Var2;
                j12 = -1;
                j10 = 2;
            }
            while (true) {
                g7Var.a(q2Var, j12);
                g7Var.b(q2Var, false);
                if (g7Var.f8202b > this.D) {
                    q2Var.zzl();
                    this.f6819e = 4;
                    return -(this.G + j10);
                }
                q2Var.e(g7Var.f8204d + g7Var.f8205e);
                this.E = q2Var.zzn();
                this.G = g7Var.f8202b;
                j12 = -1;
            }
        } else {
            j = 0;
            r7 = 0;
        }
        g7Var2.f8201a = r7;
        g7Var2.f8202b = j;
        g7Var2.f8203c = r7;
        g7Var2.f8204d = r7;
        g7Var2.f8205e = r7;
        if (!g7Var2.a(q2Var, -1L)) {
            throw new EOFException();
        }
        g7Var2.b(q2Var, r7);
        q2Var.e(g7Var2.f8204d + g7Var2.f8205e);
        long j23 = g7Var2.f8202b;
        while ((g7Var2.f8201a & 4) != 4 && g7Var2.a(q2Var, -1L) && q2Var.zzn() < j13 && g7Var2.b(q2Var, true)) {
            try {
                q2Var.e(g7Var2.f8204d + g7Var2.f8205e);
                j23 = g7Var2.f8202b;
            } catch (EOFException unused) {
            }
        }
        this.f6820f = j23;
        this.f6819e = 4;
        return this.C;
    }

    @Override // com.google.android.gms.internal.ads.h7
    public final void d(long j) {
        long j10 = this.f6820f - 1;
        String str = zr0.f15760a;
        this.D = Math.max(0L, Math.min(j, j10));
        this.f6819e = 2;
        this.E = this.f6816b;
        this.F = this.f6817c;
        this.G = 0L;
        this.H = this.f6820f;
    }

    @Override // com.google.android.gms.internal.ads.h7
    public final /* bridge */ /* synthetic */ c3 zzc() {
        if (this.f6820f != 0) {
            return new b7(this);
        }
        return null;
    }
}

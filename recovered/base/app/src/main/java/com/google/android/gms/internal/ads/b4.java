package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d2 f6456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h2 f6457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e2 f6458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6459d;

    public b4(f2 f2Var, h2 h2Var, long j, long j10, long j11, long j12, long j13, int i4) {
        this.f6457b = h2Var;
        this.f6459d = i4;
        this.f6456a = new d2(f2Var, j, j10, j11, j12, j13);
    }

    public static final int c(q2 q2Var, long j, cf.e4 e4Var) {
        if (j == q2Var.zzn()) {
            return 0;
        }
        e4Var.f3573a = j;
        return 1;
    }

    public static /* synthetic */ int d(int i4, byte[] bArr) {
        return (bArr[i4 + 3] & 255) | ((bArr[i4] & 255) << 24) | ((bArr[i4 + 1] & 255) << 16) | ((bArr[i4 + 2] & 255) << 8);
    }

    public final void a(long j) {
        e2 e2Var = this.f6458c;
        if (e2Var == null || e2Var.f7514a != j) {
            d2 d2Var = this.f6456a;
            long jA = d2Var.f7110a.a(j);
            long j10 = d2Var.f7112c;
            long j11 = d2Var.f7113d;
            long j12 = d2Var.f7114e;
            long j13 = d2Var.f7115f;
            e2 e2Var2 = new e2();
            e2Var2.f7514a = j;
            e2Var2.f7515b = jA;
            e2Var2.f7517d = 0L;
            e2Var2.f7518e = j10;
            e2Var2.f7519f = j11;
            e2Var2.f7520g = j12;
            e2Var2.f7516c = j13;
            e2Var2.f7521h = e2.a(jA, 0L, j10, j11, j12, j13);
            this.f6458c = e2Var2;
        }
    }

    public final int b(q2 q2Var, cf.e4 e4Var) {
        while (true) {
            e2 e2Var = this.f6458c;
            e2Var.getClass();
            long j = e2Var.f7519f;
            long j10 = e2Var.f7520g;
            long j11 = e2Var.f7521h;
            long j12 = j10 - j;
            long j13 = this.f6459d;
            h2 h2Var = this.f6457b;
            if (j12 <= j13) {
                this.f6458c = null;
                h2Var.zzb();
                return c(q2Var, j, e4Var);
            }
            long jZzn = j11 - q2Var.zzn();
            if (jZzn < 0 || jZzn > 262144) {
                return c(q2Var, j11, e4Var);
            }
            q2Var.e((int) jZzn);
            q2Var.zzl();
            g2 g2VarA = h2Var.a(q2Var, e2Var.f7515b);
            int i4 = g2VarA.f8156a;
            long j14 = g2VarA.f8157b;
            long j15 = g2VarA.f8158c;
            if (i4 == -3) {
                this.f6458c = null;
                h2Var.zzb();
                return c(q2Var, j11, e4Var);
            }
            if (i4 == -2) {
                e2Var.f7517d = j14;
                e2Var.f7519f = j15;
                e2Var.f7521h = e2.a(e2Var.f7515b, j14, e2Var.f7518e, j15, e2Var.f7520g, e2Var.f7516c);
            } else {
                if (i4 != -1) {
                    long jZzn2 = j15 - q2Var.zzn();
                    if (jZzn2 >= 0 && jZzn2 <= 262144) {
                        q2Var.e((int) jZzn2);
                    }
                    this.f6458c = null;
                    h2Var.zzb();
                    return c(q2Var, j15, e4Var);
                }
                e2Var.f7518e = j14;
                e2Var.f7520g = j15;
                e2Var.f7521h = e2.a(e2Var.f7515b, e2Var.f7517d, j14, e2Var.f7519f, j15, e2Var.f7516c);
            }
        }
    }
}

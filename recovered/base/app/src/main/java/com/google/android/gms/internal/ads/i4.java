package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class i4 implements p2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public r2 f8901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public q2 f8902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h3 f8903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public s6 f8904e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f8906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8907h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8908i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final bn0 f8900a = new bn0(16);
    public long j = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8905f = 0;

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        return hf1.k(q2Var, true);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f8901b = r2Var;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        if (j != 0) {
            if (this.f8905f == 3) {
                s6 s6Var = this.f8904e;
                s6Var.getClass();
                s6Var.e(j, j10);
                return;
            }
            return;
        }
        this.f8905f = 0;
        this.f8908i = 0;
        this.j = -1L;
        if (this.f8904e != null) {
            this.f8904e = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) throws ra {
        while (true) {
            int i4 = this.f8905f;
            if (i4 == 0) {
                int i10 = this.f8908i;
                bn0 bn0Var = this.f8900a;
                if (i10 == 0) {
                    if (!q2Var.j(bn0Var.f6617a, 0, 8, true)) {
                        r2 r2Var = this.f8901b;
                        r2Var.getClass();
                        r2Var.z();
                        this.f8901b.A(new t2(-9223372036854775807L, 0L));
                        this.f8905f = 4;
                        return -1;
                    }
                    this.f8908i = 8;
                    bn0Var.E(0);
                    this.f8907h = bn0Var.P();
                    this.f8906g = bn0Var.b();
                }
                long j = this.f8907h;
                if (j == 1) {
                    q2Var.d(bn0Var.f6617a, 8, 8);
                    this.f8908i += 8;
                    j = bn0Var.j();
                    this.f8907h = j;
                }
                if (this.f8906g == 1836086884) {
                    long jZzn = q2Var.zzn();
                    this.j = jZzn;
                    long j10 = this.f8908i;
                    o4 o4Var = new o4(0L, jZzn - j10, -9223372036854775807L, jZzn, j - j10);
                    r2 r2Var2 = this.f8901b;
                    r2Var2.getClass();
                    l3 l3VarB = r2Var2.b(1024, 4);
                    nx1 nx1Var = new nx1();
                    nx1Var.d("image/heic");
                    nx1Var.f11034k = new d8(o4Var);
                    l3VarB.b(new jy1(nx1Var));
                    this.f8905f = 2;
                } else {
                    this.f8905f = 1;
                }
            } else if (i4 == 1) {
                q2Var.e((int) (this.f8907h - ((long) this.f8908i)));
                this.f8908i = 0;
                this.f8905f = 0;
            } else {
                if (i4 != 2) {
                    if (i4 != 3) {
                        return -1;
                    }
                    if (this.f8903d == null || q2Var != this.f8902c) {
                        this.f8902c = q2Var;
                        this.f8903d = new h3(q2Var, this.j);
                    }
                    s6 s6Var = this.f8904e;
                    s6Var.getClass();
                    int iF = s6Var.f(this.f8903d, e4Var);
                    if (iF == 1) {
                        e4Var.f3573a += this.j;
                    }
                    return iF;
                }
                if (this.f8904e == null) {
                    this.f8904e = new s6(p7.f11546n, 8);
                }
                h3 h3Var = new h3(q2Var, this.j);
                this.f8903d = h3Var;
                if (this.f8904e.c(h3Var)) {
                    s6 s6Var2 = this.f8904e;
                    long j11 = this.j;
                    r2 r2Var3 = this.f8901b;
                    r2Var3.getClass();
                    s6Var2.d(new h3(j11, r2Var3));
                    this.f8905f = 3;
                } else {
                    r2 r2Var4 = this.f8901b;
                    r2Var4.getClass();
                    r2Var4.z();
                    this.f8901b.A(new t2(-9223372036854775807L, 0L));
                    this.f8905f = 4;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
        if (this.f8904e != null) {
            this.f8904e = null;
        }
    }
}

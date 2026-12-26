package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class e3 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f7526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f7527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7529e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r2 f7530f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l3 f7531g;

    public e3(int i4, int i10, String str) {
        this.f7525a = i4;
        this.f7526b = i10;
        this.f7527c = str;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        int i4 = this.f7526b;
        int i10 = this.f7525a;
        iz.N((i10 == -1 || i4 == -1) ? false : true);
        bn0 bn0Var = new bn0(i4);
        ((k2) q2Var).l(bn0Var.f6617a, 0, i4, false);
        return bn0Var.L() == i10;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        this.f7530f = r2Var;
        l3 l3VarB = r2Var.b(1024, 4);
        this.f7531g = l3VarB;
        nx1 nx1Var = new nx1();
        String str = this.f7527c;
        nx1Var.d(str);
        nx1Var.e(str);
        l3VarB.b(new jy1(nx1Var));
        this.f7530f.z();
        this.f7530f.A(new f3());
        this.f7529e = 1;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        if (j == 0 || this.f7529e == 1) {
            this.f7529e = 1;
            this.f7528d = 0;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        int i4 = this.f7529e;
        if (i4 != 1) {
            if (i4 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        l3 l3Var = this.f7531g;
        l3Var.getClass();
        int iD = l3Var.d(q2Var, 1024, true);
        if (iD != -1) {
            this.f7528d += iD;
            return 0;
        }
        this.f7529e = 2;
        this.f7531g.e(0L, 1, this.f7528d, 0, null);
        this.f7528d = 0;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
    }
}

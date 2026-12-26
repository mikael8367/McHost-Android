package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class sz1 implements t.e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f13005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f13006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f13007d;

    public sz1(int i4, jy1 jy1Var, long j, long j10) {
        this.f13004a = i4;
        this.f13007d = jy1Var;
        this.f13005b = j;
        this.f13006c = j10;
    }

    @Override // t.e1
    public boolean a() {
        return true;
    }

    public long b(long j) {
        long j10 = j + this.f13006c;
        if (j10 <= 0) {
            return 0L;
        }
        long j11 = this.f13005b;
        long j12 = j10 / j11;
        return (this.f13004a == 1 || j12 % ((long) 2) == 0) ? j10 - (j12 * j11) : ((j12 + 1) * j11) - j10;
    }

    @Override // t.e1
    public long c(t.n nVar, t.n nVar2, t.n nVar3) {
        return Long.MAX_VALUE;
    }

    @Override // t.e1
    public t.n d(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((t.f1) this.f13007d).d(b(j), nVar, nVar2, e(j, nVar, nVar3, nVar2));
    }

    public t.n e(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        long j10 = this.f13006c;
        long j11 = j + j10;
        long j12 = this.f13005b;
        return j11 > j12 ? ((t.f1) this.f13007d).h(j12 - j10, nVar, nVar3, nVar2) : nVar2;
    }

    @Override // t.e1
    public t.n h(long j, t.n nVar, t.n nVar2, t.n nVar3) {
        return ((t.f1) this.f13007d).h(b(j), nVar, nVar2, e(j, nVar, nVar3, nVar2));
    }

    public sz1(t.f1 f1Var, int i4, long j) {
        this.f13007d = f1Var;
        this.f13004a = i4;
        this.f13005b = ((long) (f1Var.k() + f1Var.i())) * 1000000;
        this.f13006c = j * 1000000;
    }
}

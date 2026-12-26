package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class z3 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f15534b;

    public z3(int i4) {
        this.f15533a = i4;
        switch (i4) {
            case 1:
                this.f15534b = new e3(35152, 2, "image/png");
                break;
            default:
                this.f15534b = new e3(16973, 2, "image/bmp");
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        switch (this.f15533a) {
            case 0:
                break;
        }
        return this.f15534b.c(q2Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        switch (this.f15533a) {
            case 0:
                this.f15534b.d(r2Var);
                break;
            default:
                this.f15534b.d(r2Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        switch (this.f15533a) {
            case 0:
                this.f15534b.e(j, j10);
                break;
            default:
                this.f15534b.e(j, j10);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        switch (this.f15533a) {
            case 0:
                break;
        }
        return this.f15534b.f(q2Var, e4Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
        int i4 = this.f15533a;
    }

    private final void a() {
    }

    private final void b() {
    }
}

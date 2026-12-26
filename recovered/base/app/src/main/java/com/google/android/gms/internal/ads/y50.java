package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y50 implements nt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final zq0 f14767b;

    public /* synthetic */ y50(zq0 zq0Var, int i4) {
        this.f14766a = i4;
        this.f14767b = zq0Var;
    }

    public hq0 a() {
        hq0 hq0Var = (hq0) this.f14767b.f15753c;
        nn1.c(hq0Var);
        return hq0Var;
    }

    public nq0 b() {
        nq0 nq0Var = (nq0) this.f14767b.f15752b;
        nn1.c(nq0Var);
        return nq0Var;
    }

    @Override // com.google.android.gms.internal.ads.rt1
    public final Object zzb() {
        switch (this.f14766a) {
            case 0:
                hq0 hq0Var = (hq0) this.f14767b.f15753c;
                nn1.c(hq0Var);
                return hq0Var;
            case 1:
                return (String) this.f14767b.f15754d;
            case 2:
                return this.f14767b.t();
            default:
                nq0 nq0Var = (nq0) this.f14767b.f15752b;
                nn1.c(nq0Var);
                return nq0Var;
        }
    }
}

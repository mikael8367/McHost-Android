package com.google.android.gms.internal.ads;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class j4 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e3 f9266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public r2 f9267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p2 f9268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Pair f9269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p2 f9270f;

    public j4(int i4) {
        this.f9265a = i4;
        switch (i4) {
            case 1:
                this.f9266b = new e3(65496, 2, "image/jpeg");
                this.f9270f = new k4();
                break;
            default:
                this.f9266b = new e3(-1, -1, "image/heif");
                this.f9270f = new i4();
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) {
        switch (this.f9265a) {
            case 0:
                if (hf1.k(q2Var, true)) {
                    return true;
                }
                ((k2) q2Var).f9650f = 0;
                return hf1.k(q2Var, false);
            default:
                if (((k4) this.f9270f).c(q2Var)) {
                    return true;
                }
                ((k2) q2Var).f9650f = 0;
                return this.f9266b.c(q2Var);
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        switch (this.f9265a) {
            case 0:
                this.f9267c = r2Var;
                break;
            default:
                this.f9267c = r2Var;
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        switch (this.f9265a) {
            case 0:
                p2 p2Var = this.f9268d;
                if (p2Var == null) {
                    this.f9269e = Pair.create(Long.valueOf(j), Long.valueOf(j10));
                } else {
                    p2Var.e(j, j10);
                }
                break;
            default:
                p2 p2Var2 = this.f9268d;
                if (p2Var2 == null) {
                    this.f9269e = Pair.create(Long.valueOf(j), Long.valueOf(j10));
                } else {
                    p2Var2.e(j, j10);
                }
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        switch (this.f9265a) {
            case 0:
                if (this.f9268d == null) {
                    p2 p2Var = (i4) this.f9270f;
                    p2Var.getClass();
                    if (!hf1.k(q2Var, true)) {
                        p2Var = this.f9266b;
                    }
                    this.f9268d = p2Var;
                    q2Var.zzl();
                    Pair pair = this.f9269e;
                    if (pair != null) {
                        this.f9268d.e(((Long) pair.first).longValue(), ((Long) this.f9269e.second).longValue());
                        this.f9269e = null;
                    }
                    p2 p2Var2 = this.f9268d;
                    r2 r2Var = this.f9267c;
                    r2Var.getClass();
                    p2Var2.d(r2Var);
                }
                break;
            default:
                if (this.f9268d == null) {
                    p2 p2Var3 = (k4) this.f9270f;
                    if (!p2Var3.c(q2Var)) {
                        p2Var3 = this.f9266b;
                    }
                    this.f9268d = p2Var3;
                    q2Var.zzl();
                    Pair pair2 = this.f9269e;
                    if (pair2 != null) {
                        this.f9268d.e(((Long) pair2.first).longValue(), ((Long) this.f9269e.second).longValue());
                        this.f9269e = null;
                    }
                    p2 p2Var4 = this.f9268d;
                    r2 r2Var2 = this.f9267c;
                    r2Var2.getClass();
                    p2Var4.d(r2Var2);
                }
                break;
        }
        return this.f9268d.f(q2Var, e4Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
        switch (this.f9265a) {
            case 0:
                ((i4) this.f9270f).zzf();
                break;
        }
    }

    private final void a() {
    }
}

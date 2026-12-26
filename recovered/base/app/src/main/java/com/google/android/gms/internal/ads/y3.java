package com.google.android.gms.internal.ads;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class y3 implements p2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final bn0 f14747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e3 f14748c;

    public y3(int i4) {
        this.f14746a = i4;
        switch (i4) {
            case 1:
                this.f14747b = new bn0(4);
                this.f14748c = new e3(-1, -1, "image/webp");
                break;
            default:
                this.f14747b = new bn0(4);
                this.f14748c = new e3(-1, -1, "image/avif");
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final boolean c(q2 q2Var) throws EOFException, InterruptedIOException {
        switch (this.f14746a) {
            case 0:
                k2 k2Var = (k2) q2Var;
                k2Var.b(4, false);
                bn0 bn0Var = this.f14747b;
                bn0Var.y(4);
                k2Var.l(bn0Var.f6617a, 0, 4, false);
                if (bn0Var.P() != 1718909296) {
                    return false;
                }
                bn0Var.y(4);
                k2Var.l(bn0Var.f6617a, 0, 4, false);
                return bn0Var.P() == ((long) 1635150182);
            default:
                bn0 bn0Var2 = this.f14747b;
                bn0Var2.y(4);
                k2 k2Var2 = (k2) q2Var;
                k2Var2.l(bn0Var2.f6617a, 0, 4, false);
                if (bn0Var2.P() != 1380533830) {
                    return false;
                }
                k2Var2.b(4, false);
                bn0Var2.y(4);
                k2Var2.l(bn0Var2.f6617a, 0, 4, false);
                return bn0Var2.P() == 1464156752;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void d(r2 r2Var) {
        switch (this.f14746a) {
            case 0:
                this.f14748c.d(r2Var);
                break;
            default:
                this.f14748c.d(r2Var);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void e(long j, long j10) {
        switch (this.f14746a) {
            case 0:
                this.f14748c.e(j, j10);
                break;
            default:
                this.f14748c.e(j, j10);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final int f(q2 q2Var, cf.e4 e4Var) {
        switch (this.f14746a) {
            case 0:
                break;
        }
        return this.f14748c.f(q2Var, e4Var);
    }

    @Override // com.google.android.gms.internal.ads.p2
    public final void zzf() {
        int i4 = this.f14746a;
    }

    private final void a() {
    }

    private final void b() {
    }
}

package com.google.android.gms.internal.ads;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f8206f = new int[255];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final bn0 f8207g = new bn0(255);

    public final boolean a(q2 q2Var, long j) {
        boolean zL;
        iz.l(q2Var.zzn() == q2Var.zzm());
        bn0 bn0Var = this.f8207g;
        bn0Var.y(4);
        while (true) {
            if (j != -1 && q2Var.zzn() + 4 >= j) {
                break;
            }
            try {
                zL = q2Var.l(bn0Var.f6617a, 0, 4, true);
            } catch (EOFException unused) {
                zL = false;
            }
            if (!zL) {
                break;
            }
            bn0Var.E(0);
            if (bn0Var.P() == 1332176723) {
                q2Var.zzl();
                return true;
            }
            q2Var.e(1);
        }
        do {
            if (j != -1 && q2Var.zzn() >= j) {
                break;
            }
        } while (q2Var.zzd() != -1);
        return false;
    }

    public final boolean b(q2 q2Var, boolean z2) throws ra, EOFException {
        boolean zL;
        boolean zL2;
        this.f8201a = 0;
        this.f8202b = 0L;
        this.f8203c = 0;
        this.f8204d = 0;
        this.f8205e = 0;
        bn0 bn0Var = this.f8207g;
        bn0Var.y(27);
        try {
            zL = q2Var.l(bn0Var.f6617a, 0, 27, z2);
        } catch (EOFException e10) {
            if (!z2) {
                throw e10;
            }
            zL = false;
        }
        if (zL && bn0Var.P() == 1332176723) {
            if (bn0Var.K() == 0) {
                this.f8201a = bn0Var.K();
                this.f8202b = bn0Var.e();
                bn0Var.a();
                bn0Var.a();
                bn0Var.a();
                int iK = bn0Var.K();
                this.f8203c = iK;
                this.f8204d = iK + 27;
                bn0Var.y(iK);
                try {
                    zL2 = q2Var.l(bn0Var.f6617a, 0, this.f8203c, z2);
                } catch (EOFException e11) {
                    if (!z2) {
                        throw e11;
                    }
                    zL2 = false;
                }
                if (zL2) {
                    for (int i4 = 0; i4 < this.f8203c; i4++) {
                        int iK2 = bn0Var.K();
                        this.f8206f[i4] = iK2;
                        this.f8205e += iK2;
                    }
                    return true;
                }
            } else if (!z2) {
                throw ra.b("unsupported bit stream revision");
            }
        }
        return false;
    }
}

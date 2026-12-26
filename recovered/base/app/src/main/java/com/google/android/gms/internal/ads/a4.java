package com.google.android.gms.internal.ads;

import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class a4 implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u2 f6132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final cf.e4 f6134c = new cf.e4();

    public a4(u2 u2Var, int i4) {
        this.f6132a = u2Var;
        this.f6133b = i4;
    }

    @Override // com.google.android.gms.internal.ads.h2
    public final g2 a(q2 q2Var, long j) {
        long jZzn = q2Var.zzn();
        long jB = b(q2Var);
        long jZzm = q2Var.zzm();
        q2Var.c(Math.max(6, this.f6132a.f13418c));
        long jB2 = b(q2Var);
        long jZzm2 = q2Var.zzm();
        if (jB > j || jB2 <= j) {
            return jB2 <= j ? new g2(-2, jB2, jZzm2) : new g2(-1, jB, jZzn);
        }
        return new g2(0, -9223372036854775807L, jZzm);
    }

    public final long b(q2 q2Var) {
        cf.e4 e4Var;
        u2 u2Var;
        int iK;
        while (true) {
            long jZzm = q2Var.zzm();
            long jZzo = q2Var.zzo() - 6;
            e4Var = this.f6134c;
            u2Var = this.f6132a;
            if (jZzm >= jZzo) {
                break;
            }
            long jZzm2 = q2Var.zzm();
            bn0 bn0Var = new bn0(17);
            int i4 = 0;
            q2Var.i(bn0Var.f6617a, 0, 2);
            char cR = bn0Var.r(0, ByteOrder.BIG_ENDIAN);
            int i10 = this.f6133b;
            if (cR != i10) {
                q2Var.zzl();
                q2Var.c((int) (jZzm2 - q2Var.zzn()));
            } else {
                byte[] bArr = bn0Var.f6617a;
                while (i4 < 15 && (iK = q2Var.k(bArr, 2 + i4, 15 - i4)) != -1) {
                    i4 += iK;
                }
                bn0Var.C(i4 + 2);
                q2Var.zzl();
                q2Var.c((int) (jZzm2 - q2Var.zzn()));
                if (iz.m(bn0Var, u2Var, i10, e4Var)) {
                    break;
                }
            }
            q2Var.c(1);
        }
        if (q2Var.zzm() < q2Var.zzo() - 6) {
            return e4Var.f3573a;
        }
        q2Var.c((int) (q2Var.zzo() - q2Var.zzm()));
        return u2Var.j;
    }
}
